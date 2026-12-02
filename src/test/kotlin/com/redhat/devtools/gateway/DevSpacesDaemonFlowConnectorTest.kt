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

import com.jetbrains.gateway.api.GatewayCustomViewConnectorContextKind
import com.jetbrains.rd.util.lifetime.LifetimeDefinition
import com.redhat.devtools.gateway.view.DevSpacesMainView
import io.mockk.every
import io.mockk.mockk
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import javax.swing.JComponent
import javax.swing.JPanel

// Lifetime.isTerminated is deprecated in favor of isNotAlive,
// which does not exist in the 2025.1 rd library
@Suppress("DEPRECATION")
class DevSpacesDaemonFlowConnectorTest {

    private val capturedLifetimes: MutableList<LifetimeDefinition> = mutableListOf()

    private fun connector(): DevSpacesDaemonFlowConnector =
        DevSpacesDaemonFlowConnector { lifetime ->
            capturedLifetimes.add(lifetime as LifetimeDefinition)
            mockk<DevSpacesMainView>(relaxed = true).also { view ->
                every { view.component } returns JPanel()
            }
        }

    @Test
    fun `first getCustomView creates one wizard`() {
        connector().getCustomView(GatewayCustomViewConnectorContextKind.SIDEBAR)

        assertThat(capturedLifetimes).hasSize(1)
    }

    @Test
    fun `recents are suppressed to avoid a duplicate tab entry`() {
        val recents = connector().getRecentConnections { }

        assertThat(recents).isNull()
    }

    @Test
    fun `second getCustomView terminates the previous wizard for every context kind`() {
        GatewayCustomViewConnectorContextKind.values().forEach { contextKind ->
            capturedLifetimes.clear()
            val connector = connector()

            connector.getCustomView(contextKind)
            val firstLifetime = capturedLifetimes.single()
            connector.getCustomView(contextKind)

            assertThat(firstLifetime.isTerminated)
                .describedAs("previous wizard terminated for %s", contextKind)
                .isTrue()
            assertThat(capturedLifetimes)
                .describedAs("wizard count for %s", contextKind)
                .hasSize(2)
            assertThat(capturedLifetimes[1])
                .describedAs("fresh wizard for %s", contextKind)
                .isNotSameAs(firstLifetime)
        }
    }

    @Test
    fun `detaching the custom view terminates its wizard`() {
        val connector = connector()
        val component = connector.getCustomView(GatewayCustomViewConnectorContextKind.SIDEBAR)
        val firstLifetime = capturedLifetimes.single()

        detach(component)

        assertThat(firstLifetime.isTerminated).isTrue()

        connector.getCustomView(GatewayCustomViewConnectorContextKind.SIDEBAR)

        assertThat(capturedLifetimes).hasSize(2)
        assertThat(capturedLifetimes[1]).isNotSameAs(firstLifetime)
    }

    @Test
    fun `detaching an old custom view does not terminate the current wizard`() {
        val connector = connector()
        val firstComponent = connector.getCustomView(GatewayCustomViewConnectorContextKind.SIDEBAR)
        connector.getCustomView(GatewayCustomViewConnectorContextKind.SIDEBAR)
        val currentLifetime = capturedLifetimes[1]

        detach(firstComponent)

        assertThat(currentLifetime.isTerminated).isFalse()
    }

    /**
     * Emulates the platform detaching the view from its CardLayoutPanel. A parent that is not
     * displayable (the headless test case) does not dispatch removeNotify from `remove`, so the
     * notification the real panel sends on teardown is reproduced explicitly.
     */
    private fun detach(component: JComponent) {
        val parent = JPanel()
        parent.add(component)
        parent.remove(component)
        component.removeNotify()
    }
}
