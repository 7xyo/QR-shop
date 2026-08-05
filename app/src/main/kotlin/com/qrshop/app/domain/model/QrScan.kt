package com.qrshop.app.domain.model

/** A QR code captured by the user. */
data class QrScan(
    val id: Long = 0,
    val value: String,
    val format: String,
    val scannedAt: Long,
)
