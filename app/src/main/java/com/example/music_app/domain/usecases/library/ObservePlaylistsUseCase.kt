package com.example.music_app.domain.usecases.library

import com.example.music_app.domain.repository.auth.PlaylistRepository
import javax.inject.Inject

class ObservePlaylistsUseCase @Inject constructor(
    private val repository: PlaylistRepository
){
    operator fun invoke() = repository.observePlayList()
}