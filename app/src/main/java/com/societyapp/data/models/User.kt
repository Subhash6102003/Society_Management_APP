package com.societyapp.data.models

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Entity(tableName = "users")
@Parcelize
data class User(
    @PrimaryKey
    val userId: String = "",
    val role: UserRole = UserRole.RESIDENT,
    val name: String = "",
    val phone: String = "",
    val flatNo: String = "",
    val tower: String = "",
    val isVerified: Boolean = false,
    val profileImageUrl: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
) : Parcelable

enum class UserRole {
    RESIDENT,
    SECURITY_GUARD,
    ADMIN,
    MAINTENANCE_STAFF,
    WORKER
}