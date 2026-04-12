package com.example.myapplication.presentation.model

import com.example.myapplication.domain.model.AuthToken

data class AuthUiState(
    val token: AuthToken? = null,
    val isLoading: Boolean = false,
    val isInitializing: Boolean = true,
    val errorMessage: String? = null
)