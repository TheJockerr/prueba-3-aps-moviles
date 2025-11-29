package com.example.aplicacionevaluacionappsmovile.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.aplicacionevaluacionappsmovile.R
import kotlinx.coroutines.delay

@Composable
fun Cuenta(navController: NavController) {
    var visible by remember { mutableStateOf(false) }

    // Animación de aparición suave al abrir la pantalla
    LaunchedEffect(Unit) {
        delay(150)
        visible = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF101820))
            .padding(16.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {

            // 🔙 Botón para volver
            IconButton(
                onClick = {
                    navController.navigate("main") {
                        popUpTo("main") { inclusive = true }
                        launchSingleTop = true
                    }
                },
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(top = 8.dp)
                    .size(64.dp)
                    .clip(CircleShape)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.flechita),
                    contentDescription = "Volver",
                    modifier = Modifier
                        .fillMaxSize()
                        .scale(1.4f),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(60.dp))

            // Texto animado de bienvenida
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(animationSpec = spring()) + slideInVertically(initialOffsetY = { -50 }),
                exit = fadeOut()
            ) {
                Text(
                    text = "¡Bienvenido!",
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                )
            }

            Spacer(modifier = Modifier.height(48.dp))

            // 🟦 Botones con entrada animada secuencial
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(animationSpec = spring()) + slideInVertically(initialOffsetY = { 50 }),
                exit = fadeOut()
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    AnimatedButton(
                        text = "Iniciar Sesión",
                        color = Color(0xFF00C4FF)
                    ) {
                        navController.navigate("login")
                    }

                    AnimatedButton(
                        text = "Registrarse",
                        color = Color(0xFFFF9800)
                    ) {
                        navController.navigate("registro")
                    }
                }
            }
        }
    }
}

@Composable
fun AnimatedButton(
    text: String,
    color: Color,
    onClick: () -> Unit
) {
    var pressed by remember { mutableStateOf(false) }

    // Escala con rebote al presionar
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.95f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        )
    )

    // Elevación animada
    val elevation by animateFloatAsState(
        targetValue = if (pressed) 2f else 8f,
        animationSpec = spring()
    )

    Button(
        onClick = onClick,
        modifier = Modifier
            .scale(scale)
            .width(240.dp)
            .height(55.dp),
        colors = ButtonDefaults.buttonColors(containerColor = color),
        shape = RoundedCornerShape(50.dp),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = elevation.dp,
            pressedElevation = 2.dp
        ),
        interactionSource = remember {
            MutableInteractionSource()
        }.also { source ->
            LaunchedEffect(source) {
                source.interactions.collect { interaction ->
                    pressed = interaction is PressInteraction.Press
                }
            }
        }
    ) {
        Text(
            text = text,
            color = Color.Black,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
