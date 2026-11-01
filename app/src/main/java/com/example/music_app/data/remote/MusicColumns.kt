package com.example.music_app.data.remote

import io.github.jan.supabase.postgrest.query.Columns

object MusicColumns {
    const val FIELDS = "id,name,movie,genre,media(audio_url,image_url),music_singers(singers(name))"
    val WITH_RELATIONS = Columns.raw("id,name,movie,genre,media(audio_url,image_url),music_singers(singers(name))")
}