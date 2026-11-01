package com.example.music_app.domain.usecases.home

import com.example.music_app.domain.repository.auth.MusicRepository
import jakarta.inject.Inject

class ToggleLikeUseCase @Inject constructor(
    private val repository: MusicRepository
) {
    suspend operator fun invoke(musicId: String, like: Boolean) = repository.toggleLike(musicId, like)
}