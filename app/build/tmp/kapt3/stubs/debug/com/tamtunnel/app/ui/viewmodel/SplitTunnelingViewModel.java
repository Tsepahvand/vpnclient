package com.tamtunnel.app.ui.viewmodel;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.tamtunnel.app.database.dao.AppRuleDao;
import com.tamtunnel.app.database.entity.AppRuleEntity;
import dagger.hilt.android.lifecycle.HiltViewModel;
import dagger.hilt.android.qualifiers.ApplicationContext;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\fJ\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\tR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R0\u0010\u0012\u001a$\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00140\u0014 \u0015*\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00140\u00140\f0\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f\u00a8\u0006 "}, d2 = {"Lcom/tamtunnel/app/ui/viewmodel/SplitTunnelingViewModel;", "Landroidx/lifecycle/ViewModel;", "context", "Landroid/content/Context;", "appRuleDao", "Lcom/tamtunnel/app/database/dao/AppRuleDao;", "(Landroid/content/Context;Lcom/tamtunnel/app/database/dao/AppRuleDao;)V", "_searchQuery", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "apps", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/tamtunnel/app/ui/viewmodel/AppInfo;", "getApps", "()Lkotlinx/coroutines/flow/StateFlow;", "bypassRules", "Lcom/tamtunnel/app/database/entity/AppRuleEntity;", "installedApps", "", "Landroid/content/pm/ApplicationInfo;", "kotlin.jvm.PlatformType", "searchQuery", "getSearchQuery", "getBypassPackages", "toggleApp", "", "packageName", "exclude", "", "updateSearchQuery", "query", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class SplitTunnelingViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull
    private final com.tamtunnel.app.database.dao.AppRuleDao appRuleDao = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _searchQuery = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> searchQuery = null;
    @org.jetbrains.annotations.NotNull
    private final java.util.List<android.content.pm.ApplicationInfo> installedApps = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.tamtunnel.app.database.entity.AppRuleEntity>> bypassRules = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.tamtunnel.app.ui.viewmodel.AppInfo>> apps = null;
    
    @javax.inject.Inject
    public SplitTunnelingViewModel(@dagger.hilt.android.qualifiers.ApplicationContext
    @org.jetbrains.annotations.NotNull
    android.content.Context context, @org.jetbrains.annotations.NotNull
    com.tamtunnel.app.database.dao.AppRuleDao appRuleDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getSearchQuery() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.tamtunnel.app.ui.viewmodel.AppInfo>> getApps() {
        return null;
    }
    
    public final void updateSearchQuery(@org.jetbrains.annotations.NotNull
    java.lang.String query) {
    }
    
    public final void toggleApp(@org.jetbrains.annotations.NotNull
    java.lang.String packageName, boolean exclude) {
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.util.List<java.lang.String> getBypassPackages() {
        return null;
    }
}