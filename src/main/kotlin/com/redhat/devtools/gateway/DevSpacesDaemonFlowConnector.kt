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

import com.intellij.ui.components.panels.Wrapper
import com.jetbrains.gateway.api.GatewayCustomViewConnector
import com.jetbrains.gateway.api.GatewayCustomViewConnectorContextKind
import com.jetbrains.gateway.api.GatewayRecentConnections
import com.jetbrains.rd.util.lifetime.Lifetime
import com.jetbrains.rd.util.lifetime.LifetimeDefinition
import com.redhat.devtools.gateway.view.DevSpacesMainView
import java.awt.Component
import javax.swing.JComponent

/**
 * Dev Spaces wizard as remote-connection tab content — IDEA 2026.3 daemon flow.
 *
 * - Hosting: `GatewayDaemonConnectionProvider` puts custom view straight into tab, no dialog.
 * - Gating: [isAvailable] limits to daemon flow; welcome screen renders custom-view connectors as
 *   tabs, gating also prevents double embed in older IDEs.
 * - Threading: [getCustomView] on EDT; not thread-safe.
 * - Retention: `CardLayoutPanel` survives tab switches, removes on dispose/teardown → removal =
 *   never shown again; [DetachingWrapper] disposes wizard. No API lifetime hook; re-creation
 *   disposes previous wizard eagerly.
 *
 * @param createWizard wizard factory bound to lifetime; no-arg default for extension point,
 *   injectable for tests. First step hides Previous (no welcome panel to reset to).
 */
internal class DevSpacesDaemonFlowConnector(
    private val createWizard: (Lifetime) -> DevSpacesMainView = {
        DevSpacesMainView(it, isBackButtonShownOnFirstStep = false)
    },
) : DevSpacesConnector(), GatewayCustomViewConnector {

    /**
     * API supplies no lifetime, so the connector owns it. Terminating disposes the wizard via the
     * [DevSpacesMainView] hook; at most one live wizard per connector.
     */
    private var currentWizard: DaemonWizard? = null

    /**
     * Is available for >= 2026.3 where DaemonConnectionFlow is available.
     */
    override fun isAvailable(): Boolean = DaemonConnectionFlow.isActive()

    /**
     * Contract: custom-view connectors suppress recents, default null is deliberate. Non-null would
     * duplicate the welcome tab entry in future Gateway versions.
     */
    override fun getRecentConnections(setContentCallback: (Component) -> Unit): GatewayRecentConnections? =
        null

    /** Fresh wizard replaces the previous one, resetting half-entered connection state. */
    override fun getCustomView(contextKind: GatewayCustomViewConnectorContextKind): JComponent {
        // contextKind is deliberately ignored: one creation path, configured for daemon flow (no
        // Previous on the first step). isAvailable() makes WELCOME_SCREEN unexpected rather than
        // impossible; a throw would break the whole tab, so such a call still gets that wizard.
        disposeCurrentWizard()
        val wizard = DaemonWizard(createWizard)
        currentWizard = wizard
        return DetachingWrapper(wizard.view.component) {
            if (currentWizard === wizard) disposeCurrentWizard()
        }
    }

    private fun disposeCurrentWizard() {
        currentWizard?.definition?.terminate()
        currentWizard = null
    }

    /** A wizard and the lifetime that owns its disposal. */
    private class DaemonWizard(createWizard: (Lifetime) -> DevSpacesMainView) {

        val definition: LifetimeDefinition = LifetimeDefinition()

        val view: DevSpacesMainView = createWizard(definition.lifetime)
    }

    /** Disposes the wizard when the platform removes it from the UI hierarchy (panel teardown). */
    private class DetachingWrapper(content: JComponent, private val onDetached: () -> Unit) :
        Wrapper(content) {

        override fun removeNotify() {
            super.removeNotify()
            onDetached()
        }
    }
}
