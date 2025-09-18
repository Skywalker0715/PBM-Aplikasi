// File: app/src/main/java/com/example/bookinghotel/ui/components/cards/FeaturedHotelCard.kt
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
import com.example.bookinghotel.ui.theme.BookingHotelTheme

@Composable
fun FeaturedHotelCard(hotel: EnhancedHotel, modifier: Modifier = Modifier) {
    Card(modifier = modifier.width(300.dp), elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)) {
        Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Image(painter = painterResource(id = R.drawable.ic_launcher_background), contentDescription = hotel.name, contentScale = ContentScale.Crop, modifier = Modifier.size(80.dp).clip(MaterialTheme.shapes.medium))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = hotel.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, maxLines = 1)
                Text(text = hotel.location, style = MaterialTheme.typography.bodySmall, color = Color.Gray, maxLines = 1)
                Spacer(modifier = Modifier.height(8.dp))
                RatingBadge(rating = hotel.rating)
            }
        }
    }
}