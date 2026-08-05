package com.qrshop.app.ui.scanner

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qrshop.app.domain.model.QrScan
import com.qrshop.app.domain.usecase.SaveScanUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/** State exposed by the QR scanner. */
data class ScannerUiState(
    val lastScan: QrScan? = null,
    val isSaving: Boolean = false,
    val cameraError: Boolean = false,
)

/** Coordinates QR detection results and persistence. */
@HiltViewModel
class ScannerViewModel @Inject constructor(
    private val saveScan: SaveScanUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(ScannerUiState())
    val uiState: StateFlow<ScannerUiState> = _uiState.asStateFlow()

    fun onQrCodeDetected(value: String, format: String) {
        if (value.isBlank() || _uiState.value.isSaving) return

        val scan = QrScan(value = value, format = format, scannedAt = System.currentTimeMillis())
        _uiState.value = _uiState.value.copy(lastScan = scan, isSaving = true)
        viewModelScope.launch {
            saveScan(scan)
            _uiState.value = _uiState.value.copy(isSaving = false)
        }
    }

    fun onCameraError() {
        _uiState.value = _uiState.value.copy(cameraError = true)
    }
}
