package com.complycube.testandroidapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ItemListViewModel : ViewModel() {
    private val _items = MutableStateFlow(
        List(30) { index ->
            Item(
                id = index + 1,
                title = "Item ${index + 1}",
                subtitle = "Description for item ${index + 1}"
            )
        }
    )
    val items: StateFlow<List<Item>> = _items.asStateFlow()
}
