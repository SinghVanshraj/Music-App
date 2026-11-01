package com.example.music_app.domain.model

import com.example.music_app.domain.model.auth.NotSignedInException
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth

fun SupabaseClient.requiredSignedIn() {
    if(auth.currentSessionOrNull() == null) throw NotSignedInException()
}