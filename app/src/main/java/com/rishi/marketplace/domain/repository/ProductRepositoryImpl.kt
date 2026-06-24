package com.rishi.marketplace.domain.repository

import com.rishi.marketplace.data.local.ProductDao
import com.rishi.marketplace.data.local.toEntity
import com.rishi.marketplace.data.remote.ProductApi
import com.rishi.marketplace.domain.model.Product
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.rishi.marketplace.data.local.toDomain
import com.rishi.marketplace.data.remote.toDomain

class ProductRepositoryImpl @Inject constructor(
    private val productDao: ProductDao,
    private val api: ProductApi
) : ProductRepository {

    override fun getProducts(): Flow<List<Product>> {
        return productDao.getAllProducts()
            .map { entities -> entities.map { it.toDomain() } }
    }

    override suspend fun refreshProducts() {
        withContext(Dispatchers.IO) {
            try {
                val products = api.getProducts()
                print("sdasdasdasdasdas${products.size}")
                val entities = products.map { it.toDomain().toEntity() }
                productDao.clearAll()
                productDao.insertAll(entities)
            } catch (e: Exception) {
                print("sdasdasdasdasdas${e.message}")
                // If network fails, we keep the cache; do nothing.
            }
        }
    }
}