package com.example.ud5_actividadv2

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.animation.core.tween

class AlphaAnimationActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AlphaAnimationScreen(activity = this)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlphaAnimationScreen(activity: Activity) {

    var visible by remember { mutableStateOf(true) }

    val alphaAnimado by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 600),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Animación Alpha") },
                navigationIcon = {
                    IconButton(onClick = { activity.finish() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {

            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                Box(
                    modifier = Modifier
                        .size(150.dp)
                        .background(Color.Blue)
                        .alpha(alphaAnimado)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(onClick = {
                    visible = !visible
                    println("VISIBLE CAMBIO A → $visible")
                }) {
                    Text("Cambiar opacidad")
                }

            }
        }
    }
}
