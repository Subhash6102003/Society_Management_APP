package com.societyapp.features.worker.domain.entity

/**
 * Domain entity for worker profile
 */
data class WorkerEntity(
    val id: String,
    val userId: String, // Reference to User entity
    val name: String,
    val phone: String,
    val email: String?,
    val specialization: List<WorkerSpecialization>,
    val isAvailable: Boolean = true,
    val isOnDuty: Boolean = false,
    val rating: Float = 0.0f,
    val totalTasksCompleted: Int = 0,
    val profileImageUrl: String? = null,
    val workingHours: WorkingHours,
    val emergencyContact: String? = null,
    val idProofUrl: String? = null,
    val certificationUrls: List<String> = emptyList(),
    val joinedDate: Long,
    val lastActiveAt: Long = System.currentTimeMillis(),
    val societyId: String,
    val isVerified: Boolean = false,
    val monthlyEarnings: Double = 0.0,
    val averageTaskDuration: Int = 0 // in minutes
)

/**
 * Worker specialization categories
 */
enum class WorkerSpecialization(val displayName: String) {
    PLUMBING("Plumbing"),
    ELECTRICAL("Electrical Work"),
    CLEANING("Cleaning Services"),
    CARPENTRY("Carpentry"),
    PAINTING("Painting"),
    HVAC("HVAC Services"),
    GARDENING("Gardening & Landscaping"),
    PEST_CONTROL("Pest Control"),
    APPLIANCE_REPAIR("Appliance Repair"),
    SECURITY("Security Services"),
    DELIVERY("Delivery Services"),
    GENERAL_MAINTENANCE("General Maintenance")
}

/**
 * Working hours for a worker
 */
data class WorkingHours(
    val startTime: String, // Format: "HH:mm"
    val endTime: String,   // Format: "HH:mm"
    val workingDays: List<DayOfWeek> = listOf(
        DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY, 
        DayOfWeek.THURSDAY, DayOfWeek.FRIDAY, DayOfWeek.SATURDAY
    ),
    val breakStartTime: String? = null,
    val breakEndTime: String? = null
)

enum class DayOfWeek(val displayName: String) {
    MONDAY("Monday"),
    TUESDAY("Tuesday"),
    WEDNESDAY("Wednesday"),
    THURSDAY("Thursday"),
    FRIDAY("Friday"),
    SATURDAY("Saturday"),
    SUNDAY("Sunday")
}

/**
 * Task assignment entity for workers
 */
data class TaskAssignmentEntity(
    val id: String,
    val taskId: String,
    val workerId: String,
    val workerName: String,
    val assignedBy: String,
    val assignedAt: Long,
    val scheduledDate: Long,
    val estimatedDuration: Int, // in minutes
    val specialNotes: String? = null,
    val status: AssignmentStatus = AssignmentStatus.ASSIGNED,
    val acceptedAt: Long? = null,
    val rejectedAt: Long? = null,
    val rejectionReason: String? = null
)

enum class AssignmentStatus(val displayName: String) {
    ASSIGNED("Assigned"),
    ACCEPTED("Accepted"),
    REJECTED("Rejected"),
    STARTED("Started"),
    PAUSED("Paused"),
    COMPLETED("Completed"),
    CANCELLED("Cancelled")
}

/**
 * Worker performance metrics
 */
data class WorkerPerformanceEntity(
    val workerId: String,
    val period: PerformancePeriod,
    val startDate: Long,
    val endDate: Long,
    val tasksAssigned: Int,
    val tasksCompleted: Int,
    val tasksRejected: Int,
    val tasksCancelled: Int,
    val averageRating: Float,
    val totalRatings: Int,
    val averageCompletionTime: Int, // in minutes
    val totalWorkingTime: Int, // in minutes
    val punctualityScore: Float, // 0.0 to 1.0
    val qualityScore: Float, // 0.0 to 1.0
    val efficiency: Float, // tasks completed per hour
    val totalEarnings: Double,
    val bonusEarnings: Double = 0.0,
    val penaltyDeductions: Double = 0.0
)

enum class PerformancePeriod(val displayName: String) {
    DAILY("Daily"),
    WEEKLY("Weekly"),
    MONTHLY("Monthly"),
    QUARTERLY("Quarterly"),
    YEARLY("Yearly")
}

/**
 * Worker availability schedule
 */
data class WorkerAvailabilityEntity(
    val id: String,
    val workerId: String,
    val date: Long,
    val isAvailable: Boolean,
    val availableFrom: String? = null, // "HH:mm"
    val availableTo: String? = null,   // "HH:mm"
    val reason: String? = null, // Reason for unavailability
    val unavailabilityType: UnavailabilityType? = null,
    val createdAt: Long = System.currentTimeMillis()
)

enum class UnavailabilityType(val displayName: String) {
    SICK_LEAVE("Sick Leave"),
    PERSONAL_LEAVE("Personal Leave"),
    VACATION("Vacation"),
    TRAINING("Training"),
    EMERGENCY("Emergency"),
    OTHER("Other")
}

/**
 * Worker earnings and payment tracking
 */
data class WorkerEarningsEntity(
    val id: String,
    val workerId: String,
    val taskId: String,
    val taskTitle: String,
    val baseEarning: Double,
    val bonusEarning: Double = 0.0,
    val penaltyDeduction: Double = 0.0,
    val totalEarning: Double,
    val earnedDate: Long,
    val paymentStatus: String = "PENDING",
    val paymentDate: Long? = null,
    val paymentMethod: String? = null,
    val transactionId: String? = null,
    val taxDeduction: Double = 0.0,
    val netPayment: Double
)

/**
 * Worker rating and feedback
 */
data class WorkerRatingEntity(
    val id: String,
    val workerId: String,
    val taskId: String,
    val ratedBy: String,
    val raterName: String,
    val rating: Float, // 1.0 to 5.0
    val feedback: String? = null,
    val categories: Map<RatingCategory, Float> = emptyMap(),
    val ratingDate: Long = System.currentTimeMillis(),
    val isAnonymous: Boolean = false
)

enum class RatingCategory(val displayName: String) {
    QUALITY("Quality of Work"),
    TIMELINESS("Timeliness"),
    COMMUNICATION("Communication"),
    PROFESSIONALISM("Professionalism"),
    CLEANLINESS("Cleanliness")
}

/**
 * Worker training and certification tracking
 */
data class WorkerTrainingEntity(
    val id: String,
    val workerId: String,
    val trainingTitle: String,
    val trainingProvider: String,
    val completionDate: Long,
    val certificateUrl: String? = null,
    val validUntil: Long? = null,
    val skillsAcquired: List<String> = emptyList(),
    val trainingHours: Int = 0,
    val isVerified: Boolean = false
)

/**
 * Emergency contact for worker
 */
data class EmergencyContactEntity(
    val id: String,
    val workerId: String,
    val contactName: String,
    val relationship: String,
    val phone: String,
    val alternatePhone: String? = null,
    val address: String? = null,
    val isPrimary: Boolean = false
)