package com.example.music_app.domain.model.playlist

import com.example.music_app.domain.model.song.MusicDto
import kotlinx.serialization.Serializable

@Serializable data class MusicEmbedrow(val music: MusicDto)
