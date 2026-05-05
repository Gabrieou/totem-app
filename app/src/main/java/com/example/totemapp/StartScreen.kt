package com.example.totemapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StartScreen(onStart: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = onStart,
            modifier = Modifier.fillMaxWidth().height(80.dp)
        ) {
            Text("INICIAR PEDIDO")
        }
    }
}