package com.example.receiptify

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.receiptify.data.Receipt
import com.example.receiptify.databinding.ItemTransactionBinding

class TransactionAdapter : RecyclerView.Adapter<TransactionAdapter.ViewHolder>() {

    private var receiptList = emptyList<Receipt>()

    class ViewHolder(val binding: ItemTransactionBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTransactionBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = receiptList[position]
        holder.binding.txtMerchant.text = item.merchantName
        holder.binding.txtCategory.text = item.category
        holder.binding.txtAmount.text = "- ₱${item.amount}"
        holder.binding.txtDate.text = item.date
    }

    override fun getItemCount() = receiptList.size

    fun setData(newReceipts: List<Receipt>) {
        this.receiptList = newReceipts
        notifyDataSetChanged()
    }
}