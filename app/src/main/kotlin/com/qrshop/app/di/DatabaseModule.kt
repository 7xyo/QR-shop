package com.qrshop.app.di

import android.content.Context
import androidx.room.Room
import com.qrshop.app.data.local.QrShopDatabase
import com.qrshop.app.data.local.ScanDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): QrShopDatabase =
        Room.databaseBuilder(context, QrShopDatabase::class.java, "qr_shop.db").build()

    @Provides
    fun provideScanDao(database: QrShopDatabase): ScanDao = database.scanDao()
}
