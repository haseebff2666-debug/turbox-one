package com.turboxone.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "TURBOX ONE",
            color = Color(0xFF00E5FF),
            fontSize = 28.sp
        )

        Spacer(Modifier.height(16.dp))

        Text(
            "Welcome to your Gaming Dashboard",
            color = Color.White
        )

        Spacer(Modifier.height(20.dp))

        Card {
            Column(Modifier.padding(16.dp)) {
                Text("Gaming Companion")
                Text("Device information and gaming tools")
            }
        }
    }
}
