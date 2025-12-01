package com.naga.hivechatcompose.ui.chat.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MessageInput(
    value: String,
    onValueChange: (String) -> Unit,
    onSend: () -> Unit
) {
    // Row containing text input and send button
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),                   // Outer padding around input area
        horizontalArrangement = Arrangement.spacedBy(8.dp) // Space between text field and button
    ) {
        // Text input field for typing messages
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,    // Updates state on user input
            modifier = Modifier.weight(1f),   // Expand to fill remaining width
            placeholder = { Text("Type a message…") } // Hint text
        )
        // Send button
        Button(
            onClick = onSend,                 // Trigger sending message
            enabled = value.isNotBlank(),     // Only enable when text is not empty
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                disabledContainerColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f),
                disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f)
            )
            ) {
            Text("Send")
        }
    }
}
