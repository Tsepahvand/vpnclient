package com.tamtunnel.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import android.util.Log
import com.tamtunnel.app.database.dao.AppRuleDao
import com.tamtunnel.app.repository.ServerRepository
import com.tamtunnel.app.utils.PingHelper
import com.tamtunnel.app.utils.PreferencesManager
import com.tamtunnel.app.vpn.VpnConnectionManager
import com.tamtunnel.app.vpn.VpnState
import com.tamtunnel.app.vpn.VpnStateManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.withTimeoutOrNull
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
    companion object {
        private const val TAG = "HomeViewModel"
    }

    val selectedServer = serverRepository.getSelectedServer().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), null
    )

    val vpnState = vpnStateManager.state.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), VpnState.DISCONNECTED
    )
    val connectionError = vpnStateManager.error.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), null
    )

    val uploadSpeed = preferencesManager.currentUploadSpeed.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)
    val downloadSpeed = preferencesManager.currentDownloadSpeed.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)
    val totalUpload = preferencesManager.trafficUpload.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)
    val totalDownload = preferencesManager.trafficDownload.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)

    private val nowMs = MutableStateFlow(System.currentTimeMillis())
    val connectionDuration = combine(preferencesManager.connectionStartTime, nowMs) { start, now ->
        if (start > 0) (now - start).coerceAtLeast(0L) else 0L
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0L)

    // Connection info
    val showPublicIp = preferencesManager.showPublicIp.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)
    val showConnectionPing = preferencesManager.showConnectionPing.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)
    val showServerLocation = preferencesManager.showServerLocation.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    private val _publicIp = MutableStateFlow<String?>(null)
    val publicIp = _publicIp.asStateFlow()

    private val _serverLocation = MutableStateFlow<String?>(null)
    val serverLocation = _serverLocation.asStateFlow()

    private val _tcpPing = MutableStateFlow(-1L)
    val tcpPing = _tcpPing.asStateFlow()
    private val _realDelay = MutableStateFlow(-1L)
    val realDelay = _realDelay.asStateFlow()
    private val _isMeasuringTcpPing = MutableStateFlow(false)
    val isMeasuringTcpPing = _isMeasuringTcpPing.asStateFlow()
    private val _isMeasuringRealDelay = MutableStateFlow(false)
    val isMeasuringRealDelay = _isMeasuringRealDelay.asStateFlow()

    // Local proxy info
    val localProxyEnabled = preferencesManager.localProxyEnabled.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
    val localSocksPort = preferencesManager.localSocksPort.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 10808)
    val localHttpPort = preferencesManager.localHttpPort.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 10809)

    init {
        viewModelScope.launch {
            while (true) {
                nowMs.value = System.currentTimeMillis()
                delay(1000)
            }
        }
    }

    fun connectAfterPermissionGranted() {
        viewModelScope.launch {
            val server = serverRepository.getSelectedServer().first()
            if (server == null) {
                vpnStateManager.updateState(VpnState.FAILED, "Please select a server first")
                return@launch
            }
            vpnStateManager.updateState(VpnState.CONNECTING, null)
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
    }

    // Backward compatibility for old calls
    fun connect() = connectAfterPermissionGranted()

    fun onVpnPermissionDenied() {
        vpnStateManager.updateState(VpnState.FAILED, "VPN permission denied")
    }

    fun disconnect() {
        vpnConnectionManager.disconnect()
        vpnStateManager.updateState(VpnState.DISCONNECTED, null)
        _publicIp.value = null
        _serverLocation.value = null
        _tcpPing.value = -1L
        _realDelay.value = -1L
        viewModelScope.launch {
            preferencesManager.setConnectionStart(0L)
            preferencesManager.resetCurrentSpeed()
            preferencesManager.resetTraffic()
        }
    }

    fun fetchConnectionInfo() {
        viewModelScope.launch {
            val info = PingHelper.fetchIpInfo(proxyPort = localHttpPort.value)
            val newIp = info?.query
            val newLoc = listOfNotNull(info?.city, info?.country).joinToString(", ").ifEmpty { "" }

            if (!newIp.isNullOrBlank()) {
                _publicIp.value = newIp
            } else if (_publicIp.value.isNullOrBlank()) {
                _publicIp.value = "Unavailable"
            }

            if (newLoc.isNotBlank()) {
                _serverLocation.value = newLoc
            } else if (_serverLocation.value.isNullOrBlank()) {
                _serverLocation.value = "Unknown"
            }
        }
    }

    fun refreshTcpPing() {
        viewModelScope.launch {
            _isMeasuringTcpPing.value = true
            val server = selectedServer.value
            val ping = if (server != null) {
                withTimeoutOrNull(1800) {
                    PingHelper.tcpPing(server.address, server.port, 1200)
                } ?: -1L
            } else {
                -1L
            }
            _tcpPing.value = ping
            _isMeasuringTcpPing.value = false
        }
    }

    fun refreshRealDelay() {
        viewModelScope.launch {
            _isMeasuringRealDelay.value = true
            val httpPort = localHttpPort.value
            val socksPort = localSocksPort.value
            var latency = withTimeoutOrNull(4200) {
                PingHelper.measureRealDelay(
                    proxyPort = httpPort,
                    timeoutMs = 1200,
                    samplesPerTarget = 3
                )
            } ?: -1L

            // Fallback strategy: SOCKS-based TCP delay with multiple probes.
            if (latency <= 0) {
                val tcpTargets = listOf("www.google.com", "cloudflare.com", "1.1.1.1")
                for (host in tcpTargets) {
                    val samples = mutableListOf<Long>()
                    repeat(3) {
                        val sample = withTimeoutOrNull(1700) {
                            PingHelper.proxyTcpDelay(
                                proxyHost = "127.0.0.1",
                                proxyPort = socksPort,
                                targetHost = host,
                                targetPort = 443,
                                timeoutMs = 1200
                            )
                        } ?: -1L
                        if (sample > 0) samples.add(sample)
                    }
                    if (samples.isNotEmpty()) {
                        latency = samples.sorted()[samples.size / 2]
                        break
                    }
                }
            }

            // Last-resort fallback: direct test when local proxy is unavailable.
            if (latency <= 0) {
                latency = withTimeoutOrNull(4200) {
                    PingHelper.measureRealDelay(
                        proxyPort = null,
                        timeoutMs = 1200,
                        samplesPerTarget = 2
                    )
                } ?: -1L
            }

            // Calibrate: real delay should not be below selected server RTT.
            val serverRtt = selectedServer.value?.let { server ->
                withTimeoutOrNull(1600) {
                    PingHelper.tcpPing(server.address, server.port, 1100)
                } ?: -1L
            } ?: -1L
            if (serverRtt > 0) {
                latency = when {
                    latency <= 0 -> serverRtt
                    else -> maxOf(latency, serverRtt)
                }
            }

            _realDelay.value = latency
            Log.i(TAG, "Real delay measured: $latency ms (serverRtt=$serverRtt)")
            _isMeasuringRealDelay.value = false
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
