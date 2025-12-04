package com.meshchat.bluetooth
import android.app.*
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.meshchat.MainActivity
import com.meshchat.data.repository.MessageRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.collectLatest
import javax.inject.Inject

@AndroidEntryPoint
class MeshService : Service() {
    @Inject lateinit var bleScanner: BleScanner
    @Inject lateinit var bleAdvertiser: BleAdvertiser
    @Inject lateinit var gattServer: GattServer
    @Inject lateinit var meshRouter: MeshRouter
    @Inject lateinit var messageRepository: MessageRepository
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    companion object { const val CH_ID = "mesh"; const val NID = 1 }
    override fun onStartCommand(i: Intent?, f: Int, s: Int): Int {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) (getSystemService(NOTIFICATION_SERVICE) as NotificationManager).createNotificationChannel(NotificationChannel(CH_ID, "Mesh", NotificationManager.IMPORTANCE_LOW))
        val n = NotificationCompat.Builder(this, CH_ID).setContentTitle("MeshChat").setSmallIcon(android.R.drawable.stat_sys_data_bluetooth).build()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) startForeground(NID, n, ServiceInfo.FOREGROUND_SERVICE_TYPE_CONNECTED_DEVICE) else startForeground(NID, n)
        gattServer.start(); bleScanner.startScanning()
        scope.launch { gattServer.incomingMessages.collectLatest { meshRouter.handleIncomingMessage(it) } }
        return START_STICKY
    }
    override fun onDestroy() { scope.cancel(); bleScanner.stopScanning(); gattServer.stop(); super.onDestroy() }
    override fun onBind(i: Intent?): IBinder? = null
}
