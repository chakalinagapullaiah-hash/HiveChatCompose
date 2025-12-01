package com.naga.hivechatcompose.data.model

// Chat message model
data class Message(
    val id: Long = System.currentTimeMillis(), // Unique ID
    val senderId: String,                      // Sender identifier
    val senderName: String,                    // Sender name
    val isMe: Boolean,                         // True if message is from current user
    val text: String,                          // Message text
    val timestamp: Long = System.currentTimeMillis(), // Creation time
    val isUnread: Boolean = false              // Unread flag
)

