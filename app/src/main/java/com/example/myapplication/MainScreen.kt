package com.example.myapplication

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import kotlin.random.Random

@Composable
fun MainScreen() {
    var cartProducts by remember { mutableStateOf(emptyList<Product>()) }
    var freeDeliveryShown by remember { mutableStateOf(false) }

    val totalSum = cartProducts.sumOf { it.price }
    val context = LocalContext.current


    if (totalSum > 500 && !freeDeliveryShown) {
        Toast.makeText(context, "Free!", Toast.LENGTH_SHORT).show()
        freeDeliveryShown = true
    }
    if (totalSum <= 500) {
        freeDeliveryShown = false
    }

    var showCartDialog by remember { mutableStateOf(false) }

    if (showCartDialog) {
        CartDialog(
            products = cartProducts,
            totalSum = totalSum,
            onDeleteProduct = { productId ->
                cartProducts = cartProducts.filter { it.id != productId }
            },
            onDismiss = { showCartDialog = false }
        )
    }

    CartScreen(
        productCount = cartProducts.size,
        totalSum = totalSum,
        isFreeDelivery = totalSum > 500,
        onAddProduct = {
            val newId = cartProducts.size
            cartProducts = cartProducts + Product(
                id = newId,
                name = "Товар #${newId + 1}",
                price = Random.nextInt(60, 250)
            )
        },
        onOpenCart = { showCartDialog = true }
    )
}