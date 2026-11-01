package com.example.music_app.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.music_app.data.local.history_for_home.LastSongsDao
import com.example.music_app.data.local.history_for_home.LastSongsDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LocalModule {
    @Provides
    @Singleton
    fun provideLastSongsDatabase(@ApplicationContext context: Context): LastSongsDatabase =
        Room.databaseBuilder(context, LastSongsDatabase::class.java, "last_songs_db")
            .fallbackToDestructiveMigration(true)
            .build()

    @Provides
    fun provideLastSongsDao(db: LastSongsDatabase): LastSongsDao = db.dao
}