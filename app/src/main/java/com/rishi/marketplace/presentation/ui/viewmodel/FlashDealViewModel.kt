package com.rishi.marketplace.presentation.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FlashDealViewModel @Inject constructor() : ViewModel() {

    private val _remainingSeconds = MutableStateFlow(120L) // 2 minutes for demo
    val remainingSeconds: StateFlow<Long> = _remainingSeconds.asStateFlow()

    // The countdown flow, runs globally
    init {
        viewModelScope.launch {
            flow {
                var seconds = 120L
                while (true) {
                    emit(seconds)
                    if (seconds > 0) {
                        seconds--
                    }
                    kotlinx.coroutines.delay(1000)
                }
            }.collect { seconds ->
                _remainingSeconds.value = seconds
            }
        }
    }
}