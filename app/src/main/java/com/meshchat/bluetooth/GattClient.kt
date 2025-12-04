package com.meshchat.bluetooth

import android.annotation.SuppressLint
import android.bluetooth.*
import android.content.Context
import kotlinx.coroutines.suspendCancellableCoroutine
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.resume

@Singleton
class GattClient @Inject constructor(private val context: Context) {
    
    private val activeConnections = mutableMapOf<String, BluetoothGatt>()

    @SuppressLint("MissingPermission")
    suspend fun sendMessage(deviceAddress: String, data: ByteArray): Boolean = suspendCancellableCoroutine { cont ->
        val bluetoothManager = context.getSystemService(Context.BLUETOOTH_SERVICE) as BluetoothManager
        val device = bluetoothManager.adapter?.getRemoteDevice(deviceAddress)
        
        if (device == null) { cont.resume(false); return@suspendCancellableCoroutine }

        val callback = object : BluetoothGattCallback() {
            override fun onConnectionStateChange(gatt: BluetoothGatt, status: Int, newState: Int) {
                if (newState == BluetoothProfile.STATE_CONNECTED) {
                    gatt.discoverServices()
                } else if (newState == BluetoothProfile.STATE_DISCONNECTED) {
                    activeConnections.remove(deviceAddress)
                    gatt.close()
                }
            }

            override fun onServicesDiscovered(gatt: BluetoothGatt, status: Int) {
                if (status == BluetoothGatt.GATT_SUCCESS) {
                    val service = gatt.getService(BleConstants.SERVICE_UUID)
                    val characteristic = service?.getCharacteristic(BleConstants.MESSAGE_CHAR_UUID)
                    characteristic?.let {
                        it.value = data
                        it.writeType = BluetoothGattCharacteristic.WRITE_TYPE_DEFAULT
                        gatt.writeCharacteristic(it)
                    }
                }
            }

            override fun onCharacteristicWrite(gatt: BluetoothGatt, characteristic: BluetoothGattCharacteristic, status: Int) {
                cont.resume(status == BluetoothGatt.GATT_SUCCESS)
                gatt.disconnect()
            }
        }

        val gatt = device.connectGatt(context, false, callback, BluetoothDevice.TRANSPORT_LE)
        activeConnections[deviceAddress] = gatt
        
        cont.invokeOnCancellation { gatt.disconnect(); gatt.close() }
    }

    @SuppressLint("MissingPermission")
    fun disconnectAll() {
        activeConnections.values.forEach { it.disconnect(); it.close() }
        activeConnections.clear()
    }
}
