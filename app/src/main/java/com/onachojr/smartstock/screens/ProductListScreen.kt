package com.onachojr.smartstock.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore

data class Product(
    val name: String = "",
    val price: Double = 0.0,
    val image: String = "",
    val stock: Int = 0
)

@Composable
fun ProductListScreen() {

    val db = FirebaseFirestore.getInstance()

    var products by remember { mutableStateOf(listOf<Product>()) }

    // 🔄 Load products once
    LaunchedEffect(true) {
        db.collection("products")
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    val list = snapshot.documents.mapNotNull {
                        it.toObject(Product::class.java)
                    }
                    products = list
                }
            }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Text("Inventory", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn {
            items(products) { product ->

                Card(modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)) {

                    Button(onClick = {
                    sellProduct(db, product)
                }) {
                    Text("Sell")
                }

                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Name: ${product.name}")
                        Text("Price: ${product.price}")
                        Text("Stock: ${product.stock}")
                    }
                }
            }
        }
    }
}

fun sellProduct(db: FirebaseFirestore, product: Product) {

    // 1. Reduce stock
    val updatedStock = product.stock - 1

    if (updatedStock < 0) return

    // 2. Update product stock in Firestore
    db.collection("products")
        .whereEqualTo("name", product.name)
        .get()
        .addOnSuccessListener { docs ->
            for (doc in docs) {
                doc.reference.update("stock", updatedStock)
            }
        }

    // 3. Save sale record
    val sale = hashMapOf(
        "name" to product.name,
        "price" to product.price,
        "profit" to product.price * 0.2 // example 20% profit
    )

    db.collection("sales")
        .add(sale)
}