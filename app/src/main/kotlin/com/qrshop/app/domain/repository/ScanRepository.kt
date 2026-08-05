package com.qrshop.app.domain.repository

import com.qrshop.app.domain.model.QrScan
import kotlinx.coroutines.flow.Flow

/** Provides access to persisted QR scans. */
interface ScanRepository {
    fun observeScans(): Flow<List<QrScan>>

    suspend fun saveScan(scan: QrScan)
}
