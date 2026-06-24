package com.rishi.marketplace.presentation.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.rishi.marketplace.presentation.ui.components.CategoryFilter
import com.rishi.marketplace.presentation.ui.components.FlashDealCard
import com.rishi.marketplace.presentation.ui.components.ProductCard
import com.rishi.marketplace.presentation.ui.viewmodels.FlashDealViewModel
import com.rishi.marketplace.presentation.ui.viewmodel.ProductFeedViewModel
import com.valentinilk.shimmer.ShimmerBounds
import com.valentinilk.shimmer.rememberShimmer
import com.valentinilk.shimmer.shimmer

@Composable
fun ProductFeedScreen(
    viewModel: ProductFeedViewModel = hiltViewModel(),
    flashDealViewModel: FlashDealViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val categories by viewModel.availableCategories.collectAsState(initial = emptyList())
    val remainingSeconds by flashDealViewModel.remainingSeconds.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        // Flash Deal
        FlashDealCard(
            remainingSeconds = remainingSeconds,
            onJoinPool = { viewModel.logEvent(com.rishi.marketplace.domain.model.EventType.JOIN_POOL) },
            onShare = { viewModel.logEvent(com.rishi.marketplace.domain.model.EventType.SHARED_LINK) }
        )

        // Category Filter
        CategoryFilter(
            categories = categories,
            selectedCategory = uiState.selectedCategory,
            onCategorySelected = viewModel::selectCategory
        )

        // Product List
        if (uiState.isLoading) {
            // Shimmer placeholder
            val shimmer = rememberShimmer(shimmerBounds = ShimmerBounds.View)
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(5) {
                    ProductCard(
                        product = null, // null indicates shimmer
                        modifier = Modifier.shimmer(shimmer)
                    )
                }
            }
        } else if (uiState.error != null) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(text = "Error: ${uiState.error}")
                // Retry button could be added
            }
        } else {
            val filteredProducts = if (uiState.selectedCategory == null) {
                uiState.products
            } else {
                uiState.products.filter { it.category == uiState.selectedCategory }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filteredProducts) { product ->
                    ProductCard(
                        product = product,
                        onCheckout = { viewModel.logEvent(com.rishi.marketplace.domain.model.EventType.COMPLETED_CHECKOUT, product.id) }
                    )
                }
            }
        }
    }
}