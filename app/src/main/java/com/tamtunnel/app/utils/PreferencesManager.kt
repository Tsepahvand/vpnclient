package com.tamtunnel.app.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

@Singleton
class PreferencesManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private object Keys {
        val SELECTED_SERVER_ID = longPreferencesKey("selected_server_id")
        val DNS_SERVERS = stringPreferencesKey("dns_servers")
        val ROUTING_MODE = stringPreferencesKey("routing_mode")
        val DARK_MODE = booleanPreferencesKey("dark_mode")
        val AUTO_CONNECT = booleanPreferencesKey("auto_connect")
        val AUTO_RECONNECT = booleanPreferencesKey("auto_reconnect")
        val SMART_PING = booleanPreferencesKey("smart_ping")
        val AUTO_FASTEST_SERVER = booleanPreferencesKey("auto_fastest_server")
        val AUTO_UPDATE_SUBSCRIPTION = booleanPreferencesKey("auto_update_subscription")
        val TRAFFIC_UPLOAD = longPreferencesKey("traffic_upload")
        val TRAFFIC_DOWNLOAD = longPreferencesKey("traffic_download")
        val CURRENT_UPLOAD_SPEED = longPreferencesKey("current_upload_speed")
        val CURRENT_DOWNLOAD_SPEED = longPreferencesKey("current_download_speed")
        val LAST_CONNECTION_START = longPreferencesKey("last_connection_start")

        // MUX settings
        val MUX_ENABLED = booleanPreferencesKey("mux_enabled")
        val MUX_CONCURRENCY = intPreferencesKey("mux_concurrency")

        // Fragment settings
        val FRAGMENT_ENABLED = booleanPreferencesKey("fragment_enabled")
        val FRAGMENT_PACKETS = stringPreferencesKey("fragment_packets")
        val FRAGMENT_LENGTH = stringPreferencesKey("fragment_length")
        val FRAGMENT_INTERVAL = stringPreferencesKey("fragment_interval")

        // Connection info visibility
        val SHOW_PUBLIC_IP = booleanPreferencesKey("show_public_ip")
        val SHOW_CONNECTION_PING = booleanPreferencesKey("show_connection_ping")
        val SHOW_SERVER_LOCATION = booleanPreferencesKey("show_server_location")

        // Local proxy sharing
        val LOCAL_PROXY_ENABLED = booleanPreferencesKey("local_proxy_enabled")
        val LOCAL_SOCKS_PORT = intPreferencesKey("local_socks_port")
        val LOCAL_HTTP_PORT = intPreferencesKey("local_http_port")
    }

    // --- Server ---
    val selectedServerId: Flow<Long> = context.dataStore.data.map { it[Keys.SELECTED_SERVER_ID] ?: 0L }
    suspend fun setSelectedServer(id: Long) { context.dataStore.edit { it[Keys.SELECTED_SERVER_ID] = id } }

    // --- DNS ---
    val dnsServers: Flow<String> = context.dataStore.data.map { it[Keys.DNS_SERVERS] ?: "1.1.1.1,8.8.8.8" }
    suspend fun setDnsServers(servers: String) { context.dataStore.edit { it[Keys.DNS_SERVERS] = servers } }

    // --- Appearance ---
    val isDarkMode: Flow<Boolean> = context.dataStore.data.map { it[Keys.DARK_MODE] ?: false }
    suspend fun setDarkMode(enabled: Boolean) { context.dataStore.edit { it[Keys.DARK_MODE] = enabled } }

    // --- Connection ---
    val autoConnect: Flow<Boolean> = context.dataStore.data.map { it[Keys.AUTO_CONNECT] ?: false }
    suspend fun setAutoConnect(enabled: Boolean) { context.dataStore.edit { it[Keys.AUTO_CONNECT] = enabled } }

    val autoReconnect: Flow<Boolean> = context.dataStore.data.map { it[Keys.AUTO_RECONNECT] ?: true }
    suspend fun setAutoReconnect(enabled: Boolean) { context.dataStore.edit { it[Keys.AUTO_RECONNECT] = enabled } }

    val smartPing: Flow<Boolean> = context.dataStore.data.map { it[Keys.SMART_PING] ?: false }
    suspend fun setSmartPing(enabled: Boolean) { context.dataStore.edit { it[Keys.SMART_PING] = enabled } }

    val autoFastestServer: Flow<Boolean> = context.dataStore.data.map { it[Keys.AUTO_FASTEST_SERVER] ?: false }
    suspend fun setAutoFastestServer(enabled: Boolean) { context.dataStore.edit { it[Keys.AUTO_FASTEST_SERVER] = enabled } }

    val autoUpdateSubscription: Flow<Boolean> = context.dataStore.data.map { it[Keys.AUTO_UPDATE_SUBSCRIPTION] ?: true }
    suspend fun setAutoUpdateSubscription(enabled: Boolean) { context.dataStore.edit { it[Keys.AUTO_UPDATE_SUBSCRIPTION] = enabled } }

    // --- Traffic ---
    val trafficUpload: Flow<Long> = context.dataStore.data.map { it[Keys.TRAFFIC_UPLOAD] ?: 0L }
    val trafficDownload: Flow<Long> = context.dataStore.data.map { it[Keys.TRAFFIC_DOWNLOAD] ?: 0L }
    val currentUploadSpeed: Flow<Long> = context.dataStore.data.map { it[Keys.CURRENT_UPLOAD_SPEED] ?: 0L }
    val currentDownloadSpeed: Flow<Long> = context.dataStore.data.map { it[Keys.CURRENT_DOWNLOAD_SPEED] ?: 0L }
    suspend fun addTraffic(upload: Long, download: Long) {
        context.dataStore.edit { prefs ->
            prefs[Keys.TRAFFIC_UPLOAD] = (prefs[Keys.TRAFFIC_UPLOAD] ?: 0L) + upload
            prefs[Keys.TRAFFIC_DOWNLOAD] = (prefs[Keys.TRAFFIC_DOWNLOAD] ?: 0L) + download
        }
    }
    suspend fun setCurrentSpeed(upload: Long, download: Long) {
        context.dataStore.edit { prefs ->
            prefs[Keys.CURRENT_UPLOAD_SPEED] = upload
            prefs[Keys.CURRENT_DOWNLOAD_SPEED] = download
        }
    }
    suspend fun resetCurrentSpeed() {
        context.dataStore.edit { prefs ->
            prefs[Keys.CURRENT_UPLOAD_SPEED] = 0L
            prefs[Keys.CURRENT_DOWNLOAD_SPEED] = 0L
        }
    }
    suspend fun resetTraffic() {
        context.dataStore.edit { prefs ->
            prefs[Keys.TRAFFIC_UPLOAD] = 0L
            prefs[Keys.TRAFFIC_DOWNLOAD] = 0L
        }
    }

    val connectionStartTime: Flow<Long> = context.dataStore.data.map { it[Keys.LAST_CONNECTION_START] ?: 0L }
    suspend fun setConnectionStart(time: Long) { context.dataStore.edit { it[Keys.LAST_CONNECTION_START] = time } }

    // --- MUX ---
    val muxEnabled: Flow<Boolean> = context.dataStore.data.map { it[Keys.MUX_ENABLED] ?: false }
    suspend fun setMuxEnabled(enabled: Boolean) { context.dataStore.edit { it[Keys.MUX_ENABLED] = enabled } }

    val muxConcurrency: Flow<Int> = context.dataStore.data.map { it[Keys.MUX_CONCURRENCY] ?: 8 }
    suspend fun setMuxConcurrency(value: Int) { context.dataStore.edit { it[Keys.MUX_CONCURRENCY] = value } }

    // --- Fragment ---
    val fragmentEnabled: Flow<Boolean> = context.dataStore.data.map { it[Keys.FRAGMENT_ENABLED] ?: false }
    suspend fun setFragmentEnabled(enabled: Boolean) { context.dataStore.edit { it[Keys.FRAGMENT_ENABLED] = enabled } }

    val fragmentPackets: Flow<String> = context.dataStore.data.map { it[Keys.FRAGMENT_PACKETS] ?: "tlshello" }
    suspend fun setFragmentPackets(value: String) { context.dataStore.edit { it[Keys.FRAGMENT_PACKETS] = value } }

    val fragmentLength: Flow<String> = context.dataStore.data.map { it[Keys.FRAGMENT_LENGTH] ?: "100-200" }
    suspend fun setFragmentLength(value: String) { context.dataStore.edit { it[Keys.FRAGMENT_LENGTH] = value } }

    val fragmentInterval: Flow<String> = context.dataStore.data.map { it[Keys.FRAGMENT_INTERVAL] ?: "10-20" }
    suspend fun setFragmentInterval(value: String) { context.dataStore.edit { it[Keys.FRAGMENT_INTERVAL] = value } }

    // --- Connection Info ---
    val showPublicIp: Flow<Boolean> = context.dataStore.data.map { it[Keys.SHOW_PUBLIC_IP] ?: true }
    suspend fun setShowPublicIp(enabled: Boolean) { context.dataStore.edit { it[Keys.SHOW_PUBLIC_IP] = enabled } }

    val showConnectionPing: Flow<Boolean> = context.dataStore.data.map { it[Keys.SHOW_CONNECTION_PING] ?: true }
    suspend fun setShowConnectionPing(enabled: Boolean) { context.dataStore.edit { it[Keys.SHOW_CONNECTION_PING] = enabled } }

    val showServerLocation: Flow<Boolean> = context.dataStore.data.map { it[Keys.SHOW_SERVER_LOCATION] ?: true }
    suspend fun setShowServerLocation(enabled: Boolean) { context.dataStore.edit { it[Keys.SHOW_SERVER_LOCATION] = enabled } }

    // --- Local Proxy ---
    val localProxyEnabled: Flow<Boolean> = context.dataStore.data.map { it[Keys.LOCAL_PROXY_ENABLED] ?: false }
    suspend fun setLocalProxyEnabled(enabled: Boolean) { context.dataStore.edit { it[Keys.LOCAL_PROXY_ENABLED] = enabled } }

    val localSocksPort: Flow<Int> = context.dataStore.data.map { it[Keys.LOCAL_SOCKS_PORT] ?: 10808 }
    suspend fun setLocalSocksPort(port: Int) { context.dataStore.edit { it[Keys.LOCAL_SOCKS_PORT] = port } }

    val localHttpPort: Flow<Int> = context.dataStore.data.map { it[Keys.LOCAL_HTTP_PORT] ?: 10809 }
    suspend fun setLocalHttpPort(port: Int) { context.dataStore.edit { it[Keys.LOCAL_HTTP_PORT] = port } }
}
