package com.example.currencytracker.network

import com.google.gson.annotations.SerializedName
import retrofit2.http.GET

data class CbrResponse(
    @SerializedName("Date") val date: String,
    @SerializedName("Valute") val valute: Map<String, ValuteDto>
)

data class ValuteDto(
    @SerializedName("CharCode") val charCode: String,
    @SerializedName("Nominal") val nominal: Int,
    @SerializedName("Name") val name: String,
    @SerializedName("Value") val value: Double,
    @SerializedName("Previous") val previous: Double
)

interface CbrApiService {
    @GET("daily_json.js")
    suspend fun getDailyRates(): CbrResponse
}