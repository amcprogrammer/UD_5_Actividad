package com.example.ud5_actividadv2

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class ExpandableActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ExpandableScreen(activity = this)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpandableScreen(activity: Activity) {
    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Expandable Text") },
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
                Text(
                    text = "Son Goku\nVolando, volando, siempre arriba\n" +
                            "¡Siempre arriba!\n" +
                            "na na na, tú y yo, lucharemos los dos\n" +
                            "Volando, volando, siempre arriba\n" +
                            "¡Siempre arriba!\n" +
                            "na na na, nunca a un amigo abandonaremos\n" +
                            "\n" +
                            "\n" +
                            "Juntos, podremos romper un iceberg\n" +
                            "Unamos nuestras manos\n" +
                            "combatamos al mal que nos persigue",
                    fontSize = 18.sp,
                    modifier = Modifier
                        .padding(16.dp)
                        .background(Color.LightGray)
                        .clickable { expanded = !expanded }
                        .animateContentSize()
                        .then(if (!expanded) Modifier.height(50.dp) else Modifier)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = if (expanded) "Mostrar menos" else "Mostrar más",
                    color = Color.Blue,
                    modifier = Modifier.clickable { expanded = !expanded }
                )
            }
        }
    }
}
