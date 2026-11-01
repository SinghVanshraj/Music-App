package com.example.music_app.domain.usecases.library

import com.example.music_app.domain.repository.auth.LikesRepository
import javax.inject.Inject

class ToggleLikeUseCase @Inject constructor(
    private val repository: LikesRepository
) {
    suspend operator fun invoke(id: String) = repository.toggle(id)
}