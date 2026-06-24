package com.rishi.marketplace.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(
    val id: Int,
    val title: String,
    val image: String,
    val price: Double,
    val category: String,
    val rating: RatingDto
)

@Serializable
data class RatingDto(
    val rate: Double,
    val count: Int
)

fun ProductDto.toDomain() = com.rishi.marketplace.domain.model.Product(
    id = id.toString(),
    title = title,
    imageUrl = image,
    retailPrice = price,
    inventoryCount = rating.count,
    category = category
)
