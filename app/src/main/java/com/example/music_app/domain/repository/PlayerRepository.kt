package com.example.music_app.domain.repository

import com.example.music_app.domain.model.song.RepeatMode
import com.example.music_app.domain.model.song.Song
import kotlinx.coroutines.flow.Flow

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
    fun repeatMode(): Flow<RepeatMode>
    suspend fun cycleRepeatMode()
    suspend fun playAll(songs: List<Song>, startIndex: Int)
}