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
package com.redhat.devtools.gateway.openshift.apiclient

import com.intellij.openapi.diagnostic.thisLogger
import com.redhat.devtools.gateway.kubeconfig.KubeConfigUtils
import com.redhat.devtools.gateway.util.IdeHttpProxy
import io.kubernetes.client.util.ClientBuilder
import io.kubernetes.client.openapi.ApiClient
import io.kubernetes.client.util.KubeConfig
import okhttp3.OkHttpClient
import java.nio.file.Path
import java.util.concurrent.TimeUnit

/**
 * Builder for API clients used in the deep-link flow (no wizard).
 * Reads kubeconfig files and creates an ApiClient from them.
 */
class LinkClientBuilder(
    private val configUtils: KubeConfigUtils
) : BaseClientBuilder() {
    override fun build(): ApiClient = buildFromKubeconfig() ?: defaultClient()

    /**
     * Builds the client from the effective kubeconfig, or null when no usable config exists -
     * the caller then falls back to [defaultClient].
     */
    @Suppress("TooGenericExceptionCaught") // any config failure only means "fall back to defaults"
    private fun buildFromKubeconfig(): ApiClient? {
        val kubeConfig = try {
            readKubeConfig()
        } catch (e: Exception) {
            thisLogger().debug(
                "Failed to build effective Kube config from discovered files due to error: ${e.message}. " +
                    "Falling back to the default ApiClient.",
                e
            )
            null
        } ?: return null
        val client = ClientBuilder.kubeconfig(kubeConfig).build()
        client.httpClient = configureClient(client)
        return applyReadTimeout(client)
    }

    /**
     * Reads and merges the effective kubeconfig, or null when no usable config exists.
     * Read failures propagate: [buildFromKubeconfig] turns them into the default-client fallback.
     */
    private fun readKubeConfig(): KubeConfig? {
        val paths = configUtils.getAllConfigFiles()
        if (paths.isEmpty()) {
            thisLogger().debug("No effective kubeconfig found. Falling back to default ApiClient.")
            return null
        }
        return readMergedConfigs(paths)
    }

    private fun readMergedConfigs(paths: List<Path>): KubeConfig? {
        val allConfigs = configUtils.getAllConfigs(paths)
        if (allConfigs.isEmpty()) {
            thisLogger().debug("No valid kubeconfig content found. Falling back to default ApiClient.")
            return null
        }
        return configUtils.mergeConfigs(allConfigs.map { it.config })
    }

    private fun defaultClient(): ApiClient {
        val client = ClientBuilder.defaultClient()
        client.httpClient = configureClient(client)
        return client
    }

    /**
     * Applies the shared client configuration to a kubeconfig-built client: the IDE proxy
     * (selector + authenticator) and the WebSocket keep-alive ping of [WS_PING_INTERVAL_SECONDS]
     * (CRW-15487). Shared by the kubeconfig and the default-client paths so both behave alike.
     */
    private fun configureClient(client: ApiClient): OkHttpClient =
        IdeHttpProxy.configure(
            client.httpClient.newBuilder().pingInterval(WS_PING_INTERVAL_SECONDS, TimeUnit.SECONDS)
        ).build()

}
