package com.example.aplicacionevaluacionappsmovile.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import com.example.aplicacionevaluacionappsmovile.R
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp


@Composable
fun ClickToAnimatePixelArt(isActive: MutableState<Boolean>) {
    val offsetX by animateDpAsState(
        targetValue = if (isActive.value) 20.dp else 0.dp,
        animationSpec = tween(800, easing = FastOutSlowInEasing)
    )

    Image(
        painter = painterResource(R.drawable.fondo_main),
        contentDescription = null,
        modifier = Modifier.offset(x = offsetX)
    )
}

// Variable que controla la animación
val isBackgroundActive = mutableStateOf(false)

