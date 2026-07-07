package com.capellan.learnenglish.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.capellan.learnenglish.ui.screens.ColorsScreen
import com.capellan.learnenglish.ui.screens.HomeScreen
import com.capellan.learnenglish.ui.screens.NumbersScreen


@Composable
fun AppNavigation(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = NavScreen.Home.route
    ) {
        composable(route = NavScreen.Home.route) {
            HomeScreen(navController = navController)
        }

        composable(route = NavScreen.Colors.route) {
            ColorsScreen(navController = navController)
        }

        composable(route = NavScreen.Numbers.route) {
            NumbersScreen(navController = navController)
        }
    }
}