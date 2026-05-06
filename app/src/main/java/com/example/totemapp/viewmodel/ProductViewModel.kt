package com.example.totemapp.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.totemapp.model.Product

class ProductViewModel : ViewModel() {
    private val _products = MutableStateFlow<List<Product>>(listOf(
        Product(id = 1, name = "Hambúrguer Clássico", price = 18.0),
        Product(id = 2, name = "Cheeseburger", price = 20.0),
        Product(id = 3, name = "X-Bacon", price = 22.0),
        Product(id = 4, name = "X-Egg", price = 21.0),
        Product(id = 5, name = "Batata Frita", price = 10.0),
        Product(id = 6, name = "Onion Rings", price = 12.0),
        Product(id = 7, name = "Nuggets de Frango", price = 14.0),
        Product(id = 8, name = "Refrigerante Lata", price = 6.0),
        Product(id = 9, name = "Milkshake Chocolate", price = 15.0),
        Product(id = 10, name = "Milkshake Morango", price = 15.0),
        Product(id = 11, name = "Suco Natural", price = 8.0)
    ))
    val products: StateFlow<List<Product>> = _products
}