package com.mertologue.fettahai.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CompassCalibration
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material.icons.outlined.CompassCalibration
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(
    val route: String,
    val title: String,
    val icon: ImageVector,
    val iconOutlined: ImageVector
) {
    object Home : Screen("home", "Home", Icons.Default.Home, Icons.Outlined.Home)
    object Quran : Screen("quran", "Quran", Icons.Default.MenuBook, Icons.Outlined.MenuBook)
    object Qibla : Screen("qibla", "Qibla", Icons.Default.CompassCalibration, Icons.Outlined.CompassCalibration)
    object Duas : Screen("duas", "Duas", Icons.Default.VolunteerActivism, Icons.Outlined.VolunteerActivism)
    object Profile : Screen("profile", "Profile", Icons.Default.Person, Icons.Outlined.Person)
}
