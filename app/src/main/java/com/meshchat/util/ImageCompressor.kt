package com.meshchat.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import java.io.File
import java.io.FileOutputStream

object ImageCompressor {
    
    private const val MAX_SIZE_BYTES = 500 * 1024
    private const val MAX_DIMENSION = 1280
    private const val INITIAL_QUALITY = 85
    
    fun compressImage(context: Context, uri: Uri): File? {
        return try {
            val inputStream = context.contentResolver.openInputStream(uri) ?: return null
            val originalBitmap = BitmapFactory.decodeStream(inputStream)
            inputStream.close()
            
            val scaledBitmap = scaleBitmap(originalBitmap)
            val outputFile = createOutputFile(context)
            
            var quality = INITIAL_QUALITY
            do {
                FileOutputStream(outputFile).use { out ->
                    scaledBitmap.compress(Bitmap.CompressFormat.JPEG, quality, out)
                }
                quality -= 10
            } while (outputFile.length() > MAX_SIZE_BYTES && quality > 10)
            
            if (!originalBitmap.isRecycled) originalBitmap.recycle()
            if (scaledBitmap != originalBitmap && !scaledBitmap.isRecycled) scaledBitmap.recycle()
            
            outputFile
        } catch (e: Exception) {
            null
        }
    }
    
    private fun scaleBitmap(bitmap: Bitmap): Bitmap {
        val width = bitmap.width
        val height = bitmap.height
        if (width <= MAX_DIMENSION && height <= MAX_DIMENSION) return bitmap
        
        val ratio = minOf(MAX_DIMENSION.toFloat() / width, MAX_DIMENSION.toFloat() / height)
        return Bitmap.createScaledBitmap(bitmap, (width * ratio).toInt(), (height * ratio).toInt(), true)
    }
    
    private fun createOutputFile(context: Context): File {
        val cacheDir = File(context.cacheDir, "images")
        if (!cacheDir.exists()) cacheDir.mkdirs()
        return File(cacheDir, "img_${System.currentTimeMillis()}.jpg")
    }
}

