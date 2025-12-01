package com.naga.hivechatcompose.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Light color palette for the app
private val LightColors = lightColorScheme(
    primary = Color(0xFF4CAF50),
    secondary = Color(0xFF2196F3),
    background = Color(0xFFF5F5F5),
    surface = Color.White,
)

@Composable
fun LightTheme(content: @Composable () -> Unit) {
    // Apply light theme to the given content
    MaterialTheme(
        colorScheme = LightColors,
        content = content
    )
}
