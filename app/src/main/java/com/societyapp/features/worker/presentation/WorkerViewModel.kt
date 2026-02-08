package com.societyapp.features.worker.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WorkerViewModel @Inject constructor(
    // private val workerRepository: WorkerRepository,
    // private val taskRepository: TaskRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(WorkerUiState())
    val uiState: StateFlow<WorkerUiState> = _uiState.asStateFlow()
    
    private val _assignedTasks = MutableStateFlow<List<ServiceTaskEntity>>(emptyList())
    val assignedTasks: StateFlow<List<ServiceTaskEntity>> = _assignedTasks.asStateFlow()
    
    private val _completedTasks = MutableStateFlow<List<ServiceTaskEntity>>(emptyList())
    val completedTasks: StateFlow<List<ServiceTaskEntity>> = _completedTasks.asStateFlow()
    
    var selectedTask by mutableStateOf<ServiceTaskEntity?>(null)
        private set
    
    var isOnDuty by mutableStateOf(true)
        private set
    
    init {
        loadWorkerTasks()
    }
    
    fun loadWorkerTasks() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            try {
                // TODO: Implement with actual repository
                // Load assigned tasks
                _assignedTasks.value = getSampleAssignedTasks()
                
                // Load completed tasks  
                _completedTasks.value = getSampleCompletedTasks()
                
                _uiState.value = _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load tasks"
                )
            }
        }
    }
    
    fun toggleDutyStatus() {
        viewModelScope.launch {
            try {
                isOnDuty = !isOnDuty
                _uiState.value = _uiState.value.copy(
                    successMessage = if (isOnDuty) "You are now on duty" else "You are now off duty"
                )
                
                // TODO: Update duty status in repository
                // workerRepository.updateDutyStatus(userId, isOnDuty)
                
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Failed to update duty status"
                )
            }
        }
    }
    
    fun startTask(taskId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            try {
                // TODO: Implement with actual repository
                // val result = taskRepository.startTask(taskId)
                
                // Update task status locally
                val updatedTasks = _assignedTasks.value.map { task ->
                    if (task.id == taskId) {
                        task.copy(status = TaskStatus.IN_PROGRESS)
                    } else task
                }
                _assignedTasks.value = updatedTasks
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    successMessage = "Task started successfully"
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to start task"
                )
            }
        }
    }
    
    fun completeTask(taskId: String, notes: String? = null) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            try {
                // TODO: Implement with actual repository
                // val result = taskRepository.completeTask(taskId, notes)
                
                // Move task from assigned to completed
                val taskToComplete = _assignedTasks.value.find { it.id == taskId }
                if (taskToComplete != null) {
                    val completedTask = taskToComplete.copy(
                        status = TaskStatus.COMPLETED,
                        completedAt = System.currentTimeMillis(),
                        workerNotes = notes
                    )
                    
                    _assignedTasks.value = _assignedTasks.value.filter { it.id != taskId }
                    _completedTasks.value = _completedTasks.value + completedTask
                }
                
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    successMessage = "Task completed successfully"
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to complete task"
                )
            }
        }
    }
    
    fun selectTask(task: ServiceTaskEntity) {
        selectedTask = task
    }
    
    fun clearSelectedTask() {
        selectedTask = null
    }
    
    fun updateTaskProgress(taskId: String, progressNotes: String) {
        viewModelScope.launch {
            try {
                // TODO: Implement with actual repository
                // taskRepository.updateTaskProgress(taskId, progressNotes)
                
                val updatedTasks = _assignedTasks.value.map { task ->
                    if (task.id == taskId) {
                        task.copy(progressNotes = progressNotes)
                    } else task
                }
                _assignedTasks.value = updatedTasks
                
                _uiState.value = _uiState.value.copy(
                    successMessage = "Progress updated"
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Failed to update progress"
                )
            }
        }
    }
    
    fun uploadTaskImage(taskId: String, imageUri: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isUploading = true)
            
            try {
                // TODO: Implement image upload
                // val imageUrl = fileRepository.uploadTaskImage(taskId, imageUri)
                
                val imageUrl = "https://example.com/task-image.jpg" // Placeholder
                
                val updatedTasks = _assignedTasks.value.map { task ->
                    if (task.id == taskId) {
                        task.copy(attachmentUrls = task.attachmentUrls + imageUrl)
                    } else task
                }
                _assignedTasks.value = updatedTasks
                
                _uiState.value = _uiState.value.copy(
                    isUploading = false,
                    successMessage = "Image uploaded successfully"
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isUploading = false,
                    error = e.message ?: "Failed to upload image"
                )
            }
        }
    }
    
    fun getTodayStats(): WorkerStats {
        val today = System.currentTimeMillis()
        val todayTasks = _assignedTasks.value.filter { 
            // Simple check - in real app, compare dates properly
            true 
        }
        
        val completedToday = _completedTasks.value.filter {
            // Simple check - in real app, compare dates properly  
            true
        }
        
        return WorkerStats(
            tasksAssigned = todayTasks.size,
            tasksCompleted = completedToday.size,
            averageRating = 4.5f,
            totalEarnings = 1500.0
        )
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
    
    fun clearSuccessMessage() {
        _uiState.value = _uiState.value.copy(successMessage = null)
    }
    
    // Sample data - replace with actual repository calls
    private fun getSampleAssignedTasks() = listOf(
        ServiceTaskEntity(
            id = "1",
            title = "Fix Kitchen Tap Leak",
            description = "Kitchen tap is leaking continuously. Need immediate attention.",
            category = TaskCategory.PLUMBING,
            priority = TaskPriority.HIGH,
            status = TaskStatus.ASSIGNED,
            requestedBy = "John Doe",
            flatNumber = "A-501",
            contactPhone = "+91 98765 43210",
            scheduledDate = System.currentTimeMillis(),
            createdAt = System.currentTimeMillis(),
            estimatedDuration = 60 // minutes
        ),
        ServiceTaskEntity(
            id = "2",
            title = "Electrical Socket Repair", 
            description = "Bedroom electrical socket not working. No power output.",
            category = TaskCategory.ELECTRICAL,
            priority = TaskPriority.MEDIUM,
            status = TaskStatus.ASSIGNED,
            requestedBy = "Jane Smith",
            flatNumber = "B-203",
            contactPhone = "+91 87654 32109",
            scheduledDate = System.currentTimeMillis(),
            createdAt = System.currentTimeMillis(),
            estimatedDuration = 90
        )
    )
    
    private fun getSampleCompletedTasks() = listOf(
        ServiceTaskEntity(
            id = "c1",
            title = "Bathroom Cleaning",
            description = "Deep cleaning of master bathroom",
            category = TaskCategory.CLEANING,
            priority = TaskPriority.LOW,
            status = TaskStatus.COMPLETED,
            requestedBy = "Mike Johnson",
            flatNumber = "A-301", 
            contactPhone = "+91 76543 21098",
            scheduledDate = System.currentTimeMillis() - 86400000, // Yesterday
            createdAt = System.currentTimeMillis() - 86400000,
            completedAt = System.currentTimeMillis() - 82800000, // 1 hour later
            estimatedDuration = 120,
            actualDuration = 90,
            rating = 5.0f,
            feedback = "Excellent work! Very thorough cleaning."
        )
    )
}

data class WorkerUiState(
    val isLoading: Boolean = false,
    val isUploading: Boolean = false,
    val error: String? = null,
    val successMessage: String? = null
)

data class WorkerStats(
    val tasksAssigned: Int,
    val tasksCompleted: Int, 
    val averageRating: Float,
    val totalEarnings: Double
)

// Domain entities for worker features
data class ServiceTaskEntity(
    val id: String,
    val title: String,
    val description: String,
    val category: TaskCategory,
    val priority: TaskPriority,
    val status: TaskStatus,
    val requestedBy: String,
    val flatNumber: String,
    val contactPhone: String,
    val scheduledDate: Long,
    val createdAt: Long,
    val assignedAt: Long? = null,
    val startedAt: Long? = null,
    val completedAt: Long? = null,
    val estimatedDuration: Int, // in minutes
    val actualDuration: Int? = null,
    val attachmentUrls: List<String> = emptyList(),
    val progressNotes: String? = null,
    val workerNotes: String? = null,
    val rating: Float? = null,
    val feedback: String? = null
)

enum class TaskCategory(val displayName: String) {
    PLUMBING("Plumbing"),
    ELECTRICAL("Electrical"),
    CLEANING("Cleaning"),
    CARPENTRY("Carpentry"),
    PAINTING("Painting"),
    HVAC("HVAC"),
    GARDENING("Gardening"),
    PEST_CONTROL("Pest Control"),
    OTHER("Other")
}

enum class TaskPriority(val displayName: String) {
    LOW("Low"),
    MEDIUM("Medium"),
    HIGH("High"),
    EMERGENCY("Emergency")
}

enum class TaskStatus(val displayName: String) {
    PENDING("Pending"),
    ASSIGNED("Assigned"),
    IN_PROGRESS("In Progress"),
    COMPLETED("Completed"),
    CANCELLED("Cancelled"),
    ON_HOLD("On Hold")
}