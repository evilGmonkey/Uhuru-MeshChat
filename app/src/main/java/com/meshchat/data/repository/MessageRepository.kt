package com.meshchat.data.repository

import com.meshchat.data.local.MessageDao
import com.meshchat.data.local.entities.MessageEntity
import com.meshchat.domain.model.Message
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MessageRepository @Inject constructor(private val messageDao: MessageDao) {
    
    fun getMessagesForPeer(peerId: String): Flow<List<Message>> =
        messageDao.getMessagesForPeer(peerId).map { list -> list.map { it.toDomain() } }

    fun getAllMessages(): Flow<List<Message>> =
        messageDao.getAllMessages().map { list -> list.map { it.toDomain() } }

    suspend fun saveMessage(message: Message) =
        messageDao.insert(MessageEntity.fromDomain(message))

    suspend fun updateMessageStatus(id: String, status: String) =
        messageDao.updateStatus(id, status)

    suspend fun clearAll() = messageDao.deleteAll()
}
