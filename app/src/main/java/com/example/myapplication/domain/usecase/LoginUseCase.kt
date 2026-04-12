package com.example.myapplication.domain.usecase

import com.example.myapplication.domain.model.AuthToken
import com.example.myapplication.domain.repository.AuthRepository

class LoginUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(username: String, password: String): Result<AuthToken> {
        if (username.isBlank() || password.isBlank()) {
            return Result.failure(IllegalArgumentException("Логин и пароль не могут быть пустыми"))
        }
        return repository.login(username, password)
    }
}
