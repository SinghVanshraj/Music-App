package com.example.music_app.domain.usecases.review

import com.example.music_app.domain.repository.ReviewsRepository
import javax.inject.Inject

class GetReviewsUseCase @Inject constructor(
    private val r: ReviewsRepository
) {
    suspend operator fun invoke(id: String) = r.getReview(id)
}