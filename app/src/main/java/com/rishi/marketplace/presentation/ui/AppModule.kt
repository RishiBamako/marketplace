package com.rishi.marketplace.presentation.ui

import com.rishi.marketplace.domain.repository.AnalyticsRepositoryImpl
import com.rishi.marketplace.domain.repository.ProductRepositoryImpl
import com.rishi.marketplace.domain.repository.AnalyticsRepository
import com.rishi.marketplace.domain.repository.ProductRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindProductRepository(impl: ProductRepositoryImpl): ProductRepository

    @Binds
    @Singleton
    abstract fun bindAnalyticsRepository(impl: AnalyticsRepositoryImpl): AnalyticsRepository
}