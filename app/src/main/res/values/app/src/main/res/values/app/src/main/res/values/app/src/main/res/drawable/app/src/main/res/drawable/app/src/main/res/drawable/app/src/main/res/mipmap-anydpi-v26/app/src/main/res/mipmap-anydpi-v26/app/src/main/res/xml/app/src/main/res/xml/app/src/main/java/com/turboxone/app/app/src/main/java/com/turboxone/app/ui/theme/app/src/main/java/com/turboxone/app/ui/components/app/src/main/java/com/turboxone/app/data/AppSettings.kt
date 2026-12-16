package com.turboxone.app.data

data class AppSettings(
    val darkTheme: Boolean = true,
    val vibrationEnabled: Boolean = true,
    val soundEnabled: Boolean = true,
    val selectedGame: String = "Free Fire"
)
