package com.example.music_app.domain.usecases.auth

import com.example.music_app.domain.repository.AuthRepository
import com.example.music_app.domain.repository.GuestPreferencesRepository
import javax.inject.Inject

class SignInUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): Result<Unit> {
        if(email.isBlank() || password.isBlank()) {
            return Result.failure(IllegalStateException("Email and password are required"))
        }
        return repository.signIn(email.trim(), password);
    }
}

class SignUpUseCase @Inject constructor(private val repository: AuthRepository) {

    suspend operator fun invoke(email: String, password: String): Result<Unit> {
        if(email.isBlank() || password.isBlank()) {
            return Result.failure(IllegalStateException("Email and password are required"))
        }
        if (password.length < 6) {
            return Result.failure(IllegalArgumentException("Password must be at least 6 characters"))
        }
        return repository.signUp(email.trim(), password)
    }
}

class VerifyEmailUseCase @Inject constructor(private val repository: AuthRepository) {
    suspend operator fun invoke(email: String) = repository.resendVerification(email)
}

class SignOutUseCase @Inject constructor(private val authRepository: AuthRepository, private val guestRepository: GuestPreferencesRepository) {
    suspend operator fun invoke(): Result<Unit> {
        guestRepository.setGuestMode(false)
        return authRepository.signOut()
    }
}

class ObserveSessionUseCase @Inject constructor(private val repository: AuthRepository) {
    operator fun invoke() = repository.observeSession()
}

class ContinueAsGuestUseCase @Inject constructor(private val repository: GuestPreferencesRepository) {
    suspend operator fun invoke() = repository.setGuestMode(true)
}

class ObserveGuestModeUseCase @Inject constructor(private val repository: GuestPreferencesRepository) {
    operator fun invoke() = repository.observeGuestMode()
}

