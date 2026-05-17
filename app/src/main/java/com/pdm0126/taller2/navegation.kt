package com.pdm0126.taller2

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.pdm0126.taller2.screens.dishesScreen.DishesScreen
import com.pdm0126.taller2.screens.mainScreen.RestaurantListScreen
import com.pdm0126.taller2.screens.searchScreen.SearchScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = RestaurantListRoute) {

        composable<RestaurantListRoute> {
            // Llamada a tu pantalla de lista
            RestaurantListScreen(
                onRestaurantClick = { id ->
                    // Navegación normal: añade a la pila
                    navController.navigate(DishesRoute(restaurantId = id))
                },
                onSearchClick = {
                    navController.navigate(SearchRoute)
                }
            )
        }

        composable<DishesRoute> { backStackEntry ->
            // Extracción segura del parámetro desde la ruta
            val route = backStackEntry.toRoute<DishesRoute>()

            // Llamada a tu pantalla de platos
            DishesScreen(
                restaurantId = route.restaurantId,
                onBackClick = {
                    // Manipulación de la pila: Quita la pantalla actual y regresa a la anterior
                    navController.popBackStack()
                },
                onResetStackClick = {
                    // Manipulación de la pila: Navega al inicio y destruye todo el historial intermedio
                    navController.navigate(RestaurantListRoute) {
                        popUpTo(RestaurantListRoute) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<SearchRoute> {
            SearchScreen(
                onRestaurantClick = { id ->
                    navController.navigate(DishesRoute(restaurantId = id))
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}