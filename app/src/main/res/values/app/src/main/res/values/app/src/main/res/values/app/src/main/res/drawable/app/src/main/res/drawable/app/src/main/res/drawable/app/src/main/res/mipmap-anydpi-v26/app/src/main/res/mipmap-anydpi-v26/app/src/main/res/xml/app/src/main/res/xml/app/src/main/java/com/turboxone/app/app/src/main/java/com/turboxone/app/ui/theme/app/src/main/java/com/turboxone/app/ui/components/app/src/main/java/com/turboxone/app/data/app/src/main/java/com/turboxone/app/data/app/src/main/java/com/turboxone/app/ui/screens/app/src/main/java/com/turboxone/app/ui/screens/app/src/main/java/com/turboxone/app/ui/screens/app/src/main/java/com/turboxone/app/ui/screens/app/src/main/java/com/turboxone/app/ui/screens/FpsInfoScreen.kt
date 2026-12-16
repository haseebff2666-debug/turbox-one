package com.turboxone.app.ui.screens

import android.content.Context
import android.view.Display
import android.view.WindowManager
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext

@Composable
fun FpsInfoScreen() {
    val context = LocalContext.current
    val refreshRate = remember {
        val manager = context.getSystemService(Context.WINDOW_SERVICE) as WindowManager
        @Suppress("DEPRECATION")
        manager.defaultDisplay.refreshRate
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("FPS & DISPLAY INFO", color = Color(0xFF00E5FF), fontSize = 23.sp)
        Spacer(Modifier.height(20.dp))
        Text("Display refresh rate: ${refreshRate.toInt()} Hz")
        Spacer(Modifier.height(10.dp))
        Text("Note: This is display refresh rate, not actual game FPS.")
    }
}
