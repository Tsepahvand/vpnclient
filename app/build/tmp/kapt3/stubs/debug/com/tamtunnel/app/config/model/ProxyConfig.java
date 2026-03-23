package com.tamtunnel.app.config.model;

import com.google.gson.annotations.SerializedName;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\u0006\u0082\u0001\u0004\r\u000e\u000f\u0010\u00a8\u0006\u0011"}, d2 = {"Lcom/tamtunnel/app/config/model/ProxyConfig;", "", "()V", "address", "", "getAddress", "()Ljava/lang/String;", "port", "", "getPort", "()I", "remark", "getRemark", "Lcom/tamtunnel/app/config/model/ShadowsocksConfig;", "Lcom/tamtunnel/app/config/model/TrojanConfig;", "Lcom/tamtunnel/app/config/model/VLessConfig;", "Lcom/tamtunnel/app/config/model/VMessConfig;", "app_debug"})
public abstract class ProxyConfig {
    
    private ProxyConfig() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public abstract java.lang.String getAddress();
    
    public abstract int getPort();
    
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.String getRemark();
}