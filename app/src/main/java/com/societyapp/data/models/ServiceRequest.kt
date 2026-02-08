package com.societyapp.data.models

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Entity(tableName = "service_requests")
@Parcelize
data class ServiceRequest(
    @PrimaryKey
    val requestId: String = "",
    val workerId: String = "",
    val residentId: String = "",
    val flatNo: String = "",
    val tower: String = "",
    val serviceType: WorkerSkill = WorkerSkill.CLEANING,
    val requestType: ServiceType = ServiceType.ONE_TIME,
    val scheduledDate: Long = 0,
    val scheduledTime: String = "",
    val duration: Int = 0, // in hours
    val amount: Double = 0.0,
    val status: ServiceStatus = ServiceStatus.PENDING,
    val description: String = "",
    val specialInstructions: String = "",
    val paymentStatus: PaymentStatus = PaymentStatus.PENDING,
    val rating: Float? = null,
    val feedback: String = "",
    val completedAt: Long? = null,
    val createdAt: Long = System.currentTimeMillis()
) : Parcelable

enum class ServiceType {
    ONE_TIME,
    REGULAR_DAILY,
    REGULAR_WEEKLY,
    REGULAR_MONTHLY,
    EMERGENCY
}

enum class ServiceStatus {
    PENDING,
    ACCEPTED,
    IN_PROGRESS,
    COMPLETED,
    CANCELLED,
    REJECTED
}