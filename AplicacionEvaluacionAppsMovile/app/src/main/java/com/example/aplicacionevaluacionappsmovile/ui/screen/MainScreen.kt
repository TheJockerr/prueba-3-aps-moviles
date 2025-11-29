package com.example.aplicacionevaluacionappsmovile.ui.screen

import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.media3.exoplayer.ExoPlayer
import androidx.navigation.NavController
import com.example.aplicacionevaluacionappsmovile.R
import com.example.aplicacionevaluacionappsmovile.ui.components.VideoBackground
import kotlinx.coroutines.delay
import androidx.compose.material3.*
import androidx.compose.ui.platform.LocalContext
import com.example.aplicacionevaluacionappsmovile.ui.components.ClickToAnimatePixelArt
import com.example.aplicacionevaluacionappsmovile.ui.components.MusicManager
import com.example.aplicacionevaluacionappsmovile.viewmodel.UsuarioViewModel
import kotlinx.coroutines.launch

@Composable
fun MainScreen(navController: NavController, usuarioViewModel: UsuarioViewModel) {

    val usuarioLogueado by usuarioViewModel.usuarioLogueado.collectAsState()
    val context = LocalContext.current
    var showVideo by remember { mutableStateOf(true) }

    // 🎵 Música de fondo del menú
    DisposableEffect(Unit) {
        MusicManager.start(context, R.raw.musica_menu)

        onDispose {
            // Si quieres que la música siga sonando al navegar, comenta esto
            // MusicManager.stop()
        }
    }

    // Controla si el video está visible o no

    // Contenido principal de la pantalla
    Box(Modifier.fillMaxSize()) {

        // Video Background que se controla con showVideo

        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = painterResource(id = R.drawable.fondo_main),
                contentDescription = null,
                contentScale = ContentScale.Inside,
                modifier = Modifier.matchParentSize()
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {
                // ⚙️ Botón ajustes
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            showVideo = !showVideo // Cambiar el estado del video
                            navController.navigate("ajustes") // Navegar

                        },
                        modifier = Modifier
                            .background(Color(0xFF4CAF50), shape = CircleShape)
                            .clip(CircleShape)
                            .size(80.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ajustes),
                            contentDescription = "Ajustes",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }
                }

                Spacer(modifier = Modifier.height(130.dp))

                //
                Image(
                    painter = painterResource(id = R.drawable.kdc),
                    contentDescription = "Logo",
                    modifier = Modifier
                        .size(100.dp)
                        .scale(6f),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(70.dp))

                // 🎮 Botones redondos
                Row(
                    modifier = Modifier.wrapContentWidth(),
                    horizontalArrangement = Arrangement.spacedBy((-30).dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Botón para desactivar/activar video
                    ScalableCircularButton(
                        size = 130.dp,
                        scale = 0.6f,
                        imageRes = R.drawable.ranking,
                        onClick = {
                            showVideo = !showVideo // Cambiar el estado del video
                            navController.navigate("clasificaciones")
                        }
                    )

                    Spacer(modifier = Modifier.width(35.dp))

                    ScalableCircularButton(
                        size = 130.dp,
                        scale = 1.4f,
                        imageRes = R.drawable.boton_play,
                        onClick = {

                            MusicManager.stop()
                            showVideo = !showVideo // Cambiar el estado del video
                            navController.navigate("play"){
                                popUpTo("main") { inclusive = true }
                                launchSingleTop = true
                            }
                        }
                    )

                    Spacer(modifier = Modifier.width(35.dp))

                    ScalableCircularButton(
                        size = 130.dp,
                        scale = 0.6f,
                        imageRes = R.drawable.cuenta,
                        onClick = {
                            showVideo = !showVideo

                            val usuario = usuarioLogueado
                            if (usuario != null) {
                                navController.navigate("home")
                            } else {
                                navController.navigate("cuenta")
                            }
                        }
                    )
                }
            }
        }
    }
}









@Composable
fun ScalableCircularButton(
    size: Dp,
    scale: Float,
    imageRes: Int,
    onClick: () -> Unit
) {
    var pressed by remember { mutableStateOf(false) }

    val animatedScale by animateFloatAsState(
        targetValue = if (pressed) scale * 0.95f else scale,
        animationSpec = tween(durationMillis = 150),
        label = ""
    )

    Box(
        modifier = Modifier
            .size(size)
            .graphicsLayer {
                scaleX = animatedScale
                scaleY = animatedScale
            }
            .clip(CircleShape)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) {
                pressed = true
                onClick()
                pressed = false
            }
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}
