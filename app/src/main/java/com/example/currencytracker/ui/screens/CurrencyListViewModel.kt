package com.example.currencytracker.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currencytracker.data.CurrencyEntity
import com.example.currencytracker.data.CurrencyRepository
import com.example.currencytracker.data.Result
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CurrencyListUiState(
    val currencies: List<CurrencyEntity> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

sealed interface CurrencyListEvent {
    data class SearchQueryChanged(val query: String) : CurrencyListEvent
    data object Refresh : CurrencyListEvent
    data object ErrorShown : CurrencyListEvent
}

class CurrencyListViewModel(
    private val repository: CurrencyRepository
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")
    private val isLoading = MutableStateFlow(false)
    private val errorMessage = MutableStateFlow<String?>(null)

    val uiState: StateFlow<CurrencyListUiState> = combine(
        repository.getCurrenciesStream(),
        searchQuery,
        isLoading,
        errorMessage
    ) { currencies, query, loading, error ->
        val filtered = if (query.isBlank()) {
            currencies
        } else {
            currencies.filter {
                it.charCode.contains(query, ignoreCase = true) ||
                        it.name.contains(query, ignoreCase = true)
            }
        }
        CurrencyListUiState(
            currencies = filtered,
            searchQuery = query,
            isLoading = loading,
            errorMessage = error
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CurrencyListUiState(isLoading = true)
    )

    init {
        refresh()
    }

    fun onEvent(event: CurrencyListEvent) {
        when (event) {
            is CurrencyListEvent.SearchQueryChanged -> searchQuery.value = event.query
            CurrencyListEvent.Refresh -> refresh()
            CurrencyListEvent.ErrorShown -> errorMessage.value = null
        }
    }

    private fun refresh() {
        viewModelScope.launch {
            isLoading.value = true
            when (val result = repository.refreshCurrencies()) {
                is Result.Success -> errorMessage.value = null
                is Result.Error -> errorMessage.value = result.message
            }
            isLoading.value = false
        }
    }
}