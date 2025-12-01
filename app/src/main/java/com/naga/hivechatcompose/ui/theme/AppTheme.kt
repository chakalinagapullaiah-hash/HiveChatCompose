package com.naga.hivechatcompose.ui.theme

import androidx.compose.runtime.Composable
import com.naga.hivechatcompose.ui.chat.AppThemeMode

@Composable
fun AppTheme(mode: AppThemeMode, content: @Composable () -> Unit) {
    // Choose and apply the correct theme based on the current AppThemeMode
    when (mode) {
        AppThemeMode.LIGHT -> LightTheme(content)             // Light theme for normal display
        AppThemeMode.DARK -> DarkTheme(content)               // Dark theme for low-light or night mode
        AppThemeMode.HIGH_CONTRAST -> HighContrastTheme(content) // High contrast theme for accessibility
    }
}
