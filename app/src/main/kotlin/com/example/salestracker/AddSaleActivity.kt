package com.example.salestracker

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.salestracker.databinding.ActivityAddSaleBinding
import com.example.salestracker.viewmodel.SaleViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class AddSaleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddSaleBinding
    private lateinit var viewModel: SaleViewModel
    private var selectedDate = System.currentTimeMillis()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddSaleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Tambah Penjualan"

        viewModel = ViewModelProvider(this).get(SaleViewModel::class.java)

        setupDatePicker()
        setupSaveButton()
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

    private fun setupSaveButton() {
        binding.buttonSave.setOnClickListener {
            val productName = binding.editProductName.text.toString().trim()
            val quantityStr = binding.editQuantity.text.toString().trim()
            val priceStr = binding.editPrice.text.toString().trim()
            val noteStr = binding.editNote.text.toString().trim()

            if (productName.isEmpty()) {
                Toast.makeText(this, "Nama produk tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (quantityStr.isEmpty()) {
                Toast.makeText(this, "Jumlah tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (priceStr.isEmpty()) {
                Toast.makeText(this, "Harga tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            try {
                val quantity = quantityStr.toInt()
                val price = priceStr.toDouble()
                val totalPrice = quantity * price

                val sale = Sale(
                    productName = productName,
                    quantity = quantity,
                    price = price,
                    totalPrice = totalPrice,
                    date = selectedDate,
                    note = noteStr
                )

                viewModel.insertSale(sale)
                Toast.makeText(this, "Penjualan berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                finish()
            } catch (e: NumberFormatException) {
                Toast.makeText(this, "Input tidak valid", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
