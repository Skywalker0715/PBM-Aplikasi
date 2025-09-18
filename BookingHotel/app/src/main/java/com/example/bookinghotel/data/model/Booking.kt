package com.example.bookinghotel.data.model

// Enum untuk merepresentasikan status yang berbeda
enum class BookingStatus {
    WAITING, APPROVED, REJECTED
}

data class Booking(
    val id: String,
    val hotel: Hotel, // Kita gunakan model Hotel yang sudah ada
    val status: BookingStatus,
    val date: String,       // Contoh: "25 Apr 2025"
    val time: String        // Contoh: "10:30 AM"
)