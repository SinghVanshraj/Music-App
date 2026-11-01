package com.example.music_app.data.repository

import com.example.music_app.data.local.history_for_home.LastSongsDao
import com.example.music_app.data.mapper.toDomain
import com.example.music_app.data.mapper.toEntity
import com.example.music_app.domain.model.Song
import com.example.music_app.domain.repository.auth.LastSongsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class LastSongsRepositoryImpl @Inject constructor(
    private val db: LastSongsDao
): LastSongsRepository {
    override fun getSongs(): Flow<List<Song>> =
        db.getSongs().map { rows -> rows.map { it.toDomain() } }
    override suspend fun record(song: Song) = db.record(song.toEntity())
}