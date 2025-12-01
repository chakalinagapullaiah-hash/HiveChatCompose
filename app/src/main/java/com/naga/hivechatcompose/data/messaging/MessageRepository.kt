package com.naga.hivechatcompose.data.messaging

import com.naga.hivechatcompose.data.model.Message
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map


// Repository to handle sending and receiving messages via WebSocket
class MessageRepository(
    private val client: WebSocketMessagingClient
) {
    // Flow of incoming messages from the WebSocket client
    val messages: Flow<Message> = client.incoming.map { text ->
        Message(
            senderId = "server",       // Mark all incoming messages as from server
            senderName = "Server",
            isMe = false,              // Incoming messages are not from the user
            text = text
        )
    }

    // Connect to the WebSocket server
    fun connect() = client.connect()

    // Send a message via WebSocket
    fun send(msg: Message) {
        client.send(msg.text)
    }
}
