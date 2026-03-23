package com.tamtunnel.app.xray;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.tamtunnel.app.config.model.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00049:;<B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0092\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u0014\u001a\u00020\u0006H\u0002J\b\u0010\u0015\u001a\u00020\u0006H\u0002J\u0016\u0010\u0016\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0018\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\bH\u0002J\u0016\u0010 \u001a\u00020\u00062\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0018H\u0002J\u0010\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020%H\u0002J\u0018\u0010&\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\bH\u0002J\u0010\u0010\'\u001a\u00020\u00062\u0006\u0010$\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020\u00062\u0006\u0010$\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020\u00062\u0006\u0010$\u001a\u00020,H\u0002Jp\u0010-\u001a\u00020\b2\u0006\u0010$\u001a\u00020.2\b\b\u0002\u0010/\u001a\u00020\u001e2\b\b\u0002\u00100\u001a\u00020\u001e2\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u00020\b0\u00182\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\"0\u00182\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\b0\u00182\b\b\u0002\u00104\u001a\u0002052\b\b\u0002\u00106\u001a\u00020\u001b2\b\b\u0002\u00107\u001a\u000208R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006="}, d2 = {"Lcom/tamtunnel/app/xray/XrayConfigGenerator;", "", "gson", "Lcom/google/gson/Gson;", "(Lcom/google/gson/Gson;)V", "buildStreamSettings", "Lcom/google/gson/JsonObject;", "network", "", "security", "sni", "fingerprint", "publicKey", "shortId", "spiderX", "alpn", "path", "host", "serviceName", "mode", "createBlockOutbound", "createDirectOutbound", "createDns", "servers", "", "createFragmentOutbound", "settings", "Lcom/tamtunnel/app/xray/XrayConfigGenerator$FragmentSettings;", "createHttpInbound", "port", "", "listen", "createRouting", "rules", "Lcom/tamtunnel/app/xray/XrayConfigGenerator$RoutingRule;", "createShadowsocksOutbound", "config", "Lcom/tamtunnel/app/config/model/ShadowsocksConfig;", "createSocksInbound", "createTrojanOutbound", "Lcom/tamtunnel/app/config/model/TrojanConfig;", "createVLessOutbound", "Lcom/tamtunnel/app/config/model/VLessConfig;", "createVMessOutbound", "Lcom/tamtunnel/app/config/model/VMessConfig;", "generate", "Lcom/tamtunnel/app/config/model/ProxyConfig;", "localSocksPort", "localHttpPort", "dnsServers", "routingRules", "bypassApps", "muxSettings", "Lcom/tamtunnel/app/xray/XrayConfigGenerator$MuxSettings;", "fragmentSettings", "enableLocalSharing", "", "FragmentSettings", "MuxSettings", "RoutingRule", "RoutingRuleType", "app_debug"})
public final class XrayConfigGenerator {
    @org.jetbrains.annotations.NotNull
    private final com.google.gson.Gson gson = null;
    
    public XrayConfigGenerator(@org.jetbrains.annotations.NotNull
    com.google.gson.Gson gson) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String generate(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.config.model.ProxyConfig config, int localSocksPort, int localHttpPort, @org.jetbrains.annotations.NotNull
    java.util.List<java.lang.String> dnsServers, @org.jetbrains.annotations.NotNull
    java.util.List<com.tamtunnel.app.xray.XrayConfigGenerator.RoutingRule> routingRules, @org.jetbrains.annotations.NotNull
    java.util.List<java.lang.String> bypassApps, @org.jetbrains.annotations.NotNull
    com.tamtunnel.app.xray.XrayConfigGenerator.MuxSettings muxSettings, @org.jetbrains.annotations.NotNull
    com.tamtunnel.app.xray.XrayConfigGenerator.FragmentSettings fragmentSettings, boolean enableLocalSharing) {
        return null;
    }
    
    private final com.google.gson.JsonObject createVLessOutbound(com.tamtunnel.app.config.model.VLessConfig config) {
        return null;
    }
    
    private final com.google.gson.JsonObject createVMessOutbound(com.tamtunnel.app.config.model.VMessConfig config) {
        return null;
    }
    
    private final com.google.gson.JsonObject createTrojanOutbound(com.tamtunnel.app.config.model.TrojanConfig config) {
        return null;
    }
    
    private final com.google.gson.JsonObject createShadowsocksOutbound(com.tamtunnel.app.config.model.ShadowsocksConfig config) {
        return null;
    }
    
    private final com.google.gson.JsonObject buildStreamSettings(java.lang.String network, java.lang.String security, java.lang.String sni, java.lang.String fingerprint, java.lang.String publicKey, java.lang.String shortId, java.lang.String spiderX, java.lang.String alpn, java.lang.String path, java.lang.String host, java.lang.String serviceName, java.lang.String mode) {
        return null;
    }
    
    private final com.google.gson.JsonObject createSocksInbound(int port, java.lang.String listen) {
        return null;
    }
    
    private final com.google.gson.JsonObject createHttpInbound(int port, java.lang.String listen) {
        return null;
    }
    
    private final com.google.gson.JsonObject createDirectOutbound() {
        return null;
    }
    
    private final com.google.gson.JsonObject createBlockOutbound() {
        return null;
    }
    
    private final com.google.gson.JsonObject createFragmentOutbound(com.tamtunnel.app.xray.XrayConfigGenerator.FragmentSettings settings) {
        return null;
    }
    
    private final com.google.gson.JsonObject createRouting(java.util.List<com.tamtunnel.app.xray.XrayConfigGenerator.RoutingRule> rules) {
        return null;
    }
    
    private final com.google.gson.JsonObject createDns(java.util.List<java.lang.String> servers) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f\u00a8\u0006\u0019"}, d2 = {"Lcom/tamtunnel/app/xray/XrayConfigGenerator$FragmentSettings;", "", "enabled", "", "packets", "", "length", "interval", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEnabled", "()Z", "getInterval", "()Ljava/lang/String;", "getLength", "getPackets", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
    public static final class FragmentSettings {
        private final boolean enabled = false;
        @org.jetbrains.annotations.NotNull
        private final java.lang.String packets = null;
        @org.jetbrains.annotations.NotNull
        private final java.lang.String length = null;
        @org.jetbrains.annotations.NotNull
        private final java.lang.String interval = null;
        
        public FragmentSettings(boolean enabled, @org.jetbrains.annotations.NotNull
        java.lang.String packets, @org.jetbrains.annotations.NotNull
        java.lang.String length, @org.jetbrains.annotations.NotNull
        java.lang.String interval) {
            super();
        }
        
        public final boolean getEnabled() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getPackets() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getLength() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getInterval() {
            return null;
        }
        
        public FragmentSettings() {
            super();
        }
        
        public final boolean component1() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.tamtunnel.app.xray.XrayConfigGenerator.FragmentSettings copy(boolean enabled, @org.jetbrains.annotations.NotNull
        java.lang.String packets, @org.jetbrains.annotations.NotNull
        java.lang.String length, @org.jetbrains.annotations.NotNull
        java.lang.String interval) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013"}, d2 = {"Lcom/tamtunnel/app/xray/XrayConfigGenerator$MuxSettings;", "", "enabled", "", "concurrency", "", "(ZI)V", "getConcurrency", "()I", "getEnabled", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "app_debug"})
    public static final class MuxSettings {
        private final boolean enabled = false;
        private final int concurrency = 0;
        
        public MuxSettings(boolean enabled, int concurrency) {
            super();
        }
        
        public final boolean getEnabled() {
            return false;
        }
        
        public final int getConcurrency() {
            return 0;
        }
        
        public MuxSettings() {
            super();
        }
        
        public final boolean component1() {
            return false;
        }
        
        public final int component2() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.tamtunnel.app.xray.XrayConfigGenerator.MuxSettings copy(boolean enabled, int concurrency) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J\'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0017"}, d2 = {"Lcom/tamtunnel/app/xray/XrayConfigGenerator$RoutingRule;", "", "type", "Lcom/tamtunnel/app/xray/XrayConfigGenerator$RoutingRuleType;", "value", "", "outbound", "(Lcom/tamtunnel/app/xray/XrayConfigGenerator$RoutingRuleType;Ljava/lang/String;Ljava/lang/String;)V", "getOutbound", "()Ljava/lang/String;", "getType", "()Lcom/tamtunnel/app/xray/XrayConfigGenerator$RoutingRuleType;", "getValue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class RoutingRule {
        @org.jetbrains.annotations.NotNull
        private final com.tamtunnel.app.xray.XrayConfigGenerator.RoutingRuleType type = null;
        @org.jetbrains.annotations.NotNull
        private final java.lang.String value = null;
        @org.jetbrains.annotations.NotNull
        private final java.lang.String outbound = null;
        
        public RoutingRule(@org.jetbrains.annotations.NotNull
        com.tamtunnel.app.xray.XrayConfigGenerator.RoutingRuleType type, @org.jetbrains.annotations.NotNull
        java.lang.String value, @org.jetbrains.annotations.NotNull
        java.lang.String outbound) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.tamtunnel.app.xray.XrayConfigGenerator.RoutingRuleType getType() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getValue() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getOutbound() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.tamtunnel.app.xray.XrayConfigGenerator.RoutingRuleType component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.tamtunnel.app.xray.XrayConfigGenerator.RoutingRule copy(@org.jetbrains.annotations.NotNull
        com.tamtunnel.app.xray.XrayConfigGenerator.RoutingRuleType type, @org.jetbrains.annotations.NotNull
        java.lang.String value, @org.jetbrains.annotations.NotNull
        java.lang.String outbound) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tamtunnel/app/xray/XrayConfigGenerator$RoutingRuleType;", "", "(Ljava/lang/String;I)V", "DOMAIN", "GEOIP", "app_debug"})
    public static enum RoutingRuleType {
        /*public static final*/ DOMAIN /* = new DOMAIN() */,
        /*public static final*/ GEOIP /* = new GEOIP() */;
        
        RoutingRuleType() {
        }
        
        @org.jetbrains.annotations.NotNull
        public static kotlin.enums.EnumEntries<com.tamtunnel.app.xray.XrayConfigGenerator.RoutingRuleType> getEntries() {
            return null;
        }
    }
}