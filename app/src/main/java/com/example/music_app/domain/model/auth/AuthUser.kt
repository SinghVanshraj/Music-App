package com.example.music_app.domain.model.auth

data class AuthUser(val id: String, val email: String)
data class AuthSession(val user: AuthUser, val  accessToken: String)
sealed interface SessionState {
    data object Initializing: SessionState
    data class Authenticated(val session: AuthSession): SessionState
    data object NotAuthenticated: SessionState
    data object RefreshFailure: SessionState
}

class NotSignedInException : Exception("Sign in to use this feature")