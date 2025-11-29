package com.example.aplicacionevaluacionappsmovile.ui.components

import android.view.ViewGroup
import androidx.annotation.RawRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem
import com.google.android.exoplayer2.ui.PlayerView
import com.google.android.exoplayer2.upstream.RawResourceDataSource

@Composable
fun VideoBackground(
    @RawRes videoRes: Int,
    showVideo: Boolean, // Estado que controla si el video se debe mostrar o no
    modifier: Modifier = Modifier,
    onPlayerReady: ((ExoPlayer) -> Unit)? = null, // Callback opcional
    content: @Composable () -> Unit
) {
    val context = LocalContext.current

    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            val videoUri = RawResourceDataSource.buildRawResourceUri(videoRes)
            val mediaItem = MediaItem.fromUri(videoUri)
            setMediaItem(mediaItem)
            repeatMode = ExoPlayer.REPEAT_MODE_ALL
            volume = 0f
            playWhenReady = true
            prepare()
        }
    }

    // Notificamos cuando el player está listo
    LaunchedEffect(exoPlayer) {
        onPlayerReady?.invoke(exoPlayer)
    }

    DisposableEffect(Unit) {
        onDispose {
            exoPlayer.release()
        }
    }

    Box(modifier = modifier) {
        if (showVideo) {
            // Si showVideo es true, mostramos el video
            AndroidView(
                factory = { ctx ->
                    PlayerView(ctx).apply {
                        resizeMode = com.google.android.exoplayer2.ui.AspectRatioFrameLayout.RESIZE_MODE_FILL
                        player = exoPlayer
                        useController = false
                    }
                },
                modifier = Modifier.matchParentSize() // El video ocupa toda la pantalla
            )
        }
        // El contenido que se renderiza encima del video
        content()
    }
}
