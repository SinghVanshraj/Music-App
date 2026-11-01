package com.example.music_app.data.mapper

import com.example.music_app.data.local.history_for_home.LastSongs
import com.example.music_app.data.local.history_for_home.LastSongsEntity
import com.example.music_app.domain.model.Song

fun LastSongsEntity.toDomain(): Song =
    Song(
        id = songId,
        title = title,
        movie = movie,
        genre = "",
        singers = if(artist == "Unknown artist") emptyList() else artist.split(", "),
        audioUrl = audioUrl,
        imageUrl = imageUrl
    )

fun Song.toEntity(): LastSongsEntity =
    LastSongsEntity(
        songId = id,
        title = title,
        artist = artist,
        movie = movie,
        audioUrl = audioUrl,
        imageUrl = imageUrl,
    )