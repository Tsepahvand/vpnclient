package com.tamtunnel.app.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import com.tamtunnel.app.config.ConfigParser;
import com.tamtunnel.app.config.ConfigValidator;
import com.tamtunnel.app.database.entity.ServerEntity;
import com.tamtunnel.app.repository.ServerRepository;
import com.tamtunnel.app.utils.PingHelper;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.SharingStarted;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0016J\u000e\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\tJ\u000e\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\tJ\u000e\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\tJ\u000e\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\tJ\u0006\u0010%\u001a\u00020\u0019J\u000e\u0010&\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0016J\u000e\u0010\'\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0016R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010\u00a8\u0006("}, d2 = {"Lcom/tamtunnel/app/ui/viewmodel/ServersViewModel;", "Landroidx/lifecycle/ViewModel;", "serverRepository", "Lcom/tamtunnel/app/repository/ServerRepository;", "configParser", "Lcom/tamtunnel/app/config/ConfigParser;", "(Lcom/tamtunnel/app/repository/ServerRepository;Lcom/tamtunnel/app/config/ConfigParser;)V", "_importError", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_importSuccess", "", "_isPinging", "importError", "Lkotlinx/coroutines/flow/StateFlow;", "getImportError", "()Lkotlinx/coroutines/flow/StateFlow;", "importSuccess", "getImportSuccess", "isPinging", "servers", "", "Lcom/tamtunnel/app/database/entity/ServerEntity;", "getServers", "clearImportError", "", "clearImportSuccess", "deleteServer", "server", "importFromFile", "content", "importFromQr", "result", "importFromText", "text", "importFromUrl", "url", "pingAll", "pingServer", "selectServer", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class ServersViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.tamtunnel.app.repository.ServerRepository serverRepository = null;
    @org.jetbrains.annotations.NotNull
    private final com.tamtunnel.app.config.ConfigParser configParser = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.tamtunnel.app.database.entity.ServerEntity>> servers = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _isPinging = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isPinging = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _importError = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> importError = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _importSuccess = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> importSuccess = null;
    
    @javax.inject.Inject
    public ServersViewModel(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.repository.ServerRepository serverRepository, @org.jetbrains.annotations.NotNull
    com.tamtunnel.app.config.ConfigParser configParser) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.tamtunnel.app.database.entity.ServerEntity>> getServers() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> isPinging() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getImportError() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.Boolean> getImportSuccess() {
        return null;
    }
    
    public final void selectServer(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.database.entity.ServerEntity server) {
    }
    
    public final void deleteServer(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.database.entity.ServerEntity server) {
    }
    
    public final void pingAll() {
    }
    
    public final void pingServer(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.database.entity.ServerEntity server) {
    }
    
    public final void importFromText(@org.jetbrains.annotations.NotNull
    java.lang.String text) {
    }
    
    public final void importFromUrl(@org.jetbrains.annotations.NotNull
    java.lang.String url) {
    }
    
    public final void importFromFile(@org.jetbrains.annotations.NotNull
    java.lang.String content) {
    }
    
    public final void importFromQr(@org.jetbrains.annotations.NotNull
    java.lang.String result) {
    }
    
    public final void clearImportError() {
    }
    
    public final void clearImportSuccess() {
    }
}