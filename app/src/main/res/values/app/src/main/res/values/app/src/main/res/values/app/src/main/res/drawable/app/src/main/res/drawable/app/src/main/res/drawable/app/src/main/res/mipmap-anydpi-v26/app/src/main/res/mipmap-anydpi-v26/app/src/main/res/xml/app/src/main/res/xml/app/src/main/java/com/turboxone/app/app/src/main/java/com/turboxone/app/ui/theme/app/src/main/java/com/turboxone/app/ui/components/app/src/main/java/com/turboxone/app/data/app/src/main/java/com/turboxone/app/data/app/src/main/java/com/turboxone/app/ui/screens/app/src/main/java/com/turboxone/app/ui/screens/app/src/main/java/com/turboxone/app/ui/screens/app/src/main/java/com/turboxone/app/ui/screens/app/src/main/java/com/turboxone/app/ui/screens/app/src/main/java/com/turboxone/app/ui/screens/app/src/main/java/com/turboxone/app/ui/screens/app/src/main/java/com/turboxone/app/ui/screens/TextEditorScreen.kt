package com.turboxone.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TextEditorScreen() {
    var text by remember { mutableStateOf("") }

    Column(
        Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text("TEXT EDITOR", color = Color(0xFF00E5FF), fontSize = 25.sp)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Write your notes here") },
            modifier = Modifier.fillMaxWidth().height(220.dp)
        )

        Spacer(Modifier.height(12.dp))
        Text("Characters: ${text.length}", color = Color.White)
    }
}
