package com.onachojr.smartstock.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.onachojr.smartstock.data.ProductRepository
import com.onachojr.smartstock.model.Product

@Composable
fun InventoryScreen() {

    val repo = remember { ProductRepository() }
    var products by remember { mutableStateOf(listOf<Product>()) }

    // Load data once
    LaunchedEffect(Unit) {
        repo.getProducts { list ->
            products = list
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Text(text = "Inventory", modifier = Modifier.padding(bottom = 12.dp))

        LazyColumn {
            items(products) { product ->
                ProductCard(product)
            }
        }
    }
}



@Composable
fun ProductCard(product: Product) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {

            Text(text = product.name)
            Text(text = "Price: ${product.price}")
            Text(text = "Stock: ${product.stock}")
        }
    }
}

