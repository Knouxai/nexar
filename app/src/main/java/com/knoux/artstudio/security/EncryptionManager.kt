package com.knoux.artstudio.security

import android.content.Context
import androidx.security.crypto.EncryptedFile
import androidx.security.crypto.MasterKeys
import java.io.File
import java.io.InputStream
import java.io.OutputStream

class EncryptionManager(private val context: Context) {
    
    private val masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)

    fun getEncryptedOutputStream(file: File): OutputStream {
        return EncryptedFile.Builder(
            file,
            context,
            masterKeyAlias,
            EncryptedFile.FileEncryptionScheme.AES256_GCM_HKDF_4KB
        ).build().openFileOutput()
    }

    fun getEncryptedInputStream(file: File): InputStream {
        return EncryptedFile.Builder(
            file,
            context,
            masterKeyAlias,
            EncryptedFile.FileEncryptionScheme.AES256_GCM_HKDF_4KB
        ).build().openFileInput()
    }
    
    fun secureDelete(file: File) {
        if (file.exists()) {
            // 3-pass overwrite
            val length = file.length()
            val randomData = ByteArray(4096)
            
            repeat(3) {
                file.outputStream().use { out ->
                    var written = 0L
                    while (written < length) {
                        java.security.SecureRandom().nextBytes(randomData)
                        val toWrite = if (length - written < 4096) (length - written).toInt() else 4096
                        out.write(randomData, 0, toWrite)
                        written += toWrite
                    }
                    out.flush()
                }
            }
            file.delete()
        }
    }
}
