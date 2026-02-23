package com.knoux.artstudio.media

import android.content.Context
import com.arthenica.ffmpegkit.FFmpegKit
import com.arthenica.ffmpegkit.ReturnCode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

class VideoEngine(private val context: Context) {

    suspend fun trimVideo(inputPath: String, outputPath: String, startMs: Long, endMs: Long): Result<Unit> = withContext(Dispatchers.IO) {
        val startSec = startMs / 1000.0
        val durationSec = (endMs - startMs) / 1000.0
        
        val command = "-y -i \"$inputPath\" -ss $startSec -t $durationSec -c copy \"$outputPath\""
        
        val session = FFmpegKit.execute(command)
        if (ReturnCode.isSuccess(session.returnCode)) {
            Result.success(Unit)
        } else {
            Result.failure(Exception("FFmpeg failed with state ${session.state} and return code ${session.returnCode}"))
        }
    }

    suspend fun applyFilter(inputPath: String, outputPath: String, filter: String): Result<Unit> = withContext(Dispatchers.IO) {
        // Example filter: "unsharp=5:5:1.0:5:5:0.0" for sharpening
        val command = "-y -i \"$inputPath\" -vf \"$filter\" -c:a copy \"$outputPath\""
        
        val session = FFmpegKit.execute(command)
        if (ReturnCode.isSuccess(session.returnCode)) {
            Result.success(Unit)
        } else {
            Result.failure(Exception("FFmpeg filter failed"))
        }
    }
    
    suspend fun mergeVideos(inputPaths: List<String>, outputPath: String): Result<Unit> = withContext(Dispatchers.IO) {
        val listFile = File(context.cacheDir, "concat_list.txt")
        listFile.writeText(inputPaths.joinToString("\n") { "file '$it'" })
        
        val command = "-y -f concat -safe 0 -i \"${listFile.absolutePath}\" -c copy \"$outputPath\""
        
        val session = FFmpegKit.execute(command)
        if (ReturnCode.isSuccess(session.returnCode)) {
            Result.success(Unit)
        } else {
            Result.failure(Exception("FFmpeg merge failed"))
        }
    }
}
