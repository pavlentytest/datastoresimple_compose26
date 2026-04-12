package com.example.myapplication.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.presentation.ui.login.AuthViewModel
import com.example.myapplication.presentation.ui.login.LoginScreen
import com.example.myapplication.presentation.ui.token.TokenScreen

@Composable
fun AuthNavHost(viewModel: AuthViewModel) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsState()

    if (uiState.isInitializing) return

    val startDestination = if (uiState.token != null) Screen.Token.route else Screen.Login.route

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Login.route) {
            LoginScreen(
                uiState = uiState,
                onLogin = { username, password -> viewModel.login(username, password) },
                onClearError = { viewModel.clearError() }
            )
        }
        composable(Screen.Token.route) {
            TokenScreen(
                token = uiState.token?.value ?: "",
                onLogout = { viewModel.logout() }
            )
        }
    }

    LaunchedEffect(uiState.token) {
        if (uiState.token != null) {
            navController.navigate(Screen.Token.route) {
                popUpTo(Screen.Login.route) { inclusive = true }
            }
        } else {
            navController.navigate(Screen.Login.route) {
                popUpTo(Screen.Token.route) { inclusive = true }
            }
        }
    }
}
