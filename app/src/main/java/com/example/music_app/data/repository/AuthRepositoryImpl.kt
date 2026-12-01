package com.example.music_app.data.repository

import com.example.music_app.domain.model.auth.AuthSession
import com.example.music_app.domain.model.auth.AuthUser
import com.example.music_app.domain.model.auth.SessionState
import com.example.music_app.domain.repository.AuthRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.OtpType
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.auth.status.SessionStatus
import io.github.jan.supabase.auth.user.UserSession
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(private val client: SupabaseClient): AuthRepository {
    override suspend fun signUp(
        email: String,
        password: String
    ): Result<Unit> = runCatching{
        client.auth.signUpWith(Email) {
            this.email = email
            this.password = password
        }
    }


    override suspend fun signIn(
        email: String,
        password: String
    ): Result<Unit> = runCatching {
        client.auth.signInWith(Email) {
            this.email = email
            this.password = password
        }
        if(client.auth.currentSessionOrNull() == null) {
            throw IllegalStateException("Account created. Check your email to confirm it, then log in.")
        }
    }

    override suspend fun signOut(): Result<Unit> =
        runCatching{ client.auth.signOut() }

    override suspend fun resendVerification(email: String): Result<Unit> = runCatching{ client.auth.resendEmail(type = OtpType.Email.SIGNUP, email) }

    override fun observeSession(): Flow<SessionState> = client.auth.sessionStatus.map { status ->
            when (status) {
                is SessionStatus.Initializing -> SessionState.Initializing
                is SessionStatus.Authenticated -> SessionState.Authenticated(status.session.toDomain())
                is SessionStatus.NotAuthenticated -> SessionState.NotAuthenticated
                is SessionStatus.RefreshFailure -> SessionState.RefreshFailure
            }
    }

    override suspend fun currentSession(): AuthSession? =
        client.auth.currentSessionOrNull()?.toDomain()

    private fun UserSession.toDomain() = AuthSession(
        user = AuthUser(id = user?.id.orEmpty(), email = user?.email.orEmpty()),
        accessToken = accessToken
    )
}