package com.rishi.marketplace

import com.rishi.marketplace.data.local.AnalyticsDao
import com.rishi.marketplace.data.local.AnalyticsEventEntity
import com.rishi.marketplace.domain.repository.AnalyticsRepositoryImpl
import com.rishi.marketplace.domain.model.AnalyticsEvent
import com.rishi.marketplace.domain.model.EventType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify
import org.mockito.kotlin.any
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class AnalyticsRepositoryTest {

    private lateinit var repository: AnalyticsRepositoryImpl
    private val dao: AnalyticsDao = mock()

    @Before
    fun setup() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        repository = AnalyticsRepositoryImpl(dao)
    }

    @Test
    fun `logEvent inserts event into dao`() = runTest {
        val event = AnalyticsEvent(eventType = EventType.JOIN_POOL, productId = "123")
        repository.logEvent(event)
        verify(dao).insert(any())
    }

    @Test
    fun `getPendingEvents returns list of events`() = runTest {
        val entities = listOf(
            AnalyticsEventEntity("1", "JOIN_POOL", "123", System.currentTimeMillis()),
            AnalyticsEventEntity("2", "SHARED_LINK", null, System.currentTimeMillis())
        )
        whenever(dao.getPendingEvents()).thenReturn(entities)
        val events = repository.getPendingEvents()
        assertEquals(2, events.size)
        assertEquals(EventType.JOIN_POOL, events[0].eventType)
    }
}