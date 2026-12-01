import java.util.Properties
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.google.ksp)
    alias(libs.plugins.hilt.android)
}

val localProperties = Properties().apply {
    val file = rootProject.file("local.properties")
    if (file.exists()) {
        file.inputStream().use { load(it) }
    }
}

android {
    namespace = "com.example.music_app"

    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.music_app"

        minSdk = 26
        targetSdk = 34

        versionCode = 1
        versionName = "1.0"
        buildConfigField(
            "String",
            "SUPABASE_URL",
            "\"${localProperties.getProperty("SUPABASE_URL", "")}\""
        )

        buildConfigField(
            "String",
            "SUPABASE_KEY",
            "\"${localProperties.getProperty("SUPABASE_KEY", "")}\""
        )

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {

    // =========================================================
    // Compose
    // =========================================================

    implementation(platform(libs.androidx.compose.bom))

    implementation(libs.androidx.activity.compose)

    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.extended)

    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)

    debugImplementation(libs.androidx.compose.ui.tooling)


    // =========================================================
    // Android Core / Lifecycle
    // =========================================================

    implementation(libs.androidx.core.ktx)

    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)


    // =========================================================
    // Navigation
    // =========================================================

    implementation(libs.androidx.navigation.compose)


    // =========================================================
    // Hilt Dependency Injection
    // =========================================================

    implementation(libs.hilt.android)

    ksp(libs.hilt.compiler)

    implementation(libs.androidx.hilt.navigation.compose)


    // =========================================================
    // Retrofit
    // =========================================================

    implementation(libs.retrofit)

    implementation(
        libs.retrofit.converter.kotlinx.serialization
    )


    // =========================================================
    // OkHttp
    // =========================================================

    implementation(libs.okhttp)

    implementation(libs.okhttp.logging.interceptor)


    // =========================================================
    // Kotlin Serialization
    // =========================================================

    implementation(libs.kotlinx.serialization.json)


    // =========================================================
    // Supabase
    // =========================================================

    implementation(libs.supabase.auth)

    implementation(libs.supabase.postgrest)

    implementation(libs.supabase.storage)


    // =========================================================
    // Ktor - required by Supabase
    // =========================================================

    implementation(libs.ktor.client.android)

    implementation(libs.ktor.client.content.negotiation)

    implementation(libs.ktor.serialization.kotlinx.json)


    // =========================================================
    // Room - Local Database / Cache
    // =========================================================

    implementation(libs.androidx.room.runtime)

    implementation(libs.androidx.room.ktx)

    ksp(libs.androidx.room.compiler)


    // =========================================================
    // Paging
    // =========================================================

    implementation(libs.androidx.paging.runtime)

    implementation(libs.androidx.paging.compose)


    // =========================================================
    // DataStore - Preferences / Small Local Data
    // =========================================================

    implementation(libs.androidx.datastore.preferences)


    // =========================================================
    // Media3 / ExoPlayer
    // =========================================================

    implementation(libs.androidx.media3.exoplayer)

    implementation(libs.androidx.media3.session)

    implementation(libs.androidx.media3.ui)


    // =========================================================
    // Coil - Album Art / Images
    // =========================================================

    implementation(libs.coil.compose)

    implementation(libs.coil.network.okhttp)
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-guava:<version>")



    // =========================================================
    // WorkManager
    // =========================================================

    implementation(libs.androidx.work.runtime.ktx)


    // =========================================================
    // Unit Tests
    // =========================================================

    testImplementation(libs.junit)


    // =========================================================
    // Instrumentation Tests
    // =========================================================

    androidTestImplementation(
        platform(libs.androidx.compose.bom)
    )

    androidTestImplementation(
        libs.androidx.compose.ui.test.junit4
    )

    androidTestImplementation(
        libs.androidx.espresso.core
    )

    androidTestImplementation(
        libs.androidx.junit
    )


    // =========================================================
    // Debug
    // =========================================================

    debugImplementation(
        libs.androidx.compose.ui.test.manifest
    )
}