package com.onachojr.smartstock.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun DashboardScreen() {

    val db = FirebaseFirestore.getInstance()

    var totalSales by remember { mutableStateOf(0.0) }
    var totalProfit by remember { mutableStateOf(0.0) }
    var totalStock by remember { mutableStateOf(0) }

    LaunchedEffect(true) {

        // 🔥 SALES
        db.collection("sales")
            .addSnapshotListener { snapshot, _ ->
                val sales = snapshot?.documents ?: return@addSnapshotListener

                totalSales = sales.sumOf {
                    it.getDouble("price") ?: 0.0
                }

                totalProfit = sales.sumOf {
                    it.getDouble("profit") ?: 0.0
                }
            }

        // 📦 STOCK
        db.collection("products")
            .addSnapshotListener { snapshot, _ ->
                val products = snapshot?.documents ?: return@addSnapshotListener

                totalStock = products.sumOf {
                    (it.getLong("stock") ?: 0L).toInt()
                }
            }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Text("Dashboard", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(20.dp))

        Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Total Sales: $totalSales")
                Text("Total Profit: $totalProfit")
                Text("Total Stock: $totalStock")
            }
        }
    }
}