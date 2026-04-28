package com.example.atvmu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.atvmu.ui.theme.AtvMuTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AtvMuTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PhysicsCalculator(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PhysicsCalculator(modifier: Modifier = Modifier) {
    var distance by remember { mutableStateOf("") }
    var speed by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }

    // 0: Distância, 1: Velocidade, 2: Tempo
    var selectedTarget by remember { mutableStateOf(0) }
    var resultText by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Calculadora de MU",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = distance,
            onValueChange = { distance = it },
            label = { Text("Distância (d)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            enabled = selectedTarget != 0
        )

        OutlinedTextField(
            value = speed,
            onValueChange = { speed = it },
            label = { Text("Velocidade (v)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            enabled = selectedTarget != 1
        )

        OutlinedTextField(
            value = time,
            onValueChange = { time = it },
            label = { Text("Tempo (t)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            enabled = selectedTarget != 2
        )

        Text(
            text = "O que deseja calcular?",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.align(Alignment.Start)
        )

        Column(modifier = Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = selectedTarget == 0,
                    onCheckedChange = { if (it) selectedTarget = 0 }
                )
                Text("Distância (d = v * t)")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = selectedTarget == 1,
                    onCheckedChange = { if (it) selectedTarget = 1 }
                )
                Text("Velocidade (v = d / t)")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = selectedTarget == 2,
                    onCheckedChange = { if (it) selectedTarget = 2 }
                )
                Text("Tempo (t = d / v)")
            }
        }

        Button(
            onClick = {
                val d = distance.toDoubleOrNull() ?: 0.0
                val v = speed.toDoubleOrNull() ?: 0.0
                val t = time.toDoubleOrNull() ?: 0.0

                resultText = when (selectedTarget) {
                    0 -> "Distância: ${v * t}"
                    1 -> if (t != 0.0) "Velocidade: ${d / t}" else "Erro: Tempo é 0"
                    2 -> if (v != 0.0) "Tempo: ${d / v}" else "Erro: Velocidade é 0"
                    else -> ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular")
        }

        if (resultText.isNotEmpty()) {
            Text(
                text = resultText,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}
