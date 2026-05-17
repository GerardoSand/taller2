package com.pdm0126.taller2.screens.searchScreen

import androidx.lifecycle.ViewModel
import com.pdm0126.taller2.data.repository.RestaurantRepository
import com.pdm0126.taller2.data.repository.RestaurantRepositoryImpl
import com.pdm0126.taller2.model.Restaurant
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SearchViewModel : ViewModel() {
    private val repository: RestaurantRepository = RestaurantRepositoryImpl()
    private val allRestaurants = repository.getRestaurants()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<Restaurant>>(emptyList())
    val searchResults: StateFlow<List<Restaurant>> = _searchResults.asStateFlow()

    fun onQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
        if (newQuery.isBlank()) {
            _searchResults.value = emptyList()
        } else {
            _searchResults.value = allRestaurants.filter {
                it.name.contains(newQuery, ignoreCase = true)
            }
        }
    }
}
