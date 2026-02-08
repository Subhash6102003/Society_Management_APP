package com.societyapp.data.models

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Entity(tableName = "payments")
@Parcelize
data class Payment(
    @PrimaryKey
    val paymentId: String = "",
    val userId: String = "",
    val flatNo: String = "",
    val tower: String = "",
    val amount: Double = 0.0,
    val paymentType: PaymentType = PaymentType.MAINTENANCE,
    val month: String = "",
    val year: Int = 0,
    val status: PaymentStatus = PaymentStatus.PENDING,
    val dueDate: Long = 0,
    val paidDate: Long? = null,
    val paymentMethod: String = "",
    val transactionId: String = "",
    val receiptUrl: String = "",
    val lateFee: Double = 0.0,
    val description: String = "",
    val createdAt: Long = System.currentTimeMillis()
) : Parcelable

enum class PaymentType {
    MAINTENANCE,
    AMENITY,
    PENALTY,
    SPECIAL_ASSESSMENT,
    WORKER_FEE,
    OTHER
}

enum class PaymentStatus {
    PENDING,
    PAID,
    OVERDUE,
    CANCELLED,
    REFUNDED
}