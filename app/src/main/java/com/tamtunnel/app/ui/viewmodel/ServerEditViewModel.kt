package com.tamtunnel.app.ui.viewmodel

import android.util.Base64
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tamtunnel.app.config.ConfigParser
import com.tamtunnel.app.config.ConfigSerializer
import com.tamtunnel.app.config.model.*
import com.tamtunnel.app.database.entity.ServerEntity
import com.tamtunnel.app.repository.ServerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch
import java.net.URLEncoder
import javax.inject.Inject

@HiltViewModel
class ServerEditViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val serverRepository: ServerRepository,
    private val configParser: ConfigParser,
    private val configSerializer: ConfigSerializer
) : ViewModel() {

    private val serverId: Long? = savedStateHandle.get<Long>("serverId")?.takeIf { it > 0 }
    val isEditing = serverId != null

    val name = MutableStateFlow("")
    val address = MutableStateFlow("")
    val port = MutableStateFlow("443")
    val uuidOrPassword = MutableStateFlow("")
    val network = MutableStateFlow("tcp")
    val security = MutableStateFlow("none")
    val sni = MutableStateFlow("")
    val fingerprint = MutableStateFlow("")
    val publicKey = MutableStateFlow("")
    val shortId = MutableStateFlow("")
    val path = MutableStateFlow("")
    val host = MutableStateFlow("")
    val serviceName = MutableStateFlow("")
    val protocol = MutableStateFlow("vless")

    private val _savedEvent = MutableSharedFlow<Boolean>()
    val savedEvent: SharedFlow<Boolean> = _savedEvent

    private var existingEntity: ServerEntity? = null

    init {
        serverId?.let { loadServer(it) }
    }

    fun loadServer(id: Long) {
        viewModelScope.launch {
            val entity = serverRepository.getServerById(id) ?: return@launch
            existingEntity = entity
            name.value = entity.name
            address.value = entity.address
            port.value = entity.port.toString()
            protocol.value = entity.protocol

            val config = serverRepository.getConfigFromEntity(entity)
            if (config != null) populateFromConfig(config)
        }
    }

    private fun populateFromConfig(config: ProxyConfig) {
        when (config) {
            is VLessConfig -> {
                uuidOrPassword.value = config.uuid
                network.value = config.network
                security.value = config.security
                sni.value = config.sni ?: ""
                fingerprint.value = config.fingerprint ?: ""
                publicKey.value = config.publicKey ?: ""
                shortId.value = config.shortId ?: ""
                path.value = config.path ?: ""
                host.value = config.host ?: ""
                serviceName.value = config.serviceName ?: ""
            }
            is VMessConfig -> {
                uuidOrPassword.value = config.uuid
                network.value = config.network
                security.value = if (config.tls == "tls") "tls" else "none"
                sni.value = config.sni ?: ""
                host.value = config.host ?: ""
                path.value = config.path ?: ""
            }
            is TrojanConfig -> {
                uuidOrPassword.value = config.password
                network.value = config.network
                security.value = "tls"
                sni.value = config.sni ?: ""
                fingerprint.value = config.fingerprint ?: ""
                publicKey.value = config.publicKey ?: ""
                shortId.value = config.shortId ?: ""
                path.value = config.path ?: ""
                host.value = config.host ?: ""
                serviceName.value = config.serviceName ?: ""
            }
            is ShadowsocksConfig -> {
                uuidOrPassword.value = config.password
            }
        }
    }

    fun saveServer() {
        viewModelScope.launch {
            val config = buildConfig() ?: return@launch

            if (isEditing && existingEntity != null) {
                val updated = existingEntity!!.copy(
                    name = name.value.ifBlank { "${address.value}:${port.value}" },
                    address = address.value,
                    port = port.value.toIntOrNull() ?: 443,
                    protocol = protocol.value,
                    configJson = configSerializer.toJson(config)
                )
                serverRepository.updateServer(updated)
            } else {
                serverRepository.addServer(config)
            }

            _savedEvent.emit(true)
        }
    }

    private fun buildConfig(): ProxyConfig? {
        val addr = address.value.ifBlank { return null }
        val p = port.value.toIntOrNull() ?: return null
        val secret = uuidOrPassword.value.ifBlank { return null }
        val remark = name.value.ifBlank { "$addr:$p" }

        return when (protocol.value) {
            "vless" -> VLessConfig(
                address = addr,
                port = p,
                uuid = secret,
                remark = remark,
                network = network.value,
                security = security.value,
                sni = sni.value.ifBlank { null },
                fingerprint = fingerprint.value.ifBlank { null },
                publicKey = publicKey.value.ifBlank { null },
                shortId = shortId.value.ifBlank { null },
                path = path.value.ifBlank { null },
                host = host.value.ifBlank { null },
                serviceName = serviceName.value.ifBlank { null }
            )
            "vmess" -> VMessConfig(
                address = addr,
                port = p,
                uuid = secret,
                remark = remark,
                network = network.value,
                security = "auto",
                sni = sni.value.ifBlank { null },
                host = host.value.ifBlank { null },
                path = path.value.ifBlank { null },
                tls = if (security.value == "tls") "tls" else ""
            )
            "trojan" -> TrojanConfig(
                address = addr,
                port = p,
                password = secret,
                remark = remark,
                network = network.value,
                sni = sni.value.ifBlank { null },
                fingerprint = fingerprint.value.ifBlank { null },
                publicKey = publicKey.value.ifBlank { null },
                shortId = shortId.value.ifBlank { null },
                path = path.value.ifBlank { null },
                host = host.value.ifBlank { null },
                serviceName = serviceName.value.ifBlank { null }
            )
            "shadowsocks" -> ShadowsocksConfig(
                address = addr,
                port = p,
                password = secret,
                remark = remark
            )
            else -> null
        }
    }

    fun deleteServer() {
        viewModelScope.launch {
            serverId?.let { serverRepository.deleteServer(it) }
            _savedEvent.emit(true)
        }
    }

    fun duplicateServer() {
        viewModelScope.launch {
            serverId?.let { serverRepository.duplicateServer(it) }
            _savedEvent.emit(true)
        }
    }

    fun shareServer(): String {
        val config = buildConfig() ?: return ""
        return generateShareLink(config)
    }

    private fun generateShareLink(config: ProxyConfig): String {
        val remark = name.value.ifBlank { "${address.value}:${port.value}" }
        val encodedRemark = URLEncoder.encode(remark, "UTF-8")

        return when (config) {
            is VLessConfig -> {
                val params = buildList {
                    add("type=${config.network}")
                    add("security=${config.security}")
                    config.sni?.let { add("sni=$it") }
                    config.fingerprint?.let { add("fp=$it") }
                    config.publicKey?.let { add("pbk=$it") }
                    config.shortId?.let { add("sid=$it") }
                    config.path?.let { add("path=${URLEncoder.encode(it, "UTF-8")}") }
                    config.host?.let { add("host=$it") }
                    config.serviceName?.let { add("serviceName=$it") }
                }.joinToString("&")
                "vless://${config.uuid}@${config.address}:${config.port}?$params#$encodedRemark"
            }
            is VMessConfig -> {
                val json = buildString {
                    append("{\"v\":\"2\"")
                    append(",\"ps\":\"$remark\"")
                    append(",\"add\":\"${config.address}\"")
                    append(",\"port\":${config.port}")
                    append(",\"id\":\"${config.uuid}\"")
                    append(",\"aid\":${config.alterId}")
                    append(",\"scy\":\"${config.security}\"")
                    append(",\"net\":\"${config.network}\"")
                    append(",\"type\":\"${config.type ?: "none"}\"")
                    append(",\"host\":\"${config.host ?: ""}\"")
                    append(",\"path\":\"${config.path ?: ""}\"")
                    append(",\"tls\":\"${config.tls ?: ""}\"")
                    append(",\"sni\":\"${config.sni ?: ""}\"")
                    append("}")
                }
                val encoded = Base64.encodeToString(
                    json.toByteArray(),
                    Base64.URL_SAFE or Base64.NO_WRAP
                )
                "vmess://$encoded"
            }
            is TrojanConfig -> {
                val params = buildList {
                    add("type=${config.network}")
                    add("security=tls")
                    config.sni?.let { add("sni=$it") }
                    config.fingerprint?.let { add("fp=$it") }
                    config.publicKey?.let { add("pbk=$it") }
                    config.shortId?.let { add("sid=$it") }
                    config.path?.let { add("path=${URLEncoder.encode(it, "UTF-8")}") }
                    config.host?.let { add("host=$it") }
                    config.serviceName?.let { add("serviceName=$it") }
                }.joinToString("&")
                "trojan://${config.password}@${config.address}:${config.port}?$params#$encodedRemark"
            }
            is ShadowsocksConfig -> {
                val userInfo = Base64.encodeToString(
                    "${config.method}:${config.password}".toByteArray(),
                    Base64.URL_SAFE or Base64.NO_WRAP
                )
                "ss://$userInfo@${config.address}:${config.port}#$encodedRemark"
            }
        }
    }
}
