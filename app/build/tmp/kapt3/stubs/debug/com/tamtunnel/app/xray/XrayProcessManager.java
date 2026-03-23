package com.tamtunnel.app.xray;

import android.content.Context;
import android.util.Log;
import com.tamtunnel.app.utils.LogBuffer;
import kotlinx.coroutines.Dispatchers;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.concurrent.atomic.AtomicBoolean;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J\b\u0010\u0014\u001a\u00020\u0010H\u0002J\n\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0002J\u0006\u0010\u0016\u001a\u00020\fJ$\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010\u0019\u001a\u00020\u0012H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0006\u0010\u001c\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u001e"}, d2 = {"Lcom/tamtunnel/app/xray/XrayProcessManager;", "", "context", "Landroid/content/Context;", "logBuffer", "Lcom/tamtunnel/app/utils/LogBuffer;", "(Landroid/content/Context;Lcom/tamtunnel/app/utils/LogBuffer;)V", "isRunning", "Ljava/util/concurrent/atomic/AtomicBoolean;", "process", "Ljava/lang/Process;", "canExecuteBinary", "", "file", "Ljava/io/File;", "copyAssetIfMissing", "", "assetPath", "", "dest", "ensureGeoAssets", "extractXrayBinary", "isProcessRunning", "start", "Lkotlin/Result;", "configJson", "start-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "Companion", "app_debug"})
public final class XrayProcessManager {
    @org.jetbrains.annotations.NotNull
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull
    private final com.tamtunnel.app.utils.LogBuffer logBuffer = null;
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String TAG = "XrayProcessManager";
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String ASSET_XRAY_PATH = "xray";
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String XRAY_BINARY_NAME = "xray";
    @org.jetbrains.annotations.Nullable
    private java.lang.Process process;
    @org.jetbrains.annotations.NotNull
    private final java.util.concurrent.atomic.AtomicBoolean isRunning = null;
    @org.jetbrains.annotations.NotNull
    public static final com.tamtunnel.app.xray.XrayProcessManager.Companion Companion = null;
    
    public XrayProcessManager(@org.jetbrains.annotations.NotNull
    android.content.Context context, @org.jetbrains.annotations.NotNull
    com.tamtunnel.app.utils.LogBuffer logBuffer) {
        super();
    }
    
    public final void stop() {
    }
    
    public final boolean isProcessRunning() {
        return false;
    }
    
    private final java.io.File extractXrayBinary() {
        return null;
    }
    
    private final boolean canExecuteBinary(java.io.File file) {
        return false;
    }
    
    private final void ensureGeoAssets() {
    }
    
    private final void copyAssetIfMissing(java.lang.String assetPath, java.io.File dest) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Lcom/tamtunnel/app/xray/XrayProcessManager$Companion;", "", "()V", "ASSET_XRAY_PATH", "", "TAG", "XRAY_BINARY_NAME", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}