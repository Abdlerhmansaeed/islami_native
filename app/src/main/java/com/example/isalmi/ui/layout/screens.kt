package com.example.isalmi.ui.layout

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    data object Home : Screen("home", "Home", icon = Icons.Default.Home)
    data object Quran : Screen("quran", "Quran", icon = Icons.Default.Home)
    data object Sebha : Screen("sebha", "Sebha", icon = Icons.Default.Home)
    data object Radio : Screen("radio", "Radio", icon = Icons.Default.Home)
    data object Settings : Screen("settings", "Settings", icon = Icons.Default.Home)
}