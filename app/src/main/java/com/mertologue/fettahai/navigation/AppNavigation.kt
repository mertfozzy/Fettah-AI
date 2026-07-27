package com.mertologue.fettahai.navigation

import androidx.compose.foundation.layout.Box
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

@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen()
        }
        composable(Screen.Quran.route) {
            QuranScreen()
        }
        composable(Screen.Qibla.route) {
            ToolsScreen()
        }
        composable(Screen.Duas.route) {
            DuasScreen()
        }
        composable(Screen.Profile.route) {
            PlaceholderScreen("Profile Screen")
        }
    }
}

@Composable
fun PlaceholderScreen(name: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = name)
    }
}
