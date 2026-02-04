package com.example.receiptify

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.example.receiptify.data.Receipt
import com.example.receiptify.databinding.LayoutAddReceiptBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AddReceiptBottomSheet : BottomSheetDialogFragment() {

    private lateinit var binding: LayoutAddReceiptBinding
    private lateinit var viewModel: ReceiptViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = LayoutAddReceiptBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Link to the Database ViewModel
        viewModel = ViewModelProvider(requireActivity())[ReceiptViewModel::class.java]

        binding.btnSave.setOnClickListener {
            saveData()
        }
    }

    private fun saveData() {
        val merchant = binding.etMerchant.text.toString()
        val amountStr = binding.etAmount.text.toString()
        val category = binding.etCategory.text.toString()

        if (merchant.isNotEmpty() && amountStr.isNotEmpty()) {
            val currentDate = SimpleDateFormat("MMM dd", Locale.getDefault()).format(Date())

            val newReceipt = Receipt(
                merchantName = merchant,
                amount = amountStr.toDouble(),
                category = category,
                date = currentDate
            )

            viewModel.addReceipt(newReceipt) // Save to DB!
            dismiss() // Close the popup
            Toast.makeText(context, "Saved!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
        }
    }
}