package com.pdm0126.taller2.navegation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.pdm0126.taller2.RestaurantListRoute
import com.pdm0126.taller2.DishesRoute
import com.pdm0126.taller2.SearchRoute
import com.pdm0126.taller2.screens.mainScreen.RestaurantListScreen
import com.pdm0126.taller2.screens.dishesScreen.DishesScreen
import com.pdm0126.taller2.screens.searchScreen.SearchScreen

@Composable
fun Nav() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = RestaurantListRoute) {
        composable<RestaurantListRoute> {
            RestaurantListScreen(
                onRestaurantClick = { id ->
                    navController.navigate(DishesRoute(restaurantId = id))
                },
                onSearchClick = {
                    navController.navigate(SearchRoute)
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

        composable<DishesRoute> { backStackEntry ->
            val route: DishesRoute = backStackEntry.toRoute()
            DishesScreen(
                restaurantId = route.restaurantId,
                onBackClick = { navController.popBackStack() },
                onResetStackClick = {
                    navController.navigate(RestaurantListRoute) {
                        popUpTo(RestaurantListRoute) { inclusive = true }
                    }
                }
            )
        }
    }
}
