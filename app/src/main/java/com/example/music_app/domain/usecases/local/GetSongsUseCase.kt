package com.example.music_app.domain.usecases.local

import com.example.music_app.domain.repository.auth.LastSongsRepository
import javax.inject.Inject


class GetSongsUseCase @Inject constructor(
    private val repository: LastSongsRepository
) {
    operator fun invoke() = repository.getSongs()
}