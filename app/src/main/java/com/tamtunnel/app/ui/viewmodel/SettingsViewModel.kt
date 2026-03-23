package com.tamtunnel.app.ui.viewmodel

import android.content.Context
import android.content.pm.PackageManager
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tamtunnel.app.utils.PreferencesManager
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val preferencesManager: PreferencesManager,
    @ApplicationContext private val context: Context
) : ViewModel() {

    val isDarkMode = preferencesManager.isDarkMode.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
    val dnsServers = preferencesManager.dnsServers.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "1.1.1.1,8.8.8.8")
    val autoConnect = preferencesManager.autoConnect.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
    val autoReconnect = preferencesManager.autoReconnect.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)
    val smartPing = preferencesManager.smartPing.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
    val autoFastestServer = preferencesManager.autoFastestServer.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
    val autoUpdateSubscription = preferencesManager.autoUpdateSubscription.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    // MUX
    val muxEnabled = preferencesManager.muxEnabled.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
    val muxConcurrency = preferencesManager.muxConcurrency.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 8)

    // Fragment
    val fragmentEnabled = preferencesManager.fragmentEnabled.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
    val fragmentPackets = preferencesManager.fragmentPackets.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "tlshello")
    val fragmentLength = preferencesManager.fragmentLength.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "100-200")
    val fragmentInterval = preferencesManager.fragmentInterval.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "10-20")

    // Connection info
    val showPublicIp = preferencesManager.showPublicIp.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)
    val showConnectionPing = preferencesManager.showConnectionPing.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)
    val showServerLocation = preferencesManager.showServerLocation.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    // Local proxy
    val localProxyEnabled = preferencesManager.localProxyEnabled.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
    val localSocksPort = preferencesManager.localSocksPort.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 10808)
    val localHttpPort = preferencesManager.localHttpPort.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 10809)

    val appVersion: String
        get() = try {
            context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "1.0.0"
        } catch (_: PackageManager.NameNotFoundException) { "1.0.0" }

    val coreVersion = "Xray-core 1.8+"

    fun setDarkMode(v: Boolean) { viewModelScope.launch { preferencesManager.setDarkMode(v) } }
    fun setDnsServers(v: String) { viewModelScope.launch { preferencesManager.setDnsServers(v) } }
    fun setAutoConnect(v: Boolean) { viewModelScope.launch { preferencesManager.setAutoConnect(v) } }
    fun setAutoReconnect(v: Boolean) { viewModelScope.launch { preferencesManager.setAutoReconnect(v) } }
    fun setSmartPing(v: Boolean) { viewModelScope.launch { preferencesManager.setSmartPing(v) } }
    fun setAutoFastestServer(v: Boolean) { viewModelScope.launch { preferencesManager.setAutoFastestServer(v) } }
    fun setAutoUpdateSubscription(v: Boolean) { viewModelScope.launch { preferencesManager.setAutoUpdateSubscription(v) } }
    fun setMuxEnabled(v: Boolean) { viewModelScope.launch { preferencesManager.setMuxEnabled(v) } }
    fun setMuxConcurrency(v: Int) { viewModelScope.launch { preferencesManager.setMuxConcurrency(v) } }
    fun setFragmentEnabled(v: Boolean) { viewModelScope.launch { preferencesManager.setFragmentEnabled(v) } }
    fun setFragmentPackets(v: String) { viewModelScope.launch { preferencesManager.setFragmentPackets(v) } }
    fun setFragmentLength(v: String) { viewModelScope.launch { preferencesManager.setFragmentLength(v) } }
    fun setFragmentInterval(v: String) { viewModelScope.launch { preferencesManager.setFragmentInterval(v) } }
    fun setShowPublicIp(v: Boolean) { viewModelScope.launch { preferencesManager.setShowPublicIp(v) } }
    fun setShowConnectionPing(v: Boolean) { viewModelScope.launch { preferencesManager.setShowConnectionPing(v) } }
    fun setShowServerLocation(v: Boolean) { viewModelScope.launch { preferencesManager.setShowServerLocation(v) } }
    fun setLocalProxyEnabled(v: Boolean) { viewModelScope.launch { preferencesManager.setLocalProxyEnabled(v) } }
    fun setLocalSocksPort(v: Int) { viewModelScope.launch { preferencesManager.setLocalSocksPort(v) } }
    fun setLocalHttpPort(v: Int) { viewModelScope.launch { preferencesManager.setLocalHttpPort(v) } }
}
