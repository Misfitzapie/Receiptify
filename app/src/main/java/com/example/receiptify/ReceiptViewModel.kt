package com.example.receiptify

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.receiptify.data.AppDatabase
import com.example.receiptify.data.Receipt
import kotlinx.coroutines.launch

class ReceiptViewModel (application: Application) : AndroidViewModel(application){
    private val db = AppDatabase.getDatabase(application)
    private val dao = db.receiptDao()

    // This list will always hold the latest data
    val allReceipts: LiveData<List<Receipt>> = dao.getAllReceipts().asLiveData()

    // Function to add a receipt
    fun addReceipt(receipt: Receipt) {
        viewModelScope.launch {
            dao.insert(receipt)
        }
    }
}