package com.example.campuscafe.data

import java.util.Locale

// One item on the cafe menu.
data class MenuItem(
    val id: Int,
    val name: String,
    val price: Double,
    val description: String
)

// The menu shown in the LazyColumn of MenuScreen.
val menuItems = listOf(
    MenuItem(1, "Pandesal", 5.0, "Soft bread roll, freshly baked every morning."),
    MenuItem(2, "Ensaymada", 35.0, "Sweet brioche topped with butter, sugar and cheese."),
    MenuItem(3, "Turon", 20.0, "Banana and langka wrapped in a crispy lumpia wrapper."),
    MenuItem(4, "Bibingka", 45.0, "Rice cake baked in banana leaves, topped with salted egg."),
    MenuItem(5, "Kapeng Barako", 40.0, "Strong Batangas coffee, served hot."),
    MenuItem(6, "Iced Tea", 30.0, "House-brewed iced tea with calamansi."),
    MenuItem(7, "Halo-Halo", 85.0, "Shaved ice with sweet beans, fruits, leche flan and ube."),
    MenuItem(8, "Puto", 10.0, "Steamed rice cake, two pieces per order.")
)

fun findMenuItem(id: Int): MenuItem? = menuItems.find { it.id == id }

fun formatPeso(amount: Double): String =
    "PHP " + String.format(Locale.US, "%.2f", amount)

// Builds the order code shown on the Cart screen.
// It depends on YOUR name and on what is in the cart. Do not change this function.
fun orderCode(name: String, itemCount: Int, total: Double): String {
    val nameValue = name.trim().lowercase().sumOf { it.code }
    val seed = nameValue * 31 + itemCount * 7 + (total * 100).toInt()
    return "CC-" + (seed % 100000).toString().padStart(5, '0')
}
