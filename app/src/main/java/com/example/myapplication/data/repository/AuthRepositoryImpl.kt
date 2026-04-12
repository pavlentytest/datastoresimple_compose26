package com.example.myapplication.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.myapplication.domain.model.AuthToken
import com.example.myapplication.domain.repository.AuthRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "auth_prefs")

class AuthRepositoryImpl(private val context: Context) : AuthRepository {

    companion object {
        private val TOKEN_KEY = stringPreferencesKey("auth_token")
    }

    override suspend fun login(username: String, password: String): Result<AuthToken> {
        delay(2000)

        return if (!username.isEmpty() && !password.isEmpty()) {
            val token = AuthToken(value = "fake_token_${UUID.randomUUID()}")
            saveToken(token)
            Result.success(token)
        } else {
            Result.failure(Exception("Неверный логин или пароль"))
        }
    }

    override suspend fun logout() {
        context.dataStore.edit { prefs ->
            prefs.remove(TOKEN_KEY)
        }
    }

    override fun getToken(): Flow<AuthToken?> {
        return context.dataStore.data.map { prefs ->
            prefs[TOKEN_KEY]?.let { AuthToken(it) }
        }
    }

    private suspend fun saveToken(token: AuthToken) {
        context.dataStore.edit { prefs ->
            prefs[TOKEN_KEY] = token.value
        }
    }
}
