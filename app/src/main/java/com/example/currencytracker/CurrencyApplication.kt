package com.example.currencytracker

import android.app.Application
import com.example.currencytracker.data.AppContainer
import com.example.currencytracker.data.DefaultAppContainer

class CurrencyApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
    }
}