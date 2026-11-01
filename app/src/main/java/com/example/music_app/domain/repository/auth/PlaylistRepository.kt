package com.example.music_app.domain.repository.auth

import com.example.music_app.domain.model.Playlist
import com.example.music_app.domain.model.Song
import kotlinx.coroutines.flow.Flow

interface PlaylistRepository {
    fun observePlayList(): Flow<List<Playlist>>
    suspend fun create(name: String): Result<Playlist>
    suspend fun delete(playlistId: String): Result<Unit>
    suspend fun addSong(playlistId: String, musicId: String): Result<Unit>
    suspend fun removeSongs(playlistId: String,musicId: String): Result<Unit>
    suspend fun getPlayList(playlistId: String): List<Song>

}