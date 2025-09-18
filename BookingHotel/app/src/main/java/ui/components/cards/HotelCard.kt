// File: app/src/main/java/com/example/bookinghotel/ui/components/cards/ModernHotelCard.kt
package com.example.bookinghotel.ui.components.cards

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.bookinghotel.R
import com.example.bookinghotel.data.model.EnhancedHotel
import com.example.bookinghotel.ui.components.badges.RatingBadge
import com.example.bookinghotel.ui.components.badges.StatusBadge
import com.example.bookinghotel.ui.theme.BookingHotelTheme
import java.text.NumberFormat
import java.util.Locale

@Composable
fun HotelCard(
    hotel: EnhancedHotel,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_background),
                contentDescription = hotel.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = hotel.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    RatingBadge(rating = hotel.rating)
                }
                Text(
                    text = hotel.location,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Rp ${NumberFormat.getNumberInstance(Locale("in", "ID")).format(hotel.pricePerNight)}/malam",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    StatusBadge(status = hotel.status)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HotelCardPreview() {
    BookingHotelTheme {
        val previewHotel = EnhancedHotel(1, "Grand Hyatt Jakarta", "Jakarta Pusat", 2500000, "hotel1", 4.8f, "Available", "Luxury", 350, 25)
        HotelCard(hotel = previewHotel)
    }
}