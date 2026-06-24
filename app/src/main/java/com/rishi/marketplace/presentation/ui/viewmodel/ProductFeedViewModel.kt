package com.rishi.marketplace.presentation.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rishi.marketplace.domain.model.AnalyticsEvent
import com.rishi.marketplace.domain.model.EventType
import com.rishi.marketplace.domain.model.Product
import com.rishi.marketplace.domain.repository.AnalyticsRepository
import com.rishi.marketplace.domain.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductFeedViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val analyticsRepository: AnalyticsRepository
) : ViewModel() {

    // UI State
    data class UiState(
        val products: List<Product> = emptyList(),
        val isLoading: Boolean = false,
        val selectedCategory: String? = null,
        val error: String? = null
    )

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    // Expose list of categories from products
    val availableCategories: StateFlow<List<String>> = _uiState
        .map { state -> state.products.map { it.category }.distinct() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    init {
        loadProducts()
    }

    fun selectCategory(category: String?) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun loadProducts() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                // Refresh from network (but keep cache)
                productRepository.refreshProducts()
                // Collect from cache
                productRepository.getProducts().collect { products ->
                    _uiState.update { state ->
                        state.copy(
                            products = products,
                            isLoading = false,
                            error = null
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.localizedMessage ?: "Unknown error"
                    )
                }
            }
        }
    }

    // Interaction logging
    fun logEvent(eventType: EventType, productId: String? = null) {
        viewModelScope.launch {
            analyticsRepository.logEvent(
                AnalyticsEvent(
                    eventType = eventType,
                    productId = productId
                )
            )
        }
    }
}