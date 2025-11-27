package com.example.ud5_actividadv2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class ColorAnimationActivity : ComponentActivity() {  // ← Activity de demostración
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ColorAnimationScreen()  // ← Mostramos la pantalla con la animación de color
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)  // ← Necesario porque TopAppBar aún es experimental
@Composable
fun ColorAnimationScreen() {

    // Variable booleana
    var cambiado by remember { mutableStateOf(false) }

    // la val que hace que cambie de clor
    val colorAnimado by animateColorAsState(
        targetValue = if (cambiado) Color.Red
        else Color.Blue,
        label = "animacionColor"
    )

    val context = LocalContext.current
    val activity = context as? ComponentActivity

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorAnimado),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {

        TopAppBar(
            title = { Text("Animación de Color") },
            navigationIcon = {
                IconButton(onClick = { activity?.finish() }) {
                    Icon(Icons.Filled.ArrowBack, contentDescription = "Volver")
                }
            }
        )

        Spacer(modifier = Modifier.height(80.dp))

        Button(onClick = { cambiado = !cambiado }) {
            Text("Cambiar color")
        }
    }
}
