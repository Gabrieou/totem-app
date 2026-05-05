package com.example.totemapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment

@Composable
fun CartScreen(
    cart: List<Product>,
    onRemove: (Product) -> Unit,
    onConfirm: () -> Unit,
    onBackToProducts: () -> Unit
) {
    val total = cart.sumOf { it.price }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text("Seu Carrinho", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(16.dp))

            if (cart.isEmpty()) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text("Carrinho vazio")
                }
            } else {
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(cart) { product ->
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(product.name)
                                Button(onClick = {
                                    onRemove(product)
                                    scope.launch {
                                        snackbarHostState.showSnackbar(
                                            message = "Item removido: ${product.name}",
                                            duration = SnackbarDuration.Short
                                        )
                                    }
                                }) {
                                    Text("Remover")
                                }
                            }
                        }
                    }
                }

                Text("Total: R$${total}", modifier = Modifier.padding(16.dp))

                Button(
                    onClick = onConfirm,
                    modifier = Modifier.fillMaxWidth().height(70.dp).padding(top = 8.dp)
                ) {
                    Text("FINALIZAR PEDIDO")
                }
            }

            // Botão de voltar aparece sempre
            Button(
                onClick = onBackToProducts,
                modifier = Modifier.fillMaxWidth().height(70.dp).padding(top = 8.dp)
            ) {
                Text("VOLTAR PARA PRODUTOS")
            }
        }
    }
}