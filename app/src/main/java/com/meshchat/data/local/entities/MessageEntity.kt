package com.meshchat.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.meshchat.domain.model.Message
import com.meshchat.domain.model.MessageStatus
import com.meshchat.domain.model.MessageType

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey val id: String,
    val fromPseudonym: String,
    val toPseudonym: String,
    val type: String,
    val payload: String,
    val ttl: Int,
    val timestamp: Long,
    val status: String,
    val hops: Int,
    val isRead: Boolean = false
) {
    fun toDomain() = Message(id, fromPseudonym, toPseudonym, MessageType.valueOf(type), payload, ttl, timestamp, MessageStatus.valueOf(status), hops)
    
    companion object {
        fun fromDomain(m: Message, isRead: Boolean = false) = MessageEntity(m.id, m.from, m.to, m.type.name, m.payload, m.ttl, m.timestamp, m.status.name, m.hops, isRead)
    }
}
