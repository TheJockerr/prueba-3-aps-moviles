package com.example.aplicacionevaluacionappsmovile.ui.screen


import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
fun HomeScreen(
    navController: NavController,
    userName: String = "Usuario",
    puntaje: Int = 87,
    onLogout: () -> Unit = {}
) {
    var visible by remember { mutableStateOf(false) }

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

        // ⬅️ BOTÓN VOLVER
        IconButton(
            onClick = {
                navController.navigate("main") {
                    popUpTo("main") { inclusive = true }
                    launchSingleTop = true
                }
            },
            modifier = Modifier
                .align(Alignment.TopStart)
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

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // ⚡ TÍTULO BIENVENIDA
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(animationSpec = spring()) +
                        slideInVertically(initialOffsetY = { -50 }),
                exit = fadeOut()
            ) {
                Text(
                    text = "¡Hola, $userName!",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            // ⭐ PUNTAJE – TARJETA
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(animationSpec = spring()) +
                        slideInVertically(initialOffsetY = { 50 }),
                exit = fadeOut()
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .height(160.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1F2A34)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Tu Puntaje",
                            color = Color(0xFFB0BEC5),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "$puntaje pts",
                            color = Color(0xFF00E5FF),
                            fontSize = 48.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(50.dp))

            // 🔴 Botón Cerrar Sesión
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(animationSpec = spring()) +
                        slideInVertically(initialOffsetY = { 80 }),
                exit = fadeOut()
            ) {
                Button(
                    onClick = {
                        onLogout()
                        navController.navigate("cuenta") {
                            popUpTo("cuenta") { inclusive = true }
                            launchSingleTop = true
                        }
                    },
                    modifier = Modifier
                        .width(220.dp)
                        .height(55.dp),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF5252)
                    )
                ) {
                    Text(
                        text = "Cerrar Sesión",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
