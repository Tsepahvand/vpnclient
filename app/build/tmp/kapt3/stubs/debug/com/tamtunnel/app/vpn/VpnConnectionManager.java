package com.tamtunnel.app.vpn;

import android.content.Context;
import android.content.Intent;
import android.net.VpnService;
import dagger.hilt.android.qualifiers.ApplicationContext;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004Jx\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u000fJ\u0006\u0010\u0016\u001a\u00020\u0006J\u001a\u0010\u0017\u001a\u00020\u00062\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2 = {"Lcom/tamtunnel/app/vpn/VpnConnectionManager;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "connect", "", "configJson", "", "bypassApps", "", "socksPort", "", "httpPort", "muxEnabled", "", "muxConcurrency", "fragmentEnabled", "fragmentPackets", "fragmentLength", "fragmentInterval", "localSharing", "disconnect", "prepareVpn", "callback", "Lkotlin/Function1;", "app_debug"})
public final class VpnConnectionManager {
    @org.jetbrains.annotations.NotNull
    private final android.content.Context context = null;
    
    @javax.inject.Inject
    public VpnConnectionManager(@dagger.hilt.android.qualifiers.ApplicationContext
    @org.jetbrains.annotations.NotNull
    android.content.Context context) {
        super();
    }
    
    public final void connect(@org.jetbrains.annotations.NotNull
    java.lang.String configJson, @org.jetbrains.annotations.NotNull
    java.util.List<java.lang.String> bypassApps, int socksPort, int httpPort, boolean muxEnabled, int muxConcurrency, boolean fragmentEnabled, @org.jetbrains.annotations.NotNull
    java.lang.String fragmentPackets, @org.jetbrains.annotations.NotNull
    java.lang.String fragmentLength, @org.jetbrains.annotations.NotNull
    java.lang.String fragmentInterval, boolean localSharing) {
    }
    
    public final void disconnect() {
    }
    
    public final void prepareVpn(@org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> callback) {
    }
}