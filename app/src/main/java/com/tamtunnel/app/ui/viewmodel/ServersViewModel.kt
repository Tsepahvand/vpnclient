package com.tamtunnel.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tamtunnel.app.config.ConfigParser
import com.tamtunnel.app.config.ConfigValidator
import com.tamtunnel.app.database.entity.ServerEntity
import com.tamtunnel.app.repository.ServerRepository
import com.tamtunnel.app.utils.PingHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class ServersViewModel @Inject constructor(
    private val serverRepository: ServerRepository,
    private val configParser: ConfigParser
) : ViewModel() {

    val servers = serverRepository.getAllServers().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    private val _isPinging = MutableStateFlow(false)
    val isPinging = _isPinging.asStateFlow()

    private val _importError = MutableStateFlow<String?>(null)
    val importError = _importError.asStateFlow()

    private val _importSuccess = MutableStateFlow(false)
    val importSuccess = _importSuccess.asStateFlow()

    fun selectServer(server: ServerEntity) {
        viewModelScope.launch { serverRepository.selectServer(server.id) }
    }

    fun deleteServer(server: ServerEntity) {
        viewModelScope.launch { serverRepository.deleteServer(server.id) }
    }

    fun pingAll() {
        viewModelScope.launch {
            _isPinging.value = true
            val triples = servers.value.map { Triple(it.id, it.address, it.port) }
            val results = PingHelper.pingAllConcurrent(triples)
            results.forEach { (id, ping) ->
                if (ping > 0) serverRepository.updatePing(id, ping)
            }
            _isPinging.value = false
        }
    }

    fun pingServer(server: ServerEntity) {
        viewModelScope.launch {
            val ping = PingHelper.tcpPing(server.address, server.port)
            if (ping > 0) serverRepository.updatePing(server.id, ping)
        }
    }

    fun importFromText(text: String) {
        viewModelScope.launch {
            _importError.value = null
            _importSuccess.value = false
            val lines = text.trim().lines().map { it.trim() }.filter { it.isNotEmpty() }
            var count = 0
            for (line in lines) {
                val config = configParser.parse(line)
                if (config != null && ConfigValidator.isValid(config)) {
                    serverRepository.addServer(config)
                    count++
                }
            }
            if (count > 0) {
                _importSuccess.value = true
            } else {
                _importError.value = "No valid configurations found"
            }
        }
    }

    fun importFromUrl(url: String) {
        viewModelScope.launch {
            _importError.value = null
            _importSuccess.value = false
            try {
                val body = withContext(Dispatchers.IO) {
                    okhttp3.OkHttpClient().newCall(
                        okhttp3.Request.Builder().url(url).build()
                    ).execute().use { it.body?.string() }
                }
                if (body != null) {
                    importFromText(body)
                } else {
                    _importError.value = "Empty response from URL"
                }
            } catch (e: Exception) {
                _importError.value = "Failed: ${e.message}"
            }
        }
    }

    fun importFromFile(content: String) {
        importFromText(content)
    }

    fun importFromQr(result: String) {
        importFromText(result)
    }

    fun clearImportError() { _importError.value = null }
    fun clearImportSuccess() { _importSuccess.value = false }
}
