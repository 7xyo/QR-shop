package com.qrshop.app.domain.usecase

import com.qrshop.app.domain.model.QrScan
import com.qrshop.app.domain.repository.ScanRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class SaveScanUseCaseTest {
    @Test
    fun `saves scan through repository`() = runTest {
        val repository = RecordingScanRepository()
        val scan = QrScan(value = "product-42", format = "QR_CODE", scannedAt = 1L)

        SaveScanUseCase(repository)(scan)

        assertEquals(scan, repository.savedScan)
    }

    private class RecordingScanRepository : ScanRepository {
        var savedScan: QrScan? = null

        override fun observeScans(): Flow<List<QrScan>> = emptyFlow()

        override suspend fun saveScan(scan: QrScan) {
            savedScan = scan
        }
    }
}
