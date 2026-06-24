package com.rishi.marketplace.domain.repository

import com.rishi.marketplace.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun getProducts(): Flow<List<Product>>
    suspend fun refreshProducts()
}