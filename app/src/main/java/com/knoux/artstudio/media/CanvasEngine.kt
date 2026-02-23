package com.knoux.artstudio.media

import android.content.Context
import android.graphics.*
import android.renderscript.RenderScript
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.UUID

class CanvasEngine(private val context: Context) {
    
    private var bitmap: Bitmap? = null
    private var originalBitmap: Bitmap? = null
    private val layers = mutableListOf<Layer>()
    private var renderScript: RenderScript? = null
    
    data class Layer(
        val id: String = UUID.randomUUID().toString(),
        var bitmap: Bitmap,
        var name: String,
        var visible: Boolean = true,
        var opacity: Float = 1f
    )
    
    data class AdjustmentValues(
        var brightness: Float = 0f,
        var contrast: Float = 1f,
        var saturation: Float = 1f,
        var hue: Float = 0f,
        var vignette: Float = 0f
    )

    init {
        renderScript = RenderScript.create(context)
    }

    suspend fun loadImage(inputBitmap: Bitmap): Result<Unit> = withContext(Dispatchers.Default) {
        try {
            val workingBitmap = inputBitmap.copy(Bitmap.Config.ARGB_8888, true)
            bitmap = workingBitmap
            originalBitmap = workingBitmap.copy(Bitmap.Config.ARGB_8888, true)
            
            layers.clear()
            layers.add(Layer(bitmap = workingBitmap, name = "Background"))
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun applyAdjustments(adjustments: AdjustmentValues): Result<Bitmap> = withContext(Dispatchers.Default) {
        try {
            val source = originalBitmap ?: return@withContext Result.failure(Exception("No image loaded"))
            val result = source.copy(Bitmap.Config.ARGB_8888, true)
            
            val canvas = Canvas(result)
            val paint = Paint(Paint.ANTI_ALIAS_FLAG)
            
            val matrix = ColorMatrix()
            
            // Brightness & Contrast
            val bcMatrix = ColorMatrix(floatArrayOf(
                adjustments.contrast, 0f, 0f, 0f, adjustments.brightness,
                0f, adjustments.contrast, 0f, 0f, adjustments.brightness,
                0f, 0f, adjustments.contrast, 0f, adjustments.brightness,
                0f, 0f, 0f, 1f, 0f
            ))
            matrix.postConcat(bcMatrix)
            
            // Saturation
            val satMatrix = ColorMatrix()
            satMatrix.setSaturation(adjustments.saturation)
            matrix.postConcat(satMatrix)
            
            paint.colorFilter = ColorMatrixColorFilter(matrix)
            canvas.drawBitmap(source, 0f, 0f, paint)
            
            if (adjustments.vignette > 0) {
                applyVignette(result, adjustments.vignette)
            }
            
            bitmap = result
            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun applyVignette(bitmap: Bitmap, amount: Float) {
        val canvas = Canvas(bitmap)
        val radius = (bitmap.width.coerceAtLeast(bitmap.height) / 1.2f)
        val colors = intArrayOf(0, 0, (amount * 255).toInt() shl 24)
        val stops = floatArrayOf(0f, 0.5f, 1f)
        
        val gradient = RadialGradient(
            bitmap.width / 2f, bitmap.height / 2f, radius,
            colors, stops, Shader.TileMode.CLAMP
        )
        
        val paint = Paint().apply {
            shader = gradient
            xfermode = PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP)
        }
        
        canvas.drawRect(0f, 0f, bitmap.width.toFloat(), bitmap.height.toFloat(), paint)
    }
    
    fun getResultBitmap(): Bitmap? = bitmap
}
