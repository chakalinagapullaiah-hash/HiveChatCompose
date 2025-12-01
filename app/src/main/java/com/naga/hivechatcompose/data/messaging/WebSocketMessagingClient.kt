package com.naga.hivechatcompose.data.messaging

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.*

// WebSocket client to send and receive chat messages
class WebSocketMessagingClient : WebSocketListener() {

    // MutableSharedFlow for incoming messages; exposed as read-only SharedFlow
    private val _incoming = MutableSharedFlow<String>()
    val incoming: SharedFlow<String> = _incoming

    private lateinit var webSocket: WebSocket

    // Connect to WebSocket server
    fun connect() {
        val client = OkHttpClient()
        val request = Request.Builder()
            .url("wss://echo.websocket.events") // Open echo server for testing
            .build()

        webSocket = client.newWebSocket(request, this) // Initialize WebSocket
    }

    // Send a message through the WebSocket
    fun send(text: String) {
        if (::webSocket.isInitialized) { // Ensure WebSocket is connected
            webSocket.send(text)
        }
    }

    // Called when a new message is received from the server
    override fun onMessage(webSocket: WebSocket, text: String) {
        CoroutineScope(Dispatchers.IO).launch {
            _incoming.emit(text) // Emit incoming message to the flow
        }
    }
}
