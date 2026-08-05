package com.qrshop.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.qrshop.app.domain.model.QrScan

/** Room representation of a scanned QR code. */
@Entity(tableName = "scans")
data class ScanEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val value: String,
    val format: String,
    val scannedAt: Long,
)

fun ScanEntity.toDomain(): QrScan = QrScan(
    id = id,
    value = value,
    format = format,
    scannedAt = scannedAt,
)

fun QrScan.toEntity(): ScanEntity = ScanEntity(
    id = id,
    value = value,
    format = format,
    scannedAt = scannedAt,
)
