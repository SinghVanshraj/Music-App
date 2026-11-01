package com.example.music_app.domain.usecases.search

import androidx.room.Query
import com.example.music_app.domain.model.Song
import com.example.music_app.domain.repository.auth.SearchRepository
import javax.inject.Inject

class SearchUseCase @Inject constructor(
    private val repository: SearchRepository
) {
    suspend operator fun invoke(query: String): List<Song> = repository.search(query)
}