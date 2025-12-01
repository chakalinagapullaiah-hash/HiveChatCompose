package com.naga.hivechatcompose.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Define the dark color palette for the app
private val DarkColors = darkColorScheme(
    primary = Color(0xFFE08DCF),   // Primary accent color (e.g., buttons, highlights)
    secondary = Color(0xFF65B8FC), // Secondary accent color for complementary elements
    background = Color(0xFF121212),// Main background for dark mode
    surface = Color(0xFF1E1E1E),   // Surface color for cards, sheets, and menus
)

@Composable
fun DarkTheme(content: @Composable () -> Unit) {
    // Apply the dark color scheme using Material3's MaterialTheme
    MaterialTheme(
        colorScheme = DarkColors,
        content = content // Wrap the given composable content in this dark theme
    )
}
