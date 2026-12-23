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
package com.redhat.devtools.gateway.proxytest

import io.kubernetes.client.Exec
import io.kubernetes.client.PortForward
import io.kubernetes.client.openapi.ApiClient
import io.kubernetes.client.openapi.apis.CoreV1Api
import io.kubernetes.client.openapi.models.V1Pod
import io.kubernetes.client.util.ClientBuilder
import io.kubernetes.client.util.KubeConfig
import okhttp3.OkHttp
import org.slf4j.LoggerFactory
import kotlin.system.exitProcess
import java.io.File
import java.io.InputStream
import java.net.InetSocketAddress
import java.net.Proxy
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference

/**
 * CRW-15487: probes the connection types the Gateway plugin uses against one pod — plain
 * HTTPS (pod list), a short-lived exec WebSocket, and a long-lived port-forward WebSocket —
 * and reports how long each survived. Run via the `proxyWireHarness` Gradle task; settings
 * arrive as `-Pharness.*` Gradle properties (see [HarnessSettings]).
 *
 * The proof of the keep-alive fix runs this harness against a px proxy with a short idle
 * timeout: with `-Pharness.pingSeconds=0` (pre-fix) the port-forward dies at the proxy's
 * idle window; with `-Pharness.pingSeconds=20` (fixed) it survives - see
 * scripts/crw-15487/README.md for the full protocol.
 */
internal class ProxyWireHarness {

    private val settings = HarnessSettings.fromSystemProperties()
    private val logger = LoggerFactory.getLogger(ProxyWireHarness::class.java)

    fun run() {
        println("=== CRW-15487 proxy wire harness ===")
        println("okhttp=${OkHttp.VERSION} proxy=${settings.proxy ?: "none (direct)"}")
        println("settings=$settings")
        val probes = mutableListOf<ProbeResult>()
        try {
            val client = buildClient()
            val pod = probe("pod list (HTTPS)", probes) { listTargetPod(client) }
            if (pod != null) {
                probe("exec (short-lived WebSocket)", probes) { execHello(client, pod) }
                probe("port-forward (long-lived WebSocket)", probes) { holdPortForward(client, pod) }
            } else {
                probes += ProbeResult(
                    "exec (short-lived WebSocket)", passed = false,
                    "skipped: no target pod from the pod-list probe"
                )
                probes += ProbeResult(
                    "port-forward (long-lived WebSocket)", passed = false,
                    "skipped: no target pod from the pod-list probe"
                )
            }
        } catch (e: Exception) {
            // client construction failed: no probe can run
            probes += ProbeResult("client setup", passed = false, "${e.javaClass.simpleName}: ${e.message}")
        }
        printSummary(probes)
        if (probes.any { !it.passed }) {
            exitProcess(1)
        }
    }

    private fun buildClient(): ApiClient {
        val kubeConfigFile = File(settings.kubeconfig)
        val kubeConfig = KubeConfig.loadKubeConfig(kubeConfigFile.bufferedReader())
            ?: error("No kubeconfig found at '${settings.kubeconfig}'")
        // records the source file: client-java resolves relative certificate paths in the
        // kubeconfig against its directory only after setFile, not against the working directory
        kubeConfig.setFile(kubeConfigFile)
        val client = ClientBuilder.kubeconfig(kubeConfig).build()
        if (settings.insecureTls) {
            client.setVerifyingSsl(false)
        }
        val httpClient = client.httpClient.newBuilder()
            .pingInterval(settings.pingSeconds, TimeUnit.SECONDS)
        settings.proxy?.let { (host, port) ->
            httpClient.proxy(Proxy(Proxy.Type.HTTP, InetSocketAddress(host, port)))
        }
        client.httpClient = httpClient.build()
        return client
    }

    private fun listTargetPod(client: ApiClient): V1Pod {
        val request = CoreV1Api(client).listNamespacedPod(settings.namespace)
        settings.podLabel?.let { request.labelSelector(it) }
        val pods = request.execute().items
        println("  ${pods.size} pod(s) listed in '${settings.namespace}'")
        val target = settings.podName?.let { name -> pods.find { it.metadata?.name == name } }
            ?: pods.find { it.status?.phase == PHASE_RUNNING }
        return target ?: error("No Running pod found; use -Pharness.podName or -Pharness.podLabel")
    }

    private fun execHello(client: ApiClient, pod: V1Pod) {
        val podName = pod.metadata?.name ?: error("Pod without a name")
        val container = settings.container
            ?: pod.spec?.containers?.firstOrNull()?.name
            ?: error("Pod '$podName' has no container")
        val process = Exec(client).exec(
            settings.namespace, podName,
            arrayOf("sh", "-c", "echo $EXEC_MARKER"),
            container, true, false
        )
        // both streams must be drained on their own threads while the exec WebSocket is open:
        // the stream getters reject access once it closed (IllegalStateException from
        // client-java's stream handler), and reading inline would block the bounded wait below
        val stdout = StringBuilder()
        val stderr = StringBuilder()
        val stdoutDrainer = drainStream(process.inputStream, stdout)
        val stderrDrainer = drainStream(process.errorStream, stderr)
        if (!process.waitFor(EXEC_TIMEOUT_SECONDS, TimeUnit.SECONDS)) {
            process.destroyForcibly()
            error("exec did not finish within ${EXEC_TIMEOUT_SECONDS}s; stderr: ${excerpt(stderr)}")
        }
        stdoutDrainer.join(STREAM_JOIN_MS)
        stderrDrainer.join(STREAM_JOIN_MS)
        val output = stdout.toString()
        val stderrExcerpt = excerpt(stderr)
        check(process.exitValue() == 0) {
            "exec exited with code ${process.exitValue()}; stderr: $stderrExcerpt"
        }
        check(output.contains(EXEC_MARKER)) {
            "exec output did not contain the marker: '$output'; stderr: $stderrExcerpt"
        }
        println("  exec output: ${output.trim()}")
    }

    /** Drains [stream] into [sink] on a daemon thread; see [execHello]. */
    private fun drainStream(stream: InputStream, sink: StringBuilder): Thread {
        val drainer = Thread {
            try {
                stream.bufferedReader().forEachLine { line -> sink.appendLine(line) }
            } catch (e: Exception) {
                sink.appendLine("[stream drain ended: $e]")
            }
        }
        drainer.isDaemon = true
        drainer.start()
        return drainer
    }

    private fun excerpt(sink: StringBuilder): String = sink.toString().take(STDERR_EXCERPT_CHARS)

    private fun holdPortForward(client: ApiClient, pod: V1Pod) {
        val startedAtNanos = System.nanoTime()
        val result = openPortForward(client, pod)
        println("  forward open in ${elapsedMs(startedAtNanos)}ms; holding ${settings.holdSeconds}s")

        val streamEnd = AtomicReference<String?>()
        streamEnd.watchForwardedPort(result, settings.forwardPort)

        val deadlineNanos = System.nanoTime() + TimeUnit.SECONDS.toNanos(settings.holdSeconds)
        while (System.nanoTime() < deadlineNanos) {
            streamEnd.get()?.let { reason ->
                error("port-forward died after ${elapsedMs(startedAtNanos)}ms: $reason")
            }
            Thread.sleep(PROGRESS_INTERVAL_SECONDS * MILLIS_PER_SECOND)
            println("  still alive after ${elapsedMs(startedAtNanos)}ms")
        }
        // a stream that ended during the final sleep must not pass as "held the full"
        streamEnd.get()?.let { reason ->
            error("port-forward died after ${elapsedMs(startedAtNanos)}ms: $reason")
        }
        println("  held the full ${settings.holdSeconds}s")
    }

    /**
     * Opens the forward bounded to [FORWARD_OPEN_TIMEOUT_SECONDS]: client-java's
     * `PortForward.forward` waits unboundedly for the WebSocket to initialize (production
     * code bounds the same call, see [ForwardAttempt]), and an upgrade that never completes
     * would hang the harness before its summary. A failed open is rethrown; a timed-out open
     * leaves a daemon thread behind, which the explicit JVM exit discards.
     */
    private fun openPortForward(client: ApiClient, pod: V1Pod): PortForward.PortForwardResult {
        val opened = AtomicReference<PortForward.PortForwardResult?>()
        val failure = AtomicReference<Exception?>()
        val opener = Thread {
            try {
                opened.set(PortForward(client).forward(pod, listOf(settings.forwardPort)))
            } catch (e: Exception) {
                failure.set(e)
            }
        }
        opener.isDaemon = true
        opener.start()
        opener.join(TimeUnit.SECONDS.toMillis(FORWARD_OPEN_TIMEOUT_SECONDS))
        failure.get()?.let { throw it }
        return opened.get()
            ?: error("port-forward open did not complete within ${FORWARD_OPEN_TIMEOUT_SECONDS}s")
    }

    private fun <T : Any> probe(name: String, probes: MutableList<ProbeResult>, block: () -> T): T? {
        val startedAtNanos = System.nanoTime()
        return try {
            val outcome = block()
            probes += ProbeResult(name, passed = true, "survived ${elapsedMs(startedAtNanos)}ms")
            outcome
        } catch (e: Exception) {
            logger.error("Probe '{}' failed", name, e)
            probes += ProbeResult(
                name, passed = false,
                "failed after ${elapsedMs(startedAtNanos)}ms: ${e.javaClass.simpleName}: ${e.message}"
            )
            null
        }
    }

    private fun printSummary(probes: List<ProbeResult>) {
        println("=== summary (okhttp=${OkHttp.VERSION}) ===")
        probes.forEach { result ->
            println("  [${if (result.passed) "PASS" else "FAIL"}] ${result.name}: ${result.detail}")
        }
        val failed = probes.count { !it.passed }
        println("=== ${probes.size - failed}/${probes.size} probes passed ===")
    }

    private fun elapsedMs(startedAtNanos: Long): Long =
        (System.nanoTime() - startedAtNanos) / NANOS_PER_MILLI

    private data class ProbeResult(val name: String, val passed: Boolean, val detail: String)

    companion object {
        private const val EXEC_MARKER = "crw15487-exec-ok"
        private const val EXEC_TIMEOUT_SECONDS = 30L
        private const val FORWARD_OPEN_TIMEOUT_SECONDS = 30L
        private const val STREAM_JOIN_MS = 5_000L
        private const val PROGRESS_INTERVAL_SECONDS = 5L
        private const val STDERR_EXCERPT_CHARS = 2000
        private const val MILLIS_PER_SECOND = 1000L
        private const val NANOS_PER_MILLI = 1_000_000L
        private const val PHASE_RUNNING = "Running"
    }
}

/**
 * Reports on a daemon thread how the forwarded stream ended: EOF or an I/O failure. A stream
 * that blocks forever (a silent listener like idea-server) is the healthy case; the probe
 * deadline reads it as "alive". A received data byte is not EOF: the watcher keeps reading
 * until the stream really ends and records the first byte only as a diagnostic.
 */
private fun AtomicReference<String?>.watchForwardedPort(
    result: PortForward.PortForwardResult,
    port: Int
) {
    val watcher = Thread {
        try {
            val input = result.getInputStream(port)
            val firstByte = input.read()
            if (firstByte != -1) {
                val buffer = ByteArray(1024)
                while (input.read(buffer) != -1) {
                    // discard: only the first byte is diagnostic
                }
            }
            set("stream ended with EOF (first byte: $firstByte)")
        } catch (e: Exception) {
            set("stream failed: ${describe(e)}")
        }
    }
    watcher.isDaemon = true
    watcher.start()
}

/** The exception and its cause chain without stack traces: enough to identify the failure. */
private fun describe(e: Throwable): String =
    if (e.cause == null) "$e" else "$e; caused by: ${describe(e.cause!!)}"

/** Entry point of the harness; run via the `proxyWireHarness` Gradle task. */
fun main() {
    ProxyWireHarness().run()
    exitProcess(0)
}

/**
 * Harness settings, read from `-Pharness.*` Gradle properties mapped to system properties
 * by the `proxyWireHarness` task.
 *
 * @param kubeconfig path to the kubeconfig to build the client from
 * @param proxy HTTP proxy as `host:port`, or null for a direct baseline
 * @param namespace namespace the target pod lives in
 * @param podName pick this pod by name instead of the first Running one
 * @param podLabel label selector to pick the target pod
 * @param container container to exec in; the pod's first container by default
 * @param forwardPort remote port the port-forward probe dials (idea-server port by default)
 * @param holdSeconds how long the port-forward probe must survive
 * @param pingSeconds WebSocket ping interval of the client; 0 disables it (the pre-fix behavior)
 * @param insecureTls accept any certificate; opt-in for TLS-inspecting proxies, off by default
 */
internal data class HarnessSettings(
    val kubeconfig: String,
    val proxy: Pair<String, Int>?,
    val namespace: String,
    val podName: String?,
    val podLabel: String?,
    val container: String?,
    val forwardPort: Int,
    val holdSeconds: Long,
    val pingSeconds: Long,
    val insecureTls: Boolean
) {
    companion object {

        fun fromSystemProperties(): HarnessSettings = HarnessSettings(
            kubeconfig = property(PROPERTY_KUBECONFIG)
                ?: "${System.getProperty("user.home")}/.kube/config",
            proxy = property(PROPERTY_PROXY)
                ?.takeUnless { it.equals(NO_PROXY, ignoreCase = true) }
                ?.let(::parseProxy),
            namespace = property(PROPERTY_NAMESPACE) ?: DEFAULT_NAMESPACE,
            podName = property(PROPERTY_POD_NAME),
            podLabel = property(PROPERTY_POD_LABEL),
            container = property(PROPERTY_CONTAINER),
            forwardPort = property(PROPERTY_FORWARD_PORT)?.toInt() ?: DEFAULT_FORWARD_PORT,
            holdSeconds = property(PROPERTY_HOLD_SECONDS)?.toLong() ?: DEFAULT_HOLD_SECONDS,
            pingSeconds = property(PROPERTY_PING_SECONDS)?.toLong() ?: DEFAULT_PING_SECONDS,
            insecureTls = property(PROPERTY_INSECURE_TLS)?.toBoolean() ?: DEFAULT_INSECURE_TLS
        )

        private fun property(name: String): String? = System.getProperty(name)

        private fun parseProxy(value: String): Pair<String, Int> {
            val parts = value.split(PROXY_SEPARATOR)
            val port = parts.lastOrNull()?.toIntOrNull()
            require(parts.size == 2 && port != null) { "Malformed proxy '$value', expected host:port" }
            return parts.first() to requireNotNull(port)
        }

        private const val PROPERTY_KUBECONFIG = "harness.kubeconfig"
        private const val PROPERTY_PROXY = "harness.proxy"
        private const val PROPERTY_NAMESPACE = "harness.namespace"
        private const val PROPERTY_POD_NAME = "harness.podName"
        private const val PROPERTY_POD_LABEL = "harness.podLabel"
        private const val PROPERTY_CONTAINER = "harness.container"
        private const val PROPERTY_FORWARD_PORT = "harness.forwardPort"
        private const val PROPERTY_HOLD_SECONDS = "harness.holdSeconds"
        private const val PROPERTY_PING_SECONDS = "harness.pingSeconds"
        private const val PROPERTY_INSECURE_TLS = "harness.insecureTls"
        private const val NO_PROXY = "none"
        private const val DEFAULT_NAMESPACE = "default"
        private const val DEFAULT_FORWARD_PORT = 33333 // idea-server port of a DevWorkspace pod
        private const val DEFAULT_HOLD_SECONDS = 60L
        private const val DEFAULT_PING_SECONDS = 60L // client-java's ClientBuilder default
        private const val DEFAULT_INSECURE_TLS = false // TLS verification stays on unless opted in
        private const val PROXY_SEPARATOR = ":"
    }
}
