package com.meshchat.bluetooth

import java.util.UUID

object BleConstants {
    val SERVICE_UUID: UUID = UUID.fromString("0000ff01-0000-1000-8000-00805f9b34fb")
    val MESSAGE_CHAR_UUID: UUID = UUID.fromString("0000ff02-0000-1000-8000-00805f9b34fb")
    val IDENTITY_CHAR_UUID: UUID = UUID.fromString("0000ff03-0000-1000-8000-00805f9b34fb")
    
    const val MANUFACTURER_ID = 0x1234
    const val MAX_MTU = 512
    const val DEFAULT_MTU = 23
    const val SCAN_PERIOD_MS = 10000L
    const val ADVERTISE_TIMEOUT_MS = 0
}
