package com.societyapp.data.models

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Entity(tableName = "visitor_logs")
@Parcelize
data class VisitorLog(
    @PrimaryKey
    val visitorId: String = "",
    val visitorName: String = "",
    val phoneNumber: String = "",
    val photoUrl: String = "",
    val flatNo: String = "",
    val tower: String = "",
    val purpose: VisitorPurpose = VisitorPurpose.GUEST,
    val entryTime: Long = 0,
    val exitTime: Long? = null,
    val approvedBy: String = "",
    val approvedAt: Long? = null,
    val status: VisitorStatus = VisitorStatus.PENDING,
    val guardId: String = "",
    val vehicleNumber: String = "",
    val idProofUrl: String = "",
    val remarks: String = "",
    val isFrequentVisitor: Boolean = false
) : Parcelable

enum class VisitorPurpose {
    GUEST,
    DELIVERY,
    WORKER,
    MAINTENANCE,
    VENDOR,
    OTHER
}

enum class VisitorStatus {
    PENDING,
    APPROVED,
    DENIED,
    EXITED,
    EXPIRED
}