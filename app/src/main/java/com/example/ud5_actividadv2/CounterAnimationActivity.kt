package com.example.ud5_actividadv2

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.animation.core.tween


class CounterAnimationActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CounterAnimationScreen(activity = this)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CounterAnimationScreen(activity: Activity) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Contador Animado") },
                navigationIcon = {
                    IconButton(onClick = { activity.finish() }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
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
            var counter by remember { mutableStateOf(0) }
            val animatedCounter by animateIntAsState(
                targetValue = counter,
                animationSpec = tween(
                    durationMillis = 1000 //PARA QUE TARDE UN SEGUNDO EN CAMBIAR
                )
            )

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "$animatedCounter",
                    fontSize = 50.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(onClick = { counter += 1 }) {
                    Text("Aumentar")
                }
            }
        }
    }
}
