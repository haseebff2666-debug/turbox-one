package com.turboxone.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GamingToolsScreen() {
    Column(
        Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text("GAMING TOOLS", color = Color(0xFF00E5FF), fontSize = 25.sp)
        Spacer(Modifier.height(18.dp))

        Card {
            Column(Modifier.padding(16.dp)) {
                Text("Device Information")
                Text("Check your phone specifications.")
            }
        }

        Spacer(Modifier.height(12.dp))

        Card {
            Column(Modifier.padding(16.dp)) {
                Text("Gaming Tips")
                Text("Close unused apps and keep your phone cool.")
            }
        }

        Spacer(Modifier.height(12.dp))

        Card {
            Column(Modifier.padding(16.dp)) {
                Text("Touch Test")
                Text("Test your screen touch response.")
            }
        }
    }
}
