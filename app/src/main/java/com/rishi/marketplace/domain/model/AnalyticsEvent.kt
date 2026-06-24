package com.rishi.marketplace.domain.model

import java.util.UUID

data class AnalyticsEvent(
    val id: String = UUID.randomUUID().toString(),
    val eventType: EventType,
    val productId: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)

enum class EventType {
    JOIN_POOL, SHARED_LINK, COMPLETED_CHECKOUT
}