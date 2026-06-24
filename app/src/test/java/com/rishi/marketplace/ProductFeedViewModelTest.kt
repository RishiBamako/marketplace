package com.rishi.marketplace

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.rishi.marketplace.domain.model.Product
import com.rishi.marketplace.domain.repository.AnalyticsRepository
import com.rishi.marketplace.domain.repository.ProductRepository
import com.rishi.marketplace.presentation.ui.viewmodel.ProductFeedViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import org.mockito.kotlin.any
import org.mockito.kotlin.verify

@ExperimentalCoroutinesApi
class ProductFeedViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private lateinit var viewModel: ProductFeedViewModel
    private val productRepository: ProductRepository = mock()
    private val analyticsRepository: AnalyticsRepository = mock()

    @Before
    fun setup() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        viewModel = ProductFeedViewModel(productRepository, analyticsRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadProducts should update state with products from cache`() = runTest {
        val products = listOf(
            Product("1", "Product1", "url", 10.0, 5, "Tech"),
            Product("2", "Product2", "url2", 20.0, 3, "Lifestyle")
        )
        `when`(productRepository.getProducts()).thenReturn(flowOf(products))

        viewModel.loadProducts()

        // Wait for flow emission
        kotlinx.coroutines.delay(100)

        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertEquals(2, state.products.size)
        assertEquals("Tech", state.products.first().category)
        verify(productRepository).refreshProducts()
    }

    @Test
    fun `logEvent should call analyticsRepository`() = runTest {
        viewModel.logEvent(com.rishi.marketplace.domain.model.EventType.JOIN_POOL, "1")
        verify(analyticsRepository).logEvent(any())
    }
}