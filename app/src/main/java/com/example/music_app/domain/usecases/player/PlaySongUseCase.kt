package com.example.music_app.domain.usecases.player

import com.example.music_app.domain.model.Song
import com.example.music_app.domain.repository.auth.LastSongsRepository
import com.example.music_app.domain.repository.auth.MusicRepository
import com.example.music_app.domain.repository.auth.PlayerRepository
import io.ktor.utils.io.CancellationException
import javax.inject.Inject

class PlaySongUseCase @Inject constructor(private val repository: PlayerRepository, private val musicRepository: MusicRepository, private val lastSongsRepository: LastSongsRepository) {
    suspend operator fun invoke(song: Song) {
        repository.play(song)
        runCatching { lastSongsRepository.record(song) }
        val nextUp = try {
            musicRepository.getRandomSongs(excludeId = song.id, limit = 10).also { android.util.Log.d("Queue", "fetched ${it.size} songs") }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            android.util.Log.e("Queue", "queue fetch failed", e)
            emptyList()
        }

        repository.appendQueue(anchorSongId = song.id, songs = nextUp)
    }
}