package com.example.music_app.domain.usecases.player

import com.example.music_app.domain.repository.auth.PlayerRepository
import javax.inject.Inject

class SeekToUseCase @Inject constructor(
    private val repository: PlayerRepository
) {
    suspend operator fun invoke(position: Long) = repository.seekTo(position)
}