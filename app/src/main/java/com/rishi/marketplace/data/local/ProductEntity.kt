package com.rishi.marketplace.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.rishi.marketplace.domain.model.Product

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey val id: String,
    val title: String,
    val imageUrl: String,
    val retailPrice: Double,
    val inventoryCount: Int,
    val category: String
)

fun ProductEntity.toDomain() = Product(
    id = id,
    title = title,
    imageUrl = imageUrl,
    retailPrice = retailPrice,
    inventoryCount = inventoryCount,
    category = category
)

fun Product.toEntity() = ProductEntity(
    id = id,
    title = title,
    imageUrl = imageUrl,
    retailPrice = retailPrice,
    inventoryCount = inventoryCount,
    category = category
)