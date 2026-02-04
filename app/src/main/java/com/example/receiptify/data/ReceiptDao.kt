package com.example.receiptify.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ReceiptDao {
    // Create
    @Insert
    suspend fun insert(receipt: Receipt)

    // Read (Automatically updates the list when data changes)
    @Query("SELECT * FROM receipt_table ORDER BY id DESC")
    fun getAllReceipts(): Flow<List<Receipt>>

    // Delete
    @Delete
    suspend fun delete(receipt: Receipt)
}