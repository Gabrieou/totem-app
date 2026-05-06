package com.example.totemapp.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.totemapp.model.Product

class ProductViewModel : ViewModel() {
    private val _products = MutableStateFlow<List<Product>>(listOf(
        Product(1, "Hambúrguer", 15.0),
        Product(2, "Batata Frita", 8.0),
        Product(3, "Refrigerante", 6.0),
        Product(4, "Sobremesa", 10.0)
    ))
    val products: StateFlow<List<Product>> = _products
}