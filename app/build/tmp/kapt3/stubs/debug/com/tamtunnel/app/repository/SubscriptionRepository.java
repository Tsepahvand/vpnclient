package com.tamtunnel.app.repository;

import com.tamtunnel.app.config.model.ProxyConfig;
import com.tamtunnel.app.database.dao.ServerDao;
import com.tamtunnel.app.database.dao.SubscriptionDao;
import com.tamtunnel.app.config.ConfigSerializer;
import com.tamtunnel.app.database.entity.ServerEntity;
import com.tamtunnel.app.database.entity.SubscriptionEntity;
import com.tamtunnel.app.subscription.SubscriptionParser;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;

@javax.inject.Singleton
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ(\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0015J*\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00172\u0006\u0010\u001a\u001a\u00020\fH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001b\u0010\u0015J\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00180\u001dJ\u0016\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001eH\u0086@\u00a2\u0006\u0002\u0010!R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\""}, d2 = {"Lcom/tamtunnel/app/repository/SubscriptionRepository;", "", "subscriptionDao", "Lcom/tamtunnel/app/database/dao/SubscriptionDao;", "serverDao", "Lcom/tamtunnel/app/database/dao/ServerDao;", "subscriptionParser", "Lcom/tamtunnel/app/subscription/SubscriptionParser;", "configSerializer", "Lcom/tamtunnel/app/config/ConfigSerializer;", "(Lcom/tamtunnel/app/database/dao/SubscriptionDao;Lcom/tamtunnel/app/database/dao/ServerDao;Lcom/tamtunnel/app/subscription/SubscriptionParser;Lcom/tamtunnel/app/config/ConfigSerializer;)V", "addSubscription", "", "name", "", "url", "type", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSubscription", "", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchAndUpdateSubscription", "Lkotlin/Result;", "", "Lcom/tamtunnel/app/config/model/ProxyConfig;", "subscriptionId", "fetchAndUpdateSubscription-gIAlu-s", "getAllSubscriptions", "Lkotlinx/coroutines/flow/Flow;", "Lcom/tamtunnel/app/database/entity/SubscriptionEntity;", "updateSubscription", "subscription", "(Lcom/tamtunnel/app/database/entity/SubscriptionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class SubscriptionRepository {
    @org.jetbrains.annotations.NotNull
    private final com.tamtunnel.app.database.dao.SubscriptionDao subscriptionDao = null;
    @org.jetbrains.annotations.NotNull
    private final com.tamtunnel.app.database.dao.ServerDao serverDao = null;
    @org.jetbrains.annotations.NotNull
    private final com.tamtunnel.app.subscription.SubscriptionParser subscriptionParser = null;
    @org.jetbrains.annotations.NotNull
    private final com.tamtunnel.app.config.ConfigSerializer configSerializer = null;
    
    @javax.inject.Inject
    public SubscriptionRepository(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.database.dao.SubscriptionDao subscriptionDao, @org.jetbrains.annotations.NotNull
    com.tamtunnel.app.database.dao.ServerDao serverDao, @org.jetbrains.annotations.NotNull
    com.tamtunnel.app.subscription.SubscriptionParser subscriptionParser, @org.jetbrains.annotations.NotNull
    com.tamtunnel.app.config.ConfigSerializer configSerializer) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.tamtunnel.app.database.entity.SubscriptionEntity>> getAllSubscriptions() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object addSubscription(@org.jetbrains.annotations.NotNull
    java.lang.String name, @org.jetbrains.annotations.NotNull
    java.lang.String url, @org.jetbrains.annotations.NotNull
    java.lang.String type, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object updateSubscription(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.database.entity.SubscriptionEntity subscription, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object deleteSubscription(long id, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}