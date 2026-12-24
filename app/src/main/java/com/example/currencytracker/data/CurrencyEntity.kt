package com.example.currencytracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "currencies")
data class CurrencyEntity(
    @PrimaryKey val charCode: String,
    val nominal: Int,
    val name: String,
    val value: Double,
    val previous: Double,
    val updatedDate: String
)