package com.example.salestracker.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.salestracker.Sale
import com.example.salestracker.databinding.ItemSaleBinding
import java.text.SimpleDateFormat
import java.util.Locale

class SaleAdapter(
    private val onEdit: (Sale) -> Unit,
    private val onDelete: (Sale) -> Unit
) : ListAdapter<Sale, SaleAdapter.SaleViewHolder>(SaleDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SaleViewHolder {
        val binding = ItemSaleBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SaleViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SaleViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class SaleViewHolder(private val binding: ItemSaleBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(sale: Sale) {
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale("id", "ID"))
            val dateStr = sdf.format(sale.date)

            binding.apply {
                productNameText.text = sale.productName
                quantityText.text = "Qty: ${sale.quantity}"
                priceText.text = "Harga: Rp ${String.format("%,.0f", sale.price)}"
                totalText.text = "Total: Rp ${String.format("%,.0f", sale.totalPrice)}"
                dateText.text = dateStr
                if (sale.note.isNotEmpty()) {
                    noteText.text = "Catatan: ${sale.note}"
                }

                editButton.setOnClickListener { onEdit(sale) }
                deleteButton.setOnClickListener { onDelete(sale) }
            }
        }
    }

    private class SaleDiffCallback : DiffUtil.ItemCallback<Sale>() {
        override fun areItemsTheSame(oldItem: Sale, newItem: Sale) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Sale, newItem: Sale) = oldItem == newItem
    }
}
