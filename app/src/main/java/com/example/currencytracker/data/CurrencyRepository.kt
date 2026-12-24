package com.example.currencytracker.data

import com.example.currencytracker.network.CbrApiService
import kotlinx.coroutines.flow.Flow

interface CurrencyRepository {
    fun getCurrenciesStream(): Flow<List<CurrencyEntity>>
    fun getCurrencyStream(code: String): Flow<CurrencyEntity?>
    suspend fun refreshCurrencies(): Result<Unit>
}

class OfflineFirstCurrencyRepository(
    private val currencyDao: CurrencyDao,
    private val apiService: CbrApiService
) : CurrencyRepository {

    override fun getCurrenciesStream(): Flow<List<CurrencyEntity>> =
        currencyDao.getAllCurrencies()

    override fun getCurrencyStream(code: String): Flow<CurrencyEntity?> =
        currencyDao.getCurrencyByCode(code)

    override suspend fun refreshCurrencies(): Result<Unit> {
        return try {
            val response = apiService.getDailyRates()
            val entities = response.valute.values.map { dto ->
                CurrencyEntity(
                    charCode = dto.charCode,
                    nominal = dto.nominal,
                    name = dto.name,
                    value = dto.value,
                    previous = dto.previous,
                    updatedDate = response.date.take(10)
                )
            }
            currencyDao.insertAll(entities)
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e.localizedMessage ?: "Ошибка загрузки данных")
        }
    }
}