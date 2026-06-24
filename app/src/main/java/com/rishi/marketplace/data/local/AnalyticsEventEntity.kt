package com.rishi.marketplace.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.rishi.marketplace.domain.model.AnalyticsEvent
import com.rishi.marketplace.domain.model.EventType

@Entity(tableName = "analytics_events")
data class AnalyticsEventEntity(
    @PrimaryKey val id: String,
    val eventType: String,
    val productId: String?,
    val timestamp: Long
)

fun AnalyticsEventEntity.toDomain() = AnalyticsEvent(
    id = id,
    eventType = EventType.valueOf(eventType),
    productId = productId,
    timestamp = timestamp
)

fun AnalyticsEvent.toEntity() = AnalyticsEventEntity(
    id = id,
    eventType = eventType.name,
    productId = productId,
    timestamp = timestamp
)