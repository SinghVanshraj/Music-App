package com.example.music_app.domain.model.review

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ReviewRow(
    val id: String,
    @SerialName("user_id") val userId: String? = null,
    val rating: Int,
    @SerialName("review") val text: String,
    @SerialName("created_id") val createdId: String? = null,
    val author: String = "Listener"
)
