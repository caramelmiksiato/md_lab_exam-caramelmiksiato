package com.example.campuscafe.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.campuscafe.data.formatPeso
import com.example.campuscafe.data.orderCode

// SCREEN 3 - The cart. This file has NO bugs. Use it to check your work.
@Composable
fun CartScreen(
    cartCount: Int,
    cartTotal: Double,
    onBack: () -> Unit
) {
    var studentName by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(16.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("< Back to menu")
        }
        Text(
            text = "Your Cart",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text("Items in cart: $cartCount", style = MaterialTheme.typography.titleMedium)
        Text("Total: ${formatPeso(cartTotal)}", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(24.dp))
        OutlinedTextField(
            value = studentName,
            onValueChange = { studentName = it },
            label = { Text("Your full name (as in class list)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Order code", style = MaterialTheme.typography.labelLarge)
                Text(
                    text = if (studentName.isBlank() || cartCount == 0) "----"
                    else orderCode(studentName, cartCount, cartTotal),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
