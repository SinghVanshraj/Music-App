package com.example.music_app.domain.usecases.home

import com.example.music_app.domain.repository.auth.MusicRepository
import jakarta.inject.Inject

class GetSongsUseCase @Inject constructor(
    private val repository: MusicRepository
) {
    operator fun invoke() = repository.getSongs()
}