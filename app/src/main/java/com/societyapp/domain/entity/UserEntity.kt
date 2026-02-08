package com.societyapp.domain.entity

/**
 * Domain entity representing a User in the society
 * This is the pure business logic representation, independent of data layer
 */
data class UserEntity(
    val id: String,
    val phone: String,
    val name: String,
    val email: String?,
    val role: UserRole,
    val societyId: String,
    val flatNumber: String?,
    val isVerified: Boolean = false,
    val profileImageUrl: String? = null,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

enum class UserRole(val displayName: String) {
    RESIDENT("Resident"),
    SECURITY_GUARD("Security Guard"),
    ADMIN("Administrator"),
    MAINTENANCE_STAFF("Maintenance Staff"),
    WORKER("Service Worker")
}