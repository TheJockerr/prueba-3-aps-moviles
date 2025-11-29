package com.example.aplicacionevaluacionappsmovile.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aplicacionevaluacionappsmovile.ui.screen.Ajustes
import com.example.aplicacionevaluacionappsmovile.ui.screen.ClasificatitonScreen
import com.example.aplicacionevaluacionappsmovile.ui.screen.MainScreen
import com.example.aplicacionevaluacionappsmovile.ui.screen.RegistroScreen
import com.example.aplicacionevaluacionappsmovile.ui.screen.ResumenScreen
import com.example.aplicacionevaluacionappsmovile.ui.screen.Cuenta
import com.example.aplicacionevaluacionappsmovile.ui.screen.LoginScreen
import com.example.aplicacionevaluacionappsmovile.ui.screen.Play
import com.example.aplicacionevaluacionappsmovile.viewmodel.UsuarioViewModel
import com.example.aplicacionevaluacionappsmovile.viewmodel.UsuarioViewModelFactory
import com.example.aplicacionevaluacionappsmovile.ui.screen.HomeScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val context = LocalContext.current

    // Tu ViewModel (ya maneja login / usuario local / ranking)
    val usuarioViewModel: UsuarioViewModel = viewModel(
        factory = UsuarioViewModelFactory(context)
    )

    // Estado que indica si hay sesión
    val usuarioLogueado = usuarioViewModel.usuarioLogueado.collectAsState()

    // Si hay usuario en SQLite, cargarlo una vez al iniciar la app
    LaunchedEffect(Unit) {
        usuarioViewModel.cargarUsuarioLocal()
    }

    NavHost(
        navController = navController,
        startDestination = "main"
    ) {

        /**
         * 🏠 HOME
         */
        composable("home") {
            val usuario = usuarioLogueado.value

            HomeScreen(
                navController = navController,
                userName = usuario?.username ?: "Usuario",
                puntaje = usuario?.puntaje ?: 0,
                onLogout = {
                    usuarioViewModel.logout() // lo crearemos abajo
                    navController.navigate("cuenta") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            )
        }

        composable("main") {
            MainScreen(navController, usuarioViewModel)
        }


        composable("registro") {
            RegistroScreen(navController, usuarioViewModel)
        }

        composable("resumen") {
            ResumenScreen(usuarioViewModel)
        }

        composable("clasificaciones") {
            ClasificatitonScreen(navController, usuarioViewModel)
        }

        composable("ajustes") {
            Ajustes(navController)
        }

        composable("cuenta") {
            Cuenta(navController)
        }

        composable("play") {
            Play(navController)
        }

        composable("login") {
            LoginScreen(navController, usuarioViewModel)
        }
    }
}
