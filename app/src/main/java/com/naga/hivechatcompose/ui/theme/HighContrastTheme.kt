package com.naga.hivechatcompose.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Define a high-contrast color palette for accessibility purposes
private val HighContrastColors = darkColorScheme(
    primary = Color.Yellow,     // Primary accent color for maximum visibility
    secondary = Color.Cyan,     // Secondary accent color for complementary elements
    background = Color.Black,   // Background set to black for high contrast
    surface = Color.Black,      // Surface elements also black to maintain strong contrast
)

@Composable
fun HighContrastTheme(content: @Composable () -> Unit) {
    // Apply the high-contrast color scheme with larger, bold typography for readability
    MaterialTheme(
        colorScheme = HighContrastColors,
        typography = Typography(
            bodyLarge = TextStyle(
                fontSize = 20.sp,           // Larger font size for better readability
                fontWeight = FontWeight.Bold // Bold text to enhance visibility
            )
        ),
        content = content // Wrap the provided composable content in this high-contrast theme
    )
}
