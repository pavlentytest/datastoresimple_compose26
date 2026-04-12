package com.example.myapplication.presentation.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Token : Screen("token")
}