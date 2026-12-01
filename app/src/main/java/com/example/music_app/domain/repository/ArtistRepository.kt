package com.example.music_app.domain.repository

import com.example.music_app.domain.model.song.Artist
import com.example.music_app.domain.model.song.Song

interface ArtistRepository {
    suspend fun getArtists(): List<Artist>
    suspend fun getArtistSongs(id: String): List<Song>
}