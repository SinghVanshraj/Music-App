package com.example.music_app.domain.repository

import com.example.music_app.domain.model.song.Review

interface ReviewsRepository {
    suspend fun getReview(id: String): List<Review>
    suspend fun submit(id: String, rating: Int, text: String): Result<Unit>
    suspend fun delete(id: String): Result<Unit>
}