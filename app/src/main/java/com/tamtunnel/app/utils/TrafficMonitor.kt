package com.tamtunnel.app.utils

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object TrafficMonitor {
    private val _uploadSpeed = MutableStateFlow(0L)
    private val _downloadSpeed = MutableStateFlow(0L)
    private val _totalUpload = MutableStateFlow(0L)
    private val _totalDownload = MutableStateFlow(0L)

    val uploadSpeed: StateFlow<Long> = _uploadSpeed.asStateFlow()
    val downloadSpeed: StateFlow<Long> = _downloadSpeed.asStateFlow()
    val totalUpload: StateFlow<Long> = _totalUpload.asStateFlow()
    val totalDownload: StateFlow<Long> = _totalDownload.asStateFlow()

    fun updateSpeeds(upload: Long, download: Long) {
        _uploadSpeed.value = upload
        _downloadSpeed.value = download
    }

    fun addTraffic(upload: Long, download: Long) {
        _totalUpload.value += upload
        _totalDownload.value += download
    }

    fun reset() {
        _uploadSpeed.value = 0L
        _downloadSpeed.value = 0L
    }

    fun resetAll() {
        _uploadSpeed.value = 0L
        _downloadSpeed.value = 0L
        _totalUpload.value = 0L
        _totalDownload.value = 0L
    }

    fun formatBytes(bytes: Long): String {
        return when {
            bytes < 1024 -> "$bytes B"
            bytes < 1024 * 1024 -> "${bytes / 1024} KB"
            bytes < 1024 * 1024 * 1024 -> "${bytes / (1024 * 1024)} MB"
            else -> String.format("%.2f GB", bytes / (1024.0 * 1024 * 1024))
        }
    }
}
