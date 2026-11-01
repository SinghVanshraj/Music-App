package com.example.music_app.domain.repository.auth

import com.example.music_app.domain.model.auth.AuthSession
import com.example.music_app.domain.model.auth.SessionState
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun signUp(email: String, password: String): Result<Unit>
    suspend fun signIn(email: String, password: String): Result<Unit>
    suspend fun signOut(): Result<Unit>
    fun observeSession(): Flow<SessionState>
    suspend fun currentSession(): AuthSession?
}