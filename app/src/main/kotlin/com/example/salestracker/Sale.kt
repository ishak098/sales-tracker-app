package com.example.salestracker

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sales")
data class Sale(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val productName: String,
    val quantity: Int,
    val price: Double,
    val totalPrice: Double,
    val date: Long,
    val note: String = ""
)
