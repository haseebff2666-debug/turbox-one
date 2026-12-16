package com.turboxone.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AimLabScreen() {
    var score by remember { mutableIntStateOf(0) }

    Column(
        Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("AIM LAB", color = Color(0xFF00E5FF), fontSize = 26.sp)
        Spacer(Modifier.height(16.dp))
        Text("Tap the target to practice your reaction")
        Spacer(Modifier.height(30.dp))

        Box(
            Modifier.size(130.dp)
                .background(Color(0xFF102A36), CircleShape)
                .clickable { score++ },
            contentAlignment = Alignment.Center
        ) {
            Text("TARGET", color = Color(0xFF00E5FF))
        }

        Spacer(Modifier.height(20.dp))
        Text("Score: $score", color = Color.White, fontSize = 22.sp)
    }
}
