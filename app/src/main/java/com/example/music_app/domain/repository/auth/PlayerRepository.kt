package com.example.music_app.domain.repository.auth

import androidx.compose.animation.core.RepeatMode
import com.example.music_app.domain.model.Song
import kotlinx.coroutines.flow.Flow
import java.security.cert.TrustAnchor

interface PlayerRepository {
    suspend fun play(song: Song)
    suspend fun appendQueue(anchorSongId: String, songs: List<Song>)
    suspend fun playFromQueue(song: Song)
    suspend fun skipToNext()
    suspend fun skipToPrevious()
    suspend fun pause()
    suspend fun resume()
    suspend fun stop()
    suspend fun togglePlayPause()
    suspend fun seekTo(position: Long)
    fun isPlaying() : Flow<Boolean>
    fun currentSong(): Flow<Song?>
    fun upNext(): Flow<List<Song>>
    fun currentProgress(): Flow<Long>
    fun duration(): Flow<Long>
    fun repeatMode(): Flow<com.example.music_app.domain.model.RepeatMode>
    suspend fun cycleRepeatMode()
    suspend fun playAll(songs: List<Song>, startIndex: Int)
}