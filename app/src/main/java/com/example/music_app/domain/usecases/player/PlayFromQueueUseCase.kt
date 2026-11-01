package com.example.music_app.domain.usecases.player

import com.example.music_app.domain.model.Song
import com.example.music_app.domain.repository.auth.LastSongsRepository
import com.example.music_app.domain.repository.auth.PlayerRepository
import javax.inject.Inject

class PlayFromQueueUseCase @Inject constructor(
    private val repository: PlayerRepository
){
    suspend operator fun invoke(song: Song) {
        repository.playFromQueue(song)
    }
}