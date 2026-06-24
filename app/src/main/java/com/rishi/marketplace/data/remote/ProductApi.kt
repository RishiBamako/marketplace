package com.rishi.marketplace.data.remote

import retrofit2.http.GET
import retrofit2.http.Headers

interface ProductApi {
    @Headers("Content-Type: application/json")
    @GET("products")
    suspend fun getProducts(): List<ProductDto>
}