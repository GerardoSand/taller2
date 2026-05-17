package com.pdm0126.taller2

import kotlinx.serialization.Serializable

// Pantalla principal (sin parámetros)
@Serializable
object RestaurantListRoute

// Pantalla secundaria (TIENE que ser data class para recibir el ID)
@Serializable
data class DishesRoute(val restaurantId: Int)

@Serializable
object SearchRoute
