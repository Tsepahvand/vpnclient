package com.tamtunnel.app.xray

import android.content.Context
import android.util.Log
import com.tamtunnel.app.utils.LogBuffer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.File
import java.io.InputStreamReader
import java.util.concurrent.atomic.AtomicBoolean

class XrayProcessManager(
    private val context: Context,
    private val logBuffer: LogBuffer
) {
    companion object {
        private const val TAG = "XrayProcessManager"
        private const val ASSET_XRAY_PATH = "xray"
        private const val XRAY_BINARY_NAME = "xray"
    }

    private var process: Process? = null
    private val isRunning = AtomicBoolean(false)

    suspend fun start(configJson: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            stop()

            val xrayFile = extractXrayBinary()
            if (xrayFile == null) {
                val msg = "Xray binary not found. Add xray to app/src/main/assets/xray/"
                Log.e(TAG, msg)
                logBuffer.append("[ERROR] $msg")
                return@withContext Result.failure(IllegalStateException(msg))
            }

            ensureGeoAssets()

            val configFile = File(context.filesDir, "xray_config.json")
            configFile.writeText(configJson)

            logBuffer.append("[INFO] Starting Xray-core...")

            val processBuilder = ProcessBuilder(
                xrayFile.absolutePath, "run", "-config", configFile.absolutePath
            ).apply {
                redirectErrorStream(true)
                environment()["XRAY_LOCATION_ASSET"] = context.filesDir.absolutePath
            }

            process = processBuilder.start()
            isRunning.set(true)
            logBuffer.append("[INFO] Xray process started (PID: ${process?.hashCode()})")

            process?.inputStream?.let { stream ->
                Thread {
                    try {
                        BufferedReader(InputStreamReader(stream)).use { reader ->
                            var line: String? = null
                            while (isRunning.get() && reader.readLine().also { line = it } != null) {
                                line?.let {
                                    Log.i(TAG, it)
                                    logBuffer.append(it)
                                }
                            }
                        }
                    } catch (e: Exception) {
                        // Normal during disconnect/stop: stream can be closed from another thread.
                        if (isRunning.get()) {
                            logBuffer.append("[WARN] Xray log stream interrupted: ${e.message}")
                        }
                    }
                    if (isRunning.get()) {
                        logBuffer.append("[WARN] Xray process output stream ended unexpectedly")
                    }
                }.start()
            }

            Result.success(Unit)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to start Xray", e)
            logBuffer.append("[ERROR] Failed to start Xray: ${e.message}")
            Result.failure(e)
        }
    }

    fun stop() {
        if (isRunning.getAndSet(false)) {
            logBuffer.append("[INFO] Stopping Xray-core...")
        }
        try {
            process?.destroyForcibly()
            process?.waitFor()
        } catch (e: Exception) {
            Log.e(TAG, "Error stopping Xray", e)
        }
        process = null
    }

    fun isProcessRunning(): Boolean = isRunning.get()

    private fun extractXrayBinary(): File? {
        return try {
            // Prefer immutable nativeLibraryDir path on Android 10+ (writable app dirs may be noexec).
            val nativeCandidate = File(context.applicationInfo.nativeLibraryDir, "libxray.so")
            if (nativeCandidate.exists()) {
                logBuffer.append("[INFO] Using native xray binary: ${nativeCandidate.absolutePath}")
                return nativeCandidate
            }

            val assetManager = context.assets
            val files = assetManager.list(ASSET_XRAY_PATH) ?: return null

            val binaryName = files.find { it == XRAY_BINARY_NAME || it.startsWith("xray") }
                ?: files.firstOrNull() ?: return null

            val candidateDirs = listOf(
                File(context.codeCacheDir, "xray"),
                File(context.noBackupFilesDir, "xray"),
                File(context.filesDir, "xray")
            )

            for (destDir in candidateDirs) {
                if (!destDir.exists()) destDir.mkdirs()
                val destFile = File(destDir, XRAY_BINARY_NAME)

                assetManager.open("$ASSET_XRAY_PATH/$binaryName").use { input ->
                    destFile.outputStream().use { output -> input.copyTo(output) }
                }

                // Force chmod via shell as some devices ignore Java executable flags alone.
                runCatching {
                    ProcessBuilder("chmod", "755", destFile.absolutePath)
                        .redirectErrorStream(true)
                        .start()
                        .waitFor()
                }

                destFile.setReadable(true, false)
                destFile.setWritable(true, true)
                destFile.setExecutable(true, false)

                logBuffer.append("[INFO] Xray asset extracted to: ${destFile.absolutePath}")
                if (canExecuteBinary(destFile)) return destFile
            }
            null
        } catch (e: Exception) {
            Log.e(TAG, "Failed to extract Xray binary", e)
            null
        }
    }

    private fun canExecuteBinary(file: File): Boolean {
        return try {
            val proc = ProcessBuilder(file.absolutePath, "version")
                .redirectErrorStream(true)
                .start()
            proc.inputStream.bufferedReader().use { _ ->
                // no-op: consume quickly to avoid blocking in some devices
            }
            proc.waitFor()
            true
        } catch (_: Exception) {
            false
        }
    }

    private fun ensureGeoAssets() {
        copyAssetIfMissing("xray/geoip.dat", File(context.filesDir, "geoip.dat"))
        copyAssetIfMissing("xray/geosite.dat", File(context.filesDir, "geosite.dat"))
    }

    private fun copyAssetIfMissing(assetPath: String, dest: File) {
        if (dest.exists()) return
        runCatching {
            context.assets.open(assetPath).use { input ->
                dest.outputStream().use { output -> input.copyTo(output) }
            }
            logBuffer.append("[INFO] Asset copied: ${dest.name}")
        }.onFailure { e ->
            logBuffer.append("[WARN] Failed to copy asset ${dest.name}: ${e.message}")
        }
    }
}
