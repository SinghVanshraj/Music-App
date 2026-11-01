package com.example.music_app.domain.repository.auth

import androidx.paging.PagingData
import com.example.music_app.domain.model.Song
import kotlinx.coroutines.flow.Flow

interface MusicRepository {
    fun getSongs(): Flow<PagingData<Song>>

    suspend fun toggleLike(musicId: String, like: Boolean): Result<Unit>
    suspend fun getRandomSongs(excludeId: String, limit: Int): List<Song>
}