package com.rishi.marketplace.domain.model

data class Product(
    val id: String,
    val title: String,
    val imageUrl: String,
    val retailPrice: Double,
    val inventoryCount: Int,
    val category: String
)