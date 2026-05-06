package com.example.totemapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.example.totemapp.viewmodel.CartViewModel
import kotlinx.coroutines.launch

@Composable
fun CartScreen(
    cartViewModel: CartViewModel,
    onConfirm: () -> Unit,
    onBackToProducts: () -> Unit
) {
    val cartItems by cartViewModel.cartItems.collectAsState()
    val total by cartViewModel.total.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .padding(paddingValues)
        ) {
            Text(
                "Carrinho",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(24.dp))

            if (cartItems.isEmpty()) {
                Text("Carrinho vazio", style = MaterialTheme.typography.titleLarge)
            } else {
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(cartItems) { product ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(product.name, style = MaterialTheme.typography.titleLarge)
                                    Text("R$ ${product.price}", style = MaterialTheme.typography.bodyLarge)
                                }
                                Button(onClick = {
                                    cartViewModel.removeItem(product)
                                    scope.launch {
                                        snackbarHostState.showSnackbar(
                                            message = "${product.name} removido do carrinho"
                                        )
                                    }
                                }) {
                                    Text("Remover")
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text("Total: R$ $total", style = MaterialTheme.typography.titleLarge)

                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = onConfirm,
                    modifier = Modifier.fillMaxWidth().height(70.dp)
                ) {
                    Text("Finalizar Pedido", style = MaterialTheme.typography.titleLarge)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onBackToProducts,
                modifier = Modifier.fillMaxWidth().height(60.dp)
            ) {
                Text("Voltar para Produtos", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}