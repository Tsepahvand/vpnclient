package com.tamtunnel.app.config;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.tamtunnel.app.config.model.*;

/**
 * Serializes and deserializes ProxyConfig to/from JSON for storage.
 * Uses type field for proper polymorphic deserialization.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/tamtunnel/app/config/ConfigSerializer;", "", "gson", "Lcom/google/gson/Gson;", "(Lcom/google/gson/Gson;)V", "fromJson", "Lcom/tamtunnel/app/config/model/ProxyConfig;", "json", "", "inferType", "obj", "Lcom/google/gson/JsonObject;", "toJson", "config", "app_debug"})
public final class ConfigSerializer {
    @org.jetbrains.annotations.NotNull
    private final com.google.gson.Gson gson = null;
    
    public ConfigSerializer(@org.jetbrains.annotations.NotNull
    com.google.gson.Gson gson) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String toJson(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.config.model.ProxyConfig config) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final com.tamtunnel.app.config.model.ProxyConfig fromJson(@org.jetbrains.annotations.NotNull
    java.lang.String json) {
        return null;
    }
    
    private final java.lang.String inferType(com.google.gson.JsonObject obj) {
        return null;
    }
}