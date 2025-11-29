package com.example.aplicacionevaluacionappsmovile.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer

object AnimacionColores {

    @Composable
    fun scaleAnimation(pressed: Boolean): Float {
        val scale by animateFloatAsState(
            targetValue = if (pressed) 1.2f else 1f,
            animationSpec = tween(300)
        )
        return scale
    }
}
