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

import com.jetbrains.gateway.api.GatewayConnector
import com.jetbrains.gateway.api.GatewayConnectorView
import com.jetbrains.gateway.api.GatewayRecentConnections
import com.jetbrains.rd.util.lifetime.Lifetime
import com.jetbrains.rd.util.lifetime.LifetimeDefinition
import com.redhat.devtools.gateway.view.DevSpacesMainView
import java.awt.Component
import javax.swing.Icon
import javax.swing.JComponent

/**
 * Dev Spaces tab for Gateway's classic welcome screen (as opposed to the daemon workflow in IDEA 2026.3+).
 *
 * Welcome screen renders [GatewayConnector.getRecentConnections] result, not [GatewayConnectorView].
 * IDEA 2026.3+ daemon flow bypasses this: see [DevSpacesDaemonFlowConnector].
 *
 * Panel: [DevSpacesRecentsPanel]. Wizard pushed via [setContentCallback] on connect.
 */
internal class DevSpacesRecentConnections(
    private val setContentCallback: (Component) -> Unit,
    private val createWizard: (Lifetime) -> DevSpacesMainView = { DevSpacesMainView(it) },
) : GatewayRecentConnections {

    private companion object {
        const val RECENTS_ID = "DevSpaces.Recent.Connections"
    }

    /**
     * Wizard for [CachedWizard.sourceLifetime]; [CachedWizard.definition] owns disposal.
     */
    private var cachedWizard: CachedWizard? = null

    override val id: String = RECENTS_ID

    override val recentsIcon: Icon = DevSpacesIcons.LOGO_16

    override fun getRecentsTitle(): String = DevSpacesBundle.message("connector.recents.title")

    /** No content outside [createRecentsView]; no state to refresh. */
    override fun updateRecentView() = Unit

    override fun createRecentsView(lifetime: Lifetime): JComponent {
        dropStaleView(lifetime)
        return DevSpacesRecentsPanel.create { openWizard(lifetime) }
    }

    private fun openWizard(lifetime: Lifetime) {
        setContentCallback(wizardView(lifetime).component)
    }

    /**
     * Single wizard per [lifetime]. Reuse keeps entered connection state; no view leak per click.
     */
    private fun wizardView(lifetime: Lifetime): DevSpacesMainView {
        cachedWizard?.let { cached ->
            if (cached.sourceLifetime === lifetime) return cached.view
        }
        disposeCachedWizard()
        val definition = lifetime.createNested()
        return createWizard(definition).also {
            cachedWizard = CachedWizard(lifetime, definition, it)
        }
    }

    /**
     * Drops cached wizard on new platform lifetime. Nested [CachedWizard.definition] terminated explicitly:
     * parent may outlive recents view, so parent teardown would outlive the wizard's tab.
     */
    private fun dropStaleView(lifetime: Lifetime) {
        if (cachedWizard?.sourceLifetime === lifetime) return
        disposeCachedWizard()
    }

    private fun disposeCachedWizard() {
        cachedWizard?.definition?.terminate()
        cachedWizard = null
    }

    /** Wizard plus nested [definition] lifetime owning disposal. */
    private class CachedWizard(
        val sourceLifetime: Lifetime,
        val definition: LifetimeDefinition,
        val view: DevSpacesMainView,
    )
}
