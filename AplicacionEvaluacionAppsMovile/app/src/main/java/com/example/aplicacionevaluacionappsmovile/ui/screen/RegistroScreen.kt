package com.example.aplicacionevaluacionappsmovile.ui.screen

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.Interaction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.aplicacionevaluacionappsmovile.R
import com.example.aplicacionevaluacionappsmovile.viewmodel.UsuarioViewModel

@Composable
fun RegistroScreen(navController: NavController, viewModel: UsuarioViewModel) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val usuario by viewModel.usuarioLogueado.collectAsState()
    val errorMsg by viewModel.error.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState(initial = false)

    // --- Interacción del botón ---
    val interactionSource = remember { MutableInteractionSource() }
    var isPressed by remember { mutableStateOf(false) }

    LaunchedEffect(interactionSource) {
        interactionSource.interactions.collect { interaction: Interaction ->
            when (interaction) {
                is PressInteraction.Press -> isPressed = true
                is PressInteraction.Release, is PressInteraction.Cancel -> isPressed = false
            }
        }
    }

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        animationSpec = tween(120)
    )

    val targetColor = when {
        isLoading -> Color(0xFF8B0000)
        isPressed -> Color(0xFFB71C1C)
        else -> Color(0xFFD32F2F)
    }
    val backgroundColor by animateColorAsState(targetColor, tween(200))

    // --- UI ---
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFFFFEBEE),
                        Color(0xFFFFCDD2)
                    )
                )
            )
    ) {

        // ⬅️ FLECHA VOLVER
        IconButton(
            onClick = {
                navController.navigate("cuenta") {
                    popUpTo("cuenta") { inclusive = true }
                    launchSingleTop = true
                }
            },
            modifier = Modifier
                .padding(16.dp)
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

        // CONTENIDO PRINCIPAL
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Registro de Usuario",
                style = MaterialTheme.typography.headlineSmall,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Usuario
            TextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Usuario", color = Color.DarkGray) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = Color(0xFFD32F2F),
                    unfocusedIndicatorColor = Color.Gray,
                    cursorColor = Color(0xFFD32F2F),
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Contraseña
            TextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña", color = Color.DarkGray) },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = Color(0xFFD32F2F),
                    unfocusedIndicatorColor = Color.Gray,
                    cursorColor = Color(0xFFD32F2F),
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // --- Botón registrar ---
            Button(
                onClick = {
                    if (!isLoading && username.isNotBlank() && password.isNotBlank()) {
                        viewModel.registrarUsuario(username.trim(), password.trim())
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .scale(scale),
                colors = ButtonDefaults.buttonColors(
                    containerColor = backgroundColor,
                    contentColor = Color.White
                ),
                interactionSource = interactionSource,
                enabled = !isLoading
            ) {

                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("Registrando...")
                } else {
                    Text("Registrar")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // --- Mensajes ---
            errorMsg?.let {
                Text(
                    text = it,
                    color = Color.Red,
                    modifier = Modifier.padding(8.dp)
                )
            }

            usuario?.let {
                Text(
                    text = "Usuario registrado correctamente: ${it.username}",
                    color = Color(0xFF2E7D32),
                    modifier = Modifier.padding(8.dp)
                )

                // Navegación automática opcional:
                LaunchedEffect(it) {
                    navController.navigate("home") {
                        popUpTo("main") { inclusive = false } // mantiene MAIN
                        launchSingleTop = true
                    }
                }
            }
        }
    }
}
