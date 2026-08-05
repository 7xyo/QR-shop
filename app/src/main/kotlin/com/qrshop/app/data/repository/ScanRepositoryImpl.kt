package com.qrshop.app.data.repository

import com.qrshop.app.data.local.ScanDao
import com.qrshop.app.data.local.toDomain
import com.qrshop.app.data.local.toEntity
import com.qrshop.app.domain.model.QrScan
import com.qrshop.app.domain.repository.ScanRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/** Room-backed implementation of the scan repository. */
class ScanRepositoryImpl @Inject constructor(
    private val scanDao: ScanDao,
) : ScanRepository {
    override fun observeScans(): Flow<List<QrScan>> =
        scanDao.observeScans().map { entities -> entities.map { it.toDomain() } }

    override suspend fun saveScan(scan: QrScan) {
        scanDao.insert(scan.toEntity())
    }
}
