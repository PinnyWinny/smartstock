package com.onachojr.smartstock.screens


import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun AddProductScreen() {

    val db = FirebaseFirestore.getInstance()

    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var imageUrl by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Add Product")

        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Product Name") }
        )

        TextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Price") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // TEMP image preview
        if (imageUrl.isNotEmpty()) {
            AsyncImage(
                model = imageUrl,
                contentDescription = null,
                modifier = Modifier.size(150.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            // TEMP: fake image URL (we replace with Cloudinary next)
            imageUrl = "https://via.placeholder.com/150"
        }) {
            Text("Pick Image (temporary)")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val product = hashMapOf(
                "name" to name,
                "price" to price.toDoubleOrNull(),
                "image" to imageUrl
            )

            db.collection("products")
                .add(product)
        }) {
            Text("Save Product")
        }
    }
}