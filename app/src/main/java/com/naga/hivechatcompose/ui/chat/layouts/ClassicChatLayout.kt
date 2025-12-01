package com.naga.hivechatcompose.ui.chat.layouts

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.naga.hivechatcompose.data.model.Message
import com.naga.hivechatcompose.ui.chat.components.MessageBubble
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.unit.dp

@Composable
fun ClassicChatLayout(messages: List<Message>, padding: PaddingValues) {
    // LazyColumn for efficient vertical scrolling of messages
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding),
        reverseLayout = true // Show newest messages at the bottom
    ) {
        // Display each message as a bubble
        items(messages.reversed()) { msg ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                // Align messages to right if sent by me, left otherwise
                horizontalArrangement = if (msg.isMe) Arrangement.End else Arrangement.Start
            ) {
                MessageBubble(msg) // Composable for individual message
            }
        }
    }
}
