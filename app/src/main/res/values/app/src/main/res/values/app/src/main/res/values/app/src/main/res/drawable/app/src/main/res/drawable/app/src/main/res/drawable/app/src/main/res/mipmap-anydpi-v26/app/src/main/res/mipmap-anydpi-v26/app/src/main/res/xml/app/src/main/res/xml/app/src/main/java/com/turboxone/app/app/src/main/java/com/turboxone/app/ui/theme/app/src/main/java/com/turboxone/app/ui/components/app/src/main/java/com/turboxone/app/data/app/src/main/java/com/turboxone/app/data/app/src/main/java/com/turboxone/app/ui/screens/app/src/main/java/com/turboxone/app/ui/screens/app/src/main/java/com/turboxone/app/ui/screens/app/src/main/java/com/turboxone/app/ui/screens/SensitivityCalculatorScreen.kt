package com.turboxone.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SensitivityCalculatorScreen() {
    var device by remember { mutableStateOf("Samsung Galaxy A12") }
    var game by remember { mutableStateOf("Free Fire") }

    Column(
        Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text(
            "SENSITIVITY CALCULATOR",
            color = Color(0xFF00E5FF),
            fontSize = 22.sp
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = device,
            onValueChange = { device = it },
            label = { Text("Device model") }
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = game,
            onValueChange = { game = it },
            label = { Text("Game name") }
        )

        Spacer(Modifier.height(16.dp))

        Text("Enter your game settings to keep a record.")
    }
}
