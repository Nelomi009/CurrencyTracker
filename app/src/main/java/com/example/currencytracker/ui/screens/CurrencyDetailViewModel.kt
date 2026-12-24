package com.example.currencytracker.ui.screens

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currencytracker.data.CurrencyEntity
import com.example.currencytracker.data.CurrencyRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class CurrencyDetailUiState(
    val currency: CurrencyEntity? = null
)

class CurrencyDetailViewModel(
    savedStateHandle: SavedStateHandle,
    repository: CurrencyRepository
) : ViewModel() {

    private val charCode: String = checkNotNull(savedStateHandle["charCode"])

    val uiState: StateFlow<CurrencyDetailUiState> = repository.getCurrencyStream(charCode)
        .map { CurrencyDetailUiState(currency = it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = CurrencyDetailUiState()
        )
}