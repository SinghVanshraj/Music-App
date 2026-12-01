package com.example.music_app.domain.model.review

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ReviewInsert(
    @SerialName("music_id") val musicId: String,
    val rating: Int,
    @SerialName("review")val text: String
)