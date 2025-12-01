package com.naga.hivechatcompose.ui.chat.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.naga.hivechatcompose.data.model.Message
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.ui.Alignment

// Generates a Path representing a regular hexagon of the given size
private fun hexagonPath(size: Float): Path {
    val r = size / 2f
    return Path().apply {
        moveTo(r, 0f)
        lineTo(size, r * 0.5f)
        lineTo(size, r * 1.5f)
        lineTo(r, size)
        lineTo(0f, r * 1.5f)
        lineTo(0f, r * 0.5f)
        close() // Close the path to form a hexagon
    }
}

@Composable
fun HexTile(message: Message) {
    // Create a hexagon shape using the custom path
    val shape: Shape = GenericShape { size, _ ->
        addPath(hexagonPath(size.width))
    }

    // Surface representing a single hex tile
    Surface(
        shape = shape,
        color = if (message.isMe) MaterialTheme.colorScheme.primary
        else MaterialTheme.colorScheme.secondary, // Different colors for self vs others
        modifier = Modifier
            .size(100.dp)  // Fixed size for hex tile
            .padding(8.dp) // Spacing between tiles
    ) {
        // Centered text showing sender initials
        Box(contentAlignment = Alignment.Center) {
            Text(
                message.senderName.take(2).uppercase(), // Show first 2 letters of sender name
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}
