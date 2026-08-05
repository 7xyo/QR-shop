package com.qrshop.app.domain.usecase

import com.qrshop.app.domain.model.QrScan
import com.qrshop.app.domain.repository.ScanRepository
import javax.inject.Inject

/** Persists one scanned QR code. */
class SaveScanUseCase @Inject constructor(
    private val repository: ScanRepository,
) {
    suspend operator fun invoke(scan: QrScan) {
        repository.saveScan(scan)
    }
}
