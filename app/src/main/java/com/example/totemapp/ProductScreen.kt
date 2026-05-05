package com.example.totemapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ProductScreen(
    products: List<Product>,
    cart: List<Product>,
    onAdd: (Product) -> Unit,
    onGoCart: () -> Unit,
    onBackToStart: () -> Unit   // novo callback
) {
    val total = cart.sumOf { it.price }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Escolha seus produtos", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(products) { product ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("${product.name} - R$${product.price}")
                        Button(
                            onClick = { onAdd(product) },
                            modifier = Modifier.height(50.dp)
                        ) {
                            Text("Adicionar")
                        }
                    }
                }
            }
        }

        Text("Total atual: R$${total}", modifier = Modifier.padding(16.dp))

        // Botão para ir ao carrinho
        Button(
            onClick = onGoCart,
            modifier = Modifier.fillMaxWidth().height(70.dp).padding(top = 8.dp)
        ) {
            Text("IR PARA O CARRINHO")
        }

        // Botão para voltar à tela inicial
        Button(
            onClick = onBackToStart,
            modifier = Modifier.fillMaxWidth().height(70.dp).padding(top = 8.dp)
        ) {
            Text("VOLTAR AO INÍCIO")
        }
    }
}