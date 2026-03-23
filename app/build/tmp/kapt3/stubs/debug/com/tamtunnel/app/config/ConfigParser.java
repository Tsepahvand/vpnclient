package com.tamtunnel.app.config;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.tamtunnel.app.config.model.*;
import java.net.URLDecoder;
import java.util.Base64;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\bJ\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000e2\u0006\u0010\u000f\u001a\u00020\bH\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\bH\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\f\u001a\u00020\bH\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\f\u001a\u00020\bH\u0002J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\f\u001a\u00020\bH\u0002J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001f\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Lcom/tamtunnel/app/config/ConfigParser;", "", "gson", "Lcom/google/gson/Gson;", "(Lcom/google/gson/Gson;)V", "decodeBase64Flexible", "", "value", "", "padBase64", "parse", "Lcom/tamtunnel/app/config/model/ProxyConfig;", "link", "parseParams", "", "query", "parseShadowsocks", "Lcom/tamtunnel/app/config/model/ShadowsocksConfig;", "parseShadowsocksFromJson", "obj", "Lcom/google/gson/JsonObject;", "parseTrojan", "Lcom/tamtunnel/app/config/model/TrojanConfig;", "parseTrojanFromJson", "parseVLess", "Lcom/tamtunnel/app/config/model/VLessConfig;", "parseVLessFromJson", "parseVMess", "Lcom/tamtunnel/app/config/model/VMessConfig;", "parseVMessFromJson", "tryParseJson", "json", "app_debug"})
public final class ConfigParser {
    @org.jetbrains.annotations.NotNull
    private final com.google.gson.Gson gson = null;
    
    public ConfigParser(@org.jetbrains.annotations.NotNull
    com.google.gson.Gson gson) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable
    public final com.tamtunnel.app.config.model.ProxyConfig parse(@org.jetbrains.annotations.NotNull
    java.lang.String link) {
        return null;
    }
    
    private final com.tamtunnel.app.config.model.VLessConfig parseVLess(java.lang.String link) {
        return null;
    }
    
    private final com.tamtunnel.app.config.model.VMessConfig parseVMess(java.lang.String link) {
        return null;
    }
    
    private final com.tamtunnel.app.config.model.TrojanConfig parseTrojan(java.lang.String link) {
        return null;
    }
    
    private final com.tamtunnel.app.config.model.ShadowsocksConfig parseShadowsocks(java.lang.String link) {
        return null;
    }
    
    private final com.tamtunnel.app.config.model.ProxyConfig tryParseJson(java.lang.String json) {
        return null;
    }
    
    private final com.tamtunnel.app.config.model.VLessConfig parseVLessFromJson(com.google.gson.JsonObject obj) {
        return null;
    }
    
    private final com.tamtunnel.app.config.model.VMessConfig parseVMessFromJson(com.google.gson.JsonObject obj) {
        return null;
    }
    
    private final com.tamtunnel.app.config.model.TrojanConfig parseTrojanFromJson(com.google.gson.JsonObject obj) {
        return null;
    }
    
    private final com.tamtunnel.app.config.model.ShadowsocksConfig parseShadowsocksFromJson(com.google.gson.JsonObject obj) {
        return null;
    }
    
    private final java.util.Map<java.lang.String, java.lang.String> parseParams(java.lang.String query) {
        return null;
    }
    
    private final byte[] decodeBase64Flexible(java.lang.String value) {
        return null;
    }
    
    private final java.lang.String padBase64(java.lang.String value) {
        return null;
    }
}