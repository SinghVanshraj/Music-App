package com.example.music_app.domain.usecases.library

import com.example.music_app.domain.repository.auth.PlaylistRepository
import javax.inject.Inject

class AddToPlaylistUseCase @Inject constructor(
    private val repository: PlaylistRepository
) {
    suspend operator fun invoke(playListId: String, songId: String) = repository.addSong(playListId,songId)
}