package com.atrium.data.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import java.io.File
import java.io.FileOutputStream

class ImageStorageManager(private val context: Context) {

    private val folderName = "atrium_images"

    /**
     * Initializes the image folder and saves a default mock image if it doesn't exist.
     */
    fun initMockImages() {
        val folder = File(context.filesDir, folderName)
        if (!folder.exists()) {
            folder.mkdirs()
        }

        // Save a dummy mock logo if it doesn't exist
        val mockLogoFile = File(folder, "atrium_logo.png")
        if (!mockLogoFile.exists()) {
            try {
                // Create a simple colored bitmap as a placeholder
                val bitmap = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888)
                bitmap.eraseColor(android.graphics.Color.BLUE)
                
                FileOutputStream(mockLogoFile).use { out ->
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    /**
     * Returns the absolute path of an image by its name.
     */
    fun getImagePath(imageName: String): String {
        return File(File(context.filesDir, folderName), imageName).absolutePath
    }
}
