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

import com.intellij.ide.ui.laf.darcula.ui.DarculaButtonUI
import com.intellij.openapi.wm.impl.welcomeScreen.WelcomeScreenUIManager
import com.intellij.ui.dsl.builder.AlignX
import com.intellij.ui.dsl.builder.BottomGap
import com.intellij.ui.dsl.builder.Panel
import com.intellij.ui.dsl.builder.Row
import com.intellij.ui.dsl.builder.TopGap
import com.intellij.ui.dsl.builder.panel
import com.intellij.ui.dsl.gridLayout.UnscaledGaps
import com.intellij.util.ui.JBFont
import com.intellij.util.ui.components.BorderLayoutPanel
import com.redhat.devtools.gateway.help.DEVSPACES_DOC_LINK
import javax.swing.JButton
import javax.swing.JComponent
import javax.swing.JLabel

/**
 * Builds the empty state rendered by the Dev Spaces tab of Gateway's classic welcome screen.
 *
 * The layout mirrors the one JetBrains uses for its own connectors: a heading, then a centered
 * product icon, description, documentation link and primary button.
 */
internal object DevSpacesRecentsPanel {

    fun create(onConnect: () -> Unit): JComponent = BorderLayoutPanel().apply {
        background = WelcomeScreenUIManager.getMainAssociatedComponentBackground()
        isOpaque = true
        addToCenter(panel {
            panel { heading() }.customize(UnscaledGaps(top = 20, left = 24))
            panel { emptyState(onConnect) }
                .customize(UnscaledGaps(top = 137, left = 150, right = 150))
        })
    }

    private fun Panel.heading() {
        row {
            label(DevSpacesBundle.message("connector.recents.title"))
                .applyToComponent(::applyHeadingFont)
        }
    }

    private fun applyHeadingFont(label: JLabel) {
        label.font = JBFont.h3().asBold()
    }

    private fun Panel.emptyState(onConnect: () -> Unit) {
        row { icon(DevSpacesIcons.LOGO_64).align(AlignX.CENTER) }
        row { label(DevSpacesBundle.message("connector.recents.description")).align(AlignX.CENTER) }
        row { documentationLink() }.bottomGap(BottomGap.MEDIUM)
        row { connectButton(onConnect) }.topGap(TopGap.MEDIUM)
    }

    private fun Row.documentationLink() {
        browserLink(DevSpacesBundle.message("connector.recents.explore"), DEVSPACES_DOC_LINK)
            .align(AlignX.CENTER)
    }

    private fun Row.connectButton(onConnect: () -> Unit) {
        button(DevSpacesBundle.message("connector.recents.connect")) { onConnect() }
            .align(AlignX.CENTER)
            .applyToComponent(::styleAsPrimaryButton)
    }

    private fun styleAsPrimaryButton(button: JButton) {
        button.isOpaque = false
        button.putClientProperty(DarculaButtonUI.DEFAULT_STYLE_KEY, true)
    }
}
