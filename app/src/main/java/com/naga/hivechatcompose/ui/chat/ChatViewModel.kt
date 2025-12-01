package com.naga.hivechatcompose.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.naga.hivechatcompose.data.messaging.MessageRepository
import com.naga.hivechatcompose.data.messaging.WebSocketMessagingClient
import com.naga.hivechatcompose.data.model.Message
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Defines available chat layouts
enum class ChatLayoutMode { CLASSIC, COMPACT, BEEHIVE }

// Defines available app themes
enum class AppThemeMode { LIGHT, DARK, HIGH_CONTRAST }

// Represents the current UI state of the chat screen
data class ChatUiState(
    val messages: List<Message> = emptyList(),              // List of messages in the chat
    val layoutMode: ChatLayoutMode = ChatLayoutMode.CLASSIC, // Current chat layout
    val themeMode: AppThemeMode = AppThemeMode.LIGHT,       // Current theme mode
    val input: String = ""                                   // Current input text
)

class ChatViewModel : ViewModel() {

    private val repo = MessageRepository(WebSocketMessagingClient()) // Handles message sending/receiving

    private val _state = MutableStateFlow(ChatUiState())  // Internal mutable state
    val state: StateFlow<ChatUiState> = _state           // Exposed immutable state

    init {
        repo.connect()          // Connect to WebSocket server
        observeIncoming()       // Start observing incoming messages
    }

    // Collects messages from repository and updates state
    private fun observeIncoming() {
        viewModelScope.launch {
            repo.messages.collect { msg ->
                _state.update { it.copy(messages = it.messages + msg) }
            }
        }
    }

    // Updates the input field as user types
    fun updateInput(value: String) {
        _state.update { it.copy(input = value) }
    }

    // Sends a message and resets input
    fun sendMessage(text: String) {
        if (text.isBlank()) return

        val msg = Message(
            senderId = "me",
            senderName = "Me",
            isMe = true,
            text = text
        )
        repo.send(msg)
        _state.update {
            it.copy(
                messages = it.messages + msg, // Add sent message to chat
                input = ""                     // Clear input field
            )
        }
    }

    // Switches chat layout mode
    fun switchLayout(mode: ChatLayoutMode) {
        _state.update { it.copy(layoutMode = mode) }
    }

    // Switches app theme mode
    fun switchTheme(mode: AppThemeMode) {
        _state.update { it.copy(themeMode = mode) }
    }
}
