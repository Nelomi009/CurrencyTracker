package com.example.currencytracker.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.currencytracker.ui.screens.*

@Composable
fun CurrencyApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {
        composable(route = "list") {
            val viewModel: CurrencyListViewModel = viewModel(factory = AppViewModelProvider.Factory)
            val uiState by viewModel.uiState.collectAsState()

            CurrencyListScreen(
                uiState = uiState,
                onEvent = viewModel::onEvent,
                onCurrencyClick = { charCode ->
                    navController.navigate("detail/$charCode")
                }
            )
        }

        composable(
            route = "detail/{charCode}",
            arguments = listOf(navArgument("charCode") { type = NavType.StringType })
        ) {
            val viewModel: CurrencyDetailViewModel = viewModel(factory = AppViewModelProvider.Factory)
            val uiState by viewModel.uiState.collectAsState()

            CurrencyDetailScreen(
                uiState = uiState,
                onBackClick = { navController.navigateUp() }
            )
        }
    }
}