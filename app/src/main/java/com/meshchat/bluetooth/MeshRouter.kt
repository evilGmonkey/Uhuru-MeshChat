package com.meshchat.bluetooth

import com.meshchat.domain.model.Message
import com.meshchat.domain.model.MessageStatus
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.util.concurrent.ConcurrentHashMap
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MeshRouter @Inject constructor(
    private val bleScanner: BleScanner,
    private val bleAdvertiser: BleAdvertiser,
    private val gattServer: GattServer,
    private val gattClient: GattClient
) {
    private val seenMessageIds = ConcurrentHashMap<String, Long>()
    private val MESSAGE_EXPIRY_MS = 3600_000L
    
    private val _deliveredMessages = MutableSharedFlow<Message>()
    val deliveredMessages: SharedFlow<Message> = _deliveredMessages
    
    var myPseudonym: String = ""

    suspend fun sendMessage(message: Message) {
        if (seenMessageIds.containsKey(message.id)) return
        seenMessageIds[message.id] = System.currentTimeMillis()
        
        val json = Json.encodeToString(MeshMessage(message.id, message.from, message.to, message.type.name, message.payload, message.ttl, message.timestamp))
        val data = json.toByteArray(Charsets.UTF_8)
        
        bleScanner.discoveredPeers.value.forEach { peer ->
            gattClient.sendMessage(peer.id, data)
        }
    }

    suspend fun handleIncomingMessage(data: ByteArray) {
        try {
            val json = String(data, Charsets.UTF_8)
            val meshMsg = Json.decodeFromString<MeshMessage>(json)
            
            if (seenMessageIds.containsKey(meshMsg.id)) return
            seenMessageIds[meshMsg.id] = System.currentTimeMillis()
            
            val message = Message(meshMsg.id, meshMsg.from, meshMsg.to, com.meshchat.domain.model.MessageType.valueOf(meshMsg.type), meshMsg.payload, meshMsg.ttl, meshMsg.timestamp, MessageStatus.DELIVERED, hops = 5 - meshMsg.ttl + 1)
            
            if (meshMsg.to == myPseudonym || meshMsg.to == Message.BROADCAST_ADDRESS) {
                _deliveredMessages.emit(message)
            }
            
            if (meshMsg.ttl > 0) {
                val forwarded = meshMsg.copy(ttl = meshMsg.ttl - 1)
                val forwardData = Json.encodeToString(forwarded).toByteArray(Charsets.UTF_8)
                bleScanner.discoveredPeers.value.forEach { peer -> gattClient.sendMessage(peer.id, forwardData) }
            }
        } catch (e: Exception) { }
    }

    fun cleanupExpiredMessages() {
        val now = System.currentTimeMillis()
        seenMessageIds.entries.removeIf { now - it.value > MESSAGE_EXPIRY_MS }
    }
}

@kotlinx.serialization.Serializable
data class MeshMessage(val id: String, val from: String, val to: String, val type: String, val payload: String, val ttl: Int, val timestamp: Long)
