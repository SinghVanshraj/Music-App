package com.example.music_app.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.status.SessionStatus
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonPrimitive
import javax.inject.Inject

data class ProfileUiState(
    val email: String? = null,
    val username: String = "Guest",
    val avatarUrl: String? = null,
    val isGuest: Boolean = true
)

@HiltViewModel
class ProfileViewModel @Inject constructor(client: SupabaseClient): ViewModel() {

    val state: StateFlow<ProfileUiState> = client.auth.sessionStatus
        .map { state ->
            val user = (state as? SessionStatus.Authenticated)?.session?.user
            val meta = user?.userMetadata
            ProfileUiState(
                email = user?.email,
                username = meta?.get("username")?.jsonPrimitive?.contentOrNull
                    ?: user?.email?.substringBefore("@")
                    ?: "Guest",
                avatarUrl = meta?.get("avatar_url")?.jsonPrimitive?.contentOrNull,
                isGuest = user == null
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ProfileUiState())
}