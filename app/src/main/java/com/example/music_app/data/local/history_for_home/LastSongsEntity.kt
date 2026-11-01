package com.example.music_app.data.local.history_for_home

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lastsongs")
data class LastSongsEntity(
    @PrimaryKey val songId: String,
    val title: String,
    val artist: String,
    val movie: String,
    val imageUrl: String?,
    val audioUrl: String?,
    val playedAt: Long = System.currentTimeMillis()
)
