package com.tamtunnel.app.utils

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.net.InetSocketAddress
import java.net.Socket
import java.util.concurrent.TimeUnit
import kotlin.system.measureTimeMillis

object PingHelper {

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

    suspend fun httpPing(url: String, timeoutMs: Int = 5000): Long = withContext(Dispatchers.IO) {
        try {
            val client = OkHttpClient.Builder()
                .connectTimeout(timeoutMs.toLong(), TimeUnit.MILLISECONDS)
                .readTimeout(timeoutMs.toLong(), TimeUnit.MILLISECONDS)
                .build()
            val request = Request.Builder().url(url).head().build()
            measureTimeMillis {
                client.newCall(request).execute().close()
            }
        } catch (e: Exception) {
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

    suspend fun fetchIpInfo(): IpInfo? = withContext(Dispatchers.IO) {
        try {
            val client = OkHttpClient.Builder()
                .connectTimeout(5, TimeUnit.SECONDS)
                .readTimeout(5, TimeUnit.SECONDS)
                .build()
            val request = Request.Builder().url("http://ip-api.com/json/?fields=query,country,city").build()
            client.newCall(request).execute().use { response ->
                val body = response.body?.string() ?: return@withContext null
                val gson = com.google.gson.Gson()
                gson.fromJson(body, IpInfo::class.java)
            }
        } catch (e: Exception) {
            null
        }
    }

    data class IpInfo(
        val query: String? = null,
        val country: String? = null,
        val city: String? = null
    )
}
