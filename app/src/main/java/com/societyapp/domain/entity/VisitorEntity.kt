package com.societyapp.domain.entity

/**
 * Domain entity for visitor management
 */
data class VisitorEntity(
    val id: String,
    val name: String,
    val phone: String,
    val purpose: String,
    val personToVisit: String,
    val flatNumber: String,
    val photoUrl: String?,
    val entryTime: Long,
    val exitTime: Long? = null,
    val approvalStatus: VisitorStatus = VisitorStatus.PENDING,
    val approvedBy: String? = null,
    val securityGuardId: String,
    val additionalNotes: String? = null,
    val visitDuration: Long? = null // in minutes
)

enum class VisitorStatus(val displayName: String) {
    PENDING("Pending"),
    APPROVED("Approved"),
    REJECTED("Rejected"),
    CHECKED_IN("Checked In"),
    CHECKED_OUT("Checked Out"),
    EXPIRED("Expired")
}