package com.example.music_app.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.music_app.domain.model.auth.SessionState
import com.example.music_app.domain.usecases.auth.ContinueAsGuestUseCase
import com.example.music_app.domain.usecases.auth.ObserveGuestModeUseCase
import com.example.music_app.domain.usecases.auth.ObserveSessionUseCase
import com.example.music_app.domain.usecases.auth.SignInUseCase
import com.example.music_app.domain.usecases.auth.SignOutUseCase
import com.example.music_app.domain.usecases.auth.SignUpUseCase
import com.example.music_app.domain.usecases.auth.VerifyEmailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import javax.inject.Inject
@HiltViewModel
class AuthViewModel @Inject constructor(
    private val signInUseCase: SignInUseCase,
    private val signUpUseCase: SignUpUseCase,
    private val signOutUseCase: SignOutUseCase,
    private val continueAsGuestUseCase: ContinueAsGuestUseCase,
    private val verifyEmailUseCase: VerifyEmailUseCase,
    observeSessionUseCase: ObserveSessionUseCase,
    observeGuestModeUseCase: ObserveGuestModeUseCase
): ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()
    init {
        observeSessionUseCase()
            .onEach { state ->  _uiState.update { it.reduce(state) }}
            .launchIn(viewModelScope)

        observeGuestModeUseCase()
            .onEach { isGuest -> _uiState.update { it.copy(isGuest = isGuest) } }
            .launchIn(viewModelScope)
    }

    private fun AuthUiState.reduce(state: SessionState): AuthUiState = when(state) {
        SessionState.Initializing -> copy(isBootstrapping = true)

        is SessionState.Authenticated -> copy(isBootstrapping = false, isAuthenticated = true, error = null)

        SessionState.NotAuthenticated -> copy(isBootstrapping = false, isAuthenticated = false)

        SessionState.RefreshFailure -> copy(
            isBootstrapping = false,
            isAuthenticated = false,
            error = "Session expired. Please log in again."
        )
    }

    private var pendingPassword: String? = null

    fun signIn(email: String,password: String) = submit { signInUseCase(email.trim(),password.trim()) }
    fun signUp(email: String, password: String) {
        runCatching { submit(
            onSucess = {
                pendingPassword = password
                _uiState.update { it.copy(pendingVerificationEmail = email) }
            }
        ) { signUpUseCase(email.trim(), password.trim()) } }

    }
    fun continueAsGuest() { viewModelScope.launch { continueAsGuestUseCase() } }
    fun signOut() {
        viewModelScope.launch { signOutUseCase() }
    }
    fun consumeError() {
        _uiState.update { it.copy(error = null) }
    }

    fun continueAfterVerification() {
        val email = _uiState.value.pendingVerificationEmail ?: return
        val password = pendingPassword ?: return

        submit(
            onSucess = { pendingPassword = null; _uiState.update { it.copy(pendingVerificationEmail = null) }}
        ) { signInUseCase(email.trim(), password.trim()) }
    }

    fun resend() {
        val email = _uiState.value.pendingVerificationEmail ?: return
        submit { verifyEmailUseCase(email = email) }
    }

    fun cancelVerification() {
        pendingPassword = null
        _uiState.update { it.copy(pendingVerificationEmail = null) }
    }
    private fun submit(onSucess:() -> Unit = {},block: suspend () -> Result<Unit>) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            block()
                .onSuccess { _uiState.update { s -> s.copy(isLoading = false) }; onSucess() }
                .onFailure { e -> _uiState.update {
                    s -> s.copy(isLoading = false, error = e.message ?:e.toString())
                } }
        }
    }
}