package com.tamtunnel.app.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.tamtunnel.app.database.dao.AppRuleDao;
import com.tamtunnel.app.database.dao.ServerDao;
import com.tamtunnel.app.database.dao.SubscriptionDao;
import com.tamtunnel.app.database.entity.AppRuleEntity;
import com.tamtunnel.app.database.entity.ServerEntity;
import com.tamtunnel.app.database.entity.SubscriptionEntity;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&\u00a8\u0006\t"}, d2 = {"Lcom/tamtunnel/app/database/AppDatabase;", "Landroidx/room/RoomDatabase;", "()V", "appRuleDao", "Lcom/tamtunnel/app/database/dao/AppRuleDao;", "serverDao", "Lcom/tamtunnel/app/database/dao/ServerDao;", "subscriptionDao", "Lcom/tamtunnel/app/database/dao/SubscriptionDao;", "app_debug"})
@androidx.room.Database(entities = {com.tamtunnel.app.database.entity.ServerEntity.class, com.tamtunnel.app.database.entity.SubscriptionEntity.class, com.tamtunnel.app.database.entity.AppRuleEntity.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    
    public AppDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public abstract com.tamtunnel.app.database.dao.ServerDao serverDao();
    
    @org.jetbrains.annotations.NotNull
    public abstract com.tamtunnel.app.database.dao.SubscriptionDao subscriptionDao();
    
    @org.jetbrains.annotations.NotNull
    public abstract com.tamtunnel.app.database.dao.AppRuleDao appRuleDao();
}