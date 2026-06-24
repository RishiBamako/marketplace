package com.rishi.marketplace.domain.repository

import com.rishi.marketplace.data.local.AnalyticsDao
import com.rishi.marketplace.data.local.toEntity
import com.rishi.marketplace.domain.model.AnalyticsEvent
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.rishi.marketplace.data.local.toDomain

class AnalyticsRepositoryImpl @Inject constructor(
    private val analyticsDao: AnalyticsDao
) : AnalyticsRepository {

    override suspend fun logEvent(event: AnalyticsEvent) {
        withContext(Dispatchers.IO) {
            analyticsDao.insert(event.toEntity())
        }
    }

    override suspend fun getPendingEvents(): List<AnalyticsEvent> {
        return withContext(Dispatchers.IO) {
            analyticsDao.getPendingEvents().map { it.toDomain() }
        }
    }

    override suspend fun clearEvents(events: List<AnalyticsEvent>) {
        withContext(Dispatchers.IO) {
            val ids = events.map { it.id }
            analyticsDao.deleteEvents(ids)
        }
    }
}