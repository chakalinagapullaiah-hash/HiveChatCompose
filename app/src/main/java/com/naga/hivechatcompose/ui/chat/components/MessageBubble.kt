package com.naga.hivechatcompose.ui.chat.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.naga.hivechatcompose.data.model.Message

@Composable
fun MessageBubble(message: Message, compact: Boolean = false) {
    // Surface represents the bubble background
    Surface(
        color = if (message.isMe) MaterialTheme.colorScheme.primary
        else MaterialTheme.colorScheme.secondary, // Different color for sender vs others
        shape = MaterialTheme.shapes.medium,         // Rounded corners
        modifier = Modifier.padding(4.dp)            // Outer spacing between bubbles
    ) {
        // Display message text with inner padding
        Text(
            message.text,
            modifier = Modifier.padding(if (compact) 6.dp else 12.dp), // Smaller padding in compact mode
            color = MaterialTheme.colorScheme.onPrimary               // Text color readable on bubble
        )
    }
}
