package com.qrshop.app.domain.usecase

import com.qrshop.app.domain.model.QrScan
import com.qrshop.app.domain.repository.ScanRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/** Observes the locally persisted scan history. */
class ObserveScansUseCase @Inject constructor(
    private val repository: ScanRepository,
) {
    operator fun invoke(): Flow<List<QrScan>> = repository.observeScans()
}
