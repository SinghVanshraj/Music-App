package com.example.music_app.domain.repository.auth

import com.example.music_app.domain.model.Song

interface SearchRepository {
    suspend fun search(query: String): List<Song>
}