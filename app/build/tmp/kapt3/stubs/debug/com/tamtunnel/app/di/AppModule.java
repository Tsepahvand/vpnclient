package com.tamtunnel.app.di;

import android.content.Context;
import androidx.room.Room;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.tamtunnel.app.config.ConfigParser;
import com.tamtunnel.app.config.ConfigSerializer;
import com.tamtunnel.app.database.AppDatabase;
import com.tamtunnel.app.subscription.SubscriptionParser;
import com.tamtunnel.app.utils.LogBuffer;
import com.tamtunnel.app.xray.XrayConfigGenerator;
import com.tamtunnel.app.xray.XrayProcessManager;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Singleton;

@dagger.Module
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0012\u0010\r\u001a\u00020\u00062\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0007J\b\u0010\u0010\u001a\u00020\nH\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\nH\u0007J\u001a\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007\u00a8\u0006\u001e"}, d2 = {"Lcom/tamtunnel/app/di/AppModule;", "", "()V", "provideAppRuleDao", "Lcom/tamtunnel/app/database/dao/AppRuleDao;", "db", "Lcom/tamtunnel/app/database/AppDatabase;", "provideConfigParser", "Lcom/tamtunnel/app/config/ConfigParser;", "gson", "Lcom/google/gson/Gson;", "provideConfigSerializer", "Lcom/tamtunnel/app/config/ConfigSerializer;", "provideDatabase", "context", "Landroid/content/Context;", "provideGson", "provideServerDao", "Lcom/tamtunnel/app/database/dao/ServerDao;", "provideSubscriptionDao", "Lcom/tamtunnel/app/database/dao/SubscriptionDao;", "provideSubscriptionParser", "Lcom/tamtunnel/app/subscription/SubscriptionParser;", "configParser", "provideXrayConfigGenerator", "Lcom/tamtunnel/app/xray/XrayConfigGenerator;", "provideXrayProcessManager", "Lcom/tamtunnel/app/xray/XrayProcessManager;", "logBuffer", "Lcom/tamtunnel/app/utils/LogBuffer;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class AppModule {
    @org.jetbrains.annotations.NotNull
    public static final com.tamtunnel.app.di.AppModule INSTANCE = null;
    
    private AppModule() {
        super();
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.google.gson.Gson provideGson() {
        return null;
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.tamtunnel.app.database.AppDatabase provideDatabase(@dagger.hilt.android.qualifiers.ApplicationContext
    @org.jetbrains.annotations.NotNull
    android.content.Context context) {
        return null;
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.tamtunnel.app.database.dao.ServerDao provideServerDao(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.database.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.tamtunnel.app.database.dao.SubscriptionDao provideSubscriptionDao(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.database.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.tamtunnel.app.database.dao.AppRuleDao provideAppRuleDao(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.database.AppDatabase db) {
        return null;
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.tamtunnel.app.config.ConfigParser provideConfigParser(@org.jetbrains.annotations.NotNull
    com.google.gson.Gson gson) {
        return null;
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.tamtunnel.app.config.ConfigSerializer provideConfigSerializer(@org.jetbrains.annotations.NotNull
    com.google.gson.Gson gson) {
        return null;
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.tamtunnel.app.subscription.SubscriptionParser provideSubscriptionParser(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.config.ConfigParser configParser, @org.jetbrains.annotations.NotNull
    com.google.gson.Gson gson) {
        return null;
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.tamtunnel.app.xray.XrayConfigGenerator provideXrayConfigGenerator(@org.jetbrains.annotations.NotNull
    com.google.gson.Gson gson) {
        return null;
    }
    
    @dagger.Provides
    @javax.inject.Singleton
    @org.jetbrains.annotations.NotNull
    public final com.tamtunnel.app.xray.XrayProcessManager provideXrayProcessManager(@dagger.hilt.android.qualifiers.ApplicationContext
    @org.jetbrains.annotations.NotNull
    android.content.Context context, @org.jetbrains.annotations.NotNull
    com.tamtunnel.app.utils.LogBuffer logBuffer) {
        return null;
    }
}