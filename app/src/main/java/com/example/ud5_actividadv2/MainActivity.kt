package com.example.ud5_actividadv2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.ud5_actividadv2.AlphaAnimationActivity
import com.example.ud5_actividadv2.ColorAnimationActivity
import com.example.ud5_actividadv2.CounterAnimationActivity
import com.example.ud5_actividadv2.CrossfadeActivity
import com.example.ud5_actividadv2.ExpandableActivity
import com.example.ud5_actividadv2.VisibilityAnimationActivity


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MainMenuScreen()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainMenuScreen() {

    val context = LocalContext.current  // ← Obtenemos contexto UNA vez

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Menú Principal") })
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Button(
                onClick = { context.startActivity(Intent(context, ColorAnimationActivity::class.java)) },
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .padding(vertical = 8.dp)
            ) { Text("Color Animation") }

            Button(
                onClick = { context.startActivity(Intent(context, AlphaAnimationActivity::class.java)) },
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .padding(vertical = 8.dp)
            ) { Text("Alpha Animation") }

            Button(
                onClick = { context.startActivity(Intent(context, VisibilityAnimationActivity::class.java)) },
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .padding(vertical = 8.dp)
            ) { Text("Visibility Animation") }

            Button(
                onClick = { context.startActivity(Intent(context, CounterAnimationActivity::class.java)) },
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .padding(vertical = 8.dp)
            ) { Text("Counter Animation") }

            Button(
                onClick = { context.startActivity(Intent(context, CrossfadeActivity::class.java)) },
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .padding(vertical = 8.dp)
            ) { Text("Crossfade Animation") }

            Button(
                onClick = { context.startActivity(Intent(context, ExpandableActivity::class.java)) },
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .padding(vertical = 8.dp)
            ) { Text("Expandable Animation") }
        }
    }
}
