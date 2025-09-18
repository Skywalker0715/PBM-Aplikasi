// File: app/src/main/java/com/example/bookinghotel/ui/components/common/CategoryChip.kt
package com.example.bookinghotel.ui.components.common

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.bookinghotel.ui.theme.BookingHotelTheme

@OptIn(ExperimentalMaterial3Api::class) // <-- TAMBAHKAN INI UNTUK MEMPERBAIKI ERROR
@Composable
fun CategoryChip(
    category: String,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onCategorySelected: (String) -> Unit,
    onCategoryClick: (String) -> Unit = {}
) {
    val backgroundColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface
    val textColor = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface

    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 6.dp else 2.dp),
        onClick = { onCategoryClick(category) } // onClick membuat Card menjadi Eksperimental
    ) {
        Text(
            text = category,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            color = textColor,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}