
package com.example.campuscafe.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.campuscafe.data.MenuItem
import com.example.campuscafe.data.findMenuItem
import com.example.campuscafe.ui.screens.CartScreen
import com.example.campuscafe.ui.screens.DetailsScreen
import com.example.campuscafe.ui.screens.MenuScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    // Shared cart state
    var cartCount by rememberSaveable { mutableStateOf(0) }
    var cartTotal by rememberSaveable { mutableStateOf(0.0) }

    // Adds items and quantities to the cart
    val addToCart: (MenuItem, Int) -> Unit = { item, qty ->
        cartCount += qty
        cartTotal += item.price * qty
    }

    NavHost(
        navController = navController,
        startDestination = Routes.MENU
    ) {

        // Screen 1: Menu
        composable(Routes.MENU) {
            MenuScreen(
                cartCount = cartCount,
                cartTotal = cartTotal,
                onAddToCart = { item ->
                    addToCart(item, 1)
                },
                onItemClick = { id ->
                    navController.navigate(Routes.details(id))
                },
                onCartClick = {
                    navController.navigate(Routes.CART)
                },
                onClearCart = {
                    cartCount = 0
                    cartTotal = 0.0
                }
            )
        }

        // Screen 2: Item Details
        composable(
            route = Routes.DETAILS,
            arguments = listOf(
                navArgument("itemId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val itemId =
                backStackEntry.arguments?.getInt("itemId") ?: 0

            DetailsScreen(
                item = findMenuItem(itemId),
                onAddToCart = { item, qty ->
                    addToCart(item, qty)
                    navController.popBackStack()
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // Screen 3: Cart
        composable(Routes.CART) {
            CartScreen(
                cartCount = cartCount,
                cartTotal = cartTotal,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
