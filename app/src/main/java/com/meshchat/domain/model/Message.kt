package com.meshchat.domain.model

import java.util.UUID

enum class MessageType { TEXT, IMAGE_REF, ACK, BROADCAST }
enum class MessageStatus { PENDING, SENT, DELIVERED, FAILED }

data class Message(
    val id: String = UUID.randomUUID().toString(),
    val from: String,
    val to: String,
    val type: MessageType = MessageType.TEXT,
    val payload: String,
    val ttl: Int = 5,
    val timestamp: Long = System.currentTimeMillis(),
    val status: MessageStatus = MessageStatus.PENDING,
    val hops: Int = 0
) {
    companion object { const val BROADCAST_ADDRESS = "BROADCAST" }
    fun isBroadcast(): Boolean = to == BROADCAST_ADDRESS
}
