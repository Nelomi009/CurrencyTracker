package com.example.currencytracker.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [CurrencyEntity::class], version = 1, exportSchema = false)
abstract class CurrencyDatabase : RoomDatabase() {
    abstract fun currencyDao(): CurrencyDao

    companion object {
        @Volatile
        private var Instance: CurrencyDatabase? = null

        fun getDatabase(context: Context): CurrencyDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, CurrencyDatabase::class.java, "currency_database")
                    .fallbackToDestructiveMigration(true)
                    .build()
                    .also { Instance = it }
            }
        }
    }
}