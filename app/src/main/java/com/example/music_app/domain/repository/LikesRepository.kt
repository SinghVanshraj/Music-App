package com.example.music_app.domain.repository

import com.example.music_app.domain.model.song.Song
import kotlinx.coroutines.flow.Flow

interface LikesRepository {
    fun observeLikedIds(): Flow<Set<String>>
    suspend fun toggle(musicId: String): Result<Boolean>
    suspend fun getLikedSongs(): List<Song>
}