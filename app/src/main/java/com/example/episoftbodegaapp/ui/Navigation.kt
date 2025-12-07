package com.example.episoftbodegaapp.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.episoftbodegaapp.ui.screens.*
import com.example.episoftbodegaapp.viewmodel.ProductViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Add : Screen("add")
    object List : Screen("list")
    object Edit : Screen("edit/{id}") {
        fun go(id: Long) = "edit/$id"
    }
    object Sale : Screen("sale/{id}") {
        fun go(id: Long) = "sale/$id"
    }
}

@Composable
fun AppNav(vm: ProductViewModel) {

    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = Screen.Home.route) {

        composable(Screen.Home.route) {
            HomeScreen(
                onAdd = { nav.navigate(Screen.Add.route) },
                onList = { nav.navigate(Screen.List.route) }
            )
        }

        composable(Screen.Add.route) {
            AddEditScreen(vm = vm, onDone = { nav.navigateUp() })
        }

        composable(Screen.List.route) {
            ProductListScreen(
                vm = vm,
                onEdit = { nav.navigate(Screen.Edit.go(it)) },
                onSale = { nav.navigate(Screen.Sale.go(it)) }
            )
        }

        composable(Screen.Edit.route) { backStack ->
            val id = backStack.arguments?.getString("id")!!.toLong()
            AddEditScreen(vm = vm, productId = id, onDone = { nav.navigateUp() })
        }

        composable(Screen.Sale.route) { backStack ->
            val id = backStack.arguments?.getString("id")!!.toLong()
            SaleScreen(vm = vm, productId = id, onDone = { nav.navigateUp() })
        }
    }
}
