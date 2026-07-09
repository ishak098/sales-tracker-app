package com.example.salestracker

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.salestracker.databinding.ActivityEditSaleBinding
import com.example.salestracker.viewmodel.SaleViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class EditSaleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditSaleBinding
    private lateinit var viewModel: SaleViewModel
    private var saleId: Int = 0
    private var selectedDate = System.currentTimeMillis()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditSaleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Edit Penjualan"

        viewModel = ViewModelProvider(this).get(SaleViewModel::class.java)

        saleId = intent.getIntExtra("sale_id", 0)
        if (saleId != 0) {
            loadSaleData()
        }

        setupDatePicker()
        setupUpdateButton()
    }

    private fun loadSaleData() {
        viewModel.getSaleById(saleId).observe(this) { sale ->
            if (sale != null) {
                binding.editProductName.setText(sale.productName)
                binding.editQuantity.setText(sale.quantity.toString())
                binding.editPrice.setText(sale.price.toString())
                binding.editNote.setText(sale.note)
                selectedDate = sale.date
                updateDateDisplay()
            }
        }
    }

    private fun setupDatePicker() {
        updateDateDisplay()
        binding.datePickerButton.setOnClickListener {
            val calendar = Calendar.getInstance()
            calendar.timeInMillis = selectedDate

            DatePickerDialog(
                this,
                { _, year, month, dayOfMonth ->
                    val newCalendar = Calendar.getInstance()
                    newCalendar.set(year, month, dayOfMonth)
                    selectedDate = newCalendar.timeInMillis
                    updateDateDisplay()
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
    }

    private fun updateDateDisplay() {
        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale("id", "ID"))
        binding.datePickerButton.text = sdf.format(selectedDate)
    }

    private fun setupUpdateButton() {
        binding.buttonUpdate.setOnClickListener {
            val productName = binding.editProductName.text.toString().trim()
            val quantityStr = binding.editQuantity.text.toString().trim()
            val priceStr = binding.editPrice.text.toString().trim()
            val noteStr = binding.editNote.text.toString().trim()

            if (productName.isEmpty() || quantityStr.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "Lengkapi semua field yang diperlukan", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            try {
                val quantity = quantityStr.toInt()
                val price = priceStr.toDouble()
                val totalPrice = quantity * price

                val sale = Sale(
                    id = saleId,
                    productName = productName,
                    quantity = quantity,
                    price = price,
                    totalPrice = totalPrice,
                    date = selectedDate,
                    note = noteStr
                )

                viewModel.updateSale(sale)
                Toast.makeText(this, "Penjualan berhasil diperbarui", Toast.LENGTH_SHORT).show()
                finish()
            } catch (e: NumberFormatException) {
                Toast.makeText(this, "Input tidak valid", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
