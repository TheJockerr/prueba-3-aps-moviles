package com.example.aplicacionevaluacionappsmovile.ui.components

import android.content.Context
import android.media.MediaPlayer

object MusicManager {
    private var mediaPlayer: MediaPlayer? = null
    private var currentResId: Int? = null

    // Inicia o cambia la música
    fun start(context: Context, resId: Int, loop: Boolean = true, volume: Float = 0.5f) {
        // Si ya está reproduciendo la misma canción, no hacemos nada
        if (currentResId == resId && mediaPlayer?.isPlaying == true) return

        // Liberar si había otra canción
        mediaPlayer?.stop()
        mediaPlayer?.release()

        mediaPlayer = MediaPlayer.create(context, resId).apply {
            isLooping = loop
            setVolume(volume, volume)
            start()
        }
        currentResId = resId
    }

    // Pausar la música
    fun pause() {
        mediaPlayer?.pause()
    }

    // Reanudar la música
    fun resume() {
        mediaPlayer?.start()
    }

    // Detener y liberar recursos
    fun stop() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
        currentResId = null
    }
}
