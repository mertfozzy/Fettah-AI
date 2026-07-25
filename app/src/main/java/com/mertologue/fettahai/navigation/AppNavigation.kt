package com.mertologue.fettahai.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mertologue.fettahai.chat.FettahAIChatScreen
import com.mertologue.fettahai.ui.home.HomeScreen
import com.mertologue.fettahai.tools.ToolsScreen

@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(onNavigateToChat = {
                navController.navigate(Screen.Chat.route) {
                    popUpTo(navController.graph.findStartDestination().id) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            })
        }
        composable(Screen.Chat.route) {
            FettahAIChatScreen()
        }
        composable(Screen.Tools.route) {
            ToolsScreen()
        }
    }
}
