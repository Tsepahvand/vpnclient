package com.tamtunnel.app.ui.viewmodel;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.lifecycle.ViewModel;
import com.tamtunnel.app.utils.PreferencesManager;
import dagger.hilt.android.lifecycle.HiltViewModel;
import dagger.hilt.android.qualifiers.ApplicationContext;
import kotlinx.coroutines.flow.SharingStarted;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\rJ\u000e\u00109\u001a\u0002072\u0006\u00108\u001a\u00020\rJ\u000e\u0010:\u001a\u0002072\u0006\u00108\u001a\u00020\rJ\u000e\u0010;\u001a\u0002072\u0006\u00108\u001a\u00020\rJ\u000e\u0010<\u001a\u0002072\u0006\u00108\u001a\u00020\rJ\u000e\u0010=\u001a\u0002072\u0006\u00108\u001a\u00020\bJ\u000e\u0010>\u001a\u0002072\u0006\u00108\u001a\u00020\rJ\u000e\u0010?\u001a\u0002072\u0006\u00108\u001a\u00020\bJ\u000e\u0010@\u001a\u0002072\u0006\u00108\u001a\u00020\bJ\u000e\u0010A\u001a\u0002072\u0006\u00108\u001a\u00020\bJ\u000e\u0010B\u001a\u0002072\u0006\u00108\u001a\u00020$J\u000e\u0010C\u001a\u0002072\u0006\u00108\u001a\u00020\rJ\u000e\u0010D\u001a\u0002072\u0006\u00108\u001a\u00020$J\u000e\u0010E\u001a\u0002072\u0006\u00108\u001a\u00020$J\u000e\u0010F\u001a\u0002072\u0006\u00108\u001a\u00020\rJ\u000e\u0010G\u001a\u0002072\u0006\u00108\u001a\u00020\rJ\u000e\u0010H\u001a\u0002072\u0006\u00108\u001a\u00020\rJ\u000e\u0010I\u001a\u0002072\u0006\u00108\u001a\u00020\rJ\u000e\u0010J\u001a\u0002072\u0006\u00108\u001a\u00020\rR\u0011\u0010\u0007\u001a\u00020\b8F\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\bX\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u000fR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u000fR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u000fR\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010\u000fR\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020$0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u000fR\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020$0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u000fR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\u000fR\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\u000fR\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\u000fR\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010\u000f\u00a8\u0006K"}, d2 = {"Lcom/tamtunnel/app/ui/viewmodel/SettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "preferencesManager", "Lcom/tamtunnel/app/utils/PreferencesManager;", "context", "Landroid/content/Context;", "(Lcom/tamtunnel/app/utils/PreferencesManager;Landroid/content/Context;)V", "appVersion", "", "getAppVersion", "()Ljava/lang/String;", "autoConnect", "Lkotlinx/coroutines/flow/StateFlow;", "", "getAutoConnect", "()Lkotlinx/coroutines/flow/StateFlow;", "autoFastestServer", "getAutoFastestServer", "autoReconnect", "getAutoReconnect", "autoUpdateSubscription", "getAutoUpdateSubscription", "coreVersion", "getCoreVersion", "dnsServers", "getDnsServers", "fragmentEnabled", "getFragmentEnabled", "fragmentInterval", "getFragmentInterval", "fragmentLength", "getFragmentLength", "fragmentPackets", "getFragmentPackets", "isDarkMode", "localHttpPort", "", "getLocalHttpPort", "localProxyEnabled", "getLocalProxyEnabled", "localSocksPort", "getLocalSocksPort", "muxConcurrency", "getMuxConcurrency", "muxEnabled", "getMuxEnabled", "showConnectionPing", "getShowConnectionPing", "showPublicIp", "getShowPublicIp", "showServerLocation", "getShowServerLocation", "smartPing", "getSmartPing", "setAutoConnect", "", "v", "setAutoFastestServer", "setAutoReconnect", "setAutoUpdateSubscription", "setDarkMode", "setDnsServers", "setFragmentEnabled", "setFragmentInterval", "setFragmentLength", "setFragmentPackets", "setLocalHttpPort", "setLocalProxyEnabled", "setLocalSocksPort", "setMuxConcurrency", "setMuxEnabled", "setShowConnectionPing", "setShowPublicIp", "setShowServerLocation", "setSmartPing", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class SettingsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.tamtunnel.app.utils.PreferencesManager preferencesManager = null;
    @org.jetbrains.annotations.NotNull
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isDarkMode = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> dnsServers = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> autoConnect = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> autoReconnect = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> smartPing = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> autoFastestServer = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> autoUpdateSubscription = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> muxEnabled = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> muxConcurrency = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> fragmentEnabled = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> fragmentPackets = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> fragmentLength = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> fragmentInterval = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> showPublicIp = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> showConnectionPing = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> showServerLocation = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> localProxyEnabled = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> localSocksPort = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> localHttpPort = null;
    @org.jetbrains.annotations.NotNull
    private final java.lang.String coreVersion = "Xray-core 1.8+";
    
    @javax.inject.Inject
    public SettingsViewModel(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.utils.PreferencesManager preferencesManager, @dagger.hilt.android.qualifiers.ApplicationContext
    @org.jetbrains.annotations.NotNull
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isDarkMode() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getDnsServers() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getAutoConnect() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getAutoReconnect() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getSmartPing() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getAutoFastestServer() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getAutoUpdateSubscription() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getMuxEnabled() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> getMuxConcurrency() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getFragmentEnabled() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getFragmentPackets() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getFragmentLength() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getFragmentInterval() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getShowPublicIp() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getShowConnectionPing() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getShowServerLocation() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getLocalProxyEnabled() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> getLocalSocksPort() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Integer> getLocalHttpPort() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getAppVersion() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getCoreVersion() {
        return null;
    }
    
    public final void setDarkMode(boolean v) {
    }
    
    public final void setDnsServers(@org.jetbrains.annotations.NotNull
    java.lang.String v) {
    }
    
    public final void setAutoConnect(boolean v) {
    }
    
    public final void setAutoReconnect(boolean v) {
    }
    
    public final void setSmartPing(boolean v) {
    }
    
    public final void setAutoFastestServer(boolean v) {
    }
    
    public final void setAutoUpdateSubscription(boolean v) {
    }
    
    public final void setMuxEnabled(boolean v) {
    }
    
    public final void setMuxConcurrency(int v) {
    }
    
    public final void setFragmentEnabled(boolean v) {
    }
    
    public final void setFragmentPackets(@org.jetbrains.annotations.NotNull
    java.lang.String v) {
    }
    
    public final void setFragmentLength(@org.jetbrains.annotations.NotNull
    java.lang.String v) {
    }
    
    public final void setFragmentInterval(@org.jetbrains.annotations.NotNull
    java.lang.String v) {
    }
    
    public final void setShowPublicIp(boolean v) {
    }
    
    public final void setShowConnectionPing(boolean v) {
    }
    
    public final void setShowServerLocation(boolean v) {
    }
    
    public final void setLocalProxyEnabled(boolean v) {
    }
    
    public final void setLocalSocksPort(int v) {
    }
    
    public final void setLocalHttpPort(int v) {
    }
}