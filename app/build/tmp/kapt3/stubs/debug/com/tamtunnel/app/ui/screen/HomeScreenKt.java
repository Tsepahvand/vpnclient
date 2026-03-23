package com.tamtunnel.app.ui.screen;

import android.app.Activity;
import android.net.VpnService;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.text.font.FontWeight;
import com.tamtunnel.app.R;
import com.tamtunnel.app.ui.viewmodel.HomeViewModel;
import com.tamtunnel.app.utils.TrafficMonitor;
import com.tamtunnel.app.vpn.VpnState;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0002\u001a8\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003\u00f8\u0001\u0000\u00a2\u0006\u0004\b\t\u0010\n\u001aL\u0010\u000b\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007\u001a*\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0003\u001a\u0018\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0003\u001a\u0018\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001fH\u0003\u001a.\u0010 \u001a\u00020\u00012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0003\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006%"}, d2 = {"HeroConnectButton", "", "isConnected", "", "isConnecting", "buttonColor", "Landroidx/compose/ui/graphics/Color;", "onClick", "Lkotlin/Function0;", "HeroConnectButton-9LQNqLg", "(ZZJLkotlin/jvm/functions/Function0;)V", "HomeScreen", "onServersClick", "onLogsClick", "onSettingsClick", "onDrawerOpen", "viewModel", "Lcom/tamtunnel/app/ui/viewmodel/HomeViewModel;", "ModernMetricCard", "modifier", "Landroidx/compose/ui/Modifier;", "title", "", "value", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "SettingsInfoRow", "label", "StatusPill", "text", "vpnState", "Lcom/tamtunnel/app/vpn/VpnState;", "TrafficGraph", "uploadData", "", "", "downloadData", "app_debug"})
public final class HomeScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable
    public static final void HomeScreen(@org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onServersClick, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onLogsClick, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onSettingsClick, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onDrawerOpen, @org.jetbrains.annotations.NotNull
    com.tamtunnel.app.ui.viewmodel.HomeViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void StatusPill(java.lang.String text, com.tamtunnel.app.vpn.VpnState vpnState) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void ModernMetricCard(androidx.compose.ui.Modifier modifier, java.lang.String title, java.lang.String value, androidx.compose.ui.graphics.vector.ImageVector icon) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void SettingsInfoRow(java.lang.String label, java.lang.String value) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void TrafficGraph(java.util.List<java.lang.Float> uploadData, java.util.List<java.lang.Float> downloadData, androidx.compose.ui.Modifier modifier) {
    }
}