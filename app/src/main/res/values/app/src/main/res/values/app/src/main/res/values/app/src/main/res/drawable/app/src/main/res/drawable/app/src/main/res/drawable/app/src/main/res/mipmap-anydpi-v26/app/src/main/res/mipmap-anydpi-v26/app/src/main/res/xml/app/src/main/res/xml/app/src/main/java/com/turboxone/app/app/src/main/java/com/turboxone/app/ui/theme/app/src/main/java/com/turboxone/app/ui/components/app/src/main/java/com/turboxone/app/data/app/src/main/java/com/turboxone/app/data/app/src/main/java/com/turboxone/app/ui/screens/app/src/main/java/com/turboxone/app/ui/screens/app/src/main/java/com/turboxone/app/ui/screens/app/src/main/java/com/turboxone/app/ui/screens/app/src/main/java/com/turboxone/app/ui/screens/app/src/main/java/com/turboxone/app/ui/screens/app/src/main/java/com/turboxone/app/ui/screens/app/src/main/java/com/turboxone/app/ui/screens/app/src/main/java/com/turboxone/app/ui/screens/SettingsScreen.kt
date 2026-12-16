package com.turboxone.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen() {
    var vibration by remember { mutableStateOf(true) }
    var notifications by remember { mutableStateOf(true) }

    Column(
        Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text("SETTINGS", color = Color(0xFF00E5FF), fontSize = 25.sp)

        Spacer(Modifier.height(20.dp))

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Vibration", color = Color.White)
            Switch(
                checked = vibration,
                onCheckedChange = { vibration = it }
            )
        }

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Notifications", color = Color.White)
            Switch(
                checked = notifications,
                onCheckedChange = { notifications = it }
            )
        }
    }
}
