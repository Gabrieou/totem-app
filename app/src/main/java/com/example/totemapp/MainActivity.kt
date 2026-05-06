package com.example.totemapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.totemapp.viewmodel.CartViewModel
import com.example.totemapp.viewmodel.ProductViewModel
import com.example.totemapp.ui.screens.StartScreen
import com.example.totemapp.ui.screens.ProductScreen
import com.example.totemapp.ui.screens.CartScreen
import com.example.totemapp.ui.screens.ConfirmationScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val cartViewModel: CartViewModel = viewModel()
            val productViewModel: ProductViewModel = viewModel()
            val navController = rememberNavController()

            NavHost(navController = navController, startDestination = "start") {
                composable("start") {
                    StartScreen(onNavigateToProducts = {
                        navController.navigate("products")
                    })
                }
                composable("products") {
                    ProductScreen(
                        productViewModel = productViewModel,
                        cartViewModel = cartViewModel,
                        onNavigateToCart = { navController.navigate("cart") },
                        onBackToStart = { navController.navigate("start") }
                    )
                }
                composable("cart") {
                    CartScreen(
                        cartViewModel = cartViewModel,
                        onConfirm = { navController.navigate("confirmation") },
                        onBackToProducts = { navController.navigate("products") }
                    )
                }
                composable("confirmation") {
                    ConfirmationScreen(onBackToStart = {
                        cartViewModel.clearCart()
                        navController.navigate("start") {
                            popUpTo("start") { inclusive = true }
                        }
                    })
                }
            }
        }
    }
}