package com.example.campuscafe.navigation

// Every route name is typed once, here (Module 8: "Avoid typos").
object Routes {
    const val MENU = "menu"
    const val DETAILS = "details/{itemId}"
    const val CART = "cart"

    // Builds a real route such as "details/3".
    fun details(itemId: Int) = "details/$itemId"
}
