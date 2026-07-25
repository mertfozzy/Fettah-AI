package com.mertologue.fettahai.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Widgets
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(
    val route: String,
    val title: String,
    val icon: ImageVector,
    val iconOutlined: ImageVector
) {
    object Home : Screen("home", "Ana Sayfa", Icons.Default.Home, Icons.Outlined.Home)
    object Chat : Screen("chat", "Fettah AI", Icons.Default.AutoAwesome, Icons.Outlined.AutoAwesome)
    object Tools : Screen("tools", "Araçlar", Icons.Default.Widgets, Icons.Outlined.Widgets)
}
