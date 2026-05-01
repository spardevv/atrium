package com.atrium.data.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.util.zip.ZipInputStream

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

        val images = listOf(
            "atrium_logo.png" to android.graphics.Color.BLUE,
            "category_drinks.png" to android.graphics.Color.CYAN,
            "category_snacks.png" to android.graphics.Color.YELLOW,
            "category_desserts.png" to android.graphics.Color.MAGENTA,
            "product_coke.png" to android.graphics.Color.RED,
            "product_juice.png" to android.graphics.Color.GREEN,
            "product_burger.png" to android.graphics.Color.DKGRAY,
            "product_fries.png" to android.graphics.Color.LTGRAY,
            "product_cake.png" to android.graphics.Color.WHITE
        )

        images.forEach { (name, color) ->
            val file = File(folder, name)
            if (!file.exists()) {
                try {
                    val bitmap = Bitmap.createBitmap(200, 200, Bitmap.Config.ARGB_8888)
                    bitmap.eraseColor(color)
                    FileOutputStream(file).use { out ->
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }

    /**
     * Extracts images from a ZIP InputStream and saves them to the local folder.
     */
    fun saveImagesFromZip(inputStream: InputStream) {
        val folder = File(context.filesDir, folderName)
        if (!folder.exists()) {
            folder.mkdirs()
        }

        ZipInputStream(inputStream).use { zipIn ->
            var entry = zipIn.nextEntry
            while (entry != null) {
                if (!entry.isDirectory) {
                    val file = File(folder, entry.name)
                    // Create parent directories if they don't exist in the zip
                    file.parentFile?.mkdirs()
                    
                    FileOutputStream(file).use { out ->
                        zipIn.copyTo(out)
                    }
                }
                zipIn.closeEntry()
                entry = zipIn.nextEntry
            }
        }
    }

    /**
     * Returns the absolute path of an image by its name.
     */
    fun getImagePath(imageName: String?): String? {
        if (imageName.isNullOrBlank()) return null
        val file = File(File(context.filesDir, folderName), imageName)
        return if (file.exists()) file.absolutePath else null
    }

    /**
     * Returns the File object for an image by its name.
     */
    fun getImageFile(imageName: String?): File? {
        if (imageName.isNullOrBlank()) return null
        val file = File(File(context.filesDir, folderName), imageName)
        return if (file.exists()) file else null
    }
}
