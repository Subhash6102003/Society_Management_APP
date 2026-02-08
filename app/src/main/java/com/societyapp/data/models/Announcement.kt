package com.societyapp.data.models

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Entity(tableName = "announcements")
@Parcelize
data class Announcement(
    @PrimaryKey
    val announcementId: String = "",
    val title: String = "",
    val message: String = "",
    val priority: AnnouncementPriority = AnnouncementPriority.NORMAL,
    val category: AnnouncementCategory = AnnouncementCategory.GENERAL,
    val createdBy: String = "",
    val targetAudience: List<UserRole> = listOf(UserRole.RESIDENT),
    val imageUrl: String = "",
    val isActive: Boolean = true,
    val expiryDate: Long? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val readBy: List<String> = emptyList()
) : Parcelable

enum class AnnouncementPriority {
    LOW,
    NORMAL,
    HIGH,
    URGENT
}

enum class AnnouncementCategory {
    GENERAL,
    MAINTENANCE,
    SECURITY,
    PAYMENT,
    AMENITY,
    EVENT,
    EMERGENCY,
    POLICY
}