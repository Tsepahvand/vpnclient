package com.tamtunnel.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tamtunnel.app.database.dao.AppRuleDao
import com.tamtunnel.app.repository.ServerRepository
import com.tamtunnel.app.utils.PingHelper
import com.tamtunnel.app.utils.PreferencesManager
import com.tamtunnel.app.utils.TrafficMonitor
import com.tamtunnel.app.vpn.VpnConnectionManager
import com.tamtunnel.app.vpn.VpnState
import com.tamtunnel.app.vpn.VpnStateManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val serverRepository: ServerRepository,
    private val vpnConnectionManager: VpnConnectionManager,
    private val preferencesManager: PreferencesManager,
    private val vpnStateManager: VpnStateManager,
    private val appRuleDao: AppRuleDao
) : ViewModel() {

    val selectedServer = serverRepository.getSelectedServer().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), null
    )

    val vpnState = vpnStateManager.state.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), VpnState.DISCONNECTED
    )
    val connectionError = vpnStateManager.error.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), null
    )

    val uploadSpeed = TrafficMonitor.uploadSpeed.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)
    val downloadSpeed = TrafficMonitor.downloadSpeed.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)
    val totalUpload = preferencesManager.trafficUpload.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)
    val totalDownload = preferencesManager.trafficDownload.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)

    val connectionDuration = preferencesManager.connectionStartTime.map { start ->
        if (start > 0) System.currentTimeMillis() - start else 0L
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)

    // Connection info
    val showPublicIp = preferencesManager.showPublicIp.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)
    val showConnectionPing = preferencesManager.showConnectionPing.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)
    val showServerLocation = preferencesManager.showServerLocation.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    private val _publicIp = MutableStateFlow<String?>(null)
    val publicIp = _publicIp.asStateFlow()

    private val _serverLocation = MutableStateFlow<String?>(null)
    val serverLocation = _serverLocation.asStateFlow()

    private val _livePing = MutableStateFlow(-1L)
    val livePing = _livePing.asStateFlow()

    // Local proxy info
    val localProxyEnabled = preferencesManager.localProxyEnabled.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
    val localSocksPort = preferencesManager.localSocksPort.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 10808)
    val localHttpPort = preferencesManager.localHttpPort.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 10809)

    fun connect() {
        viewModelScope.launch {
            val server = serverRepository.getSelectedServer().first()
            if (server == null) {
                vpnStateManager.updateState(VpnState.FAILED, "Please select a server first")
                return@launch
            }
            vpnConnectionManager.prepareVpn { prepared ->
                if (prepared) {
                    vpnStateManager.updateState(VpnState.CONNECTING, null)
                    viewModelScope.launch {
                        val bypassApps = appRuleDao.getBypassApps().first().map { it.packageName }
                        val muxEnabled = preferencesManager.muxEnabled.first()
                        val muxConcurrency = preferencesManager.muxConcurrency.first()
                        val fragmentEnabled = preferencesManager.fragmentEnabled.first()
                        val fragmentPackets = preferencesManager.fragmentPackets.first()
                        val fragmentLength = preferencesManager.fragmentLength.first()
                        val fragmentInterval = preferencesManager.fragmentInterval.first()
                        val localSharing = preferencesManager.localProxyEnabled.first()
                        val socksPort = preferencesManager.localSocksPort.first()
                        val httpPort = preferencesManager.localHttpPort.first()

                        vpnConnectionManager.connect(
                            configJson = server.configJson,
                            bypassApps = bypassApps,
                            socksPort = socksPort,
                            httpPort = httpPort,
                            muxEnabled = muxEnabled,
                            muxConcurrency = muxConcurrency,
                            fragmentEnabled = fragmentEnabled,
                            fragmentPackets = fragmentPackets,
                            fragmentLength = fragmentLength,
                            fragmentInterval = fragmentInterval,
                            localSharing = localSharing
                        )
                        preferencesManager.setConnectionStart(System.currentTimeMillis())
                    }
                } else {
                    vpnStateManager.updateState(VpnState.FAILED, "VPN permission required")
                }
            }
        }
    }

    fun disconnect() {
        vpnConnectionManager.disconnect()
        vpnStateManager.updateState(VpnState.DISCONNECTED, null)
        _publicIp.value = null
        _serverLocation.value = null
        _livePing.value = -1L
        viewModelScope.launch { preferencesManager.setConnectionStart(0L) }
    }

    fun fetchConnectionInfo() {
        viewModelScope.launch {
            val info = PingHelper.fetchIpInfo()
            _publicIp.value = info?.query
            _serverLocation.value = listOfNotNull(info?.city, info?.country).joinToString(", ")
        }
        viewModelScope.launch {
            val server = selectedServer.value
            if (server != null) {
                _livePing.value = PingHelper.tcpPing(server.address, server.port, 3000)
            }
        }
    }

    fun formatDuration(ms: Long): String {
        val seconds = (ms / 1000) % 60
        val minutes = (ms / (1000 * 60)) % 60
        val hours = ms / (1000 * 60 * 60)
        return when {
            hours > 0 -> String.format("%d:%02d:%02d", hours, minutes, seconds)
            minutes > 0 -> String.format("%d:%02d", minutes, seconds)
            else -> String.format("0:%02d", seconds)
        }
    }
}
