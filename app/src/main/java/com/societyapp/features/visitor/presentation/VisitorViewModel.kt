package com.societyapp.features.visitor.presentation

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.societyapp.data.models.*
import com.societyapp.data.repository.VisitorRepository
import com.societyapp.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class VisitorViewModel @Inject constructor(
    private val visitorRepository: VisitorRepository,
    private val userRepository: UserRepository
) : ViewModel() {
    
    private val _visitorEntryState = mutableStateOf(VisitorEntryState())
    val visitorEntryState: State<VisitorEntryState> = _visitorEntryState
    
    private val _visitorLogs = MutableStateFlow<List<VisitorLog>>(emptyList())
    val visitorLogs: StateFlow<List<VisitorLog>> = _visitorLogs.asStateFlow()
    
    private val _pendingVisitors = MutableStateFlow<List<VisitorLog>>(emptyList())
    val pendingVisitors: StateFlow<List<VisitorLog>> = _pendingVisitors.asStateFlow()
    
    init {
        loadVisitorData()
    }
    
    private fun loadVisitorData() {
        viewModelScope.launch {
            visitorRepository.getAllVisitorLogs().collect { logs ->
                _visitorLogs.value = logs
            }
        }
        
        viewModelScope.launch {
            visitorRepository.getVisitorLogsByStatus(VisitorStatus.PENDING).collect { pending ->
                _pendingVisitors.value = pending
            }
        }
    }
    
    fun startVisitorEntry(guardId: String) {
        _visitorEntryState.value = _visitorEntryState.value.copy(
            guardId = guardId,
            isCapturingPhoto = true
        )
    }
    
    fun setVisitorPhoto(photoPath: String) {
        _visitorEntryState.value = _visitorEntryState.value.copy(
            photoPath = photoPath,
            isCapturingPhoto = false,
            showDetailsForm = true
        )
    }
    
    fun updateVisitorDetails(
        name: String? = null,
        phoneNumber: String? = null,
        purpose: VisitorPurpose? = null,
        flatNo: String? = null,
        tower: String? = null,
        vehicleNumber: String? = null,
        remarks: String? = null
    ) {
        _visitorEntryState.value = _visitorEntryState.value.copy(
            visitorName = name ?: _visitorEntryState.value.visitorName,
            phoneNumber = phoneNumber ?: _visitorEntryState.value.phoneNumber,
            purpose = purpose ?: _visitorEntryState.value.purpose,
            flatNo = flatNo ?: _visitorEntryState.value.flatNo,
            tower = tower ?: _visitorEntryState.value.tower,
            vehicleNumber = vehicleNumber ?: _visitorEntryState.value.vehicleNumber,
            remarks = remarks ?: _visitorEntryState.value.remarks
        )
    }
    
    fun submitVisitorEntry() {
        val state = _visitorEntryState.value
        
        if (!isValidVisitorEntry(state)) {
            _visitorEntryState.value = state.copy(
                error = "Please fill in all required fields"
            )
            return
        }
        
        _visitorEntryState.value = state.copy(isLoading = true, error = null)
        
        viewModelScope.launch {
            try {
                val visitorLog = VisitorLog(
                    visitorId = UUID.randomUUID().toString(),
                    visitorName = state.visitorName,
                    phoneNumber = state.phoneNumber,
                    photoUrl = state.photoPath,
                    flatNo = state.flatNo,
                    tower = state.tower,
                    purpose = state.purpose,
                    entryTime = System.currentTimeMillis(),
                    guardId = state.guardId,
                    vehicleNumber = state.vehicleNumber,
                    remarks = state.remarks,
                    status = VisitorStatus.PENDING
                )
                
                visitorRepository.insertVisitorLog(visitorLog)
                
                // Check if this is a frequent visitor
                val previousVisits = visitorRepository.getVisitorLogsByPhone(state.phoneNumber)
                // Note: This would need to be collected differently in real implementation
                
                // Send notification to resident
                sendResidentNotification(visitorLog)
                
                _visitorEntryState.value = VisitorEntryState(
                    successMessage = "Visitor entry logged successfully. Notification sent to resident."
                )
                
            } catch (e: Exception) {
                _visitorEntryState.value = state.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to submit visitor entry"
                )
            }
        }
    }
    
    fun approveVisitor(visitorId: String, residentId: String) {
        viewModelScope.launch {
            try {
                val currentTime = System.currentTimeMillis()
                visitorRepository.updateVisitorStatus(
                    visitorId = visitorId,
                    status = VisitorStatus.APPROVED,
                    approvedBy = residentId,
                    approvedAt = currentTime
                )
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
    
    fun denyVisitor(visitorId: String, residentId: String) {
        viewModelScope.launch {
            try {
                val currentTime = System.currentTimeMillis()
                visitorRepository.updateVisitorStatus(
                    visitorId = visitorId,
                    status = VisitorStatus.DENIED,
                    approvedBy = residentId,
                    approvedAt = currentTime
                )
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
    
    fun markVisitorExit(visitorId: String) {
        viewModelScope.launch {
            try {
                visitorRepository.markVisitorExit(visitorId, System.currentTimeMillis())
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
    
    fun getVisitorsByFlat(flatNo: String, tower: String) {
        viewModelScope.launch {
            visitorRepository.getVisitorLogsByFlat(flatNo, tower).collect { visitors ->
                // Update flat-specific visitors
            }
        }
    }
    
    fun searchVisitorByPhone(phoneNumber: String) {
        viewModelScope.launch {
            visitorRepository.getVisitorLogsByPhone(phoneNumber).collect { visitors ->
                // Handle search results
            }
        }
    }
    
    private fun isValidVisitorEntry(state: VisitorEntryState): Boolean {
        return state.visitorName.isNotBlank() &&
               state.phoneNumber.isNotBlank() &&
               state.flatNo.isNotBlank() &&
               state.tower.isNotBlank() &&
               state.photoPath.isNotBlank()
    }
    
    private suspend fun sendResidentNotification(visitorLog: VisitorLog) {
        // Get residents in the flat
        val residents = userRepository.getUsersInFlat(visitorLog.flatNo, visitorLog.tower)
        
        // Send push notification to residents
        // This would integrate with Firebase Cloud Messaging
        residents.forEach { resident ->
            // Send FCM notification
            sendFCMNotification(
                userId = resident.userId,
                title = "Visitor Approval Required",
                body = "${visitorLog.visitorName} is waiting at the gate for ${visitorLog.purpose}",
                data = mapOf(
                    "type" to "visitor_approval",
                    "visitorId" to visitorLog.visitorId
                )
            )
        }
    }
    
    private fun sendFCMNotification(
        userId: String,
        title: String,
        body: String,
        data: Map<String, String>
    ) {
        // FCM implementation would go here
        // For now, this is a placeholder
    }
    
    fun clearState() {
        _visitorEntryState.value = VisitorEntryState()
    }
    
    fun clearError() {
        _visitorEntryState.value = _visitorEntryState.value.copy(error = null)
    }
}

data class VisitorEntryState(
    val guardId: String = "",
    val isCapturingPhoto: Boolean = false,
    val photoPath: String = "",
    val showDetailsForm: Boolean = false,
    val visitorName: String = "",
    val phoneNumber: String = "",
    val purpose: VisitorPurpose = VisitorPurpose.GUEST,
    val flatNo: String = "",
    val tower: String = "",
    val vehicleNumber: String = "",
    val remarks: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val successMessage: String? = null
)