package com.example.currencytracker.data

import android.content.Context
import com.example.currencytracker.network.CbrApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface AppContainer {
    val currencyRepository: CurrencyRepository
}

class DefaultAppContainer(private val context: Context) : AppContainer {
    private val baseUrl = "https://www.cbr-xml-daily.ru/"

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val apiService: CbrApiService by lazy {
        retrofit.create(CbrApiService::class.java)
    }

    override val currencyRepository: CurrencyRepository by lazy {
        OfflineFirstCurrencyRepository(
            currencyDao = CurrencyDatabase.getDatabase(context).currencyDao(),
            apiService = apiService
        )
    }
}