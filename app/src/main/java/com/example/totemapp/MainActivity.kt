package com.example.totemapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.totemapp.ui.theme.TotemAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TotemAppTheme {
                var screen by remember { mutableStateOf("start") }
                var cart by remember { mutableStateOf(listOf<Product>()) }

                val products = listOf(
                    Product("Hamburguer", 15.0),
                    Product("Refrigerante", 5.0),
                    Product("Sobremesa", 8.0)
                )

                when (screen) {
                    "start" -> StartScreen { screen = "products" }
                    "products" -> ProductScreen(
                        products,
                        cart,
                        { cart += it },
                        { screen = "cart" },
                        { screen = "start" }   // volta para tela inicial
                    )
                    "cart" -> CartScreen(
                        cart,
                        { cart -= it },
                        { screen = "confirmation" },
                        { screen = "products" }
                    )
                    "confirmation" -> ConfirmationScreen {
                        cart = emptyList()
                        screen = "start"
                    }
                }
            }
        }
    }
}