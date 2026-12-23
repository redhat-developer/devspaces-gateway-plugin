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

import com.redhat.devtools.gateway.util.IdeHttpProxy
import io.kubernetes.client.openapi.ApiClient
import okhttp3.OkHttpClient
import okhttp3.Protocol
import java.util.concurrent.TimeUnit
import javax.net.ssl.SSLContext
import javax.net.ssl.X509TrustManager

private const val DEFAULT_HTTP_TIMEOUT_SECONDS = 30L

/**
 * Interface for building OpenShift API clients.
 */
interface OpenShiftClientBuilder {
    fun build(): ApiClient
    fun readTimeout(timeout: Long, unit: TimeUnit): OpenShiftClientBuilder
}

/**
 * Base class for building OpenShift API clients.
 * Provides shared read timeout, HTTP client creation, and URL normalization.
 */
abstract class BaseClientBuilder : OpenShiftClientBuilder {
    companion object {
        /**
         * WebSocket ping interval of the built clients. Long-lived WebSockets (the port-forward to
         * the workspace) must move periodic wire traffic: pre-authenticating corporate proxies
         * abort CONNECT tunnels that transfer nothing for their idle window — 30s by default
         * (CRW-15487). A ping travels as plain TLS bytes through every hop and resets each hop's
         * idle timer; 20s keeps a margin below the shortest common window.
         *
         * Trade-off: the interval doubles as a pong deadline — a WebSocket whose pong is late is
         * torn down by OkHttp, and the port-forward re-dials it. That trades a rare slow-link
         * reconnect for certain detection of tunnels killed by a proxy or a lost cluster.
         */
        protected const val WS_PING_INTERVAL_SECONDS: Long = 20
    }

    private var readTimeoutSeconds: Long = 0

    override fun readTimeout(timeout: Long, unit: TimeUnit): OpenShiftClientBuilder {
        this.readTimeoutSeconds = unit.toSeconds(timeout)
        return this
    }

    protected fun applyReadTimeout(client: ApiClient): ApiClient {
        if (readTimeoutSeconds > 0) {
            client.httpClient = client.httpClient.newBuilder()
                .readTimeout(readTimeoutSeconds, TimeUnit.SECONDS)
                .build()
        }
        return client
    }

    protected fun normalizeBasePath(server: String): String =
        server.trim().removeSuffix("/")

    /**
     * Creates an [OkHttpClient] with the given [sslContext] and [trustManager].
     * Uses HTTP/1.1 (not HTTP/2): some OpenShift clusters hang on HTTP/2.
     */
    protected fun createHttpClient(sslContext: SSLContext, trustManager: X509TrustManager): OkHttpClient =
        IdeHttpProxy.configure(
            OkHttpClient.Builder()
                .sslSocketFactory(sslContext.socketFactory, trustManager)
                .connectTimeout(DEFAULT_HTTP_TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .readTimeout(DEFAULT_HTTP_TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .writeTimeout(DEFAULT_HTTP_TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .callTimeout(DEFAULT_HTTP_TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .pingInterval(WS_PING_INTERVAL_SECONDS, TimeUnit.SECONDS)
                .protocols(listOf(Protocol.HTTP_1_1))
        ).build()
}
