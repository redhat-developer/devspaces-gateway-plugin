/*
 * Copyright (c) 2026 Red Hat, Inc.
 * This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License 2.0
 * which is available at https://www.eclipse.org/legal/epl-2.0/
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 * Contributors:
 *   Red Hat, Inc. - initial API and implementation
 */
package com.redhat.devtools.gateway

import com.intellij.ide.plugins.PluginManagerCore
import com.intellij.openapi.diagnostic.thisLogger
import com.intellij.openapi.extensions.PluginId
import com.intellij.openapi.util.registry.Registry

/**
 * Detects IDEA 2026.3's daemon-based "Connect to Remote" flow, which replaced the classic
 * Gateway welcome screen as the entry point for remote connections.
 *
 * The two flows present connectors differently, so the connector registrations use this
 * predicate to activate exactly one of them: the daemon flow renders a `GatewayCustomViewConnector`
 * inline, while the classic welcome screen renders the tile and the wizard in a dialog.
 *
 * The daemon plugin check must come first for two reasons:
 * 1. Semantically, only the daemon plugin (`com.intellij.platform.daemon`) provides the new flow.
 *    The registry key alone does not identify it: the key is also defined in the Gateway 2026.3
 *    product (default `false`, read by the welcome screen), where the daemon flow does not exist.
 *    A registry-only probe would therefore misclassify Gateway.
 * 2. With the plugin absent or disabled its registry key is undefined. On modern builds the
 *    two-argument `Registry.is(key, default)` returns the default rather than throwing, but the
 *    ordering must not rely on that platform behavior.
 *
 * Known limitations: the flow is disabled when the daemon plugin is disabled or removed.
 * `jetbrainsd.new.connection.legacy.providers.enabled=false` hides bridged legacy connectors
 * (including this one) from the new flow, and that key offers no alternative registration path.
 */
internal object DaemonConnectionFlow {

    private const val DAEMON_PLUGIN_ID = "com.intellij.platform.daemon"

    private const val NEW_CONNECTION_FLOW_KEY = "jetbrainsd.new.connection.flow.enabled"

    /** Mirrors the daemon plugin's 2026.3 registered default. */
    private const val NEW_CONNECTION_FLOW_ENABLED_BY_DEFAULT = true

    /** Guards [probeFailureLogged] so a persistent platform failure logs at most once. */
    @Volatile
    private var probeFailureLogged = false

    /**
     * Returns whether the daemon flow is active.
     *
     * Checks that the daemon plugin is enabled before reading its registry flag, because the flag
     * is meaningless without the plugin (see the class KDoc). The whole probe is guarded because
     * any unexpected platform change must fall back to the shipped classic behavior rather than
     * break connector discovery.
     *
     * Both probes are injectable so unit tests can exercise the ordering and fallback without a
     * running platform.
     */
    fun isActive(
        isDaemonPluginEnabled: () -> Boolean = ::isDaemonPluginEnabled,
        isNewConnectionFlowEnabled: () -> Boolean = ::isNewConnectionFlowEnabled,
    ): Boolean = runCatching {
        isDaemonPluginEnabled() && isNewConnectionFlowEnabled()
    }.onFailure {
        if (!probeFailureLogged) {
            probeFailureLogged = true
            thisLogger().warn(
                "Dev Spaces connection flow detection failed, falling back to the classic flow",
                it,
            )
        }
    }.getOrDefault(false)

    private fun isDaemonPluginEnabled(): Boolean {
        val pluginId = PluginId.getId(DAEMON_PLUGIN_ID)
        return PluginManagerCore.isPluginInstalled(pluginId)
                && !PluginManagerCore.isDisabled(pluginId)
    }

    private fun isNewConnectionFlowEnabled(): Boolean =
        Registry.`is`(NEW_CONNECTION_FLOW_KEY, NEW_CONNECTION_FLOW_ENABLED_BY_DEFAULT)
}
