package com.example.music_app.domain.repository.auth

import com.example.music_app.domain.model.Song
import kotlinx.coroutines.flow.Flow

interface LikesRepository {
    fun observeLikedIds(): Flow<Set<String>>
    suspend fun toggle(musicId: String): Result<Boolean>
    suspend fun getLikedSongs(): List<Song>
}