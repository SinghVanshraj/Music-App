package com.example.music_app.domain.usecases.player

import com.example.music_app.domain.model.Song
import com.example.music_app.domain.repository.auth.LastSongsRepository
import com.example.music_app.domain.repository.auth.PlayerRepository
import com.example.music_app.domain.repository.auth.PlaylistRepository
import javax.inject.Inject

class PlayAllUseCase @Inject constructor(
    private val repository: PlayerRepository,
    private val local: LastSongsRepository
) {
    suspend operator fun invoke(songs: List<Song>, start: Int) {
        repository.playAll(songs, start)
        songs.getOrNull(start)?.let { runCatching { local.record(it) } }
    }
}