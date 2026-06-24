package com.rishi.marketplace.domain.repository

import com.rishi.marketplace.domain.model.AnalyticsEvent

interface AnalyticsRepository {
    suspend fun logEvent(event: AnalyticsEvent)
    suspend fun getPendingEvents(): List<AnalyticsEvent>
    suspend fun clearEvents(events: List<AnalyticsEvent>)
}