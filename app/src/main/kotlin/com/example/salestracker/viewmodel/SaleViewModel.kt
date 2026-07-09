package com.example.salestracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.salestracker.Sale
import com.example.salestracker.database.SaleDatabase
import kotlinx.coroutines.launch

class SaleViewModel(application: Application) : AndroidViewModel(application) {

    private val database = SaleDatabase.getDatabase(application)
    private val saleDao = database.saleDao()

    val allSales: LiveData<List<Sale>> = saleDao.getAllSales()

    fun insertSale(sale: Sale) {
        viewModelScope.launch {
            saleDao.insert(sale)
        }
    }

    fun updateSale(sale: Sale) {
        viewModelScope.launch {
            saleDao.update(sale)
        }
    }

    fun deleteSale(sale: Sale) {
        viewModelScope.launch {
            saleDao.delete(sale)
        }
    }

    fun getSaleById(id: Int): LiveData<Sale> {
        return saleDao.getSaleById(id)
    }

    fun getRecentSales(limit: Int): LiveData<List<Sale>> {
        return saleDao.getRecentSales(limit)
    }

    fun loadAllSales() {
        // Trigger reload if needed
    }
}
