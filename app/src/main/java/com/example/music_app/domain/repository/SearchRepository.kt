package com.example.music_app.domain.repository

import com.example.music_app.domain.model.song.Song

interface SearchRepository {
    suspend fun search(query: String): List<Song>
}