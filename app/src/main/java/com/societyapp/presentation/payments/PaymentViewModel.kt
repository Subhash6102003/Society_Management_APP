package com.societyapp.presentation.payments

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.societyapp.data.models.Payment
import com.societyapp.data.models.PaymentStatus
import com.societyapp.data.repository.PaymentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PaymentViewModel @Inject constructor(
    private val paymentRepository: PaymentRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(PaymentUiState())
    val uiState: StateFlow<PaymentUiState> = _uiState.asStateFlow()
    
    private val _pendingPayments = MutableStateFlow<List<Payment>>(emptyList())
    val pendingPayments: StateFlow<List<Payment>> = _pendingPayments.asStateFlow()
    
    private val _allPayments = MutableStateFlow<List<Payment>>(emptyList())
    val allPayments: StateFlow<List<Payment>> = _allPayments.asStateFlow()
    
    var selectedPayment by mutableStateOf<Payment?>(null)
        private set
    
    fun loadPayments(userId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            try {
                // Load pending payments
                paymentRepository.getPendingPayments(userId).collect { payments ->
                    _pendingPayments.value = payments
                }
                
                // Load all payments
                paymentRepository.getAllPayments(userId).collect { payments ->
                    _allPayments.value = payments
                }
                
                _uiState.value = _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load payments"
                )
            }
        }
    }
    
    fun selectPayment(payment: Payment) {
        selectedPayment = payment
        _uiState.value = _uiState.value.copy(showPaymentDialog = true)
    }
    
    fun dismissPaymentDialog() {
        selectedPayment = null
        _uiState.value = _uiState.value.copy(showPaymentDialog = false)
    }
    
    fun initiatePayment(payment: Payment) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isProcessingPayment = true)
            
            try {
                // In a real app, you would:
                // 1. Create Razorpay order
                // 2. Launch Razorpay checkout
                // 3. Handle payment result
                
                // For demo purposes, simulate payment initiation
                _uiState.value = _uiState.value.copy(
                    isProcessingPayment = false,
                    showRazorpayCheckout = true,
                    paymentOrderId = "order_${System.currentTimeMillis()}"
                )
                
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isProcessingPayment = false,
                    error = e.message ?: "Failed to initiate payment"
                )
            }
        }
    }
    
    fun handlePaymentSuccess(
        paymentId: String,
        razorpayPaymentId: String,
        razorpayOrderId: String,
        razorpaySignature: String
    ) {
        viewModelScope.launch {
            try {
                val result = paymentRepository.processRazorpayPayment(
                    paymentId = paymentId,
                    razorpayPaymentId = razorpayPaymentId,
                    razorpayOrderId = razorpayOrderId,
                    razorpaySignature = razorpaySignature
                )
                
                result.fold(
                    onSuccess = {
                        _uiState.value = _uiState.value.copy(
                            showRazorpayCheckout = false,
                            showPaymentSuccessDialog = true,
                            successMessage = "Payment successful!"
                        )
                        dismissPaymentDialog()
                    },
                    onFailure = { error ->
                        _uiState.value = _uiState.value.copy(
                            showRazorpayCheckout = false,
                            error = error.message ?: "Payment verification failed"
                        )
                    }
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    showRazorpayCheckout = false,
                    error = e.message ?: "Payment processing failed"
                )
            }
        }
    }
    
    fun handlePaymentFailure(error: String) {
        _uiState.value = _uiState.value.copy(
            showRazorpayCheckout = false,
            error = "Payment failed: $error"
        )
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
    
    fun clearSuccessMessage() {
        _uiState.value = _uiState.value.copy(
            successMessage = null,
            showPaymentSuccessDialog = false
        )
    }
    
    fun syncPayments(userId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isSyncing = true)
            
            try {
                val result = paymentRepository.syncPayments(userId)
                result.fold(
                    onSuccess = { payments ->
                        _uiState.value = _uiState.value.copy(
                            isSyncing = false,
                            successMessage = "Payments synced successfully"
                        )
                        // Refresh local data
                        loadPayments(userId)
                    },
                    onFailure = { error ->
                        _uiState.value = _uiState.value.copy(
                            isSyncing = false,
                            error = error.message ?: "Failed to sync payments"
                        )
                    }
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isSyncing = false,
                    error = e.message ?: "Sync failed"
                )
            }
        }
    }
    
    fun getPaymentsByType(type: String): List<Payment> {
        return _allPayments.value.filter { it.paymentType.name.equals(type, ignoreCase = true) }
    }
    
    fun getOverduePayments(): List<Payment> {
        val currentTime = System.currentTimeMillis()
        return _pendingPayments.value.filter { 
            it.dueDate < currentTime && it.status == PaymentStatus.PENDING
        }
    }
    
    fun getTotalPendingAmount(): Double {
        return _pendingPayments.value.sumOf { it.amount }
    }
}

data class PaymentUiState(
    val isLoading: Boolean = false,
    val isProcessingPayment: Boolean = false,
    val isSyncing: Boolean = false,
    val error: String? = null,
    val successMessage: String? = null,
    val showPaymentDialog: Boolean = false,
    val showRazorpayCheckout: Boolean = false,
    val showPaymentSuccessDialog: Boolean = false,
    val paymentOrderId: String? = null
)