package com.societyapp.domain.entity

/**
 * Domain entity for society announcements
 */
data class AnnouncementEntity(
    val id: String,
    val title: String,
    val content: String,
    val authorId: String,
    val authorName: String,
    val priority: AnnouncementPriority = AnnouncementPriority.NORMAL,
    val category: AnnouncementCategory = AnnouncementCategory.GENERAL,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val isActive: Boolean = true,
    val attachmentUrls: List<String> = emptyList(),
    val targetAudience: List<String> = emptyList(), // Empty means all residents
    val expiryDate: Long? = null
)

enum class AnnouncementPriority(val displayName: String) {
    LOW("Low Priority"),
    NORMAL("Normal"),
    HIGH("High Priority"),
    URGENT("Urgent")
}

enum class AnnouncementCategory(val displayName: String) {
    GENERAL("General"),
    MAINTENANCE("Maintenance"),
    SECURITY("Security"),
    EVENTS("Events"),
    BILLING("Billing"),
    EMERGENCY("Emergency")
}

/**
 * Domain entity for service requests
 */
data class ServiceRequestEntity(
    val id: String,
    val requestedBy: String,
    val requestorName: String,
    val title: String,
    val description: String,
    val category: ServiceCategory,
    val priority: ServicePriority = ServicePriority.MEDIUM,
    val status: ServiceStatus = ServiceStatus.PENDING,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val assignedTo: String? = null,
    val flatNumber: String,
    val contactPhone: String,
    val scheduledDate: Long? = null,
    val completedDate: Long? = null,
    val attachmentUrls: List<String> = emptyList(),
    val adminNotes: String? = null,
    val resolutionNotes: String? = null
)

enum class ServiceCategory(val displayName: String) {
    PLUMBING("Plumbing"),
    ELECTRICAL("Electrical"),
    CLEANING("Cleaning"),
    CARPENTRY("Carpentry"),
    GARDENING("Gardening"),
    PEST_CONTROL("Pest Control"),
    SECURITY("Security"),
    OTHER("Other")
}

enum class ServicePriority(val displayName: String) {
    LOW("Low"),
    MEDIUM("Medium"),
    HIGH("High"),
    EMERGENCY("Emergency")
}

enum class ServiceStatus(val displayName: String) {
    PENDING("Pending"),
    ASSIGNED("Assigned"),
    IN_PROGRESS("In Progress"),
    COMPLETED("Completed"),
    CANCELLED("Cancelled"),
    ON_HOLD("On Hold")
}