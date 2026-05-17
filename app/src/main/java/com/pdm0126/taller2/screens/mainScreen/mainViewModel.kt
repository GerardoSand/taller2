package com.pdm0126.taller2.screens.mainScreen

import androidx.lifecycle.ViewModel
import com.pdm0126.taller2.data.repository.RestaurantRepository
import com.pdm0126.taller2.data.repository.RestaurantRepositoryImpl
import com.pdm0126.taller2.model.Restaurant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class RestaurantListViewModel : ViewModel() {
    // Se instancia un objeto de esta clase para poder usar las funciones
    private val repository: RestaurantRepository = RestaurantRepositoryImpl()

    //
    private val _uiState = MutableStateFlow<List<Restaurant>>(emptyList())
    val uiState: StateFlow<List<Restaurant>> = _uiState.asStateFlow()

    init {
        loadRestaurants()
    }

    private fun loadRestaurants() {
        _uiState.value = repository.getRestaurants()
    }
}