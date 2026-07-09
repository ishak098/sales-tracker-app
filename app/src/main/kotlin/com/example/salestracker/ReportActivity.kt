package com.example.salestracker

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.salestracker.databinding.ActivityReportBinding
import com.example.salestracker.viewmodel.SaleViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class ReportActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReportBinding
    private lateinit var viewModel: SaleViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReportBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Laporan Penjualan"

        viewModel = ViewModelProvider(this).get(SaleViewModel::class.java)

        setupReport()
    }

    private fun setupReport() {
        viewModel.allSales.observe(this) { sales ->
            if (sales.isEmpty()) {
                binding.reportContainer.visibility = View.GONE
                binding.emptyReportText.visibility = View.VISIBLE
                return@observe
            }

            binding.emptyReportText.visibility = View.GONE
            binding.reportContainer.visibility = View.VISIBLE

            val calendar = Calendar.getInstance()
            val currentMonth = calendar.get(Calendar.MONTH)
            val currentYear = calendar.get(Calendar.YEAR)

            // Calculate monthly total
            val monthlyTotal = sales.filter {
                val saleCalendar = Calendar.getInstance()
                saleCalendar.timeInMillis = it.date
                saleCalendar.get(Calendar.MONTH) == currentMonth &&
                saleCalendar.get(Calendar.YEAR) == currentYear
            }.sumOf { it.totalPrice }

            // Calculate total all time
            val grandTotal = sales.sumOf { it.totalPrice }

            // Calculate average
            val average = if (sales.isNotEmpty()) grandTotal / sales.size else 0.0

            // Update UI
            val monthYearFormat = SimpleDateFormat("MMMM yyyy", Locale("id", "ID"))
            binding.monthYearText.text = monthYearFormat.format(System.currentTimeMillis())
            binding.monthlyTotalText.text = "Rp ${String.format("%,.0f", monthlyTotal)}"
            binding.grandTotalText.text = "Rp ${String.format("%,.0f", grandTotal)}"
            binding.averageText.text = "Rp ${String.format("%,.0f", average)}"
            binding.totalItemsText.text = "${sales.size} item"
        }
    }
}
