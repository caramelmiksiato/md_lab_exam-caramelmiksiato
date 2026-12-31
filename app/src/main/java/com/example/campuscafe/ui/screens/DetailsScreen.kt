
package com.example.campuscafe.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.campuscafe.data.MenuItem
import com.example.campuscafe.data.formatPeso

// SCREEN 2 - Details of one menu item
@Composable
fun DetailsScreen(
    item: MenuItem?,
    onAddToCart: (MenuItem, Int) -> Unit,
    onBack: () -> Unit
) {
    var quantity by rememberSaveable { mutableStateOf(1) }
    var note by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(16.dp)
    ) {
        TextButton(onClick = { onBack() }) {
            Text("< Back to menu")
        }

        if (item == null) {
            Text(
                text = "Item not found",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.error
            )
            Text("The item id did not reach this screen.")
        } else {
            Text(
                text = item.name,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Item #${item.id}  |  ${formatPeso(item.price)}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(item.description)

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                "Quantity",
                style = MaterialTheme.typography.titleMedium
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        if (quantity > 1) quantity--
                    }
                ) {
                    Text("-")
                }

                Text(
                    text = "$quantity",
                    style = MaterialTheme.typography.headlineSmall
                )

                OutlinedButton(
                    onClick = { quantity++ }
                ) {
                    Text("+")
                }
            }

            Text(
                text = "Subtotal: ${formatPeso(item.price * quantity)}"
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = note,
                onValueChange = { note = it },
                label = {
                    Text("Special instructions")
                },
                modifier = Modifier.fillMaxWidth()
            )

            Text(
                text = "Note: " + note.ifBlank { "(none)" },
                style = MaterialTheme.typography.bodySmall
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    onAddToCart(item, quantity)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add $quantity to cart")
            }
        }
    }
}
