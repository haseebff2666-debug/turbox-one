package com.turboxone.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Cyan = Color(0xFF00E5FF)
private val Dark = Color(0xFF070B10)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                TurboxHome()
            }
        }
    }
}

@Composable
fun TurboxHome() {
    var selected by remember { mutableStateOf("Home") }
    val pages = listOf(
        "Home", "Turbo Center", "Aim Lab",
        "Sensitivity", "FPS Info", "Touch Test",
        "Gaming Tools", "Text Editor", "Settings"
    )

    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(Dark)
    ) {
        Column(
            modifier = Modifier
                .width(112.dp)
                .fillMaxHeight()
                .padding(8.dp)
        ) {
            Text(
                "TURBOX",
                color = Cyan,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(18.dp))

            pages.forEach { page ->
                TextButton(
                    onClick = { selected = page },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        page,
                        color = if (selected == page) Cyan else Color.White,
                        fontSize = 11.sp
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp)
        ) {
            Text(
                selected,
                color = Cyan,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(20.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF101B26)
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text(
                        "WELCOME TO TURBOX ONE",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "Your Gaming Companion",
                        color = Cyan
                    )
                }
            }

            Spacer(Modifier.height(20.dp))
            Text(
                "Selected: $selected",
                color = Color.White
            )
            Text(
                "Legal gaming tools only",
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
    }
}
