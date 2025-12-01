package com.naga.hivechatcompose.ui.chat

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.naga.hivechatcompose.ui.chat.components.MessageInput
import com.naga.hivechatcompose.ui.chat.layouts.BeehiveHexLayout
import com.naga.hivechatcompose.ui.chat.layouts.ClassicChatLayout
import com.naga.hivechatcompose.ui.chat.layouts.CompactBubbleLayout
import androidx.compose.material.icons.Icons

import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.ViewModule

import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(viewModel: ChatViewModel) {
    // Collect the current state from the ViewModel
    val state by viewModel.state.collectAsState()


    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Hive Chat",
                          fontWeight = FontWeight.Bold) },
                actions = {
                    // Switch chat layout on icon click
                    IconButton(onClick = {
                        val next = when (state.layoutMode) {
                            ChatLayoutMode.CLASSIC -> ChatLayoutMode.COMPACT
                            ChatLayoutMode.COMPACT -> ChatLayoutMode.BEEHIVE
                            ChatLayoutMode.BEEHIVE -> ChatLayoutMode.CLASSIC
                        }
                        viewModel.switchLayout(next)
                    }) {
                        Icon(Icons.Filled.ViewModule, contentDescription = null)
                    }
                    // Switch app theme on icon click
                    IconButton(onClick = {
                        val next = when (state.themeMode) {
                            AppThemeMode.LIGHT -> AppThemeMode.DARK
                            AppThemeMode.DARK -> AppThemeMode.HIGH_CONTRAST
                            AppThemeMode.HIGH_CONTRAST -> AppThemeMode.LIGHT
                        }
                        viewModel.switchTheme(next)
                    }) {
                        Icon(Icons.Filled.Palette, contentDescription = null)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        // Bottom input bar with theme-aware colors
        bottomBar = {
            Surface(
                color = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface,
                tonalElevation = 4.dp
            ) {
                MessageInput(
                    value = state.input,
                    onValueChange = viewModel::updateInput,
                    onSend = { viewModel.sendMessage(state.input) }
                )
            }
        }
    ) { padding ->
        // Show empty state if there are no messages
        if (state.messages.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "No messages yet. Start chatting!",
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        } else {
            // Display messages based on selected layout mode
            when (state.layoutMode) {
                ChatLayoutMode.CLASSIC -> ClassicChatLayout(state.messages, padding)
                ChatLayoutMode.COMPACT -> CompactBubbleLayout(state.messages, padding)
                ChatLayoutMode.BEEHIVE -> BeehiveHexLayout(state.messages, padding)
            }
        }
    }
}
