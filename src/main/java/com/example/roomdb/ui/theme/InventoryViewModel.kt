package com.example.roomdb.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.roomdb.data.Item
import com.example.roomdb.data.ItemsRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class InventoryUiState(
    val items: List<Item> = emptyList()
)

class InventoryViewModel(
    private val repository: ItemsRepository
) : ViewModel() {

    val uiState: StateFlow<InventoryUiState> =
        repository.allItems
            .map { InventoryUiState(it) }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                InventoryUiState()
            )

    fun addItem(name: String, price: Double, quantity: Int) {
        viewModelScope.launch {
            repository.insert(
                Item(
                    name = name,
                    price = price,
                    quantity = quantity
                )
            )
        }
    }

    fun deleteItem(item: Item) {
        viewModelScope.launch {
            repository.delete(item)
        }
    }
}
