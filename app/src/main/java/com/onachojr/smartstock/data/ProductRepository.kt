package com.onachojr.smartstock.data

import com.google.firebase.firestore.FirebaseFirestore
import com.onachojr.smartstock.model.Product

class ProductRepository {

    private val db = FirebaseFirestore.getInstance()
    private val productRef = db.collection("products")

    fun getProducts(onResult: (List<Product>) -> Unit) {
        productRef.get()
            .addOnSuccessListener { result ->
                val list = result.map { doc ->
                    doc.toObject(Product::class.java).copy(id = doc.id)
                }
                onResult(list)
            }
    }
}