package com.tamtunnel.app.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFBFA7FF),
    onPrimary = Color(0xFF2F1A63),
    primaryContainer = Color(0xFF4A2B8D),
    onPrimaryContainer = Color(0xFFEADFFF),
    secondary = Color(0xFFB9C4FF),
    onSecondary = Color(0xFF1D2A55),
    secondaryContainer = Color(0xFF35447A),
    onSecondaryContainer = Color(0xFFDCE2FF),
    tertiary = Color(0xFF8DE5D4),
    onTertiary = Color(0xFF003730),
    tertiaryContainer = Color(0xFF005047),
    onTertiaryContainer = Color(0xFFA9F5E8),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF0F1118),
    onBackground = Color(0xFFE3E6F2),
    surface = Color(0xFF131722),
    onSurface = Color(0xFFE3E6F2),
    surfaceVariant = Color(0xFF2A3142),
    onSurfaceVariant = Color(0xFFC2C9DA),
    outline = Color(0xFF8B93A9)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF6547B2),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE9DFFF),
    onPrimaryContainer = Color(0xFF22005D),
    secondary = Color(0xFF435B9A),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFDCE2FF),
    onSecondaryContainer = Color(0xFF001848),
    tertiary = Color(0xFF006A60),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFA9F5E8),
    onTertiaryContainer = Color(0xFF00201C),
    error = Color(0xFFB3261E),
    onError = Color.White,
    errorContainer = Color(0xFFF9DEDC),
    onErrorContainer = Color(0xFF410E0B),
    background = Color(0xFFF5F7FF),
    onBackground = Color(0xFF161B2A),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF161B2A),
    surfaceVariant = Color(0xFFE7EAF6),
    onSurfaceVariant = Color(0xFF444C61),
    outline = Color(0xFF747C91)
)

@Composable
fun TAMTunnelTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = Color.Transparent.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
