package com.mertologue.fettahai.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val FettahColorScheme = darkColorScheme(
    primary = DeepEmerald,
    onPrimary = Color.White,
    primaryContainer = DeepEmerald.copy(alpha = 0.7f),
    onPrimaryContainer = Color.White,
    secondary = WarmGold,
    onSecondary = DarkNavy,
    background = DarkNavy,
    onBackground = OnSurface,
    surface = Surface,
    onSurface = OnSurface,
    surfaceVariant = MutedSlate,
    onSurfaceVariant = OnSurface
)

@Composable
fun FettahAITheme(
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = DarkNavy.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = FettahColorScheme,
        typography = Typography,
        content = content
    )
}
