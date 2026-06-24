package com.rishi.marketplace.presentation.ui

import android.content.Context
import com.rishi.marketplace.data.local.AnalyticsDao
import com.rishi.marketplace.data.local.AppDatabase
import com.rishi.marketplace.data.local.ProductDao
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
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getInstance(context)
    }

    @Provides
    @Singleton
    fun provideProductDao(db: AppDatabase): ProductDao = db.productDao()

    @Provides
    @Singleton
    fun provideAnalyticsDao(db: AppDatabase): AnalyticsDao = db.analyticsDao()
}