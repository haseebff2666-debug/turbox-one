package com.turboxone.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TurboCenterScreen() {
    Column(
        Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text(
            "TURBO CENTER",
            color = Color(0xFF00E5FF),
            fontSize = 25.sp
        )
        Spacer(Modifier.height(16.dp))
        Text("Gaming dashboard and device information")
        Spacer(Modifier.height(12.dp))
        Text("• Device status")
        Text("• Battery information")
        Text("• Storage information")
        Text("• Gaming tips")
    }
}
