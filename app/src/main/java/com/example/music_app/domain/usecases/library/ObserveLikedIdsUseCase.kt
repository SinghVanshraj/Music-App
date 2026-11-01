package com.example.music_app.domain.usecases.library

import com.example.music_app.domain.repository.auth.LikesRepository
import javax.inject.Inject

class ObserveLikedIdsUseCase @Inject constructor(
    private val repository: LikesRepository
) {
    operator fun invoke() = repository.observeLikedIds()
}