package com.example.aplicacionevaluacionappsmovile.ui.screen

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.*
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
fun LoginScreen(navController: NavController, viewModel: UsuarioViewModel) {

    // -------------------------------
    //  ESTADOS
    // -------------------------------
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val usuario by viewModel.usuarioLogueado.collectAsState()
    val errorMsg by viewModel.error.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState(initial = false)

    val interactionSource = remember { MutableInteractionSource() }
    var isPressed by remember { mutableStateOf(false) }

    // Detectar presión del botón
    LaunchedEffect(interactionSource) {
        interactionSource.interactions.collect { interaction ->
            when (interaction) {
                is PressInteraction.Press -> isPressed = true
                is PressInteraction.Release, is PressInteraction.Cancel -> isPressed = false
            }
        }
    }

    // -------------------------------
    //  ANIMACIONES DE BOTÓN
    // -------------------------------
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        animationSpec = tween(120)
    )

    val targetColor = when {
        isLoading -> Color(0xFF8B0000)
        isPressed -> Color(0xFFB71C1C)
        else -> Color(0xFFD32F2F)
    }

    val backgroundColor by animateColorAsState(
        targetValue = targetColor,
        animationSpec = tween(200)
    )

    // Auto-login desde SQLite
    LaunchedEffect(Unit) {
        viewModel.cargarUsuarioLocal()
    }

    // -------------------------------
    //  UI PRINCIPAL
    // -------------------------------
    Column(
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
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Botón volver
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start
        ) {
            IconButton(
                onClick = {
                    navController.navigate("cuenta") {
                        popUpTo("cuenta") { inclusive = true }
                    }
                },
                modifier = Modifier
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
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Título
        Text(
            text = "Iniciar Sesión",
            style = MaterialTheme.typography.headlineSmall,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(24.dp))

        // -------------------------------
        //  CAMPOS DE TEXTO
        // -------------------------------
        TextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Usuario", color = Color.DarkGray) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color(0xFFD32F2F),
                unfocusedIndicatorColor = Color.Gray,
                cursorColor = Color(0xFFD32F2F)
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        TextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña", color = Color.DarkGray) },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color(0xFFD32F2F),
                unfocusedIndicatorColor = Color.Gray,
                cursorColor = Color(0xFFD32F2F)
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        // -------------------------------
        //  BOTÓN LOGIN
        // -------------------------------
        Button(
            onClick = {
                if (!isLoading && username.isNotBlank() && password.isNotBlank()) {
                    viewModel.login(username.trim(), password.trim())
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
                Text("Iniciando...")
            } else {
                Text("Iniciar sesión")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mensajes de error
        errorMsg?.let {
            Text(
                text = it,
                color = Color.Red,
                modifier = Modifier.padding(8.dp)
            )
        }

        // Navegación al iniciar sesión
        usuario?.let {
            LaunchedEffect(it) {
                navController.navigate("home") {
                    popUpTo("main") { inclusive = false } // mantiene MAIN
                    launchSingleTop = true
                }
            }
        }
    }
}
