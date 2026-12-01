package com.example.music_app.domain.usecases.artist

import com.example.music_app.domain.repository.ArtistRepository
import javax.inject.Inject

class GetArtistSongsUseCase @Inject constructor(
    private val r: ArtistRepository
) {
    suspend operator fun invoke(id: String) = r.getArtistSongs(id)
}