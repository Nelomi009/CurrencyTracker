package com.example.currencytracker.ui.screens

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.currencytracker.CurrencyApplication

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            CurrencyListViewModel(
                repository = currencyApplication().container.currencyRepository
            )
        }
        initializer {
            CurrencyDetailViewModel(
                savedStateHandle = createSavedStateHandle(),
                repository = currencyApplication().container.currencyRepository
            )
        }
    }
}

fun CreationExtras.currencyApplication(): CurrencyApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as CurrencyApplication)