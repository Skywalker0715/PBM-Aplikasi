// File: app/src/main/java/com/example/bookinghotel/ui/screens/HomeViewModel.kt
package com.example.bookinghotel.ui.screens

import androidx.lifecycle.ViewModel
import com.example.bookinghotel.data.model.EnhancedHotel
import com.example.bookinghotel.data.repository.HotelRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class HomeUiState(
    val categories: List<String> = emptyList(),
    val selectedCategory: String = "All",
    val featuredHotels: List<EnhancedHotel> = emptyList(),
    val hotels: List<EnhancedHotel> = emptyList()
)

class HomeViewModel : ViewModel() {
    val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init { loadInitialData() }

    private fun loadInitialData() {
        _uiState.value = HomeUiState(
            // Di sini kita akan memanggil HotelRepository.categories
            // yang merupakan val, bukan fungsi getCategories()
            categories = HotelRepository.categories,
            selectedCategory = "All",
            featuredHotels = HotelRepository.getFeaturedHotels(),
            hotels = HotelRepository.getAllHotels()
        )
    }

    fun selectCategory(category: String) {
        _uiState.update { currentState ->
            currentState.copy(
                selectedCategory = category,
                hotels = HotelRepository.getHotelsByCategory(category)
            )
        }
    }
}