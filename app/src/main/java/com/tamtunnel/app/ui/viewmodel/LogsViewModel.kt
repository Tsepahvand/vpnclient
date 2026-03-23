package com.tamtunnel.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.tamtunnel.app.utils.LogBuffer
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class LogsViewModel @Inject constructor(
    private val logBuffer: LogBuffer
) : ViewModel() {

    val logs = logBuffer.logs

    fun clearLogs() {
        logBuffer.clear()
    }
}
