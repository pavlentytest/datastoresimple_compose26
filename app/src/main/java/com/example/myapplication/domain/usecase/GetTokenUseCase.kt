package com.example.myapplication.domain.usecase

import com.example.myapplication.domain.model.AuthToken
import com.example.myapplication.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class GetTokenUseCase(private val repository: AuthRepository) {
    operator fun invoke(): Flow<AuthToken?> = repository.getToken()
}
