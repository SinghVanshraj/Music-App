package com.example.music_app.data.local.history_for_home

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
abstract class LastSongsDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun insertSong(song: LastSongsEntity)
    @Query("SELECT * FROM lastsongs ORDER BY playedAt DESC LIMIT 10")
    abstract fun getSongs(): Flow<List<LastSongsEntity>>

    @Query("""
        DELETE FROM lastsongs
        WHERE songId NOT IN (
        SELECT songId FROM lastsongs
        ORDER BY playedAt DESC 
        LIMIT 10
        )
    """)
    abstract suspend fun keepLastTenSongs()

    @Transaction
    open suspend fun record(song: LastSongsEntity) {
        insertSong(song)
        keepLastTenSongs()
    }
}