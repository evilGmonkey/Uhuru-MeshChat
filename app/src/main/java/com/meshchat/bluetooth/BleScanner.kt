package com.meshchat.bluetooth

import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothManager
import android.bluetooth.le.*
import android.content.Context
import android.os.ParcelUuid
import com.meshchat.domain.model.Peer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BleScanner @Inject constructor(private val context: Context) {
    
    private val bluetoothManager = context.getSystemService(Context.BLUETOOTH_SERVICE) as BluetoothManager
    private val bluetoothAdapter: BluetoothAdapter? = bluetoothManager.adapter
    private var scanner: BluetoothLeScanner? = null
    
    private val _discoveredPeers = MutableStateFlow<List<Peer>>(emptyList())
    val discoveredPeers: StateFlow<List<Peer>> = _discoveredPeers
    
    private val _isScanning = MutableStateFlow(false)
    val isScanning: StateFlow<Boolean> = _isScanning
    
    private val discoveredDevices = mutableMapOf<String, Peer>()

    private val scanCallback = object : ScanCallback() {
        @SuppressLint("MissingPermission")
        override fun onScanResult(callbackType: Int, result: ScanResult) {
            val device = result.device
            val scanRecord = result.scanRecord
            val rssi = result.rssi
            
            scanRecord?.serviceUuids?.find { it.uuid == BleConstants.SERVICE_UUID }?.let {
                val manufacturerData = scanRecord.getManufacturerSpecificData(BleConstants.MANUFACTURER_ID)
                val pseudonym = manufacturerData?.let { data -> String(data, Charsets.UTF_8) } ?: device.address
                
                val peer = Peer(id = device.address, pseudonym = pseudonym, rssi = rssi, lastSeen = System.currentTimeMillis(), isConnected = false)
                discoveredDevices[device.address] = peer
                _discoveredPeers.value = discoveredDevices.values.toList()
            }
        }

        override fun onScanFailed(errorCode: Int) {
            _isScanning.value = false
        }
    }

    @SuppressLint("MissingPermission")
    fun startScanning() {
        if (_isScanning.value) return
        scanner = bluetoothAdapter?.bluetoothLeScanner ?: return
        
        val filters = listOf(ScanFilter.Builder().setServiceUuid(ParcelUuid(BleConstants.SERVICE_UUID)).build())
        val settings = ScanSettings.Builder().setScanMode(ScanSettings.SCAN_MODE_LOW_LATENCY).build()
        
        scanner?.startScan(filters, settings, scanCallback)
        _isScanning.value = true
    }

    @SuppressLint("MissingPermission")
    fun stopScanning() {
        scanner?.stopScan(scanCallback)
        _isScanning.value = false
    }

    fun clearPeers() {
        discoveredDevices.clear()
        _discoveredPeers.value = emptyList()
    }
}
