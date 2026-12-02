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
package com.redhat.devtools.gateway.view

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import java.awt.Component
import java.awt.Dimension
import java.awt.Rectangle
import javax.swing.JLabel
import javax.swing.JViewport

class ScrollableStepHostTest {

    @Test
    fun `setContent replaces the hosted component`() {
        val host = ScrollableStepHost()
        val firstStep = JLabel("first")
        val secondStep = JLabel("second")

        host.setContent(firstStep)
        assertThat(host.components).containsExactly(firstStep)

        host.setContent(secondStep)
        assertThat(host.components).containsExactly(secondStep)

        host.setContent(null)
        assertThat(host.components).isEmpty()
    }

    @Test
    fun `always tracks the viewport width`() {
        assertThat(ScrollableStepHost().getScrollableTracksViewportWidth()).isTrue()
    }

    @Test
    fun `tracks the viewport height when the step fits the viewport`() {
        val host = ScrollableStepHost().apply { preferredSize = Dimension(100, 200) }
        val viewport = JViewport().apply {
            view = host
            size = Dimension(300, 400)
        }

        assertThat(host.getScrollableTracksViewportHeight()).isTrue()
        assertThat(viewport.view).isSameAs(host)
    }

    @Test
    fun `keeps the preferred height when the viewport is shorter than the step`() {
        val host = ScrollableStepHost().apply { preferredSize = Dimension(100, 200) }
        JViewport().apply {
            view = host
            size = Dimension(300, 100)
        }

        assertThat(host.getScrollableTracksViewportHeight()).isFalse()
    }

    @Test
    fun `does not track the viewport height without a viewport parent`() {
        val host = ScrollableStepHost().apply { preferredSize = Dimension(100, 200) }

        assertThat(host.getScrollableTracksViewportHeight()).isFalse()
    }

    @Test
    fun `preferred scrollable viewport size is the preferred size`() {
        val host = ScrollableStepHost().apply { preferredSize = Dimension(120, 240) }

        assertThat(host.getPreferredScrollableViewportSize()).isEqualTo(Dimension(120, 240))
    }

    @Test
    fun `block increment scrolls by the visible height`() {
        val visibleRect = Rectangle(0, 0, 100, 300)

        val blockIncrement = ScrollableStepHost()
            .getScrollableBlockIncrement(visibleRect, orientation = 1, direction = 1)

        assertThat(blockIncrement).isEqualTo(300)
    }

    @Test
    fun `unit increment scrolls by a positive step`() {
        val visibleRect = Rectangle(0, 0, 100, 300)

        val unitIncrement = ScrollableStepHost()
            .getScrollableUnitIncrement(visibleRect, orientation = 1, direction = 1)

        assertThat(unitIncrement).isGreaterThan(0)
    }

    @Test
    fun `hosts any component type`() {
        val host = ScrollableStepHost()
        val step: Component = JLabel("step")

        host.setContent(step)

        assertThat(host.components).containsExactly(step)
    }
}
