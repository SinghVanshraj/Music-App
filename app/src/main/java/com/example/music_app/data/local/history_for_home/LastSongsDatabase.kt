package com.example.music_app.data.local.history_for_home

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [LastSongsEntity::class],
    version = 1,
    exportSchema = false
)
abstract class LastSongsDatabase: RoomDatabase() {
    abstract val dao: LastSongsDao
}