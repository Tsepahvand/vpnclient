package com.tamtunnel.app.ui.navigation;

import androidx.compose.runtime.Composable;
import androidx.navigation.NavHostController;
import androidx.navigation.NavType;
import com.tamtunnel.app.ui.screen.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0007\b\t\n\u000b\f\r\u000e\u000fB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\t\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u00a8\u0006\u0019"}, d2 = {"Lcom/tamtunnel/app/ui/navigation/Screen;", "", "route", "", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "About", "Home", "Logs", "ServerAdd", "ServerEdit", "Servers", "Settings", "SplitTunneling", "Subscriptions", "Lcom/tamtunnel/app/ui/navigation/Screen$About;", "Lcom/tamtunnel/app/ui/navigation/Screen$Home;", "Lcom/tamtunnel/app/ui/navigation/Screen$Logs;", "Lcom/tamtunnel/app/ui/navigation/Screen$ServerAdd;", "Lcom/tamtunnel/app/ui/navigation/Screen$ServerEdit;", "Lcom/tamtunnel/app/ui/navigation/Screen$Servers;", "Lcom/tamtunnel/app/ui/navigation/Screen$Settings;", "Lcom/tamtunnel/app/ui/navigation/Screen$SplitTunneling;", "Lcom/tamtunnel/app/ui/navigation/Screen$Subscriptions;", "app_debug"})
public abstract class Screen {
    @org.jetbrains.annotations.NotNull
    private final java.lang.String route = null;
    
    private Screen(java.lang.String route) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getRoute() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tamtunnel/app/ui/navigation/Screen$About;", "Lcom/tamtunnel/app/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class About extends com.tamtunnel.app.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.tamtunnel.app.ui.navigation.Screen.About INSTANCE = null;
        
        private About() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tamtunnel/app/ui/navigation/Screen$Home;", "Lcom/tamtunnel/app/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Home extends com.tamtunnel.app.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.tamtunnel.app.ui.navigation.Screen.Home INSTANCE = null;
        
        private Home() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tamtunnel/app/ui/navigation/Screen$Logs;", "Lcom/tamtunnel/app/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Logs extends com.tamtunnel.app.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.tamtunnel.app.ui.navigation.Screen.Logs INSTANCE = null;
        
        private Logs() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tamtunnel/app/ui/navigation/Screen$ServerAdd;", "Lcom/tamtunnel/app/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class ServerAdd extends com.tamtunnel.app.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.tamtunnel.app.ui.navigation.Screen.ServerAdd INSTANCE = null;
        
        private ServerAdd() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tamtunnel/app/ui/navigation/Screen$ServerEdit;", "Lcom/tamtunnel/app/ui/navigation/Screen;", "()V", "createRoute", "", "serverId", "", "app_debug"})
    public static final class ServerEdit extends com.tamtunnel.app.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.tamtunnel.app.ui.navigation.Screen.ServerEdit INSTANCE = null;
        
        private ServerEdit() {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String createRoute(long serverId) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tamtunnel/app/ui/navigation/Screen$Servers;", "Lcom/tamtunnel/app/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Servers extends com.tamtunnel.app.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.tamtunnel.app.ui.navigation.Screen.Servers INSTANCE = null;
        
        private Servers() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tamtunnel/app/ui/navigation/Screen$Settings;", "Lcom/tamtunnel/app/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Settings extends com.tamtunnel.app.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.tamtunnel.app.ui.navigation.Screen.Settings INSTANCE = null;
        
        private Settings() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tamtunnel/app/ui/navigation/Screen$SplitTunneling;", "Lcom/tamtunnel/app/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class SplitTunneling extends com.tamtunnel.app.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.tamtunnel.app.ui.navigation.Screen.SplitTunneling INSTANCE = null;
        
        private SplitTunneling() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tamtunnel/app/ui/navigation/Screen$Subscriptions;", "Lcom/tamtunnel/app/ui/navigation/Screen;", "()V", "app_debug"})
    public static final class Subscriptions extends com.tamtunnel.app.ui.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.tamtunnel.app.ui.navigation.Screen.Subscriptions INSTANCE = null;
        
        private Subscriptions() {
        }
    }
}