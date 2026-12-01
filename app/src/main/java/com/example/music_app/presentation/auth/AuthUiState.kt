package com.example.music_app.presentation.auth

data class AuthUiState(
    val isBootstrapping: Boolean = true,
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val isGuest: Boolean = false,
    val error: String? = null,
    val pendingVerificationEmail: String? = null
) {
    val canEnterApp: Boolean get() = isAuthenticated || isGuest
}
