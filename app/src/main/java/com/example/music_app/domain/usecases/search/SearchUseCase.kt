package com.example.music_app.domain.usecases.search

import com.example.music_app.domain.model.song.Song
import com.example.music_app.domain.repository.SearchRepository
import javax.inject.Inject

class SearchUseCase @Inject constructor(
    private val repository: SearchRepository
) {
    suspend operator fun invoke(query: String): List<Song> = repository.search(query)
}