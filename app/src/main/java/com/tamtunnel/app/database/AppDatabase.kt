package com.tamtunnel.app.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.tamtunnel.app.database.dao.AppRuleDao
import com.tamtunnel.app.database.dao.ServerDao
import com.tamtunnel.app.database.dao.SubscriptionDao
import com.tamtunnel.app.database.entity.AppRuleEntity
import com.tamtunnel.app.database.entity.ServerEntity
import com.tamtunnel.app.database.entity.SubscriptionEntity

@Database(
    entities = [
        ServerEntity::class,
        SubscriptionEntity::class,
        AppRuleEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun serverDao(): ServerDao
    abstract fun subscriptionDao(): SubscriptionDao
    abstract fun appRuleDao(): AppRuleDao
}
