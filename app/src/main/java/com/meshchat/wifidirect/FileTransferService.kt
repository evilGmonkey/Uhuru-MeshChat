package com.meshchat.wifidirect

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.*
import java.net.InetSocketAddress
import java.net.ServerSocket
import java.net.Socket
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FileTransferService @Inject constructor(private val context: Context) {
    
    companion object {
        const val PORT = 8988
        const val SOCKET_TIMEOUT = 15000
        const val BUFFER_SIZE = 8192
    }

    suspend fun sendFile(file: File, hostAddress: String): Boolean = withContext(Dispatchers.IO) {
        try {
            Socket().use { socket ->
                socket.connect(InetSocketAddress(hostAddress, PORT), SOCKET_TIMEOUT)
                
                DataOutputStream(socket.getOutputStream()).use { dos ->
                    dos.writeUTF(file.name)
                    dos.writeLong(file.length())
                    
                    FileInputStream(file).use { fis ->
                        val buffer = ByteArray(BUFFER_SIZE)
                        var bytesRead: Int
                        while (fis.read(buffer).also { bytesRead = it } != -1) {
                            dos.write(buffer, 0, bytesRead)
                        }
                    }
                }
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    suspend fun receiveFile(outputDir: File): File? = withContext(Dispatchers.IO) {
        try {
            ServerSocket(PORT).use { serverSocket ->
                serverSocket.soTimeout = SOCKET_TIMEOUT * 2
                serverSocket.accept().use { client ->
                    DataInputStream(client.getInputStream()).use { dis ->
                        val fileName = dis.readUTF()
                        val fileSize = dis.readLong()
                        
                        val outputFile = File(outputDir, fileName)
                        FileOutputStream(outputFile).use { fos ->
                            val buffer = ByteArray(BUFFER_SIZE)
                            var remaining = fileSize
                            while (remaining > 0) {
                                val toRead = minOf(BUFFER_SIZE.toLong(), remaining).toInt()
                                val bytesRead = dis.read(buffer, 0, toRead)
                                if (bytesRead == -1) break
                                fos.write(buffer, 0, bytesRead)
                                remaining -= bytesRead
                            }
                        }
                        outputFile
                    }
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun getApkFile(): File? {
        return try {
            File(context.packageManager.getApplicationInfo(context.packageName, 0).sourceDir)
        } catch (e: Exception) {
            null
        }
    }

    fun getImageCacheDir(): File {
        val dir = File(context.cacheDir, "images")
        if (!dir.exists()) dir.mkdirs()
        return dir
    }
}

