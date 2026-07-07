package com.capellan.learnenglish.navigation

sealed class NavScreen(val route: String) {
    object Home : NavScreen("home_screen")
    object Colors : NavScreen("colors_screen")
    object Numbers : NavScreen("numbers_screen")
}