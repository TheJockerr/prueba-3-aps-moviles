package com.example.aplicacionevaluacionappsmovile.ui.screen
import com.example.aplicacionevaluacionappsmovile.ui.components.PlayerShip
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.aplicacionevaluacionappsmovile.ui.components.EnemyShip
import kotlin.random.Random


data class Enemy(
    var x: Float,
    var y: Float,
    val speed: Float
)

@Composable
fun Play(navController: NavController) {

    // ⭐ VELOCIDAD DE DESPLAZAMIENTO
    val moveSpeed = 1.9f   // <--- ajusta aquí la velocidad

    // Estados
    var playerX by remember { mutableStateOf(200f) }
    var lastDragX by remember { mutableStateOf<Float?>(null) }


    val puntaje = remember { generarPuntajeAleatorio() }

    // Para obtener medidas reales en píxeles
    val density = LocalDensity.current
    val screenWidthPx = with(density) { LocalConfiguration.current.screenWidthDp.dp.toPx() }

    // ⭐ Tamaño real del PlayerShip
    val shipSizePx = with(density) { 50.dp.toPx() }

    // ⭐ Límite real basado en el tamaño del ship
    val maxX = screenWidthPx - shipSizePx
    // ----------------------
    // ENEMIGOS (estado)
    // ----------------------
    val screenHeightPx = with(density) { LocalConfiguration.current.screenHeightDp.dp.toPx() }


    var enemies by remember {
        mutableStateOf(
            List(5) { spawnEnemy(screenWidthPx, screenHeightPx) }
        )
    }


    // ----------------------
    // Movimiento automático (IA)
    // ----------------------
    LaunchedEffect(Unit) {
        while (true) {
            enemies = enemies.map { enemy ->
                val newY = enemy.y + enemy.speed

                if (newY > screenHeightPx) {
                    // Respawn garantizado FUERA de pantalla
                    spawnEnemy(screenWidthPx, screenHeightPx)
                } else {
                    enemy.copy(y = newY)
                }
            }

            kotlinx.coroutines.delay(16L)
        }
    }




    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {

        // ⭐ TOP: Puntaje
        Text(
            text = "Puntaje: $puntaje",
            style = TextStyle(
                fontSize = 30.sp,
                color = Color.Red,
                fontWeight = FontWeight.Bold
            ),
            modifier = Modifier.padding(16.dp)
        )

        // ⭐ MIDDLE: Área del juego (nave va aquí)
        Spacer(modifier = Modifier.height(400.dp))
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.BottomStart  // ← IMPORTANTE
        ) {

            // Obtener el tamaño real de este Box (área donde está la nave)
            var gameWidthPx by remember { mutableStateOf(0f) }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .onGloballyPositioned { layout ->
                        gameWidthPx = layout.size.width.toFloat()
                    }
            ) {
                // ⭐ LÍMITE REAL DE MOVIMIENTO DENTRO DEL ÁREA
                val maxX = (gameWidthPx - shipSizePx).coerceAtLeast(0f)
                // ----------------------
                // DIBUJAR ENEMIGOS
                // ----------------------
                if (gameWidthPx > 0f) {
                    enemies.forEach { enemy ->

                        val enemyX = enemy.x.coerceIn(0f, gameWidthPx - shipSizePx)
                        val enemyY = enemy.y

                        EnemyShip(
                            x = enemyX,
                            y = enemyY
                        )
                    }
                }



                // ----------------------
                // DIBUJAR JUGADOR
                // ----------------------
                PlayerShip(playerX.coerceIn(0f, maxX))
            }
        }


        // ⭐ BOTONES (más adelante)
        Box(
            modifier = Modifier
                .height(80.dp)
                .fillMaxWidth()
                .background(Color.DarkGray),
            contentAlignment = Alignment.Center
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFF444444)),
                    contentAlignment = Alignment.Center
                ) { Text("B1", color = Color.White) }

                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFF555555)),
                    contentAlignment = Alignment.Center
                ) { Text("B2", color = Color.White) }

                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFF666666)),
                    contentAlignment = Alignment.Center
                ) { Text("B3", color = Color.White) }

                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFF777777)),
                    contentAlignment = Alignment.Center
                ) { Text("B4", color = Color.White) }
            }
        }


        // ⭐ JOYSTICK
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(Color(0x3300FF00))
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { offset ->
                            lastDragX = offset.x
                        },
                        onDragEnd = {
                            lastDragX = null
                        },
                        onDrag = { change, _ ->
                            val currentX = change.position.x
                            lastDragX?.let { prev ->

                                // Diferencia multiplicada por velocidad
                                val delta = (currentX - prev) * moveSpeed

                                var newX = playerX + delta

                                // ⭐ LÍMITES CORRECTOS EN PX
                                newX = newX.coerceIn(0f, maxX)

                                playerX = newX
                            }
                            lastDragX = currentX
                        }
                    )
                }
        )
    }
}

fun spawnEnemy(screenWidth: Float, screenHeight: Float): Enemy {
    val spawnY = -screenHeight - Random.nextFloat() * screenHeight

    // Mientras más alto el spawn, más velocidad le damos
    val distance = kotlin.math.abs(spawnY)
    val speed = (distance / screenHeight) * 3f + 2f
    // speed queda entre 2 y 5 aprox.

    return Enemy(
        x = Random.nextFloat() * screenWidth,
        y = spawnY,
        speed = speed
    )
}




// -------------------------
// Funciones de puntaje (tu código)
// -------------------------

@Composable
fun mostrarPuntaje() {
    val puntaje = generarPuntajeAleatorio()

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Puntaje: $puntaje",
            color = Color.Red
        )
    }
}

fun generarPuntajeAleatorio(): Int {
    return Random.nextInt(0, 10_000_000)
}
