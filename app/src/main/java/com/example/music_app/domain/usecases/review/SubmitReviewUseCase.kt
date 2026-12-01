package com.example.music_app.domain.usecases.review

import com.example.music_app.domain.repository.ReviewsRepository
import javax.inject.Inject

class SubmitReviewUseCase @Inject constructor(
    private val r: ReviewsRepository
) {
    suspend operator fun invoke(id: String, rating: Int, text: String): Result<Unit> =
        if (rating !in 1..5)
            Result.failure(IllegalArgumentException("Pick a star rating"))
        else r.submit(id, rating, text)
}