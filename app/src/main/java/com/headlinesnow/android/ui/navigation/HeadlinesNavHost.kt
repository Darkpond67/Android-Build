package com.headlinesnow.android.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.headlinesnow.android.ui.screens.HomeScreen
import com.headlinesnow.android.ui.screens.SettingsScreen

@Composable
fun HeadlinesNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        // The composable functions for screens now correctly receive the NavController
        // to handle navigation events triggered within them.
        composable("home") {
            HomeScreen(navController = navController)
        }
        composable("settings") {
            SettingsScreen(navController = navController)
        }
    }
}

