package com.example.roomdb.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AddItemScreen(
    onAddItem: (String, Double, Int) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }

    Column {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Item Name") }
        )

        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Price") }
        )

        OutlinedTextField(
            value = quantity,
            onValueChange = { quantity = it },
            label = { Text("Quantity") }
        )

        Button(
            modifier = Modifier.padding(top = 8.dp),
            onClick = {
                onAddItem(
                    name,
                    price.toDoubleOrNull() ?: 0.0,
                    quantity.toIntOrNull() ?: 0
                )
                name = ""
                price = ""
                quantity = ""
            }
        ) {
            Text("Add Item")
        }
    }
}

