package com.tamtunnel.app.di

import android.content.Context
import androidx.room.Room
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.tamtunnel.app.config.ConfigParser
import com.tamtunnel.app.config.ConfigSerializer
import com.tamtunnel.app.database.AppDatabase
import com.tamtunnel.app.subscription.SubscriptionParser
import com.tamtunnel.app.utils.LogBuffer
import com.tamtunnel.app.xray.XrayConfigGenerator
import com.tamtunnel.app.xray.XrayProcessManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides @Singleton
    fun provideGson(): Gson = GsonBuilder().create()

    @Provides @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "tamtunnel_db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides @Singleton fun provideServerDao(db: AppDatabase) = db.serverDao()
    @Provides @Singleton fun provideSubscriptionDao(db: AppDatabase) = db.subscriptionDao()
    @Provides @Singleton fun provideAppRuleDao(db: AppDatabase) = db.appRuleDao()

    @Provides @Singleton
    fun provideConfigParser(gson: Gson): ConfigParser = ConfigParser(gson)

    @Provides @Singleton
    fun provideConfigSerializer(gson: Gson): ConfigSerializer = ConfigSerializer(gson)

    @Provides @Singleton
    fun provideSubscriptionParser(configParser: ConfigParser, gson: Gson): SubscriptionParser =
        SubscriptionParser(configParser, gson)

    @Provides @Singleton
    fun provideXrayConfigGenerator(gson: Gson): XrayConfigGenerator = XrayConfigGenerator(gson)

    @Provides @Singleton
    fun provideXrayProcessManager(
        @ApplicationContext context: Context,
        logBuffer: LogBuffer
    ): XrayProcessManager = XrayProcessManager(context, logBuffer)
}
