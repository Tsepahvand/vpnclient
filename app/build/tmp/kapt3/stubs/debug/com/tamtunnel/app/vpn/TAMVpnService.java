package com.tamtunnel.app.vpn;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.TrafficStats;
import android.net.VpnService;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.core.app.NotificationCompat;
import engine.Engine;
import engine.Key;
import com.tamtunnel.app.config.ConfigSerializer;
import com.tamtunnel.app.config.model.ProxyConfig;
import com.tamtunnel.app.ui.MainActivity;
import com.tamtunnel.app.utils.LogBuffer;
import com.tamtunnel.app.utils.PreferencesManager;
import com.tamtunnel.app.utils.TrafficMonitor;
import com.tamtunnel.app.xray.XrayConfigGenerator;
import com.tamtunnel.app.xray.XrayProcessManager;
import dagger.hilt.android.AndroidEntryPoint;
import kotlinx.coroutines.*;
import javax.inject.Inject;

@dagger.hilt.android.AndroidEntryPoint
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 R2\u00020\u0001:\u0001RB\u0005\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0002Jl\u0010.\u001a\u00020)2\u0006\u0010/\u001a\u00020-2\f\u00100\u001a\b\u0012\u0004\u0012\u00020-012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002032\u0006\u00108\u001a\u0002062\u0006\u00109\u001a\u00020-2\u0006\u0010:\u001a\u00020-2\u0006\u0010;\u001a\u00020-2\u0006\u0010<\u001a\u000206H\u0082@\u00a2\u0006\u0002\u0010=J\u0010\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020-H\u0002J\b\u0010A\u001a\u00020)H\u0002J\b\u0010B\u001a\u00020)H\u0002J\b\u0010C\u001a\u00020)H\u0002J\u001e\u0010D\u001a\u00020)2\u0006\u0010E\u001a\u00020-2\f\u00100\u001a\b\u0012\u0004\u0012\u00020-01H\u0002J\b\u0010F\u001a\u00020)H\u0016J\b\u0010G\u001a\u00020)H\u0016J\"\u0010H\u001a\u0002032\b\u0010I\u001a\u0004\u0018\u00010J2\u0006\u0010K\u001a\u0002032\u0006\u0010L\u001a\u000203H\u0016J\b\u0010M\u001a\u00020)H\u0002J\u0010\u0010N\u001a\u00020)2\u0006\u00102\u001a\u000203H\u0002J\b\u0010O\u001a\u00020)H\u0002J\b\u0010P\u001a\u00020)H\u0002J\u0010\u0010Q\u001a\u00020)2\u0006\u0010@\u001a\u00020-H\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\'\u00a8\u0006S"}, d2 = {"Lcom/tamtunnel/app/vpn/TAMVpnService;", "Landroid/net/VpnService;", "()V", "configSerializer", "Lcom/tamtunnel/app/config/ConfigSerializer;", "getConfigSerializer", "()Lcom/tamtunnel/app/config/ConfigSerializer;", "setConfigSerializer", "(Lcom/tamtunnel/app/config/ConfigSerializer;)V", "logBuffer", "Lcom/tamtunnel/app/utils/LogBuffer;", "getLogBuffer", "()Lcom/tamtunnel/app/utils/LogBuffer;", "setLogBuffer", "(Lcom/tamtunnel/app/utils/LogBuffer;)V", "preferencesManager", "Lcom/tamtunnel/app/utils/PreferencesManager;", "getPreferencesManager", "()Lcom/tamtunnel/app/utils/PreferencesManager;", "setPreferencesManager", "(Lcom/tamtunnel/app/utils/PreferencesManager;)V", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "trafficMonitorJob", "Lkotlinx/coroutines/Job;", "tun2SocksJob", "vpnInterface", "Landroid/os/ParcelFileDescriptor;", "xrayConfigGenerator", "Lcom/tamtunnel/app/xray/XrayConfigGenerator;", "getXrayConfigGenerator", "()Lcom/tamtunnel/app/xray/XrayConfigGenerator;", "setXrayConfigGenerator", "(Lcom/tamtunnel/app/xray/XrayConfigGenerator;)V", "xrayProcessManager", "Lcom/tamtunnel/app/xray/XrayProcessManager;", "getXrayProcessManager", "()Lcom/tamtunnel/app/xray/XrayProcessManager;", "setXrayProcessManager", "(Lcom/tamtunnel/app/xray/XrayProcessManager;)V", "broadcastState", "", "state", "Lcom/tamtunnel/app/vpn/VpnState;", "error", "", "connect", "configJson", "bypassApps", "", "socksPort", "", "httpPort", "muxEnabled", "", "muxConcurrency", "fragmentEnabled", "fragmentPackets", "fragmentLength", "fragmentInterval", "localSharing", "(Ljava/lang/String;Ljava/util/List;IIZIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createNotification", "Landroid/app/Notification;", "content", "createNotificationChannel", "disconnect", "disconnectInternal", "establishVpn", "serverName", "onCreate", "onDestroy", "onStartCommand", "intent", "Landroid/content/Intent;", "flags", "startId", "startTrafficMonitoring", "startTun2Socks", "stopTrafficMonitoring", "stopTun2Socks", "updateNotification", "Companion", "app_debug"})
public final class TAMVpnService extends android.net.VpnService {
    @javax.inject.Inject
    public com.tamtunnel.app.xray.XrayConfigGenerator xrayConfigGenerator;
    @javax.inject.Inject
    public com.tamtunnel.app.xray.XrayProcessManager xrayProcessManager;
    @javax.inject.Inject
    public com.tamtunnel.app.config.ConfigSerializer configSerializer;
    @javax.inject.Inject
    public com.tamtunnel.app.utils.LogBuffer logBuffer;
    @javax.inject.Inject
    public com.tamtunnel.app.utils.PreferencesManager preferencesManager;
    @org.jetbrains.annotations.Nullable
    private android.os.ParcelFileDescriptor vpnInterface;
    @org.jetbrains.annotations.Nullable
    private kotlinx.coroutines.Job tun2SocksJob;
    @org.jetbrains.annotations.Nullable
    private kotlinx.coroutines.Job trafficMonitorJob;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.CoroutineScope serviceScope = null;
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String CHANNEL_ID = "tam_tunnel_vpn";
    private static final int NOTIFICATION_ID = 1;
    private static final int VPN_MTU = 1500;
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String ACTION_CONNECT = "com.tamtunnel.app.CONNECT";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String ACTION_DISCONNECT = "com.tamtunnel.app.DISCONNECT";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_CONFIG_JSON = "config_json";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_BYPASS_APPS = "bypass_apps";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_SOCKS_PORT = "socks_port";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_HTTP_PORT = "http_port";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_MUX_ENABLED = "mux_enabled";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_MUX_CONCURRENCY = "mux_concurrency";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_FRAGMENT_ENABLED = "fragment_enabled";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_FRAGMENT_PACKETS = "fragment_packets";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_FRAGMENT_LENGTH = "fragment_length";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_FRAGMENT_INTERVAL = "fragment_interval";
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String EXTRA_LOCAL_SHARING = "local_sharing";
    @org.jetbrains.annotations.NotNull
    public static final com.tamtunnel.app.vpn.TAMVpnService.Companion Companion = null;
    
    public TAMVpnService() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.tamtunnel.app.xray.XrayConfigGenerator getXrayConfigGenerator() {
        return null;
    }
    
    public final void setXrayConfigGenerator(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.xray.XrayConfigGenerator p0) {
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.tamtunnel.app.xray.XrayProcessManager getXrayProcessManager() {
        return null;
    }
    
    public final void setXrayProcessManager(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.xray.XrayProcessManager p0) {
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.tamtunnel.app.config.ConfigSerializer getConfigSerializer() {
        return null;
    }
    
    public final void setConfigSerializer(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.config.ConfigSerializer p0) {
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.tamtunnel.app.utils.LogBuffer getLogBuffer() {
        return null;
    }
    
    public final void setLogBuffer(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.utils.LogBuffer p0) {
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.tamtunnel.app.utils.PreferencesManager getPreferencesManager() {
        return null;
    }
    
    public final void setPreferencesManager(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.utils.PreferencesManager p0) {
    }
    
    @java.lang.Override
    public void onCreate() {
    }
    
    @java.lang.Override
    public int onStartCommand(@org.jetbrains.annotations.Nullable
    android.content.Intent intent, int flags, int startId) {
        return 0;
    }
    
    private final java.lang.Object connect(java.lang.String configJson, java.util.List<java.lang.String> bypassApps, int socksPort, int httpPort, boolean muxEnabled, int muxConcurrency, boolean fragmentEnabled, java.lang.String fragmentPackets, java.lang.String fragmentLength, java.lang.String fragmentInterval, boolean localSharing, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final void establishVpn(java.lang.String serverName, java.util.List<java.lang.String> bypassApps) {
    }
    
    private final void startTun2Socks(int socksPort) {
    }
    
    private final void stopTun2Socks() {
    }
    
    private final void startTrafficMonitoring() {
    }
    
    private final void stopTrafficMonitoring() {
    }
    
    private final void disconnect() {
    }
    
    private final void disconnectInternal() {
    }
    
    private final void broadcastState(com.tamtunnel.app.vpn.VpnState state, java.lang.String error) {
    }
    
    private final void createNotificationChannel() {
    }
    
    private final android.app.Notification createNotification(java.lang.String content) {
        return null;
    }
    
    private final void updateNotification(java.lang.String content) {
    }
    
    @java.lang.Override
    public void onDestroy() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/tamtunnel/app/vpn/TAMVpnService$Companion;", "", "()V", "ACTION_CONNECT", "", "ACTION_DISCONNECT", "CHANNEL_ID", "EXTRA_BYPASS_APPS", "EXTRA_CONFIG_JSON", "EXTRA_FRAGMENT_ENABLED", "EXTRA_FRAGMENT_INTERVAL", "EXTRA_FRAGMENT_LENGTH", "EXTRA_FRAGMENT_PACKETS", "EXTRA_HTTP_PORT", "EXTRA_LOCAL_SHARING", "EXTRA_MUX_CONCURRENCY", "EXTRA_MUX_ENABLED", "EXTRA_SOCKS_PORT", "NOTIFICATION_ID", "", "VPN_MTU", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}