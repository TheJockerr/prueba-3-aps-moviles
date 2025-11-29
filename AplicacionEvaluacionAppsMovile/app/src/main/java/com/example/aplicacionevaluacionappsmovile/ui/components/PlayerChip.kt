package com.example.aplicacionevaluacionappsmovile.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

@Composable
fun PlayerShip(xPx: Float) {
    val density = LocalDensity.current

    Box(
        modifier = Modifier
            .offset {
                IntOffset(
                    xPx.roundToInt(), // ← Correcto: usando px reales
                    0                 // ← No mover vertical
                )
            }
            .size(50.dp)
            .background(Color.Cyan)
    )
}


