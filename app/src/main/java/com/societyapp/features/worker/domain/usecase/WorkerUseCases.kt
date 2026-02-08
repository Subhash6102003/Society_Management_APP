package com.societyapp.features.worker.domain.usecase

import com.societyapp.features.worker.domain.entity.*
import com.societyapp.features.worker.domain.repository.WorkerRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use case for getting worker profile
 */
class GetWorkerProfileUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(workerId: String): Result<WorkerEntity> {
        return workerRepository.getWorkerById(workerId)
    }
}

/**
 * Use case for updating worker duty status
 */
class UpdateWorkerDutyStatusUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(workerId: String, isOnDuty: Boolean): Result<Unit> {
        return workerRepository.updateDutyStatus(workerId, isOnDuty)
    }
}

/**
 * Use case for getting assigned tasks
 */
class GetAssignedTasksUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    fun invoke(workerId: String): Flow<List<TaskAssignmentEntity>> {
        return workerRepository.getAssignedTasks(workerId)
    }
}

/**
 * Use case for accepting a task assignment
 */
class AcceptTaskAssignmentUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(assignmentId: String): Result<Unit> {
        return workerRepository.acceptTaskAssignment(assignmentId)
    }
}

/**
 * Use case for rejecting a task assignment
 */
class RejectTaskAssignmentUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(assignmentId: String, reason: String): Result<Unit> {
        return workerRepository.rejectTaskAssignment(assignmentId, reason)
    }
}

/**
 * Use case for starting a task
 */
class StartTaskUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(assignmentId: String): Result<Unit> {
        return workerRepository.startTask(assignmentId)
    }
}

/**
 * Use case for pausing a task
 */
class PauseTaskUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(assignmentId: String, reason: String): Result<Unit> {
        return workerRepository.pauseTask(assignmentId, reason)
    }
}

/**
 * Use case for resuming a task
 */
class ResumeTaskUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(assignmentId: String): Result<Unit> {
        return workerRepository.resumeTask(assignmentId)
    }
}

/**
 * Use case for completing a task
 */
class CompleteTaskUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(
        assignmentId: String, 
        completionNotes: String,
        imageUrls: List<String> = emptyList()
    ): Result<Unit> {
        return workerRepository.completeTask(assignmentId, completionNotes, imageUrls)
    }
}

/**
 * Use case for updating worker availability
 */
class UpdateWorkerAvailabilityUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(availability: WorkerAvailabilityEntity): Result<Unit> {
        return workerRepository.updateAvailability(availability)
    }
}

/**
 * Use case for getting worker performance metrics
 */
class GetWorkerPerformanceUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(
        workerId: String, 
        period: PerformancePeriod,
        startDate: Long,
        endDate: Long
    ): Result<WorkerPerformanceEntity> {
        return workerRepository.getPerformanceMetrics(workerId, period, startDate, endDate)
    }
}

/**
 * Use case for getting worker earnings
 */
class GetWorkerEarningsUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    fun invoke(workerId: String, fromDate: Long, toDate: Long): Flow<List<WorkerEarningsEntity>> {
        return workerRepository.getEarnings(workerId, fromDate, toDate)
    }
}

/**
 * Use case for getting worker ratings
 */
class GetWorkerRatingsUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    fun invoke(workerId: String): Flow<List<WorkerRatingEntity>> {
        return workerRepository.getRatings(workerId)
    }
}

/**
 * Use case for updating worker profile
 */
class UpdateWorkerProfileUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(worker: WorkerEntity): Result<Unit> {
        return workerRepository.updateWorkerProfile(worker)
    }
}

/**
 * Use case for uploading task progress images
 */
class UploadTaskImageUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(
        taskId: String,
        imageData: ByteArray,
        description: String? = null
    ): Result<String> {
        return workerRepository.uploadTaskImage(taskId, imageData, description)
    }
}

/**
 * Use case for getting task history
 */
class GetTaskHistoryUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    fun invoke(workerId: String, limit: Int = 50): Flow<List<TaskAssignmentEntity>> {
        return workerRepository.getTaskHistory(workerId, limit)
    }
}

/**
 * Use case for getting worker certificates and training
 */
class GetWorkerTrainingUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    fun invoke(workerId: String): Flow<List<WorkerTrainingEntity>> {
        return workerRepository.getWorkerTraining(workerId)
    }
}

/**
 * Use case for marking worker as available/unavailable
 */
class ToggleWorkerAvailabilityUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(workerId: String, isAvailable: Boolean): Result<Unit> {
        return workerRepository.toggleAvailability(workerId, isAvailable)
    }
}

/**
 * Use case for getting nearby workers (for admin/guard use)
 */
class GetNearbyWorkersUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(
        specialization: WorkerSpecialization,
        societyId: String,
        isOnDutyOnly: Boolean = true
    ): Result<List<WorkerEntity>> {
        return workerRepository.getNearbyWorkers(specialization, societyId, isOnDutyOnly)
    }
}

/**
 * Use case for worker check-in/check-out
 */
class WorkerCheckInOutUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(
        workerId: String,
        isCheckIn: Boolean,
        location: Pair<Double, Double>? = null,
        notes: String? = null
    ): Result<Unit> {
        return workerRepository.recordCheckInOut(workerId, isCheckIn, location, notes)
    }
}

/**
 * Use case for emergency assistance
 */
class RequestEmergencyAssistanceUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(
        workerId: String,
        emergencyType: String,
        description: String,
        location: Pair<Double, Double>? = null
    ): Result<Unit> {
        return workerRepository.requestEmergencyAssistance(workerId, emergencyType, description, location)
    }
}

/**
 * Use case for updating task progress
 */
class UpdateTaskProgressUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(
        assignmentId: String,
        progressPercentage: Int,
        notes: String? = null,
        imageUrls: List<String> = emptyList()
    ): Result<Unit> {
        return workerRepository.updateTaskProgress(assignmentId, progressPercentage, notes, imageUrls)
    }
}

/**
 * Use case for getting worker dashboard data
 */
class GetWorkerDashboardDataUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(workerId: String): Result<WorkerDashboardData> {
        return workerRepository.getWorkerDashboardData(workerId)
    }
}

/**
 * Data class for worker dashboard
 */
data class WorkerDashboardData(
    val worker: WorkerEntity,
    val todayTasks: List<TaskAssignmentEntity>,
    val activeTasks: List<TaskAssignmentEntity>,
    val completedTasksCount: Int,
    val averageRating: Float,
    val monthlyEarnings: Double,
    val pendingPayments: Double,
    val upcomingTasks: List<TaskAssignmentEntity>,
    val recentRatings: List<WorkerRatingEntity>
)

/**
 * Use case for worker authentication and verification
 */
class VerifyWorkerIdentityUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(
        workerId: String,
        idProofUrl: String,
        additionalDocuments: List<String> = emptyList()
    ): Result<Unit> {
        return workerRepository.submitVerificationDocuments(workerId, idProofUrl, additionalDocuments)
    }
}

/**
 * Use case for worker feedback and suggestions
 */
class SubmitWorkerFeedbackUseCase @Inject constructor(
    private val workerRepository: WorkerRepository
) {
    suspend operator fun invoke(
        workerId: String,
        feedback: String,
        category: String,
        rating: Int? = null
    ): Result<Unit> {
        return workerRepository.submitFeedback(workerId, feedback, category, rating)
    }
}