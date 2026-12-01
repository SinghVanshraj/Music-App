package com.example.music_app.data.repository

import android.util.Log
import com.example.music_app.domain.model.song.Review
import com.example.music_app.domain.model.auth.requiredSignedIn
import com.example.music_app.domain.model.review.ReviewInsert
import com.example.music_app.domain.model.review.ReviewRow
import com.example.music_app.domain.repository.ReviewsRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import javax.inject.Inject

class ReviewsRepositoryImpl @Inject constructor(
    private val client: SupabaseClient
): ReviewsRepository {
    override suspend fun getReview(id: String): List<Review> = runCatching {
        val me = client.auth.currentSessionOrNull()?.user?.id
        client.from("reviews")
            .select {
                filter { eq("music_id", id) }
                order("created_at", Order.DESCENDING)
                limit(50)
            }
            .decodeList<ReviewRow>()
            .map {
                Review(
                    id = it.id,
                    author = it.author,
                    rating = it.rating,
                    text = it.text,
                    date = it.createdId ?: "",
                    isMine = me != null && it.userId == me
                )
            }
    }.onSuccess { Log.d("Reviews", "LOAD ok: ${it.size} reviews for $id") }
        .getOrElse { Log.e("Reviews", "load failed", it); emptyList() }

    override suspend fun submit(
        id: String,
        rating: Int,
        text: String
    ): Result<Unit> = runCatching {
        client.requiredSignedIn()
        client.from("reviews")
            .upsert(ReviewInsert(id, rating, text)) {
                onConflict = "user_id, music_id"
            }
        Unit
    }.onFailure { Log.e("Reviews", "load failed", it) }

    override suspend fun delete(id: String): Result<Unit> = runCatching {
        client.requiredSignedIn()
        client.from("reviews")
            .delete { filter { eq("id", id) } }
        Unit
    }.onFailure { Log.e("Reviews", "delete failed", it) }

}