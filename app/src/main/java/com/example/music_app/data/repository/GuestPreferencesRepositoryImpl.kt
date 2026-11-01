package com.example.music_app.data.repository

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.music_app.domain.repository.auth.GuestPreferencesRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

private val Context.authDataStore by preferencesDataStore(name = "auth_prefs")

@Singleton
class GuestPreferencesRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : GuestPreferencesRepository {

    private val guestKey = booleanPreferencesKey("is_guest")

    override fun observeGuestMode(): Flow<Boolean> =
        context.authDataStore.data
            .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
            .map { preferences -> preferences[guestKey] ?: false }

    override suspend fun setGuestMode(enabled: Boolean) {
        context.authDataStore.edit { it[guestKey] = enabled }
    }
}