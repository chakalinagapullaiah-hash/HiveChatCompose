package com.naga.hivechatcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import com.naga.hivechatcompose.ui.chat.ChatScreen
import com.naga.hivechatcompose.ui.chat.ChatViewModel
import com.naga.hivechatcompose.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enable edge-to-edge mode so the UI can extend behind system bars for a modern look
        enableEdgeToEdge()

        // Set the Compose content for this activity
        setContent {
            // Obtain the ChatViewModel and collect its state for UI updates
            val vm: ChatViewModel = viewModel()
            val state = vm.state.collectAsState().value

            // Apply the current theme and display the main chat screen
            AppTheme(state.themeMode) {
                ChatScreen(viewModel = vm)
            }
        }
    }
}