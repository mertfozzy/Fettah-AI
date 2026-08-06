package com.mertologue.fettahai.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mertologue.fettahai.ui.home.HomeScreen
import com.mertologue.fettahai.tools.ToolsScreen
import com.mertologue.fettahai.ui.quran.QuranScreen
import com.mertologue.fettahai.ui.duas.DuasScreen
import com.mertologue.fettahai.ui.chat.ChatScreen
import com.mertologue.fettahai.ui.settings.SettingsScreen
import com.mertologue.fettahai.ui.drawer.ReligiousDaysScreen
import com.mertologue.fettahai.ui.drawer.KazaTrackerScreen
import com.mertologue.fettahai.ui.drawer.AboutScreen

@Composable
fun AppNavigation(
    navController: NavHostController, 
    modifier: Modifier = Modifier,
    innerPadding: PaddingValues = PaddingValues(),
    onOpenDrawer: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                innerPadding = innerPadding,
                onOpenDrawer = onOpenDrawer,
                onNavigateToSettings = onNavigateToSettings
            )
        }
        composable(Screen.Quran.route) {
            QuranScreen(innerPadding = innerPadding)
        }
        composable(Screen.Qibla.route) {
            ToolsScreen(innerPadding = innerPadding)
        }
        composable(Screen.Duas.route) {
            DuasScreen(innerPadding = innerPadding)
        }
        composable(Screen.Chat.route) {
            ChatScreen(innerPadding = innerPadding)
        }
        
        // New Destinations
        composable(Screen.Settings.route) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.ReligiousDays.route) {
            ReligiousDaysScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.KazaTracker.route) {
            KazaTrackerScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.About.route) {
            AboutScreen(onBack = { navController.popBackStack() })
        }
    }
}
