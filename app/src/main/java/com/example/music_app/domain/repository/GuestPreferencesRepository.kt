package com.example.music_app.domain.repository

import kotlinx.coroutines.flow.Flow

interface GuestPreferencesRepository {
    fun observeGuestMode(): Flow<Boolean>
    suspend fun setGuestMode(enabled: Boolean)
}