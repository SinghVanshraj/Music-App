package com.example.music_app.domain.model.playlist

import com.example.music_app.domain.model.song.MusicDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Playlist(
    val id: String,
    val title: String,
    val songCount: Int
)
