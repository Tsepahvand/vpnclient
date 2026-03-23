package com.tamtunnel.app.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import androidx.core.view.WindowCompat;
import com.tamtunnel.app.ui.navigation.Screen;
import com.tamtunnel.app.ui.viewmodel.AppViewModel;
import com.tamtunnel.app.vpn.VpnState;
import com.tamtunnel.app.vpn.VpnStateBroadcast;
import com.tamtunnel.app.vpn.VpnStateManager;
import dagger.hilt.android.AndroidEntryPoint;
import javax.inject.Inject;

@dagger.hilt.android.AndroidEntryPoint
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u000f\u001a\u00020\fH\u0014R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lcom/tamtunnel/app/ui/MainActivity;", "Landroidx/activity/ComponentActivity;", "()V", "vpnStateManager", "Lcom/tamtunnel/app/vpn/VpnStateManager;", "getVpnStateManager", "()Lcom/tamtunnel/app/vpn/VpnStateManager;", "setVpnStateManager", "(Lcom/tamtunnel/app/vpn/VpnStateManager;)V", "vpnStateReceiver", "Landroid/content/BroadcastReceiver;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "app_debug"})
public final class MainActivity extends androidx.activity.ComponentActivity {
    @javax.inject.Inject
    public com.tamtunnel.app.vpn.VpnStateManager vpnStateManager;
    @org.jetbrains.annotations.NotNull
    private final android.content.BroadcastReceiver vpnStateReceiver = null;
    
    public MainActivity() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.tamtunnel.app.vpn.VpnStateManager getVpnStateManager() {
        return null;
    }
    
    public final void setVpnStateManager(@org.jetbrains.annotations.NotNull
    com.tamtunnel.app.vpn.VpnStateManager p0) {
    }
    
    @java.lang.Override
    protected void onCreate(@org.jetbrains.annotations.Nullable
    android.os.Bundle savedInstanceState) {
    }
    
    @java.lang.Override
    protected void onDestroy() {
    }
}