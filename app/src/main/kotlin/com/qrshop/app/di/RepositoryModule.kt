package com.qrshop.app.di

import com.qrshop.app.data.repository.ScanRepositoryImpl
import com.qrshop.app.domain.repository.ScanRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindScanRepository(implementation: ScanRepositoryImpl): ScanRepository
}
