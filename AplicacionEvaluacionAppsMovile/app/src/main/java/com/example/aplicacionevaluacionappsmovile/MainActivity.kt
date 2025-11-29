package com.example.aplicacionevaluacionappsmovile
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.aplicacionevaluacionappsmovile.navigation.AppNavigation
import com.example.aplicacionevaluacionappsmovile.ui.components.MusicManager
import com.example.aplicacionevaluacionappsmovile.ui.theme.AplicacionEvaluacionAppsMovileTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AplicacionEvaluacionAppsMovileTheme{
                Scaffold { innerPadding ->
                    // 🔥 Aquí insertamos el flujo de navegación en lugar de Greeting()
                    Box(modifier = Modifier.padding(paddingValues = innerPadding)) {
                        AppNavigation()
                    }
                }
            }
        }
    }
    override fun onPause() {
        super.onPause()
        MusicManager.pause()
    }

    override fun onResume() {
        super.onResume()
        MusicManager.resume()
    }

    override fun onDestroy() {
        super.onDestroy()
        MusicManager.stop()
    }

}
