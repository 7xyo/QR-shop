package com.qrshop.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [ScanEntity::class],
    version = 1,
    exportSchema = true,
)
abstract class QrShopDatabase : RoomDatabase() {
    abstract fun scanDao(): ScanDao
}
