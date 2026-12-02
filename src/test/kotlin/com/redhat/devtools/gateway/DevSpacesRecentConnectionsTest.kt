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

import com.jetbrains.rd.util.lifetime.LifetimeDefinition
import com.redhat.devtools.gateway.view.DevSpacesMainView
import io.mockk.every
import io.mockk.mockk
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import java.awt.Component
import java.awt.Container
import javax.swing.JButton
import javax.swing.JPanel

class DevSpacesRecentConnectionsTest {

    private val pushedComponents: MutableList<Component> = mutableListOf()

    private val capturedLifetimes: MutableList<LifetimeDefinition> = mutableListOf()

    private fun connections(): DevSpacesRecentConnections =
        DevSpacesRecentConnections(
            setContentCallback = { pushedComponents.add(it) },
            createWizard = { lifetime ->
                capturedLifetimes.add(lifetime as LifetimeDefinition)
                mockk<DevSpacesMainView>(relaxed = true).also { view ->
                    every { view.component } returns JPanel()
                }
            },
        )

    @Test
    fun `clicking connect reuses one wizard within the same lifetime`() {
        val connections = connections()
        val lifetime = LifetimeDefinition()
        val button = requireNotNull(
            connectButton(connections.createRecentsView(lifetime)),
        )

        button.doClick()
        button.doClick()

        assertThat(capturedLifetimes).hasSize(1)
        assertThat(pushedComponents).hasSize(2)
        assertThat(pushedComponents[0]).isSameAs(pushedComponents[1])
    }

    @Test
    fun `a new recents lifetime terminates the previous wizard`() {
        val connections = connections()
        requireNotNull(
            connectButton(connections.createRecentsView(LifetimeDefinition())),
        ).doClick()
        val wizardLifetime = capturedLifetimes.single()

        val nextButton = requireNotNull(
            connectButton(connections.createRecentsView(LifetimeDefinition())),
        )

        assertThat(wizardLifetime.isTerminated).isTrue()

        nextButton.doClick()

        assertThat(capturedLifetimes).hasSize(2)
        assertThat(capturedLifetimes[1]).isNotSameAs(wizardLifetime)
        assertThat(capturedLifetimes[1].isTerminated).isFalse()
    }

    private fun connectButton(root: Container): JButton? =
        collectComponents(root, JButton::class.java).firstOrNull {
            it.text == DevSpacesBundle.message("connector.recents.connect")
        }

    private fun <T : Component> findComponent(root: Container, type: Class<T>): T? =
        collectComponents(root, type).firstOrNull()

    private fun <T : Component> collectComponents(root: Container, type: Class<T>): List<T> =
        root.components.flatMap { child ->
            val matches = if (type.isInstance(child)) listOf(type.cast(child)) else emptyList()
            matches + if (child is Container) collectComponents(child, type) else emptyList()
        }
}
