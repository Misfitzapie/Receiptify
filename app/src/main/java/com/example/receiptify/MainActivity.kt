package com.example.receiptify

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.receiptify.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: ReceiptViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Setup ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 2. Setup the RecyclerView (The List)
        val adapter = TransactionAdapter()
        binding.recyclerTransactions.adapter = adapter
        binding.recyclerTransactions.layoutManager = LinearLayoutManager(this)

        // 3. Setup the Database ViewModel
        viewModel = ViewModelProvider(this)[ReceiptViewModel::class.java]

        // 4. Observe the Data (Automatically updates list when data changes)
        viewModel.allReceipts.observe(this) { receipts ->
            adapter.setData(receipts)
        }

        // 5. Setup the Button Click
        binding.fabScan.setOnClickListener {
            // Open the Manual Entry Sheet
            val bottomSheet = AddReceiptBottomSheet()
            bottomSheet.show(supportFragmentManager, "addReceiptTag")
        }
    }
}