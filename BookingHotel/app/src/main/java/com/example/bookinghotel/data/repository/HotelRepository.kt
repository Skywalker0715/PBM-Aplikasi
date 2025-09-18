// File: app/src/main/java/com/example/bookinghotel/data/repository/HotelRepository.kt
package com.example.bookinghotel.data.repository

import com.example.bookinghotel.data.model.EnhancedHotel

object HotelRepository {

    val dummyEnhancedHotelList = listOf(
        EnhancedHotel(1, "Grand Hyatt Jakarta", "Jakarta Pusat", 2500000, "hotel1", 4.8f, "Available", "Luxury", 350, 25),
        EnhancedHotel(2, "The Ritz-Carlton, Bali", "Nusa Dua, Bali", 4800000, "hotel2", 4.9f, "Limited", "Resort", 120, 3),
        EnhancedHotel(3, "Amanjiwo", "Magelang, Jawa Tengah", 12000000, "hotel3", 5.0f, "Exclusive", "Heritage", 36, 1),
        EnhancedHotel(4, "Hotel Tugu Malang", "Malang, Jawa Timur", 1800000, "hotel4", 4.6f, "Available", "Boutique", 45, 12),
        EnhancedHotel(5, "Alila Villas Uluwatu", "Uluwatu, Bali", 8500000, "hotel5", 4.7f, "Limited", "Villa", 84, 5),
        EnhancedHotel(6, "Plataran Canggu", "Canggu, Bali", 3200000, "hotel6", 4.5f, "Available", "Resort", 28, 8)
    )

    val categories = listOf("All", "Luxury", "Resort", "Boutique", "Villa", "Heritage")

    fun getAllHotels(): List<EnhancedHotel> = dummyEnhancedHotelList

    fun getFeaturedHotels(): List<EnhancedHotel> = dummyEnhancedHotelList.take(3)

    fun getHotelsByCategory(category: String): List<EnhancedHotel> {
        return if (category == "All") {
            dummyEnhancedHotelList
        } else {
            dummyEnhancedHotelList.filter { it.category == category }
        }
    }
    // HAPUS FUNGSI DI BAWAH INI KARENA MENYEBABKAN BENTROKAN NAMA
    // fun getCategories(): List<String> = categories
}