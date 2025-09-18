// File: app/src/main/java/com/example/bookinghotel/ui/components/badges/StatusBadge.kt
package com.example.bookinghotel.ui.components.badges

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bookinghotel.ui.theme.BookingHotelTheme

@Composable
fun StatusBadge(
    status: String,
    modifier: Modifier = Modifier
) {
    val backgroundColor = when (status) {
        "Available" -> Color(0xFF4CAF50)
        "Limited" -> Color(0xFFFF9800)
        "Exclusive" -> Color(0xFF9C27B0)
        "Booked" -> Color(0xFFF44336)
        else -> Color(0xFF757575)
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
    ) {
        Text(
            text = status,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            color = Color.White,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Bold,
            fontSize = 10.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StatusBadgePreview() {
    BookingHotelTheme {
        StatusBadge(status = "Available")
    }
}