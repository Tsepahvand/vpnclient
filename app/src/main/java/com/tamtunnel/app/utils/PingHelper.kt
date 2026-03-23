package com.tamtunnel.app.utils

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Authenticator
import okhttp3.ConnectionPool
import okhttp3.Route
import okhttp3.Request
import android.util.Log
import java.net.InetSocketAddress
import java.net.Proxy
import java.net.Socket
import java.io.IOException
import java.util.concurrent.TimeUnit
import java.util.concurrent.ConcurrentHashMap
import kotlin.system.measureTimeMillis
import com.google.gson.JsonObject

object PingHelper {
    private const val TAG = "PingHelper"
    private val gson = com.google.gson.Gson()
    private val directClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(6, TimeUnit.SECONDS)
            .readTimeout(6, TimeUnit.SECONDS)
            .build()
    }
    private val proxyClients = ConcurrentHashMap<Int, OkHttpClient>()

    suspend fun tcpPing(host: String, port: Int, timeoutMs: Int = 5000): Long = withContext(Dispatchers.IO) {
        try {
            measureTimeMillis {
                Socket().use { socket ->
                    socket.soTimeout = timeoutMs
                    socket.connect(InetSocketAddress(host, port), timeoutMs)
                }
            }
        } catch (e: Exception) {
            -1L
        }
    }

    suspend fun httpPing(url: String, timeoutMs: Int = 5000, proxyPort: Int? = null): Long = withContext(Dispatchers.IO) {
        try {
            val builder = OkHttpClient.Builder()
                .connectTimeout(timeoutMs.toLong(), TimeUnit.MILLISECONDS)
                .readTimeout(timeoutMs.toLong(), TimeUnit.MILLISECONDS)
                .callTimeout((timeoutMs + 300L), TimeUnit.MILLISECONDS)
                .retryOnConnectionFailure(false)
                .connectionPool(ConnectionPool(0, 1, TimeUnit.NANOSECONDS))
            val client = if (proxyPort != null && proxyPort > 0) {
                builder
                    .proxy(Proxy(Proxy.Type.HTTP, InetSocketAddress("127.0.0.1", proxyPort)))
                    .proxyAuthenticator(Authenticator { _: Route?, _ -> null })
                    .build()
            } else {
                builder.build()
            }
            val separator = if (url.contains("?")) "&" else "?"
            val finalUrl = "${url}${separator}_ts=${System.nanoTime()}"
            val request = Request.Builder()
                .url(finalUrl)
                .head()
                .header("Cache-Control", "no-cache")
                .header("Pragma", "no-cache")
                .header("Connection", "close")
                .build()
            measureTimeMillis {
                client.newCall(request).execute().use { response ->
                    // Reject local/proxy quick errors; only real remote HTTP responses are valid.
                    if (response.code !in 200..399) {
                        throw IOException("Unexpected response code: ${response.code}")
                    }
                }
            }
        } catch (e: Exception) {
            -1L
        }
    }

    suspend fun measureRealDelay(
        proxyPort: Int?,
        timeoutMs: Int = 1400,
        samplesPerTarget: Int = 3
    ): Long = withContext(Dispatchers.IO) {
        val targets = listOf(
            "http://www.gstatic.com/generate_204",
            "http://www.google.com/gen_204",
            "https://connectivitycheck.gstatic.com/generate_204"
        )

        fun median(values: List<Long>): Long {
            val sorted = values.sorted()
            return sorted[sorted.size / 2]
        }

        for (target in targets) {
            val samples = mutableListOf<Long>()
            repeat(samplesPerTarget) {
                val value = httpPing(
                    url = target,
                    timeoutMs = timeoutMs,
                    proxyPort = proxyPort
                )
                if (value > 0) {
                    samples.add(value)
                }
            }
            if (samples.size >= 2) {
                return@withContext median(samples)
            }
            if (samples.size == 1) {
                return@withContext samples.first()
            }
        }
        -1L
    }

    suspend fun proxyTcpDelay(
        proxyHost: String,
        proxyPort: Int,
        targetHost: String,
        targetPort: Int = 443,
        timeoutMs: Int = 1500
    ): Long = withContext(Dispatchers.IO) {
        try {
            measureTimeMillis {
                val proxy = Proxy(Proxy.Type.SOCKS, InetSocketAddress(proxyHost, proxyPort))
                Socket(proxy).use { socket ->
                    socket.soTimeout = timeoutMs
                    socket.connect(InetSocketAddress.createUnresolved(targetHost, targetPort), timeoutMs)
                }
            }
        } catch (_: Exception) {
            -1L
        }
    }

    suspend fun pingAverage(host: String, port: Int, count: Int = 3): Long = withContext(Dispatchers.IO) {
        val results = (1..count).map { tcpPing(host, port) }.filter { it > 0 }
        if (results.isEmpty()) -1L else results.average().toLong()
    }

    data class PingResult(val serverId: Long, val ping: Long)

    suspend fun pingAllConcurrent(
        servers: List<Triple<Long, String, Int>>,
        concurrency: Int = 5
    ): List<PingResult> = withContext(Dispatchers.IO) {
        servers.chunked(concurrency).flatMap { chunk ->
            chunk.map { (id, host, port) ->
                async { PingResult(id, tcpPing(host, port, 3000)) }
            }.awaitAll()
        }
    }

    suspend fun fetchPublicIp(): String? = withContext(Dispatchers.IO) {
        try {
            val client = OkHttpClient.Builder()
                .connectTimeout(5, TimeUnit.SECONDS)
                .readTimeout(5, TimeUnit.SECONDS)
                .build()
            val request = Request.Builder().url("https://api.ipify.org").build()
            client.newCall(request).execute().use { response ->
                response.body?.string()?.trim()
            }
        } catch (e: Exception) {
            null
        }
    }

    suspend fun fetchIpInfo(proxyPort: Int? = null): IpInfo? = withContext(Dispatchers.IO) {
        fun resolveWithClient(client: OkHttpClient): IpInfo? {
            fun parseIpApi(obj: JsonObject): IpInfo? {
                val status = obj.get("status")?.asString
                if (status != null && status != "success") return null
                val ip = obj.get("query")?.asString
                val country = obj.get("country")?.asString
                val city = obj.get("city")?.asString
                return if (!ip.isNullOrBlank()) IpInfo(query = ip, country = country, city = city) else null
            }

            // 1) ip-api raw endpoint (requested by user)
            runCatching {
                val request = Request.Builder()
                    .url("http://ip-api.com/json")
                    .header("User-Agent", "TAMTunnel/1.0")
                    .build()
                client.newCall(request).execute().use { response ->
                    val body = response.body?.string() ?: return@use null
                    val obj = gson.fromJson(body, JsonObject::class.java)
                    parseIpApi(obj)
                }
            }.getOrNull()?.let { return it }

            // 2) ip-api compact fields
            runCatching {
                val request = Request.Builder()
                    .url("http://ip-api.com/json/?fields=status,query,country,city")
                    .header("User-Agent", "TAMTunnel/1.0")
                    .build()
                client.newCall(request).execute().use { response ->
                    val body = response.body?.string() ?: return@use null
                    val obj = gson.fromJson(body, JsonObject::class.java)
                    parseIpApi(obj)
                }
            }.getOrNull()?.let { return it }

            // 3) ipwho.is
            runCatching {
                val request = Request.Builder()
                    .url("https://ipwho.is/")
                    .header("User-Agent", "TAMTunnel/1.0")
                    .build()
                client.newCall(request).execute().use { response ->
                    val body = response.body?.string() ?: return@use null
                    val obj = gson.fromJson(body, JsonObject::class.java)
                    val success = obj.get("success")?.asBoolean ?: true
                    if (success) {
                        IpInfo(
                            query = obj.get("ip")?.asString,
                            country = obj.get("country")?.asString,
                            city = obj.get("city")?.asString
                        )
                    } else null
                }
            }.getOrNull()?.let { return it }

            // 4) api.myip.com (ip + country fallback)
            runCatching {
                val request = Request.Builder()
                    .url("https://api.myip.com/")
                    .header("User-Agent", "TAMTunnel/1.0")
                    .build()
                client.newCall(request).execute().use { response ->
                    val body = response.body?.string() ?: return@use null
                    val obj = gson.fromJson(body, JsonObject::class.java)
                    val ip = obj.get("ip")?.asString
                    if (!ip.isNullOrBlank()) {
                        IpInfo(
                            query = ip,
                            country = obj.get("country")?.asString,
                            city = null
                        )
                    } else null
                }
            }.getOrNull()?.let { return it }

            // 5) ipify (IP only fallback)
            runCatching {
                val request = Request.Builder()
                    .url("https://api.ipify.org?format=json")
                    .header("User-Agent", "TAMTunnel/1.0")
                    .build()
                client.newCall(request).execute().use { response ->
                    val body = response.body?.string() ?: return@use null
                    val obj = gson.fromJson(body, JsonObject::class.java)
                    val ip = obj.get("ip")?.asString
                    if (!ip.isNullOrBlank()) IpInfo(query = ip, country = null, city = null) else null
                }
            }.getOrNull()?.let { return it }
            return null
        }

        if (proxyPort != null && proxyPort > 0) {
            val proxyClient = proxyClients.getOrPut(proxyPort) {
                OkHttpClient.Builder()
                    .connectTimeout(6, TimeUnit.SECONDS)
                    .readTimeout(6, TimeUnit.SECONDS)
                    .proxy(Proxy(Proxy.Type.HTTP, InetSocketAddress("127.0.0.1", proxyPort)))
                    .proxyAuthenticator(Authenticator { _: Route?, _ -> null })
                    .build()
            }
            resolveWithClient(proxyClient)?.let { return@withContext it }
            Log.w(TAG, "IP resolve via local proxy failed, falling back to direct")
        }

        resolveWithClient(directClient)
    }

    data class IpInfo(
        val query: String? = null,
        val country: String? = null,
        val city: String? = null
    )
}
