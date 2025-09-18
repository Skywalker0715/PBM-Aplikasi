package com.example.bookinghotel.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bookinghotel.R
import com.example.bookinghotel.data.model.EnhancedHotel
import com.example.bookinghotel.ui.components.cards.ModernHotelCard
import com.example.bookinghotel.ui.components.sections.*
import com.example.bookinghotel.ui.components.sections.FeaturedHotelsSection


@Composable
fun HomeScreen(
    homeViewModel: HomeViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val uiState by homeViewModel.uiState.collectAsState()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            HeaderSection(
                userName = "Adhitya",
                modifier = Modifier.padding(16.dp)
            )
        }
        item {
            CategorySection(
                categories = uiState.categories,
                selectedCategory = uiState.selectedCategory,
                onCategorySelected = { homeViewModel.selectCategory(it) },
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
        item {
            FeaturedHotelsSection(
                hotels = uiState.featuredHotels,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
        items(uiState.hotels) { hotel -> // Iterasi elemen dalam List<EnhancedHotel>
            ModernHotelCard(
                hotel = hotel,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    MaterialTheme {
        HomeScreen(
            homeViewModel = HomeViewModel().apply {
                _uiState.value = HomeUiState(
                    categories = listOf("All", "Luxury", "Budget", "Resort"),
                    featuredHotels = listOf(
                        EnhancedHotel(
                            id = "1",
                            name = "Grand Hyatt Jakarta",
                            location = "Jakarta Pusat",
                            pricePerNight = 120.0,
                            rating = 4.8f,
                            imageRes = R.drawable.hotel_sample1,
                            category = "Luxury",
                            availableRooms = 10, // Tambahkan
                            totalRooms = 20,    // Tambahkan
                            status = "Available",// Tambahkan
                        )
                    ),
                    hotels = listOf(
                        EnhancedHotel(
                            id = "2",
                            name = "Hotel Indonesia",
                            location = "Jakarta",
                            pricePerNight = 80.0,
                            rating = 4.2f,
                            imageRes = R.drawable.hotel_sample2,
                            category = "Business",
                            availableRooms = 5,  // Tambahkan
                            totalRooms = 15,     // Tambahkan
                            status = "Available",// Tambahkan
                        )
                    )
                )
            }
        )
    }
}