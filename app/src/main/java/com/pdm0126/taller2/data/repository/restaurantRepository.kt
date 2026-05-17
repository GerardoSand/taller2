package com.pdm0126.taller2.data.repository


import com.pdm0126.taller2.dummy.dummyRestaurants
import com.pdm0126.taller2.model.Restaurant


interface RestaurantRepository {
    fun getRestaurants(): List<Restaurant>
    fun getRestaurantById(id: Int): Restaurant?
}

// Esto Es una clase que contiene las funciones anteriormente declaradas
class RestaurantRepositoryImpl : RestaurantRepository {
    override fun getRestaurants(): List<Restaurant> {
        return dummyRestaurants
    }

    override fun getRestaurantById(id: Int): Restaurant? {
        return dummyRestaurants.find { it.id == id }
    }
}