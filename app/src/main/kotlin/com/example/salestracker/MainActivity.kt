package com.example.salestracker

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.salestracker.adapter.SaleAdapter
import com.example.salestracker.databinding.ActivityMainBinding
import com.example.salestracker.viewmodel.SaleViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: SaleViewModel
    private lateinit var adapter: SaleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "Catat Penjualan"

        // Setup ViewModel
        viewModel = ViewModelProvider(this).get(SaleViewModel::class.java)

        // Setup RecyclerView
        adapter = SaleAdapter(
            onEdit = { sale -> editSale(sale) },
            onDelete = { sale -> deleteSale(sale) }
        )
        binding.recyclerViewSales.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }

        // Observe sales data
        viewModel.allSales.observe(this) { sales ->
            adapter.submitList(sales)
            updateEmptyState(sales.isEmpty())
        }

        // Setup FAB
        binding.fabAddSale.setOnClickListener {
            startActivity(Intent(this, AddSaleActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadAllSales()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_report -> {
                startActivity(Intent(this, ReportActivity::class.java))
                true
            }
            R.id.menu_settings -> {
                // TODO: Implement settings
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun editSale(sale: Sale) {
        val intent = Intent(this, EditSaleActivity::class.java)
        intent.putExtra("sale_id", sale.id)
        startActivity(intent)
    }

    private fun deleteSale(sale: Sale) {
        viewModel.deleteSale(sale)
    }

    private fun updateEmptyState(isEmpty: Boolean) {
        if (isEmpty) {
            binding.emptyStateText.text = "Belum ada data penjualan. Tambahkan data baru dengan menekan tombol +"
            binding.emptyStateContainer.visibility = android.view.View.VISIBLE
            binding.recyclerViewSales.visibility = android.view.View.GONE
        } else {
            binding.emptyStateContainer.visibility = android.view.View.GONE
            binding.recyclerViewSales.visibility = android.view.View.VISIBLE
        }
    }
}
