package com.example.totemapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment


import com.example.totemapp.viewmodel.ProductViewModel
import com.example.totemapp.viewmodel.CartViewModel
import kotlinx.coroutines.launch

@Composable
fun ProductScreen(
    productViewModel: ProductViewModel,
    cartViewModel: CartViewModel,
    onNavigateToCart: () -> Unit,
    onBackToStart: () -> Unit
) {
    val products by productViewModel.products.collectAsState()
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
                "Escolha seus produtos",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(24.dp))

            LazyColumn(modifier = Modifier.weight(1f)) {
                items(products) { product ->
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
                                cartViewModel.addItem(product)
                                scope.launch {
                                    snackbarHostState.showSnackbar(
                                        message = "${product.name} adicionado ao carrinho"
                                    )
                                }
                            }) {
                                Text("Adicionar")
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text("Total: R$ $total", style = MaterialTheme.typography.titleLarge)

            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = onBackToStart,
                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp)
                        .padding(end = 8.dp)
                ) {
                    Text("Voltar", style = MaterialTheme.typography.titleMedium)
                }
                Button(
                    onClick = onNavigateToCart,
                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp)
                        .padding(start = 8.dp)
                ) {
                    Text("Ir para Carrinho", style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}
