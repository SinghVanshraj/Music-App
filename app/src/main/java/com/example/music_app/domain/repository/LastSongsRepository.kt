package com.example.music_app.domain.repository

import com.example.music_app.domain.model.song.Song
import kotlinx.coroutines.flow.Flow

interface LastSongsRepository {
    fun getSongs(): Flow<List<Song>>
    suspend fun record(song: Song)
}