package com.example.music_app.domain.usecases.library

import com.example.music_app.domain.repository.PlaylistRepository
import javax.inject.Inject

class GetPlaylistSongsUseCase @Inject constructor(
    private val repository: PlaylistRepository
){
    suspend operator fun invoke(id: String) = repository.getPlayList(id)
}