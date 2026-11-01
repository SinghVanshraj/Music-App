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

    fun signIn(email: String,password: String) = submit { signInUseCase(email,password) }
    fun signUp(email: String, password: String) = submit { signUpUseCase(email,password) }
    fun continueAsGuest() { viewModelScope.launch { continueAsGuestUseCase() } }
    fun signOut() {
        viewModelScope.launch { signOutUseCase() }
    }
    fun consumeError() {
        _uiState.update { it.copy(error = null) }
    }


    private fun submit(block: suspend () -> Result<Unit>) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            block()
                .onSuccess { _uiState.update { s -> s.copy(isLoading = false) } }
                .onFailure { e -> _uiState.update {
                    s -> s.copy(isLoading = false, error = e.message ?:e.toString())
                } }
        }
    }
}