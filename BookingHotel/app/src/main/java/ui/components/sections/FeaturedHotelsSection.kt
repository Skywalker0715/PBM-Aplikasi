package com.example.bookinghotel.ui.components.sections

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bookinghotel.data.model.EnhancedHotel
import com.example.bookinghotel.ui.components.cards.FeaturedHotelCard
import androidx.compose.material3.MaterialTheme


@Composable
fun FeaturedHotelsSection(
    hotels: List<EnhancedHotel>, // Pastikan parameter ini List<EnhancedHotel>
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = "Featured Hotels",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(hotels) { hotel ->
                FeaturedHotelCard(hotel = hotel)
            }
        }
    }
}