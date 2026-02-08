package com.societyapp.features.worker.domain.repository

import com.societyapp.features.worker.domain.entity.*
import com.societyapp.features.worker.domain.usecase.WorkerDashboardData
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for worker-related operations
 */
interface WorkerRepository {
    
    // Worker Profile Management
    suspend fun getWorkerById(workerId: String): Result<WorkerEntity>
    suspend fun updateWorkerProfile(worker: WorkerEntity): Result<Unit>
    suspend fun updateDutyStatus(workerId: String, isOnDuty: Boolean): Result<Unit>
    suspend fun toggleAvailability(workerId: String, isAvailable: Boolean): Result<Unit>
    
    // Task Assignment Management
    fun getAssignedTasks(workerId: String): Flow<List<TaskAssignmentEntity>>
    suspend fun acceptTaskAssignment(assignmentId: String): Result<Unit>
    suspend fun rejectTaskAssignment(assignmentId: String, reason: String): Result<Unit>
    suspend fun startTask(assignmentId: String): Result<Unit>
    suspend fun pauseTask(assignmentId: String, reason: String): Result<Unit>
    suspend fun resumeTask(assignmentId: String): Result<Unit>
    suspend fun completeTask(
        assignmentId: String, 
        completionNotes: String,
        imageUrls: List<String>
    ): Result<Unit>
    
    // Task Progress and Updates
    suspend fun updateTaskProgress(
        assignmentId: String,
        progressPercentage: Int,
        notes: String?,
        imageUrls: List<String>
    ): Result<Unit>
    
    // Task History and Analytics
    fun getTaskHistory(workerId: String, limit: Int): Flow<List<TaskAssignmentEntity>>
    
    // Availability Management
    suspend fun updateAvailability(availability: WorkerAvailabilityEntity): Result<Unit>
    suspend fun getAvailability(workerId: String, dateRange: Pair<Long, Long>): Result<List<WorkerAvailabilityEntity>>
    
    // Performance Metrics
    suspend fun getPerformanceMetrics(
        workerId: String,
        period: PerformancePeriod,
        startDate: Long,
        endDate: Long
    ): Result<WorkerPerformanceEntity>
    
    // Earnings and Payments
    fun getEarnings(workerId: String, fromDate: Long, toDate: Long): Flow<List<WorkerEarningsEntity>>
    suspend fun getTotalEarnings(workerId: String, period: PerformancePeriod): Result<Double>
    
    // Ratings and Feedback
    fun getRatings(workerId: String): Flow<List<WorkerRatingEntity>>
    suspend fun getAverageRating(workerId: String): Result<Float>
    
    // Training and Certifications
    fun getWorkerTraining(workerId: String): Flow<List<WorkerTrainingEntity>>
    suspend fun addTraining(training: WorkerTrainingEntity): Result<Unit>
    
    // Image and Document Upload
    suspend fun uploadTaskImage(
        taskId: String,
        imageData: ByteArray,
        description: String?
    ): Result<String>
    
    suspend fun uploadProfileImage(
        workerId: String,
        imageData: ByteArray
    ): Result<String>
    
    // Worker Discovery (for admin/guard use)
    suspend fun getNearbyWorkers(
        specialization: WorkerSpecialization,
        societyId: String,
        isOnDutyOnly: Boolean
    ): Result<List<WorkerEntity>>
    
    suspend fun searchWorkers(
        query: String,
        filters: WorkerSearchFilters
    ): Result<List<WorkerEntity>>
    
    // Check-in/Check-out and Location
    suspend fun recordCheckInOut(
        workerId: String,
        isCheckIn: Boolean,
        location: Pair<Double, Double>?,
        notes: String?
    ): Result<Unit>
    
    // Emergency and Support
    suspend fun requestEmergencyAssistance(
        workerId: String,
        emergencyType: String,
        description: String,
        location: Pair<Double, Double>?
    ): Result<Unit>
    
    // Dashboard Data
    suspend fun getWorkerDashboardData(workerId: String): Result<WorkerDashboardData>
    
    // Verification and Documents
    suspend fun submitVerificationDocuments(
        workerId: String,
        idProofUrl: String,
        additionalDocuments: List<String>
    ): Result<Unit>
    
    // Feedback and Communication
    suspend fun submitFeedback(
        workerId: String,
        feedback: String,
        category: String,
        rating: Int?
    ): Result<Unit>
    
    // Notification Management
    suspend fun getNotifications(workerId: String): Result<List<WorkerNotification>>
    suspend fun markNotificationAsRead(notificationId: String): Result<Unit>
    suspend fun sendNotificationToWorker(
        workerId: String,
        title: String,
        message: String,
        type: String
    ): Result<Unit>
    
    // Emergency Contacts
    suspend fun getEmergencyContacts(workerId: String): Result<List<EmergencyContactEntity>>
    suspend fun addEmergencyContact(contact: EmergencyContactEntity): Result<Unit>
    suspend fun updateEmergencyContact(contact: EmergencyContactEntity): Result<Unit>
    suspend fun removeEmergencyContact(contactId: String): Result<Unit>
    
    // Work Schedule Management
    suspend fun updateWorkingHours(workerId: String, workingHours: WorkingHours): Result<Unit>
    suspend fun getWorkSchedule(workerId: String, weekStartDate: Long): Result<List<WorkerAvailabilityEntity>>
    
    // Skill and Specialization Management
    suspend fun updateWorkerSpecializations(workerId: String, specializations: List<WorkerSpecialization>): Result<Unit>
    suspend fun getWorkersBySpecialization(specialization: WorkerSpecialization, societyId: String): Result<List<WorkerEntity>>
    
    // Real-time Updates
    fun getWorkerStatusUpdates(workerId: String): Flow<WorkerStatusUpdate>
    fun getTaskUpdates(workerId: String): Flow<TaskUpdateNotification>
}

/**
 * Search filters for finding workers
 */
data class WorkerSearchFilters(
    val specializations: List<WorkerSpecialization> = emptyList(),
    val minRating: Float? = null,
    val isOnDutyOnly: Boolean = false,
    val isAvailableOnly: Boolean = false,
    val maxDistance: Double? = null, // in kilometers
    val societyId: String? = null,
    val sortBy: WorkerSortBy = WorkerSortBy.RATING_DESC
)

enum class WorkerSortBy(val displayName: String) {
    RATING_DESC("Highest Rated"),
    RATING_ASC("Lowest Rated"),
    DISTANCE_ASC("Nearest First"),
    EXPERIENCE_DESC("Most Experienced"),
    AVAILABILITY_DESC("Most Available"),
    TASKS_COMPLETED_DESC("Most Tasks Completed")
}

/**
 * Worker notification entity
 */
data class WorkerNotification(
    val id: String,
    val workerId: String,
    val title: String,
    val message: String,
    val type: NotificationType,
    val isRead: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val actionUrl: String? = null,
    val metadata: Map<String, Any> = emptyMap()
)

enum class NotificationType(val displayName: String) {
    TASK_ASSIGNED("Task Assigned"),
    TASK_UPDATED("Task Updated"),
    TASK_CANCELLED("Task Cancelled"),
    PAYMENT_RECEIVED("Payment Received"),
    RATING_RECEIVED("Rating Received"),
    EMERGENCY_ALERT("Emergency Alert"),
    SYSTEM_UPDATE("System Update"),
    TRAINING_REMINDER("Training Reminder"),
    SCHEDULE_CHANGE("Schedule Change")
}

/**
 * Real-time worker status update
 */
data class WorkerStatusUpdate(
    val workerId: String,
    val isOnDuty: Boolean,
    val isAvailable: Boolean,
    val currentTaskId: String? = null,
    val location: Pair<Double, Double>? = null,
    val lastActiveAt: Long,
    val status: WorkerCurrentStatus
)

enum class WorkerCurrentStatus(val displayName: String) {
    OFFLINE("Offline"),
    AVAILABLE("Available"),
    BUSY("Busy"),
    ON_TASK("On Task"),
    ON_BREAK("On Break"),
    EMERGENCY("Emergency")
}

/**
 * Task update notification
 */
data class TaskUpdateNotification(
    val taskId: String,
    val assignmentId: String,
    val updateType: TaskUpdateType,
    val message: String,
    val timestamp: Long = System.currentTimeMillis(),
    val metadata: Map<String, Any> = emptyMap()
)

enum class TaskUpdateType(val displayName: String) {
    ASSIGNED("Task Assigned"),
    STARTED("Task Started"),
    PROGRESS_UPDATE("Progress Updated"),
    COMPLETED("Task Completed"),
    CANCELLED("Task Cancelled"),
    DEADLINE_EXTENDED("Deadline Extended"),
    PRIORITY_CHANGED("Priority Changed"),
    NOTES_ADDED("Notes Added")
}