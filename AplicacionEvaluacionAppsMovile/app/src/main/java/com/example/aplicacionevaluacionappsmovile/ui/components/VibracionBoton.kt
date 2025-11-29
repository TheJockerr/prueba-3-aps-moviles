package com.example.aplicacionevaluacionappsmovile.ui.components

import android.Manifest
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import androidx.annotation.RequiresPermission
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.ui.res.painterResource
import com.example.aplicacionevaluacionappsmovile.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight

@Composable
fun VibracionBoton() {
    var isVibrationActive by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val vibrator = context.getSystemService(Vibrator::class.java)

    @RequiresPermission(Manifest.permission.VIBRATE)
    fun vibrar() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val vibrationEffect =
                VibrationEffect.createOneShot(500, VibrationEffect.DEFAULT_AMPLITUDE)
            vibrator?.vibrate(vibrationEffect)
        } else {
            vibrator?.vibrate(500)
        }
    }

    Box(
        modifier = Modifier
            .padding(24.dp)
            .fillMaxWidth()
            .border(
                width = 3.dp,
                color = Color.Red,
                shape = RoundedCornerShape(16.dp)
            )
            .background(
                color = Color(0xFF1A1A1A),
                shape = RoundedCornerShape(16.dp)
            )
            .shadow(
                elevation = 12.dp,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(24.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                shape = RoundedCornerShape(0.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFE066)),
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center // 👈 centra las imágenes
                ) {
                    // Imagen de vibración
                    val vibracionIcon = if (isVibrationActive) {
                        R.drawable.vibrar
                    } else {
                        R.drawable.no_vibrar
                    }

                    Image(
                        painter = painterResource(id = vibracionIcon),
                        contentDescription = "Estado de vibración",
                        modifier = Modifier
                            .size(104.dp) // tamaño uniforme
                            .padding(end = 16.dp) // espacio entre las imágenes
                    )

                    // Imagen del botón
                    val sprite = if (isVibrationActive) R.drawable.check else R.drawable.no_check

                    Image(
                        painter = painterResource(id = sprite),
                        contentDescription = "Botón de vibración",
                        modifier = Modifier
                            .size(64.dp) // mismo tamaño que la otra
                            .clickable {
                                isVibrationActive = !isVibrationActive
                                if (isVibrationActive) vibrar()
                            }
                    )
                }
            }
        }
    }
}
