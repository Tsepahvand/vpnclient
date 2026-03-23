package com.tamtunnel.app.ui.viewmodel;

import android.util.Base64;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.tamtunnel.app.config.ConfigParser;
import com.tamtunnel.app.config.ConfigSerializer;
import com.tamtunnel.app.config.model.*;
import com.tamtunnel.app.database.entity.ServerEntity;
import com.tamtunnel.app.repository.ServerRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.SharedFlow;
import java.net.URLEncoder;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\n\u00108\u001a\u0004\u0018\u000109H\u0002J\u0006\u0010:\u001a\u00020;J\u0006\u0010<\u001a\u00020;J\u0010\u0010=\u001a\u00020\u00102\u0006\u0010>\u001a\u000209H\u0002J\u000e\u0010?\u001a\u00020;2\u0006\u0010@\u001a\u00020.J\u0010\u0010A\u001a\u00020;2\u0006\u0010>\u001a\u000209H\u0002J\u0006\u0010B\u001a\u00020;J\u0006\u0010C\u001a\u00020\u0010R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\u0019\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0012R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0012R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0012R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0012R\u0017\u0010\'\u001a\b\u0012\u0004\u0012\u00020\r0(\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0012R\u0012\u0010-\u001a\u0004\u0018\u00010.X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010/R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0012R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0012R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0012R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0012\u00a8\u0006D"}, d2 = {"Lcom/tamtunnel/app/ui/viewmodel/ServerEditViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "serverRepository", "Lcom/tamtunnel/app/repository/ServerRepository;", "configParser", "Lcom/tamtunnel/app/config/ConfigParser;", "configSerializer", "Lcom/tamtunnel/app/config/ConfigSerializer;", "(Landroidx/lifecycle/SavedStateHandle;Lcom/tamtunnel/app/repository/ServerRepository;Lcom/tamtunnel/app/config/ConfigParser;Lcom/tamtunnel/app/config/ConfigSerializer;)V", "_savedEvent", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "address", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "getAddress", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "existingEntity", "Lcom/tamtunnel/app/database/entity/ServerEntity;", "fingerprint", "getFingerprint", "host", "getHost", "isEditing", "()Z", "name", "getName", "network", "getNetwork", "path", "getPath", "port", "getPort", "protocol", "getProtocol", "publicKey", "getPublicKey", "savedEvent", "Lkotlinx/coroutines/flow/SharedFlow;", "getSavedEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "security", "getSecurity", "serverId", "", "Ljava/lang/Long;", "serviceName", "getServiceName", "shortId", "getShortId", "sni", "getSni", "uuidOrPassword", "getUuidOrPassword", "buildConfig", "Lcom/tamtunnel/app/config/model/ProxyConfig;", "deleteServer", "", "duplicateServer", "generateShareLink", "config", "loadServer", "id", "populateFromConfig", "saveServer", "shareServer", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class ServerEditViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.tamtunnel.app.repository.ServerRepository serverRepository = null;
    @org.jetbrains.annotations.NotNull
    private final com.tamtunnel.app.config.ConfigParser configParser = null;
    @org.jetbrains.annotations.NotNull
    private final com.tamtunnel.app.config.ConfigSerializer configSerializer = null;
    @org.jetbrains.annotations.Nullable
    private final java.lang.Long serverId = null;
    private final boolean isEditing = false;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> name = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> address = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> port = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> uuidOrPassword = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> network = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> security = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> sni = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> fingerprint = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> publicKey = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> shortId = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> path = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> host = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> serviceName = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> protocol = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.MutableSharedFlow<java.lang.Boolean> _savedEvent = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.SharedFlow<java.lang.Boolean> savedEvent = null;
    @org.jetbrains.annotations.Nullable
    private com.tamtunnel.app.database.entity.ServerEntity existingEntity;
    
    @javax.inject.Inject
    public ServerEditViewModel(@org.jetbrains.annotations.NotNull
    androidx.lifecycle.SavedStateHandle savedStateHandle, @org.jetbrains.annotations.NotNull
    com.tamtunnel.app.repository.ServerRepository serverRepository, @org.jetbrains.annotations.NotNull
    com.tamtunnel.app.config.ConfigParser configParser, @org.jetbrains.annotations.NotNull
    com.tamtunnel.app.config.ConfigSerializer configSerializer) {
        super();
    }
    
    public final boolean isEditing() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> getName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> getAddress() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> getPort() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> getUuidOrPassword() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> getNetwork() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> getSecurity() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> getSni() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> getFingerprint() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> getPublicKey() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> getShortId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> getPath() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> getHost() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> getServiceName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> getProtocol() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.SharedFlow<java.lang.Boolean> getSavedEvent() {
        return null;
    }
    
    public final void loadServer(long id) {
    }
    
    private final void populateFromConfig(com.tamtunnel.app.config.model.ProxyConfig config) {
    }
    
    public final void saveServer() {
    }
    
    private final com.tamtunnel.app.config.model.ProxyConfig buildConfig() {
        return null;
    }
    
    public final void deleteServer() {
    }
    
    public final void duplicateServer() {
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String shareServer() {
        return null;
    }
    
    private final java.lang.String generateShareLink(com.tamtunnel.app.config.model.ProxyConfig config) {
        return null;
    }
}