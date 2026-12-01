package com.example.music_app.domain.model.playlist

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable data class LikeRow(@SerialName("music_id") val musicId: String)