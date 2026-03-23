package com.tamtunnel.app.utils;

import kotlinx.coroutines.Dispatchers;
import okhttp3.OkHttpClient;
import okhttp3.Authenticator;
import okhttp3.ConnectionPool;
import okhttp3.Route;
import okhttp3.Request;
import android.util.Log;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ConcurrentHashMap;
import com.google.gson.JsonObject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u000201B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0086@\u00a2\u0006\u0002\u0010\u0015J,\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0086@\u00a2\u0006\u0002\u0010\u001aJ,\u0010\u001b\u001a\u00020\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u000f2\b\b\u0002\u0010\u001c\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u001dJ>\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u001e\u0010!\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\"0\u001f2\b\b\u0002\u0010#\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010$J(\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\'\u001a\u00020\u000f2\b\b\u0002\u0010(\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010)J:\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u00042\b\b\u0002\u0010-\u001a\u00020\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010.J(\u0010/\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\'\u001a\u00020\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010)R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00062"}, d2 = {"Lcom/tamtunnel/app/utils/PingHelper;", "", "()V", "TAG", "", "directClient", "Lokhttp3/OkHttpClient;", "getDirectClient", "()Lokhttp3/OkHttpClient;", "directClient$delegate", "Lkotlin/Lazy;", "gson", "Lcom/google/gson/Gson;", "proxyClients", "Ljava/util/concurrent/ConcurrentHashMap;", "", "fetchIpInfo", "Lcom/tamtunnel/app/utils/PingHelper$IpInfo;", "proxyPort", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPublicIp", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "httpPing", "", "url", "timeoutMs", "(Ljava/lang/String;ILjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "measureRealDelay", "samplesPerTarget", "(Ljava/lang/Integer;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pingAllConcurrent", "", "Lcom/tamtunnel/app/utils/PingHelper$PingResult;", "servers", "Lkotlin/Triple;", "concurrency", "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pingAverage", "host", "port", "count", "(Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "proxyTcpDelay", "proxyHost", "targetHost", "targetPort", "(Ljava/lang/String;ILjava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tcpPing", "IpInfo", "PingResult", "app_debug"})
public final class PingHelper {
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String TAG = "PingHelper";
    @org.jetbrains.annotations.NotNull
    private static final com.google.gson.Gson gson = null;
    @org.jetbrains.annotations.NotNull
    private static final kotlin.Lazy directClient$delegate = null;
    @org.jetbrains.annotations.NotNull
    private static final java.util.concurrent.ConcurrentHashMap<java.lang.Integer, okhttp3.OkHttpClient> proxyClients = null;
    @org.jetbrains.annotations.NotNull
    public static final com.tamtunnel.app.utils.PingHelper INSTANCE = null;
    
    private PingHelper() {
        super();
    }
    
    private final okhttp3.OkHttpClient getDirectClient() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object tcpPing(@org.jetbrains.annotations.NotNull
    java.lang.String host, int port, int timeoutMs, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object httpPing(@org.jetbrains.annotations.NotNull
    java.lang.String url, int timeoutMs, @org.jetbrains.annotations.Nullable
    java.lang.Integer proxyPort, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object measureRealDelay(@org.jetbrains.annotations.Nullable
    java.lang.Integer proxyPort, int timeoutMs, int samplesPerTarget, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object proxyTcpDelay(@org.jetbrains.annotations.NotNull
    java.lang.String proxyHost, int proxyPort, @org.jetbrains.annotations.NotNull
    java.lang.String targetHost, int targetPort, int timeoutMs, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object pingAverage(@org.jetbrains.annotations.NotNull
    java.lang.String host, int port, int count, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object pingAllConcurrent(@org.jetbrains.annotations.NotNull
    java.util.List<kotlin.Triple<java.lang.Long, java.lang.String, java.lang.Integer>> servers, int concurrency, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<com.tamtunnel.app.utils.PingHelper.PingResult>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object fetchPublicIp(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object fetchIpInfo(@org.jetbrains.annotations.Nullable
    java.lang.Integer proxyPort, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.tamtunnel.app.utils.PingHelper.IpInfo> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015"}, d2 = {"Lcom/tamtunnel/app/utils/PingHelper$IpInfo;", "", "query", "", "country", "city", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCity", "()Ljava/lang/String;", "getCountry", "getQuery", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class IpInfo {
        @org.jetbrains.annotations.Nullable
        private final java.lang.String query = null;
        @org.jetbrains.annotations.Nullable
        private final java.lang.String country = null;
        @org.jetbrains.annotations.Nullable
        private final java.lang.String city = null;
        
        public IpInfo(@org.jetbrains.annotations.Nullable
        java.lang.String query, @org.jetbrains.annotations.Nullable
        java.lang.String country, @org.jetbrains.annotations.Nullable
        java.lang.String city) {
            super();
        }
        
        @org.jetbrains.annotations.Nullable
        public final java.lang.String getQuery() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable
        public final java.lang.String getCountry() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable
        public final java.lang.String getCity() {
            return null;
        }
        
        public IpInfo() {
            super();
        }
        
        @org.jetbrains.annotations.Nullable
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.tamtunnel.app.utils.PingHelper.IpInfo copy(@org.jetbrains.annotations.Nullable
        java.lang.String query, @org.jetbrains.annotations.Nullable
        java.lang.String country, @org.jetbrains.annotations.Nullable
        java.lang.String city) {
            return null;
        }
        
        @java.lang.Override
        public boolean equals(@org.jetbrains.annotations.Nullable
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override
        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0013"}, d2 = {"Lcom/tamtunnel/app/utils/PingHelper$PingResult;", "", "serverId", "", "ping", "(JJ)V", "getPing", "()J", "getServerId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"})
    public static final class PingResult {
        private final long serverId = 0L;
        private final long ping = 0L;
        
        public PingResult(long serverId, long ping) {
            super();
        }
        
        public final long getServerId() {
            return 0L;
        }
        
        public final long getPing() {
            return 0L;
        }
        
        public final long component1() {
            return 0L;
        }
        
        public final long component2() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.tamtunnel.app.utils.PingHelper.PingResult copy(long serverId, long ping) {
            return null;
        }
        
        @java.lang.Override
        public boolean equals(@org.jetbrains.annotations.Nullable
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override
        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return null;
        }
    }
}