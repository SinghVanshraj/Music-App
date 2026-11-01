package com.example.music_app.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.storage.Storage
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SupabaseModule {

    @Provides
    @Singleton
    fun provideSupabaseClient(): SupabaseClient = createSupabaseClient(
        supabaseUrl = "https://ikanmqwdjvttowsxomkl.supabase.co",
        supabaseKey = "sb_publishable_ckP26LgD2Dq41YD8wpYyFQ_IpagtCOo"
    ) {
        install(Auth)
        install(Postgrest)
        install(Storage)
    }
}