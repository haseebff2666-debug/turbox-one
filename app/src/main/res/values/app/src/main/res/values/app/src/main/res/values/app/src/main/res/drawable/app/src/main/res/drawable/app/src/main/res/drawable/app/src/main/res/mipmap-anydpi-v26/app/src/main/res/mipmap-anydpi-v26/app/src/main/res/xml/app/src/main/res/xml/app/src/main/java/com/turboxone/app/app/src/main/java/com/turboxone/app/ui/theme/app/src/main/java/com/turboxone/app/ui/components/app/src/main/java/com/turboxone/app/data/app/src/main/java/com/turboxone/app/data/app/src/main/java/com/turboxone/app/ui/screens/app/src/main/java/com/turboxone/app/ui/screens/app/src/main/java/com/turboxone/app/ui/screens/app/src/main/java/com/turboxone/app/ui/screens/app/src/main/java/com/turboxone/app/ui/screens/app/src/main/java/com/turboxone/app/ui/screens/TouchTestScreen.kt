package com.turboxone.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TouchTestScreen() {
    var taps by remember { mutableIntStateOf(0) }

    Column(
        Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("TOUCH TEST", color = Color(0xFF00E5FF), fontSize = 25.sp)
        Spacer(Modifier.height(20.dp))

        Box(
            Modifier.fillMaxWidth()
                .height(220.dp)
                .background(Color(0xFF102A36), RoundedCornerShape(18.dp))
                .clickable { taps++ },
            contentAlignment = Alignment.Center
        ) {
            Text("TAP HERE", color = Color.White, fontSize = 22.sp)
        }

        Spacer(Modifier.height(20.dp))
        Text("Total taps: $taps", color = Color.White)
    }
}
