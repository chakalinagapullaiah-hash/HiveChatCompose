package com.naga.hivechatcompose.ui.chat.layouts

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.naga.hivechatcompose.data.model.Message
import com.naga.hivechatcompose.ui.chat.components.MessageBubble

@Composable
fun CompactBubbleLayout(messages: List<Message>, padding: PaddingValues) {
    // LazyColumn for efficient vertical scrolling of messages
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding),
        reverseLayout = true // Show newest messages at the bottom
    ) {
        val reversed = messages.reversed()
        items(reversed) { msg ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 2.dp) // Slight vertical spacing between messages
            ) {
                // Display sender name above each message (simple grouping for now)
                Text(msg.senderName)
                // Display message bubble in compact style
                MessageBubble(msg, compact = true)
            }
        }
    }
}
