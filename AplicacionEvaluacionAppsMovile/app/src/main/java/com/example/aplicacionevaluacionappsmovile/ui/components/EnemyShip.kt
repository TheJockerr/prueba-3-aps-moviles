package com.example.aplicacionevaluacionappsmovile.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import com.example.aplicacionevaluacionappsmovile.R

@Composable
fun EnemyShip(
    x: Float,
    y: Float
) {
    Image(
        painter = painterResource(id = R.drawable.flechita),
        contentDescription = "Enemy Ship",
        contentScale = ContentScale.Fit,
        modifier = Modifier.offset {
            IntOffset(
                x = x.toInt(),
                y = y.toInt()
            )
        }
    )
}

