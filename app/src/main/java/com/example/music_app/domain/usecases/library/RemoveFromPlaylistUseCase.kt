package com.example.music_app.domain.usecases.library

import com.example.music_app.domain.repository.PlaylistRepository
import javax.inject.Inject

class RemoveFromPlaylistUseCase @Inject constructor(
    private val repository: PlaylistRepository
) {
    suspend operator fun invoke(playListId: String, songId: String) = repository.removeSongs(playListId, songId)
}