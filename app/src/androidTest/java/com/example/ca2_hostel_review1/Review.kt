package com.example.ca2_hostel_review1

class Review(
    val email: String,
    val daysStayed: Int,
    val location: Float,
    val valueForMoney: Float,
    val staff: Float
) {
    fun calculateScore(): Float {
        return (location * 0.4f) + (valueForMoney * 0.3f) + (staff * 0.3f)
    }
}