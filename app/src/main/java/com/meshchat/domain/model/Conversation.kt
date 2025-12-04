package com.meshchat.domain.model

data class Conversation(
    val peerId: String,
    val peerPseudonym: String,
    val lastMessage: Message?,
    val unreadCount: Int = 0,
    val isNearby: Boolean = false
)
