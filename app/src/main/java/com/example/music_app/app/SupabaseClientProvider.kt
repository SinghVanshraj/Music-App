package com.example.music_app.app

import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient

object SupabaseClientProvider {
    val cilent = createSupabaseClient(
        supabaseUrl = "https://ikanmqwdjvttowsxomkl.supabase.co",
        supabaseKey = "sb_publishable_ckP26LgD2Dq41YD8wpYyFQ_IpagtCOo"
    ) {
        install(Auth)
    };
}