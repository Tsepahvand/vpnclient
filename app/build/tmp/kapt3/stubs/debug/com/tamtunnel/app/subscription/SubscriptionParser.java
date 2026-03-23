package com.tamtunnel.app.subscription;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.tamtunnel.app.config.ConfigParser;
import com.tamtunnel.app.config.model.ProxyConfig;
import java.net.URL;
import java.util.Base64;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001fB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\nJ\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0002J \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\fJ\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\r\u001a\u00020\nH\u0002J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\r\u001a\u00020\nH\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\r\u001a\u00020\nH\u0002J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\r\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Lcom/tamtunnel/app/subscription/SubscriptionParser;", "", "configParser", "Lcom/tamtunnel/app/config/ConfigParser;", "gson", "Lcom/google/gson/Gson;", "(Lcom/tamtunnel/app/config/ConfigParser;Lcom/google/gson/Gson;)V", "decodeBase64Flexible", "", "value", "", "detectFormat", "Lcom/tamtunnel/app/subscription/SubscriptionParser$SubscriptionFormat;", "content", "fetchAndParse", "", "Lcom/tamtunnel/app/config/model/ProxyConfig;", "url", "padBase64", "parse", "format", "parseBase64", "parseClash", "parseClashSS", "proxy", "Lcom/google/gson/JsonObject;", "parseClashTrojan", "parseClashVLess", "parseClashVMess", "parseJson", "parseSingBox", "SubscriptionFormat", "app_debug"})
public final class SubscriptionParser {
    @org.jetbrains.annotations.NotNull
    private final com.tamtunnel.app.config.ConfigParser configParser = null;
    @org.jetbrains.annotations.NotNull
    private final com.google.gson.Gson gson = null;
    
    public SubscriptionParser(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.config.ConfigParser configParser, @org.jetbrains.annotations.NotNull
    com.google.gson.Gson gson) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.tamtunnel.app.subscription.SubscriptionParser.SubscriptionFormat detectFormat(@org.jetbrains.annotations.NotNull
    java.lang.String content) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.util.List<com.tamtunnel.app.config.model.ProxyConfig> parse(@org.jetbrains.annotations.NotNull
    java.lang.String content, @org.jetbrains.annotations.Nullable
    com.tamtunnel.app.subscription.SubscriptionParser.SubscriptionFormat format) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.util.List<com.tamtunnel.app.config.model.ProxyConfig> fetchAndParse(@org.jetbrains.annotations.NotNull
    java.lang.String url) {
        return null;
    }
    
    private final java.util.List<com.tamtunnel.app.config.model.ProxyConfig> parseBase64(java.lang.String content) {
        return null;
    }
    
    private final java.util.List<com.tamtunnel.app.config.model.ProxyConfig> parseJson(java.lang.String content) {
        return null;
    }
    
    private final java.util.List<com.tamtunnel.app.config.model.ProxyConfig> parseClash(java.lang.String content) {
        return null;
    }
    
    private final com.tamtunnel.app.config.model.ProxyConfig parseClashVMess(com.google.gson.JsonObject proxy) {
        return null;
    }
    
    private final com.tamtunnel.app.config.model.ProxyConfig parseClashVLess(com.google.gson.JsonObject proxy) {
        return null;
    }
    
    private final com.tamtunnel.app.config.model.ProxyConfig parseClashTrojan(com.google.gson.JsonObject proxy) {
        return null;
    }
    
    private final com.tamtunnel.app.config.model.ProxyConfig parseClashSS(com.google.gson.JsonObject proxy) {
        return null;
    }
    
    private final java.util.List<com.tamtunnel.app.config.model.ProxyConfig> parseSingBox(java.lang.String content) {
        return null;
    }
    
    private final byte[] decodeBase64Flexible(java.lang.String value) {
        return null;
    }
    
    private final java.lang.String padBase64(java.lang.String value) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tamtunnel/app/subscription/SubscriptionParser$SubscriptionFormat;", "", "()V", "Base64", "Clash", "Json", "SingBox", "Lcom/tamtunnel/app/subscription/SubscriptionParser$SubscriptionFormat$Base64;", "Lcom/tamtunnel/app/subscription/SubscriptionParser$SubscriptionFormat$Clash;", "Lcom/tamtunnel/app/subscription/SubscriptionParser$SubscriptionFormat$Json;", "Lcom/tamtunnel/app/subscription/SubscriptionParser$SubscriptionFormat$SingBox;", "app_debug"})
    public static abstract class SubscriptionFormat {
        
        private SubscriptionFormat() {
            super();
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tamtunnel/app/subscription/SubscriptionParser$SubscriptionFormat$Base64;", "Lcom/tamtunnel/app/subscription/SubscriptionParser$SubscriptionFormat;", "()V", "app_debug"})
        public static final class Base64 extends com.tamtunnel.app.subscription.SubscriptionParser.SubscriptionFormat {
            @org.jetbrains.annotations.NotNull
            public static final com.tamtunnel.app.subscription.SubscriptionParser.SubscriptionFormat.Base64 INSTANCE = null;
            
            private Base64() {
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tamtunnel/app/subscription/SubscriptionParser$SubscriptionFormat$Clash;", "Lcom/tamtunnel/app/subscription/SubscriptionParser$SubscriptionFormat;", "()V", "app_debug"})
        public static final class Clash extends com.tamtunnel.app.subscription.SubscriptionParser.SubscriptionFormat {
            @org.jetbrains.annotations.NotNull
            public static final com.tamtunnel.app.subscription.SubscriptionParser.SubscriptionFormat.Clash INSTANCE = null;
            
            private Clash() {
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tamtunnel/app/subscription/SubscriptionParser$SubscriptionFormat$Json;", "Lcom/tamtunnel/app/subscription/SubscriptionParser$SubscriptionFormat;", "()V", "app_debug"})
        public static final class Json extends com.tamtunnel.app.subscription.SubscriptionParser.SubscriptionFormat {
            @org.jetbrains.annotations.NotNull
            public static final com.tamtunnel.app.subscription.SubscriptionParser.SubscriptionFormat.Json INSTANCE = null;
            
            private Json() {
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tamtunnel/app/subscription/SubscriptionParser$SubscriptionFormat$SingBox;", "Lcom/tamtunnel/app/subscription/SubscriptionParser$SubscriptionFormat;", "()V", "app_debug"})
        public static final class SingBox extends com.tamtunnel.app.subscription.SubscriptionParser.SubscriptionFormat {
            @org.jetbrains.annotations.NotNull
            public static final com.tamtunnel.app.subscription.SubscriptionParser.SubscriptionFormat.SingBox INSTANCE = null;
            
            private SingBox() {
            }
        }
    }
}