package com.complycube.testandroidapp

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.complycube.testandroidapp.ui.theme.TestAndroidAppTheme

@Composable
fun ItemListScreen(
    viewModel: ItemListViewModel,
    modifier: Modifier = Modifier
) {
    val items by viewModel.items.collectAsState()
    ItemList(items = items, modifier = modifier)
}

@Composable
fun ItemList(
    items: List<Item>,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier.testTag("item_list")) {
        items(items = items, key = { it.id }) { item ->
            ItemCard(item = item)
        }
    }
}

@Composable
private fun ItemCard(
    item: Item,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = item.title, style = MaterialTheme.typography.titleMedium)
            Text(text = item.subtitle, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ItemListPreview() {
    TestAndroidAppTheme {
        ItemList(
            items = List(5) { index ->
                Item(id = index + 1, title = "Item ${index + 1}", subtitle = "Description for item ${index + 1}")
            }
        )
    }
}
