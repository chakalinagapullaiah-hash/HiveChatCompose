package com.naga.hivechatcompose.ui.chat.layouts

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.naga.hivechatcompose.data.model.Message
import com.naga.hivechatcompose.ui.chat.components.HexTile
import androidx.compose.foundation.layout.Arrangement

@Composable
fun BeehiveHexLayout(messages: List<Message>, padding: PaddingValues) {
    // Remember scroll state to enable vertical scrolling
    val scroll = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)       // Apply padding from Scaffold
            .verticalScroll(scroll) // Enable scrolling for long message lists
    ) {
        // Split messages into rows of 3 to create hex-like layout
        val rows = messages.chunked(3)

        rows.forEachIndexed { index, rowMessages ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center // Center messages in each row
            ) {
                // Offset every other row for the hexagonal “beehive” effect
                if (index % 2 == 1) {
                    Spacer(Modifier.width(32.dp))
                }
                // Display each message as a hex tile
                rowMessages.forEach { msg ->
                    HexTile(msg)
                }
            }
        }
    }
}