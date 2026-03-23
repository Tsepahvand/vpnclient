package com.tamtunnel.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tamtunnel.app.database.entity.SubscriptionEntity
import com.tamtunnel.app.repository.SubscriptionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SubscriptionViewModel @Inject constructor(
    private val subscriptionRepository: SubscriptionRepository
) : ViewModel() {

    val subscriptions = subscriptionRepository.getAllSubscriptions().stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing = _isRefreshing.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    fun addSubscription(name: String, url: String) {
        viewModelScope.launch {
            try {
                val id = subscriptionRepository.addSubscription(name, url)
                refreshSubscription(id)
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun refreshSubscription(id: Long) {
        viewModelScope.launch {
            _isRefreshing.value = true
            val result = subscriptionRepository.fetchAndUpdateSubscription(id)
            if (result.isFailure) {
                _error.value = result.exceptionOrNull()?.message ?: "Update failed"
            }
            _isRefreshing.value = false
        }
    }

    fun refreshAll() {
        viewModelScope.launch {
            _isRefreshing.value = true
            subscriptions.value.forEach { sub ->
                subscriptionRepository.fetchAndUpdateSubscription(sub.id)
            }
            _isRefreshing.value = false
        }
    }

    fun deleteSubscription(id: Long) {
        viewModelScope.launch {
            subscriptionRepository.deleteSubscription(id)
        }
    }

    fun clearError() { _error.value = null }
}
