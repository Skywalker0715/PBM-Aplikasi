package com.example.bookinghotel.data.model

// Model utama Hotel
data class Hotel(
    val id: Int,
    val name: String,
    val address: String,
    val rating: Float,
    val imageUrl: String
)

// Enhanced Hotel dengan fitur tambahan
data class EnhancedHotel(
    val id: String,
    val name: String,
    val location: String,
    val pricePerNight: Double,
    val rating: Float, // Diubah dari Int ke Float
    val imageRes: Int, // Tetap Int untuk drawable resource
    val category: String,
    val availableRooms: Int,
    val totalRooms: Int,
    val status: String
    // Hapus imageUrl jika tidak digunakan
)