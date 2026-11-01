package com.example.music_app.domain.usecases.library

import com.example.music_app.domain.model.Playlist
import com.example.music_app.domain.repository.auth.PlaylistRepository
import javax.inject.Inject

class CreatePlaylistUseCase @Inject constructor(
    private val repository: PlaylistRepository
) {
    suspend operator fun invoke(name: String): Result<Playlist> = if(name.isBlank()) Result.failure(
        IllegalArgumentException("Give the playlist a name")) else repository.create(name)
}