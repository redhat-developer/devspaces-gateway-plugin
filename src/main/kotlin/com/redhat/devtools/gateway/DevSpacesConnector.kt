/*
 * Copyright (c) 2024 Red Hat, Inc.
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

import com.redhat.devtools.gateway.help.DEVSPACES_DOC_LINK
import com.redhat.devtools.gateway.view.DevSpacesMainView
import com.jetbrains.gateway.api.GatewayConnector
import com.jetbrains.gateway.api.GatewayConnectorDocumentationPage
import com.jetbrains.gateway.api.GatewayConnectorView
import com.jetbrains.gateway.api.GatewayRecentConnections
import com.jetbrains.rd.util.lifetime.Lifetime
import java.awt.Component
import javax.swing.Icon

open class DevSpacesConnector : GatewayConnector {
    override fun getConnectorId() = "devspaces.gateway.connector"

    override val icon: Icon
        get() = DevSpacesIcons.LOGO

    /**
     * Used in Gateway to render welcome screen. Not used in IDEA 2026.3+ (see [getRecentConnections]).
     *
     * @param lifetime lifetime bound to the Gateway view; disposed when the window closes
     * @return the view displaying the DevSpaces welcome screen
     * @see getRecentConnections
     * @see isAvailable
     */
    override fun createView(lifetime: Lifetime): GatewayConnectorView {
        return DevSpacesMainView(lifetime)
    }

    /**
     * Used in IDEA 2026.3+ to render recent view (not [createView]).
     *
     * @param setContentCallback callback to set the content of the recent connections view
     * @return the recent connections integration for DevSpaces
     * @see createView
     * @see isAvailable
     */
    override fun getRecentConnections(setContentCallback: (Component) -> Unit): GatewayRecentConnections? {
        return DevSpacesRecentConnections(setContentCallback)
    }

    override fun getActionText(): String {
        return DevSpacesBundle.message("connector.action.text")
    }

    override fun getDescription(): String {
        return DevSpacesBundle.message("connector.description")
    }

    override fun getDocumentationAction(): GatewayConnectorDocumentationPage {
        return GatewayConnectorDocumentationPage(DEVSPACES_DOC_LINK)
    }

    override fun getTitle(): String {
        return DevSpacesBundle.message("connector.title")
    }

    /**
     * Keeps the tile-and-dialog presentation out of IDEA 2026.3's daemon flow, where
     * [DevSpacesDaemonFlowConnector] provides the tab-embedded wizard instead. Both connectors derive from
     * the same availability check, so exactly one is listed by the platform.
     */
    override fun isAvailable(): Boolean {
        return !DaemonConnectionFlow.isActive()
    }
}
