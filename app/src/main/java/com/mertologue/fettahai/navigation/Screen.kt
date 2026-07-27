package com.mertologue.fettahai.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CompassCalibration
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.CompassCalibration
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(
    val route: String,
    val title: String,
    val icon: ImageVector,
    val iconOutlined: ImageVector
) {
    object Home : Screen("home", "Ana Sayfa", Icons.Default.Home, Icons.Outlined.Home)
    object Quran : Screen("quran", "Kuran", Icons.Default.MenuBook, Icons.Outlined.MenuBook)
    object Qibla : Screen("qibla", "Kıble", Icons.Default.CompassCalibration, Icons.Outlined.CompassCalibration)
    object Duas : Screen("duas", "Dualar", Icons.Default.VolunteerActivism, Icons.Outlined.VolunteerActivism)
    object Chat : Screen("chat", "Fettah AI", Icons.Default.AutoAwesome, Icons.Outlined.AutoAwesome)
}
