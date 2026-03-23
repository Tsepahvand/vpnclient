package com.tamtunnel.app.repository;

import com.tamtunnel.app.config.ConfigSerializer;
import com.tamtunnel.app.config.model.*;
import com.tamtunnel.app.database.dao.ServerDao;
import com.tamtunnel.app.database.entity.ServerEntity;
import com.tamtunnel.app.utils.PreferencesManager;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ.\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010J.\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00142\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0017\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0018J\u0012\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00140\u001bJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u001cJ\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001bJ\u0018\u0010 \u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0017\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0018J\u001a\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00140\u001b2\u0006\u0010\r\u001a\u00020\nJ\u0010\u0010\"\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0016\u0010#\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u0018J\u000e\u0010$\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\u001e\u0010%\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010&\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\'J\u0016\u0010(\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010)R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006*"}, d2 = {"Lcom/tamtunnel/app/repository/ServerRepository;", "", "serverDao", "Lcom/tamtunnel/app/database/dao/ServerDao;", "preferencesManager", "Lcom/tamtunnel/app/utils/PreferencesManager;", "configSerializer", "Lcom/tamtunnel/app/config/ConfigSerializer;", "(Lcom/tamtunnel/app/database/dao/ServerDao;Lcom/tamtunnel/app/utils/PreferencesManager;Lcom/tamtunnel/app/config/ConfigSerializer;)V", "addServer", "", "config", "Lcom/tamtunnel/app/config/model/ProxyConfig;", "subscriptionId", "groupName", "", "(Lcom/tamtunnel/app/config/model/ProxyConfig;Ljava/lang/Long;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addServers", "", "configs", "", "(Ljava/util/List;JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteServer", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "duplicateServer", "getAllServers", "Lkotlinx/coroutines/flow/Flow;", "Lcom/tamtunnel/app/database/entity/ServerEntity;", "getConfigFromEntity", "entity", "getSelectedServer", "getServerById", "getServersBySubscription", "protocolName", "selectServer", "serializeConfig", "updatePing", "ping", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateServer", "(Lcom/tamtunnel/app/database/entity/ServerEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ServerRepository {
    @org.jetbrains.annotations.NotNull
    private final com.tamtunnel.app.database.dao.ServerDao serverDao = null;
    @org.jetbrains.annotations.NotNull
    private final com.tamtunnel.app.utils.PreferencesManager preferencesManager = null;
    @org.jetbrains.annotations.NotNull
    private final com.tamtunnel.app.config.ConfigSerializer configSerializer = null;
    
    @javax.inject.Inject
    public ServerRepository(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.database.dao.ServerDao serverDao, @org.jetbrains.annotations.NotNull
    com.tamtunnel.app.utils.PreferencesManager preferencesManager, @org.jetbrains.annotations.NotNull
    com.tamtunnel.app.config.ConfigSerializer configSerializer) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.tamtunnel.app.database.entity.ServerEntity>> getAllServers() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<com.tamtunnel.app.database.entity.ServerEntity> getSelectedServer() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.tamtunnel.app.database.entity.ServerEntity>> getServersBySubscription(long subscriptionId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object addServer(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.config.model.ProxyConfig config, @org.jetbrains.annotations.Nullable
    java.lang.Long subscriptionId, @org.jetbrains.annotations.Nullable
    java.lang.String groupName, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object addServers(@org.jetbrains.annotations.NotNull
    java.util.List<? extends com.tamtunnel.app.config.model.ProxyConfig> configs, long subscriptionId, @org.jetbrains.annotations.Nullable
    java.lang.String groupName, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object updateServer(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.database.entity.ServerEntity entity, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object updatePing(long id, long ping, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object deleteServer(long id, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object selectServer(long id, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getServerById(long id, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.tamtunnel.app.database.entity.ServerEntity> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object duplicateServer(long id, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final com.tamtunnel.app.config.model.ProxyConfig getConfigFromEntity(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.database.entity.ServerEntity entity) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String serializeConfig(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.config.model.ProxyConfig config) {
        return null;
    }
    
    private final java.lang.String protocolName(com.tamtunnel.app.config.model.ProxyConfig config) {
        return null;
    }
}