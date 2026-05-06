package com.example.totemapp.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.totemapp.model.Product


class CartViewModel : ViewModel() {
    private val _cartItems = MutableStateFlow<List<Product>>(emptyList())
    val cartItems: StateFlow<List<Product>> = _cartItems

    private val _total = MutableStateFlow(0.0)
    val total: StateFlow<Double> = _total

    fun addItem(product: Product) {
        _cartItems.value = _cartItems.value + product
        updateTotal()
    }

    fun removeItem(product: Product) {
        _cartItems.value = _cartItems.value - product
        updateTotal()
    }

    fun clearCart() {
        _cartItems.value = emptyList()
        _total.value = 0.0
    }

    private fun updateTotal() {
        _total.value = _cartItems.value.sumOf { it.price }
    }
}