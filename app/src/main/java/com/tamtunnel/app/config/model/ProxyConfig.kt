package com.tamtunnel.app.config.model

import com.google.gson.annotations.SerializedName

sealed class ProxyConfig {
    abstract val address: String
    abstract val port: Int
    abstract val remark: String?
}

data class VLessConfig(
    override val address: String,
    override val port: Int,
    val uuid: String,
    val flow: String? = null,
    val encryption: String = "none",
    override val remark: String? = null,
    val network: String = "tcp",
    val security: String = "none",
    val sni: String? = null,
    val fingerprint: String? = null,
    val publicKey: String? = null,
    val shortId: String? = null,
    val spiderX: String? = null,
    val spiderY: String? = null,
    val alpn: String? = null,
    val path: String? = null,
    val host: String? = null,
    val type: String? = null,
    val serviceName: String? = null,
    val mode: String? = null
) : ProxyConfig()

data class VMessConfig(
    override val address: String,
    override val port: Int,
    val uuid: String,
    val alterId: Int = 0,
    val security: String = "auto",
    override val remark: String? = null,
    val network: String = "tcp",
    val sni: String? = null,
    val host: String? = null,
    val path: String? = null,
    val type: String? = null,
    val tls: String? = null,
    val alpn: String? = null
) : ProxyConfig()

data class TrojanConfig(
    override val address: String,
    override val port: Int,
    val password: String,
    override val remark: String? = null,
    val network: String = "tcp",
    val sni: String? = null,
    val fingerprint: String? = null,
    val publicKey: String? = null,
    val shortId: String? = null,
    val spiderX: String? = null,
    val spiderY: String? = null,
    val alpn: String? = null,
    val path: String? = null,
    val host: String? = null,
    val type: String? = null,
    val serviceName: String? = null,
    val mode: String? = null
) : ProxyConfig()

data class ShadowsocksConfig(
    override val address: String,
    override val port: Int,
    val password: String,
    val method: String = "aes-256-gcm",
    override val remark: String? = null,
    val plugin: String? = null,
    val pluginOpts: String? = null
) : ProxyConfig()
