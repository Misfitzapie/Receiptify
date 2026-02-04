package com.example.receiptify.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "receipt_table")

data class Receipt(
    @PrimaryKey(autoGenerate = true) val id: Int = 0, // Unique ID
    val merchantName: String,
    val category: String,
    val amount: Double,
    val date: String
)
