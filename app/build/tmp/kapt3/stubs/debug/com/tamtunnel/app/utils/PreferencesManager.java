package com.tamtunnel.app.utils;

import android.content.Context;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.*;
import dagger.hilt.android.qualifiers.ApplicationContext;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0002\b(\b\u0007\u0018\u00002\u00020\u0001:\u0001dB\u0011\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001e\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00112\u0006\u0010?\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010@J\u000e\u0010A\u001a\u00020=H\u0086@\u00a2\u0006\u0002\u0010BJ\u000e\u0010C\u001a\u00020=H\u0086@\u00a2\u0006\u0002\u0010BJ\u0016\u0010D\u001a\u00020=2\u0006\u0010E\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010FJ\u0016\u0010G\u001a\u00020=2\u0006\u0010E\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010FJ\u0016\u0010H\u001a\u00020=2\u0006\u0010E\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010FJ\u0016\u0010I\u001a\u00020=2\u0006\u0010E\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010FJ\u0016\u0010J\u001a\u00020=2\u0006\u0010K\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010LJ\u001e\u0010M\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00112\u0006\u0010?\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010@J\u0016\u0010N\u001a\u00020=2\u0006\u0010E\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010FJ\u0016\u0010O\u001a\u00020=2\u0006\u0010P\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010QJ\u0016\u0010R\u001a\u00020=2\u0006\u0010E\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010FJ\u0016\u0010S\u001a\u00020=2\u0006\u0010T\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010QJ\u0016\u0010U\u001a\u00020=2\u0006\u0010T\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010QJ\u0016\u0010V\u001a\u00020=2\u0006\u0010T\u001a\u00020\u0018H\u0086@\u00a2\u0006\u0002\u0010QJ\u0016\u0010W\u001a\u00020=2\u0006\u0010X\u001a\u00020$H\u0086@\u00a2\u0006\u0002\u0010YJ\u0016\u0010Z\u001a\u00020=2\u0006\u0010E\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010FJ\u0016\u0010[\u001a\u00020=2\u0006\u0010X\u001a\u00020$H\u0086@\u00a2\u0006\u0002\u0010YJ\u0016\u0010\\\u001a\u00020=2\u0006\u0010T\u001a\u00020$H\u0086@\u00a2\u0006\u0002\u0010YJ\u0016\u0010]\u001a\u00020=2\u0006\u0010E\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010FJ\u0016\u0010^\u001a\u00020=2\u0006\u0010_\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010LJ\u0016\u0010`\u001a\u00020=2\u0006\u0010E\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010FJ\u0016\u0010a\u001a\u00020=2\u0006\u0010E\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010FJ\u0016\u0010b\u001a\u00020=2\u0006\u0010E\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010FJ\u0016\u0010c\u001a\u00020=2\u0006\u0010E\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010FR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\tR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\tR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\tR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\tR\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\tR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\tR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\tR\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010\tR\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020$0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\tR\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020$0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\tR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\tR\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\tR\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\tR\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\tR\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010\tR\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010\tR\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010\tR\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010\t\u00a8\u0006e"}, d2 = {"Lcom/tamtunnel/app/utils/PreferencesManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "autoConnect", "Lkotlinx/coroutines/flow/Flow;", "", "getAutoConnect", "()Lkotlinx/coroutines/flow/Flow;", "autoFastestServer", "getAutoFastestServer", "autoReconnect", "getAutoReconnect", "autoUpdateSubscription", "getAutoUpdateSubscription", "connectionStartTime", "", "getConnectionStartTime", "currentDownloadSpeed", "getCurrentDownloadSpeed", "currentUploadSpeed", "getCurrentUploadSpeed", "dnsServers", "", "getDnsServers", "fragmentEnabled", "getFragmentEnabled", "fragmentInterval", "getFragmentInterval", "fragmentLength", "getFragmentLength", "fragmentPackets", "getFragmentPackets", "isDarkMode", "localHttpPort", "", "getLocalHttpPort", "localProxyEnabled", "getLocalProxyEnabled", "localSocksPort", "getLocalSocksPort", "muxConcurrency", "getMuxConcurrency", "muxEnabled", "getMuxEnabled", "selectedServerId", "getSelectedServerId", "showConnectionPing", "getShowConnectionPing", "showPublicIp", "getShowPublicIp", "showServerLocation", "getShowServerLocation", "smartPing", "getSmartPing", "trafficDownload", "getTrafficDownload", "trafficUpload", "getTrafficUpload", "addTraffic", "", "upload", "download", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetCurrentSpeed", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetTraffic", "setAutoConnect", "enabled", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setAutoFastestServer", "setAutoReconnect", "setAutoUpdateSubscription", "setConnectionStart", "time", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setCurrentSpeed", "setDarkMode", "setDnsServers", "servers", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setFragmentEnabled", "setFragmentInterval", "value", "setFragmentLength", "setFragmentPackets", "setLocalHttpPort", "port", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setLocalProxyEnabled", "setLocalSocksPort", "setMuxConcurrency", "setMuxEnabled", "setSelectedServer", "id", "setShowConnectionPing", "setShowPublicIp", "setShowServerLocation", "setSmartPing", "Keys", "app_debug"})
public final class PreferencesManager {
    @org.jetbrains.annotations.NotNull
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Long> selectedServerId = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.String> dnsServers = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Boolean> isDarkMode = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Boolean> autoConnect = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Boolean> autoReconnect = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Boolean> smartPing = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Boolean> autoFastestServer = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Boolean> autoUpdateSubscription = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Long> trafficUpload = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Long> trafficDownload = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Long> currentUploadSpeed = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Long> currentDownloadSpeed = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Long> connectionStartTime = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Boolean> muxEnabled = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Integer> muxConcurrency = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Boolean> fragmentEnabled = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.String> fragmentPackets = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.String> fragmentLength = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.String> fragmentInterval = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Boolean> showPublicIp = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Boolean> showConnectionPing = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Boolean> showServerLocation = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Boolean> localProxyEnabled = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Integer> localSocksPort = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.lang.Integer> localHttpPort = null;
    
    @javax.inject.Inject
    public PreferencesManager(@dagger.hilt.android.qualifiers.ApplicationContext
    @org.jetbrains.annotations.NotNull
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Long> getSelectedServerId() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setSelectedServer(long id, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.String> getDnsServers() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setDnsServers(@org.jetbrains.annotations.NotNull
    java.lang.String servers, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Boolean> isDarkMode() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setDarkMode(boolean enabled, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Boolean> getAutoConnect() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setAutoConnect(boolean enabled, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Boolean> getAutoReconnect() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setAutoReconnect(boolean enabled, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Boolean> getSmartPing() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setSmartPing(boolean enabled, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Boolean> getAutoFastestServer() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setAutoFastestServer(boolean enabled, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Boolean> getAutoUpdateSubscription() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setAutoUpdateSubscription(boolean enabled, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Long> getTrafficUpload() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Long> getTrafficDownload() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Long> getCurrentUploadSpeed() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Long> getCurrentDownloadSpeed() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object addTraffic(long upload, long download, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setCurrentSpeed(long upload, long download, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object resetCurrentSpeed(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object resetTraffic(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Long> getConnectionStartTime() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setConnectionStart(long time, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Boolean> getMuxEnabled() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setMuxEnabled(boolean enabled, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Integer> getMuxConcurrency() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setMuxConcurrency(int value, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Boolean> getFragmentEnabled() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setFragmentEnabled(boolean enabled, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.String> getFragmentPackets() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setFragmentPackets(@org.jetbrains.annotations.NotNull
    java.lang.String value, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.String> getFragmentLength() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setFragmentLength(@org.jetbrains.annotations.NotNull
    java.lang.String value, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.String> getFragmentInterval() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setFragmentInterval(@org.jetbrains.annotations.NotNull
    java.lang.String value, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Boolean> getShowPublicIp() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setShowPublicIp(boolean enabled, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Boolean> getShowConnectionPing() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setShowConnectionPing(boolean enabled, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Boolean> getShowServerLocation() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setShowServerLocation(boolean enabled, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Boolean> getLocalProxyEnabled() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setLocalProxyEnabled(boolean enabled, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Integer> getLocalSocksPort() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setLocalSocksPort(int port, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.Integer> getLocalHttpPort() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object setLocalHttpPort(int port, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u001a\b\u00c2\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0007R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0007R\u0017\u0010\'\u001a\b\u0012\u0004\u0012\u00020#0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0007R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020#0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0007R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0007R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0007R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\u0007R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010\u0007R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010\u0007R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0007R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0007R\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0007R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0007\u00a8\u0006="}, d2 = {"Lcom/tamtunnel/app/utils/PreferencesManager$Keys;", "", "()V", "AUTO_CONNECT", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "getAUTO_CONNECT", "()Landroidx/datastore/preferences/core/Preferences$Key;", "AUTO_FASTEST_SERVER", "getAUTO_FASTEST_SERVER", "AUTO_RECONNECT", "getAUTO_RECONNECT", "AUTO_UPDATE_SUBSCRIPTION", "getAUTO_UPDATE_SUBSCRIPTION", "CURRENT_DOWNLOAD_SPEED", "", "getCURRENT_DOWNLOAD_SPEED", "CURRENT_UPLOAD_SPEED", "getCURRENT_UPLOAD_SPEED", "DARK_MODE", "getDARK_MODE", "DNS_SERVERS", "", "getDNS_SERVERS", "FRAGMENT_ENABLED", "getFRAGMENT_ENABLED", "FRAGMENT_INTERVAL", "getFRAGMENT_INTERVAL", "FRAGMENT_LENGTH", "getFRAGMENT_LENGTH", "FRAGMENT_PACKETS", "getFRAGMENT_PACKETS", "LAST_CONNECTION_START", "getLAST_CONNECTION_START", "LOCAL_HTTP_PORT", "", "getLOCAL_HTTP_PORT", "LOCAL_PROXY_ENABLED", "getLOCAL_PROXY_ENABLED", "LOCAL_SOCKS_PORT", "getLOCAL_SOCKS_PORT", "MUX_CONCURRENCY", "getMUX_CONCURRENCY", "MUX_ENABLED", "getMUX_ENABLED", "ROUTING_MODE", "getROUTING_MODE", "SELECTED_SERVER_ID", "getSELECTED_SERVER_ID", "SHOW_CONNECTION_PING", "getSHOW_CONNECTION_PING", "SHOW_PUBLIC_IP", "getSHOW_PUBLIC_IP", "SHOW_SERVER_LOCATION", "getSHOW_SERVER_LOCATION", "SMART_PING", "getSMART_PING", "TRAFFIC_DOWNLOAD", "getTRAFFIC_DOWNLOAD", "TRAFFIC_UPLOAD", "getTRAFFIC_UPLOAD", "app_debug"})
    static final class Keys {
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Long> SELECTED_SERVER_ID = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.String> DNS_SERVERS = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.String> ROUTING_MODE = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> DARK_MODE = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> AUTO_CONNECT = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> AUTO_RECONNECT = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> SMART_PING = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> AUTO_FASTEST_SERVER = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> AUTO_UPDATE_SUBSCRIPTION = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Long> TRAFFIC_UPLOAD = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Long> TRAFFIC_DOWNLOAD = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Long> CURRENT_UPLOAD_SPEED = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Long> CURRENT_DOWNLOAD_SPEED = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Long> LAST_CONNECTION_START = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> MUX_ENABLED = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Integer> MUX_CONCURRENCY = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> FRAGMENT_ENABLED = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.String> FRAGMENT_PACKETS = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.String> FRAGMENT_LENGTH = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.String> FRAGMENT_INTERVAL = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> SHOW_PUBLIC_IP = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> SHOW_CONNECTION_PING = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> SHOW_SERVER_LOCATION = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> LOCAL_PROXY_ENABLED = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Integer> LOCAL_SOCKS_PORT = null;
        @org.jetbrains.annotations.NotNull
        private static final androidx.datastore.preferences.core.Preferences.Key<java.lang.Integer> LOCAL_HTTP_PORT = null;
        @org.jetbrains.annotations.NotNull
        public static final com.tamtunnel.app.utils.PreferencesManager.Keys INSTANCE = null;
        
        private Keys() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Long> getSELECTED_SERVER_ID() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.String> getDNS_SERVERS() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.String> getROUTING_MODE() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> getDARK_MODE() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> getAUTO_CONNECT() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> getAUTO_RECONNECT() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> getSMART_PING() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> getAUTO_FASTEST_SERVER() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> getAUTO_UPDATE_SUBSCRIPTION() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Long> getTRAFFIC_UPLOAD() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Long> getTRAFFIC_DOWNLOAD() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Long> getCURRENT_UPLOAD_SPEED() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Long> getCURRENT_DOWNLOAD_SPEED() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Long> getLAST_CONNECTION_START() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> getMUX_ENABLED() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Integer> getMUX_CONCURRENCY() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> getFRAGMENT_ENABLED() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.String> getFRAGMENT_PACKETS() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.String> getFRAGMENT_LENGTH() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.String> getFRAGMENT_INTERVAL() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> getSHOW_PUBLIC_IP() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> getSHOW_CONNECTION_PING() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> getSHOW_SERVER_LOCATION() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Boolean> getLOCAL_PROXY_ENABLED() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Integer> getLOCAL_SOCKS_PORT() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final androidx.datastore.preferences.core.Preferences.Key<java.lang.Integer> getLOCAL_HTTP_PORT() {
            return null;
        }
    }
}