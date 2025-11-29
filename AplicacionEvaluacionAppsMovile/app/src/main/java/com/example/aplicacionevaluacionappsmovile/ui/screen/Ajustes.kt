package com.example.aplicacionevaluacionappsmovile.ui.screen

import android.content.Context
import android.media.AudioManager
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.aplicacionevaluacionappsmovile.R
import com.example.aplicacionevaluacionappsmovile.ui.components.VibracionBoton
import java.nio.file.WatchEvent


@Composable
fun Ajustes(navController: NavController){

    Column() {
        val context = LocalContext.current
        val audioManager = remember {
            context.getSystemService(Context.AUDIO_SERVICE) as AudioManager
        }

        IconButton(
            onClick = {navController.navigate("main") {
                // Elimina todo lo que está antes de "main" en la pila
                popUpTo("main") { inclusive = true }
                // Evita crear una nueva instancia de "main"
                launchSingleTop = true
            }  },
            modifier = Modifier
                .clip(CircleShape)
                .size(80.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.flechita),
                contentDescription = "Play",
                modifier = Modifier.fillMaxSize()
                    .scale(1.5f),
                contentScale = ContentScale.Crop
            )
        }


        VolumeSlider(audioManager)
        VibracionBoton()





    }
}

@Composable
fun VolumeSlider(audioManager: AudioManager) {
    val maxVolume = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
    val currentVolume = audioManager.getStreamVolume(AudioManager.STREAM_MUSIC)
    var sliderPosition by remember { mutableFloatStateOf(currentVolume.toFloat()) }

    Spacer(modifier = Modifier.height(100.dp))
    Box(
        modifier = Modifier
            .padding(24.dp)
            .fillMaxWidth()
            .border(
                width = 3.dp,
                color = Color.Red, // 🔹 borde visible
                shape = RoundedCornerShape(16.dp)
            )
            .background(
                color = Color(0xFF1A1A1A), // 🔹 color interior
                shape = RoundedCornerShape(16.dp)
            )
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(24.dp) // espacio interno
    ) {

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Card(
                shape = RoundedCornerShape(0.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFE066)),
                modifier = Modifier
                    .padding(0.dp)
                    .fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.volumen),
                        contentDescription = null,
                        modifier = Modifier.size(50.dp)
                    )
                    Slider(
                        value = sliderPosition,
                        onValueChange = {
                            sliderPosition = it
                            audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, it.toInt(), 0)
                        },
                        valueRange = 0f..maxVolume.toFloat(),
                        colors = SliderDefaults.colors(
                            thumbColor = Color.Red,
                            activeTrackColor = Color(0xFFFF5555),
                            inactiveTrackColor = Color(0xFF660000)
                        )
                    )
                }
            }


        }
    }
}
