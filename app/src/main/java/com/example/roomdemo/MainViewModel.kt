package com.example.roomdemo

import android.app.Application
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : ViewModel() {
    private val repository = ProductRepository(
        ProductRoomDatabase.getInstance(application).productDao()
    )

    val allProducts: LiveData<List<Product>> = repository.allProducts

    private val mutableSearchResults = MutableLiveData<List<Product>?>()
    val searchResults: LiveData<List<Product>?> = mutableSearchResults

    private var searchJob: Job? = null

    fun insertProduct(product: Product) {
        viewModelScope.launch {
            repository.insertProduct(product)
        }
    }

    fun findProduct(name: String) {
        searchJob?.cancel()
        mutableSearchResults.value = null

        searchJob = viewModelScope.launch {
            mutableSearchResults.value = repository.findProduct(name)
        }
    }

    fun deleteProduct(name: String) {
        viewModelScope.launch {
            repository.deleteProduct(name)
        }
    }
}