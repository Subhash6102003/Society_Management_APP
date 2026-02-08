package com.societyapp.features.payment.presentation

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.societyapp.features.payment.domain.entity.*
import com.societyapp.features.payment.domain.usecase.*
import com.societyapp.features.payment.domain.repository.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PaymentViewModel @Inject constructor(
    private val getUserPaymentsUseCase: GetUserPaymentsUseCase,
    private val getPendingPaymentsUseCase: GetPendingPaymentsUseCase,
    private val getOverduePaymentsUseCase: GetOverduePaymentsUseCase,
    private val initiatePaymentUseCase: InitiatePaymentUseCase,
    private val verifyPaymentUseCase: VerifyPaymentUseCase,
    private val getUserBillsUseCase: GetUserBillsUseCase,
    private val generateReceiptUseCase: GenerateReceiptUseCase,
    private val getAutoPayUseCase: GetAutoPayUseCase,
    private val setupAutoPayUseCase: SetupAutoPayUseCase,
    private val getAvailablePaymentMethodsUseCase: GetAvailablePaymentMethodsUseCase,
    private val createPaymentSessionUseCase: CreatePaymentSessionUseCase,
    private val downloadReceiptUseCase: DownloadReceiptUseCase,
    private val emailReceiptUseCase: EmailReceiptUseCase
) : ViewModel() {

    private val _uiState = mutableStateOf(PaymentUiState())
    val uiState: State<PaymentUiState> = _uiState

    private val _allPayments = MutableStateFlow<List<PaymentEntity>>(emptyList())
    val allPayments = _allPayments.asStateFlow()

    private val _pendingPayments = MutableStateFlow<List<PaymentEntity>>(emptyList())
    val pendingPayments = _pendingPayments.asStateFlow()

    private val _overduePayments = MutableStateFlow<List<PaymentEntity>>(emptyList())
    val overduePayments = _overduePayments.asStateFlow()

    private val _bills = MutableStateFlow<List<MonthlyBillEntity>>(emptyList())
    val bills = _bills.asStateFlow()

    private val _autoPay = MutableStateFlow<AutoPayEntity?>(null)
    val autoPay = _autoPay.asStateFlow()

    private val _currentPaymentSession = mutableStateOf<PaymentSession?>(null)
    val currentPaymentSession: State<PaymentSession?> = _currentPaymentSession

    fun loadUserPayments(userId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            
            try {
                // Load all payments
                getUserPaymentsUseCase(userId).collect { payments ->
                    _allPayments.value = payments
                }

                // Load pending payments
                getPendingPaymentsUseCase(userId).onSuccess { pending ->
                    _pendingPayments.value = pending
                }.onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        error = error.message ?: "Failed to load pending payments"
                    )
                }

                // Load overdue payments
                getOverduePaymentsUseCase(userId).onSuccess { overdue ->
                    _overduePayments.value = overdue
                }.onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        error = error.message ?: "Failed to load overdue payments"
                    )
                }

                // Load bills
                getUserBillsUseCase(userId).collect { userBills ->
                    _bills.value = userBills
                }

                // Load auto-pay configuration
                getAutoPayUseCase(userId).onSuccess { autoPayConfig ->
                    _autoPay.value = autoPayConfig
                }.onFailure { error ->
                    // Auto-pay might not be set up, which is fine
                }

                _uiState.value = _uiState.value.copy(isLoading = false)
                
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load payment data"
                )
            }
        }
    }

    fun initiatePayment(paymentId: String, paymentMethod: PaymentMethod) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isProcessingPayment = true)
            
            initiatePaymentUseCase(paymentId, paymentMethod)
                .onSuccess { result ->
                    _uiState.value = _uiState.value.copy(
                        isProcessingPayment = false,
                        paymentResult = result
                    )
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        isProcessingPayment = false,
                        error = error.message ?: "Payment initiation failed"
                    )
                }
        }
    }

    fun verifyPayment(transactionId: String) {
        viewModelScope.launch {
            verifyPaymentUseCase(transactionId)
                .onSuccess { verificationResult ->
                    _uiState.value = _uiState.value.copy(
                        paymentVerificationResult = verificationResult
                    )
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        error = error.message ?: "Payment verification failed"
                    )
                }
        }
    }

    fun createPaymentSession(payment: PaymentEntity, customerInfo: PaymentCustomerInfo) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isCreatingSession = true)
            
            val sessionRequest = PaymentSessionRequest(
                paymentId = payment.id,
                amount = payment.finalAmount,
                description = payment.description,
                customerInfo = customerInfo
            )
            
            createPaymentSessionUseCase(sessionRequest)
                .onSuccess { session ->
                    _currentPaymentSession.value = session
                    _uiState.value = _uiState.value.copy(
                        isCreatingSession = false
                    )
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        isCreatingSession = false,
                        error = error.message ?: "Failed to create payment session"
                    )
                }
        }
    }

    fun getAvailablePaymentMethods(amount: Double) {
        viewModelScope.launch {
            getAvailablePaymentMethodsUseCase(amount)
                .onSuccess { methods ->
                    _uiState.value = _uiState.value.copy(
                        availablePaymentMethods = methods
                    )
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        error = error.message ?: "Failed to load payment methods"
                    )
                }
        }
    }

    fun downloadReceipt(receiptId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isDownloading = true)
            
            downloadReceiptUseCase(receiptId)
                .onSuccess { receiptData ->
                    _uiState.value = _uiState.value.copy(
                        isDownloading = false,
                        downloadedReceipt = receiptData
                    )
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        isDownloading = false,
                        error = error.message ?: "Failed to download receipt"
                    )
                }
        }
    }

    fun emailReceipt(receiptId: String, emailAddress: String) {
        viewModelScope.launch {
            emailReceiptUseCase(receiptId, emailAddress)
                .onSuccess {
                    _uiState.value = _uiState.value.copy(
                        message = "Receipt sent to $emailAddress"
                    )
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        error = error.message ?: "Failed to send receipt"
                    )
                }
        }
    }

    fun setupAutoPay(autoPay: AutoPayEntity) {
        viewModelScope.launch {
            setupAutoPayUseCase(autoPay)
                .onSuccess { autoPayId ->
                    _autoPay.value = autoPay.copy(id = autoPayId)
                    _uiState.value = _uiState.value.copy(
                        message = "Auto-pay setup successfully"
                    )
                }
                .onFailure { error ->
                    _uiState.value = _uiState.value.copy(
                        error = error.message ?: "Failed to setup auto-pay"
                    )
                }
        }
    }

    fun selectPayment(payment: PaymentEntity) {
        _uiState.value = _uiState.value.copy(selectedPayment = payment)
    }

    fun clearSelection() {
        _uiState.value = _uiState.value.copy(selectedPayment = null)
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    fun clearMessage() {
        _uiState.value = _uiState.value.copy(message = null)
    }

    fun setPaymentFilter(filter: PaymentFilter) {
        _uiState.value = _uiState.value.copy(paymentFilter = filter)
    }

    fun setSortOption(sortOption: PaymentSortOption) {
        _uiState.value = _uiState.value.copy(sortOption = sortOption)
    }

    // Computed properties
    val filteredPayments = combine(
        allPayments,
        snapshotFlow { _uiState.value.paymentFilter },
        snapshotFlow { _uiState.value.sortOption }
    ) { payments, filter, sortOption ->
        val filtered = when (filter) {
            PaymentFilter.ALL -> payments
            PaymentFilter.PENDING -> payments.filter { it.status == PaymentStatus.PENDING }
            PaymentFilter.COMPLETED -> payments.filter { it.status == PaymentStatus.COMPLETED }
            PaymentFilter.FAILED -> payments.filter { it.status == PaymentStatus.FAILED }
            PaymentFilter.OVERDUE -> payments.filter { it.status == PaymentStatus.OVERDUE }
        }

        when (sortOption) {
            PaymentSortOption.DATE_DESC -> filtered.sortedByDescending { it.createdAt }
            PaymentSortOption.DATE_ASC -> filtered.sortedBy { it.createdAt }
            PaymentSortOption.AMOUNT_DESC -> filtered.sortedByDescending { it.amount }
            PaymentSortOption.AMOUNT_ASC -> filtered.sortedBy { it.amount }
            PaymentSortOption.STATUS -> filtered.sortedBy { it.status }
            PaymentSortOption.TYPE -> filtered.sortedBy { it.paymentType }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val paymentSummary = allPayments.map { payments ->
        PaymentSummary(
            totalAmount = payments.sumOf { it.amount },
            pendingAmount = payments.filter { it.status == PaymentStatus.PENDING }.sumOf { it.amount },
            completedAmount = payments.filter { it.status == PaymentStatus.COMPLETED }.sumOf { it.amount },
            overdueAmount = payments.filter { it.status == PaymentStatus.OVERDUE }.sumOf { it.amount },
            totalCount = payments.size,
            pendingCount = payments.count { it.status == PaymentStatus.PENDING },
            completedCount = payments.count { it.status == PaymentStatus.COMPLETED },
            overdueCount = payments.count { it.status == PaymentStatus.OVERDUE }
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = PaymentSummary()
    )
}

/**
 * UI State for Payment feature
 */
data class PaymentUiState(
    val isLoading: Boolean = false,
    val isProcessingPayment: Boolean = false,
    val isCreatingSession: Boolean = false,
    val isDownloading: Boolean = false,
    val error: String? = null,
    val message: String? = null,
    val selectedPayment: PaymentEntity? = null,
    val paymentResult: PaymentProcessResult? = null,
    val paymentVerificationResult: PaymentVerificationResult? = null,
    val availablePaymentMethods: List<PaymentMethodInfo> = emptyList(),
    val downloadedReceipt: ByteArray? = null,
    val paymentFilter: PaymentFilter = PaymentFilter.ALL,
    val sortOption: PaymentSortOption = PaymentSortOption.DATE_DESC
)

/**
 * Payment filter options
 */
enum class PaymentFilter(val displayName: String) {
    ALL("All Payments"),
    PENDING("Pending"),
    COMPLETED("Completed"),
    FAILED("Failed"),
    OVERDUE("Overdue")
}

/**
 * Payment sort options
 */
enum class PaymentSortOption(val displayName: String) {
    DATE_DESC("Latest First"),
    DATE_ASC("Oldest First"),
    AMOUNT_DESC("Amount: High to Low"),
    AMOUNT_ASC("Amount: Low to High"),
    STATUS("Status"),
    TYPE("Type")
}

/**
 * Payment summary for dashboard
 */
data class PaymentSummary(
    val totalAmount: Double = 0.0,
    val pendingAmount: Double = 0.0,
    val completedAmount: Double = 0.0,
    val overdueAmount: Double = 0.0,
    val totalCount: Int = 0,
    val pendingCount: Int = 0,
    val completedCount: Int = 0,
    val overdueCount: Int = 0
)