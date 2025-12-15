package com.example.roomdb.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun InventoryScreen(viewModel: InventoryViewModel) {
    val state by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {

        AddItemScreen(onAddItem = viewModel::addItem)

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(state.items) { item ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("${item.name}  $${item.price}  qty:${item.quantity}")
                    Button(onClick = { viewModel.deleteItem(item) }) {
                        Text("Delete")
                    }
                }
            }
        }
    }
}
