package com.meshchat.domain.model

data class Peer(
    val id: String,
    val pseudonym: String,
    val rssi: Int = 0,
    val lastSeen: Long = System.currentTimeMillis(),
    val isConnected: Boolean = false
)

enum class SignalStrength { EXCELLENT, GOOD, FAIR, WEAK }
