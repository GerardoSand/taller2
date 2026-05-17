package com.pdm0126.taller2.screens.dishesScreen

import androidx.lifecycle.ViewModel
import com.pdm0126.taller2.data.repository.RestaurantRepository
import com.pdm0126.taller2.data.repository.RestaurantRepositoryImpl
import com.pdm0126.taller2.model.Restaurant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DishesViewModel : ViewModel() {
    // Instancia directa por falta de DI. En producción esto se inyecta.
    private val repository: RestaurantRepository = RestaurantRepositoryImpl()

    // El estado es nullable para manejar el estado de carga o error
    private val _uiState = MutableStateFlow<Restaurant?>(null)
    val uiState: StateFlow<Restaurant?> = _uiState.asStateFlow()

    fun loadRestaurantMenu(id: Int) {
        // Busca el restaurante por ID en el repositorio de datos quemados
        _uiState.value = repository.getRestaurantById(id)
    }
}