package com.societyapp.domain.entity

/**
 * Domain entity for payment management
 */
data class PaymentEntity(
    val id: String,
    val userId: String,
    val amount: Double,
    val description: String,
    val type: PaymentType,
    val status: PaymentStatus = PaymentStatus.PENDING,
    val dueDate: Long,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val transactionId: String? = null,
    val paymentMethod: String? = null,
    val lateFee: Double = 0.0,
    val discount: Double = 0.0
)

enum class PaymentType(val displayName: String) {
    MAINTENANCE("Maintenance"),
    PARKING("Parking Fee"),
    WATER("Water Bill"),
    ELECTRICITY("Electricity Bill"),
    SECURITY("Security Charges"),
    AMENITY("Amenity Booking"),
    FINE("Fine/Penalty"),
    OTHER("Other")
}

enum class PaymentStatus(val displayName: String) {
    PENDING("Pending"),
    PAID("Paid"),
    FAILED("Failed"),
    REFUNDED("Refunded"),
    OVERDUE("Overdue")
}