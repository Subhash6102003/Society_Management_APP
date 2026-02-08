package com.societyapp.data.models

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Entity(tableName = "workers")
@Parcelize
data class Worker(
    @PrimaryKey
    val workerId: String = "",
    val name: String = "",
    val phoneNumber: String = "",
    val photoUrl: String = "",
    val skillType: WorkerSkill = WorkerSkill.CLEANING,
    val isVerified: Boolean = false,
    val allowedFlats: List<String> = emptyList(),
    val allowedTimings: String = "",
    val rating: Float = 0.0f,
    val totalRatings: Int = 0,
    val monthlyPrice: Double = 0.0,
    val hourlyRate: Double = 0.0,
    val idProofUrl: String = "",
    val isActive: Boolean = true,
    val joinedDate: Long = System.currentTimeMillis(),
    val lastWorkedDate: Long? = null,
    val emergencyContact: String = "",
    val address: String = "",
    val workHistory: List<String> = emptyList(),
    val approvedBy: String = ""
) : Parcelable

enum class WorkerSkill {
    CLEANING,
    COOKING,
    DRIVING,
    BABYSITTING,
    ELDER_CARE,
    PLUMBING,
    ELECTRICAL,
    CARPENTRY,
    PAINTING,
    GARDENING,
    SECURITY,
    LIFT_TECHNICIAN,
    OTHER
}