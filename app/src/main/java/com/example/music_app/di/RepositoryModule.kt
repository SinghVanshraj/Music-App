package com.example.music_app.di

import android.content.Context
import com.example.music_app.data.local.history_for_home.LastSongsDao
import com.example.music_app.data.repository.ArtistRepositoryImpl
import com.example.music_app.data.repository.AuthRepositoryImpl
import com.example.music_app.data.repository.GuestPreferencesRepositoryImpl
import com.example.music_app.data.repository.LastSongsRepositoryImpl
import com.example.music_app.data.repository.LikesRepositoryImpl
import com.example.music_app.data.repository.MusicRepositoryImpl
import com.example.music_app.data.repository.PlaylistRepositoryImpl
import com.example.music_app.data.repository.ReviewsRepositoryImpl
import com.example.music_app.data.repository.SearchRepositoryImpl
import com.example.music_app.domain.repository.ArtistRepository
import com.example.music_app.domain.repository.AuthRepository
import com.example.music_app.domain.repository.GuestPreferencesRepository
import com.example.music_app.domain.repository.LastSongsRepository
import com.example.music_app.domain.repository.LikesRepository
import com.example.music_app.domain.repository.MusicRepository
import com.example.music_app.domain.repository.PlaylistRepository
import com.example.music_app.domain.repository.ReviewsRepository
import com.example.music_app.domain.repository.SearchRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import io.github.jan.supabase.SupabaseClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideAuthRepository(client: SupabaseClient): AuthRepository = AuthRepositoryImpl(client)

    @Provides
    @Singleton
    fun provideGuestPreferencesRepository(@ApplicationContext context: Context): GuestPreferencesRepository =
        GuestPreferencesRepositoryImpl(context)

    @Provides
    @Singleton
    fun provideMusicRepository(client: SupabaseClient): MusicRepository = MusicRepositoryImpl(client)

    @Provides
    @Singleton
    fun provideSearchRepository(client: SupabaseClient): SearchRepository = SearchRepositoryImpl(client)

    @Provides
    @Singleton
    fun provideLastSongsRepository(dao: LastSongsDao): LastSongsRepository =
        LastSongsRepositoryImpl(dao)

    @Provides
    @Singleton
    fun provideLikesRepository(client: SupabaseClient): LikesRepository = LikesRepositoryImpl(client)

    @Provides
    @Singleton
    fun providePlaylistRepository(client: SupabaseClient): PlaylistRepository =
        PlaylistRepositoryImpl(client)

    @Provides
    @Singleton
    fun provideReviewsRepository(client: SupabaseClient): ReviewsRepository = ReviewsRepositoryImpl(client)

    @Provides
    @Singleton
    fun provideArtistRepository(client: SupabaseClient): ArtistRepository = ArtistRepositoryImpl(client)
}

