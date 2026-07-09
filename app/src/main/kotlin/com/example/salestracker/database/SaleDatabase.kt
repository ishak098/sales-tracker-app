package com.example.salestracker.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.salestracker.Sale

@Database(entities = [Sale::class], version = 1, exportSchema = false)
abstract class SaleDatabase : RoomDatabase() {

    abstract fun saleDao(): SaleDao

    companion object {
        @Volatile
        private var INSTANCE: SaleDatabase? = null

        fun getDatabase(context: Context): SaleDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SaleDatabase::class.java,
                    "sales_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
