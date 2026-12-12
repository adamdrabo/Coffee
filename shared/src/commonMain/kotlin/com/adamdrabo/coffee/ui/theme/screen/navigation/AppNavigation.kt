package com.adamdrabo.coffee.ui.theme.screen.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.savedstate.read
import com.adamdrabo.coffee.data.Cart
import com.adamdrabo.coffee.ui.theme.screen.CartScreen
import com.adamdrabo.coffee.ui.theme.screen.HomeScreen
import com.adamdrabo.coffee.ui.theme.screen.ReceiptScreen

object Routes {
    const val HOME = "home"
    const val CART = "cart"
    const val RECEIPT = "receipt/{orderNumber}"

    fun receipt(orderNumber: Int): String = "receipt/$orderNumber"
}

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        modifier = modifier
    ) {
        composable(Routes.HOME) {
            HomeScreen(onCartClick = { navController.navigate(Routes.CART) })
        }

        composable(Routes.CART) {
            CartScreen(
                onBack = { navController.popBackStack() },
                onPay = {
                    val receipt = Cart.checkout()
                    navController.navigate(Routes.receipt(receipt.orderNumber)) {
                        popUpTo(Routes.HOME)
                    }
                }
            )
        }

        composable(
            route = Routes.RECEIPT,
            arguments = listOf(navArgument("orderNumber") { type = NavType.IntType })
        ) { backStackEntry ->
            val orderNumber = backStackEntry.arguments?.read { getInt("orderNumber") } ?: -1
            ReceiptScreen(
                orderNumber = orderNumber,
                onNewOrder = { navController.popBackStack(Routes.HOME, inclusive = false) }
            )
        }
    }
}