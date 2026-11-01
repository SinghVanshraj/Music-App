package com.example.music_app.data.remote

import android.content.ComponentName
import android.content.Context
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.google.common.util.concurrent.ListenableFuture
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MediaControllerManager @Inject constructor(@ApplicationContext private val context: Context) {
    private val sessionToken = SessionToken(
        context,
        ComponentName(context, MusicPlaybackService::class.java)
    )
    private val controllerFuture: ListenableFuture<MediaController> = MediaController.Builder(
        context,
        sessionToken
    ).buildAsync()

    fun getController(): ListenableFuture<MediaController> {
        return controllerFuture
    }


}