package com.example.aplicacionevaluacionappsmovile.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// 🎨 Paleta principal — rojo como identidad
private val RedPrimary = Color(0xFFD32F2F)
private val RedDark = Color(0xFFB71C1C)
private val RedLight = Color(0xFFFFCDD2)

// 🌙 Modo oscuro
private val DarkColorScheme = darkColorScheme(
    primary = RedLight,
    onPrimary = Color.Black,
    secondary = Color(0xFFE57373),
    onSecondary = Color.Black,
    background = Color(0xFF121212),
    onBackground = Color(0xFFF5F5F5),
    surface = Color(0xFF1E1E1E),
    onSurface = Color.White,
    error = Color(0xFFFF5252),
    onError = Color.Black
)

// ☀️ Modo claro
private val LightColorScheme = lightColorScheme(
    primary = RedPrimary,
    onPrimary = Color.White,
    secondary = Color(0xFFF44336),
    onSecondary = Color.White,
    background = Color(0xFFFFEBEE),  // fondo rosado claro suave
    onBackground = Color(0xFF1C1B1F),
    surface = Color.White,
    onSurface = Color.Black,
    error = Color(0xFFD32F2F),
    onError = Color.White
)

// 🧠 Tema principal
@Composable
fun AplicacionEvaluacionAppsMovileTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context)
            else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
