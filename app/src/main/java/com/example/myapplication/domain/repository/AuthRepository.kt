package com.example.myapplication.domain.repository

import com.example.myapplication.domain.model.AuthToken
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(username: String, password: String): Result<AuthToken>
    suspend fun logout()
    fun getToken(): Flow<AuthToken?>
}
