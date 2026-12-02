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

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class DaemonConnectionFlowTest {

    @Test
    fun `is inactive and skips the registry probe when the daemon plugin is unavailable`() {
        val active = DaemonConnectionFlow.isActive(
            isDaemonPluginEnabled = { false },
            isNewConnectionFlowEnabled = { error("registry probe must not run when the plugin is absent") },
        )

        assertThat(active).isFalse()
    }

    @Test
    fun `is active when the plugin is enabled and the flow flag is true`() {
        val active = DaemonConnectionFlow.isActive(
            isDaemonPluginEnabled = { true },
            isNewConnectionFlowEnabled = { true },
        )

        assertThat(active).isTrue()
    }

    @Test
    fun `is inactive when the plugin is enabled but the flow flag is false`() {
        val active = DaemonConnectionFlow.isActive(
            isDaemonPluginEnabled = { true },
            isNewConnectionFlowEnabled = { false },
        )

        assertThat(active).isFalse()
    }

    @Test
    fun `falls back to inactive when a probe throws`() {
        val active = DaemonConnectionFlow.isActive(
            isDaemonPluginEnabled = { error("probe failure") },
            isNewConnectionFlowEnabled = { error("registry probe must not run after a plugin probe failure") },
        )

        assertThat(active).isFalse()
    }
}
