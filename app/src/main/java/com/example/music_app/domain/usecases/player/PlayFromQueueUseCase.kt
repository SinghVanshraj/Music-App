package com.example.music_app.domain.usecases.player

import com.example.music_app.domain.model.song.Song
import com.example.music_app.domain.repository.PlayerRepository
import javax.inject.Inject

class PlayFromQueueUseCase @Inject constructor(
    private val repository: PlayerRepository
){
    suspend operator fun invoke(song: Song) {
        repository.playFromQueue(song)
    }
}