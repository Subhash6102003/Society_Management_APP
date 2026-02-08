package com.societyapp.features.payment.domain.repository

import com.societyapp.features.payment.domain.entity.*
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for payment operations
 */
interface PaymentRepository {
    
    // Payment Operations
    suspend fun createPayment(payment: PaymentEntity): Result<String>
    suspend fun updatePayment(payment: PaymentEntity): Result<Unit>
    suspend fun getPaymentById(paymentId: String): Result<PaymentEntity>
    suspend fun deletePayment(paymentId: String): Result<Unit>
    
    // Payment Queries
    fun getUserPayments(userId: String): Flow<List<PaymentEntity>>
    fun getUserPaymentsByStatus(userId: String, status: PaymentStatus): Flow<List<PaymentEntity>>
    fun getUserPaymentsByType(userId: String, type: PaymentType): Flow<List<PaymentEntity>>
    fun getUserPaymentsInDateRange(userId: String, startDate: Long, endDate: Long): Flow<List<PaymentEntity>>
    suspend fun getUserPendingPayments(userId: String): Result<List<PaymentEntity>>
    suspend fun getUserOverduePayments(userId: String): Result<List<PaymentEntity>>
    
    // Society-wide Payment Queries
    fun getSocietyPayments(societyId: String): Flow<List<PaymentEntity>>
    fun getSocietyPaymentsByStatus(societyId: String, status: PaymentStatus): Flow<List<PaymentEntity>>
    suspend fun getSocietyPaymentStats(societyId: String, period: String): Result<PaymentStats>
    suspend fun getPaymentAnalytics(societyId: String, startDate: Long, endDate: Long): Result<PaymentAnalytics>
    
    // Bill Management
    suspend fun generateMonthlyBill(userId: String, billingPeriod: String): Result<MonthlyBillEntity>
    suspend fun getMonthlyBill(billId: String): Result<MonthlyBillEntity>
    fun getUserBills(userId: String): Flow<List<MonthlyBillEntity>>
    suspend fun updateBillStatus(billId: String, status: BillStatus): Result<Unit>
    suspend fun addBillLineItem(billId: String, lineItem: BillLineItem): Result<Unit>
    suspend fun removeBillLineItem(billId: String, lineItemId: String): Result<Unit>
    suspend fun applyDiscount(billId: String, discount: BillDiscount): Result<Unit>
    suspend fun calculateLateFees(billId: String): Result<Double>
    
    // Payment Processing
    suspend fun initiatePayment(paymentId: String, paymentMethod: PaymentMethod): Result<PaymentProcessResult>
    suspend fun verifyPayment(transactionId: String): Result<PaymentVerificationResult>
    suspend fun processRefund(paymentId: String, amount: Double, reason: String): Result<RefundResult>
    suspend fun cancelPayment(paymentId: String, reason: String): Result<Unit>
    
    // Receipt Management
    suspend fun generateReceipt(paymentId: String): Result<PaymentReceiptEntity>
    suspend fun getReceipt(receiptId: String): Result<PaymentReceiptEntity>
    fun getUserReceipts(userId: String): Flow<List<PaymentReceiptEntity>>
    suspend fun downloadReceipt(receiptId: String): Result<ByteArray>
    suspend fun emailReceipt(receiptId: String, emailAddress: String): Result<Unit>
    
    // Auto-pay Management
    suspend fun setupAutoPay(autoPay: AutoPayEntity): Result<String>
    suspend fun updateAutoPay(autoPay: AutoPayEntity): Result<Unit>
    suspend fun getAutoPay(userId: String): Result<AutoPayEntity?>
    suspend fun disableAutoPay(userId: String): Result<Unit>
    suspend fun executeAutoPay(userId: String): Result<List<PaymentResult>>
    
    // Payment Reminders
    suspend fun scheduleReminder(reminder: PaymentReminderEntity): Result<String>
    suspend fun updateReminderStatus(reminderId: String, status: ReminderStatus): Result<Unit>
    fun getUserReminders(userId: String): Flow<List<PaymentReminderEntity>>
    suspend fun cancelReminder(reminderId: String): Result<Unit>
    suspend fun sendReminder(reminderId: String): Result<Unit>
    
    // Meter Readings
    suspend fun addMeterReading(reading: MeterReading): Result<String>
    suspend fun updateMeterReading(reading: MeterReading): Result<Unit>
    suspend fun getMeterReadings(meterId: String, startDate: Long, endDate: Long): Result<List<MeterReading>>
    suspend fun getLatestMeterReading(meterId: String): Result<MeterReading?>
    
    // Payment Gateway Integration
    suspend fun getAvailablePaymentMethods(amount: Double): Result<List<PaymentMethodInfo>>
    suspend fun createPaymentSession(paymentDetails: PaymentSessionRequest): Result<PaymentSession>
    suspend fun validatePaymentGatewayResponse(response: PaymentGatewayResponse): Result<PaymentValidationResult>
    
    // Bulk Operations
    suspend fun bulkCreatePayments(payments: List<PaymentEntity>): Result<List<String>>
    suspend fun bulkUpdatePaymentStatus(paymentIds: List<String>, status: PaymentStatus): Result<Unit>
    suspend fun generateMonthlyBillsForSociety(societyId: String, billingPeriod: String): Result<List<String>>
    
    // Reports and Analytics
    suspend fun generatePaymentReport(req: PaymentReportRequest): Result<PaymentReport>
    suspend fun exportPaymentData(req: PaymentExportRequest): Result<ByteArray>
    suspend fun getDefaultersReport(societyId: String): Result<List<DefaulterInfo>>
    
    // Notification Management
    suspend fun sendPaymentNotification(userId: String, type: String, message: String): Result<Unit>
    fun getPaymentNotifications(userId: String): Flow<List<PaymentNotification>>
    suspend fun markNotificationAsRead(notificationId: String): Result<Unit>
}

/**
 * Payment statistics
 */
data class PaymentStats(
    val totalCollected: Double,
    val totalPending: Double,
    val totalOverdue: Double,
    val collectionRate: Double, // percentage
    val averagePaymentTime: Double, // days
    val popularPaymentMethod: PaymentMethod,
    val totalTransactions: Int,
    val successRate: Double, // percentage
    val monthOverMonthGrowth: Double // percentage
)

/**
 * Payment analytics
 */
data class PaymentAnalytics(
    val periodStats: PaymentStats,
    val paymentMethodDistribution: Map<PaymentMethod, Double>,
    val paymentTypeDistribution: Map<PaymentType, Double>,
    val monthlyTrends: List<MonthlyPaymentTrend>,
    val userSegments: List<UserPaymentSegment>,
    val collectionEfficiency: Double,
    val forecasts: PaymentForecast
)

data class MonthlyPaymentTrend(
    val month: String,
    val totalAmount: Double,
    val transactionCount: Int,
    val averageAmount: Double,
    val collectionRate: Double
)

data class UserPaymentSegment(
    val segment: String,
    val userCount: Int,
    val totalAmount: Double,
    val averageAmount: Double,
    val paymentBehavior: String
)

data class PaymentForecast(
    val nextMonthExpected: Double,
    val nextMonthConfidence: Double,
    val seasonalTrends: Map<String, Double>
)

/**
 * Payment processing result
 */
data class PaymentProcessResult(
    val success: Boolean,
    val transactionId: String?,
    val gatewayResponse: String?,
    val errorMessage: String?,
    val redirectUrl: String? = null,
    val qrCode: String? = null,
    val upiIntentUrl: String? = null,
    val estimatedProcessingTime: Int? = null // minutes
)

/**
 * Payment verification result
 */
data class PaymentVerificationResult(
    val isVerified: Boolean,
    val status: PaymentStatus,
    val amount: Double,
    val transactionDate: Long,
    val gatewayData: Map<String, Any> = emptyMap(),
    val failureReason: String? = null
)

/**
 * Refund result
 */
data class RefundResult(
    val success: Boolean,
    val refundId: String?,
    val refundAmount: Double,
    val estimatedCreditTime: Int?, // days
    val errorMessage: String?
)

/**
 * Payment method information
 */
data class PaymentMethodInfo(
    val method: PaymentMethod,
    val isAvailable: Boolean,
    val processingFee: Double,
    val processingFeePercentage: Double,
    val minAmount: Double? = null,
    val maxAmount: Double? = null,
    val supportedBanks: List<String> = emptyList(),
    val averageProcessingTime: String,
    val features: List<String> = emptyList()
)

/**
 * Payment session for gateway
 */
data class PaymentSession(
    val sessionId: String,
    val amount: Double,
    val currency: String = "INR",
    val expiresAt: Long,
    val redirectUrls: PaymentRedirectUrls,
    val allowedMethods: List<PaymentMethod>,
    val customerInfo: PaymentCustomerInfo,
    val metadata: Map<String, String> = emptyMap()
)

data class PaymentRedirectUrls(
    val successUrl: String,
    val failureUrl: String,
    val cancelUrl: String
)

data class PaymentCustomerInfo(
    val customerId: String,
    val name: String,
    val email: String?,
    val phone: String
)

/**
 * Payment session request
 */
data class PaymentSessionRequest(
    val paymentId: String,
    val amount: Double,
    val description: String,
    val customerInfo: PaymentCustomerInfo,
    val preferredMethods: List<PaymentMethod> = emptyList(),
    val metadata: Map<String, String> = emptyMap()
)

/**
 * Payment gateway response
 */
data class PaymentGatewayResponse(
    val gatewayTransactionId: String,
    val status: String,
    val amount: Double,
    val currency: String,
    val paymentMethod: String,
    val signature: String?,
    val timestamp: Long,
    val rawResponse: Map<String, Any> = emptyMap()
)

/**
 * Payment validation result
 */
data class PaymentValidationResult(
    val isValid: Boolean,
    val paymentStatus: PaymentStatus,
    val validationErrors: List<String> = emptyList(),
    val securityScore: Double? = null
)

/**
 * Payment result for auto-pay
 */
data class PaymentResult(
    val paymentId: String,
    val success: Boolean,
    val amount: Double,
    val errorMessage: String? = null,
    val transactionId: String? = null
)

/**
 * Payment report request
 */
data class PaymentReportRequest(
    val societyId: String? = null,
    val userId: String? = null,
    val startDate: Long,
    val endDate: Long,
    val paymentTypes: List<PaymentType> = emptyList(),
    val paymentMethods: List<PaymentMethod> = emptyList(),
    val paymentStatuses: List<PaymentStatus> = emptyList(),
    val reportType: PaymentReportType,
    val groupBy: PaymentReportGroupBy = PaymentReportGroupBy.NONE,
    val includeDetails: Boolean = true
)

enum class PaymentReportType(val displayName: String) {
    SUMMARY("Summary Report"),
    DETAILED("Detailed Report"),
    ANALYTICS("Analytics Report"),
    RECONCILIATION("Reconciliation Report"),
    TAX("Tax Report"),
    DEFAULTERS("Defaulters Report")
}

enum class PaymentReportGroupBy(val displayName: String) {
    NONE("No Grouping"),
    DATE("Group by Date"),
    PAYMENT_TYPE("Group by Payment Type"),
    PAYMENT_METHOD("Group by Payment Method"),
    USER("Group by User"),
    STATUS("Group by Status")
}

/**
 * Payment report result
 */
data class PaymentReport(
    val reportId: String,
    val type: PaymentReportType,
    val period: String,
    val summary: PaymentReportSummary,
    val data: List<PaymentReportRow>,
    val charts: List<PaymentChart>,
    val generatedAt: Long = System.currentTimeMillis(),
    val generatedBy: String
)

data class PaymentReportSummary(
    val totalAmount: Double,
    val totalTransactions: Int,
    val successfulPayments: Int,
    val failedPayments: Int,
    val pendingPayments: Int,
    val averageAmount: Double,
    val collectionEfficiency: Double
)

data class PaymentReportRow(
    val id: String,
    val date: String,
    val description: String,
    val amount: Double,
    val status: String,
    val method: String,
    val type: String,
    val user: String? = null,
    val transactionId: String? = null,
    val metadata: Map<String, String> = emptyMap()
)

data class PaymentChart(
    val title: String,
    val type: ChartType,
    val data: List<ChartDataPoint>,
    val xAxisLabel: String,
    val yAxisLabel: String
)

enum class ChartType {
    LINE, BAR, PIE, AREA
}

data class ChartDataPoint(
    val label: String,
    val value: Double,
    val metadata: Map<String, Any> = emptyMap()
)

/**
 * Payment export request
 */
data class PaymentExportRequest(
    val reportRequest: PaymentReportRequest,
    val format: ExportFormat,
    val includeCharts: Boolean = false,
    val emailTo: List<String> = emptyList()
)

enum class ExportFormat(val displayName: String, val mimeType: String, val extension: String) {
    PDF("PDF", "application/pdf", "pdf"),
    EXCEL("Excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "xlsx"),
    CSV("CSV", "text/csv", "csv"),
    JSON("JSON", "application/json", "json")
}

/**
 * Defaulter information
 */
data class DefaulterInfo(
    val userId: String,
    val userName: String,
    val unitNumber: String,
    val phone: String,
    val email: String?,
    val overdueAmount: Double,
    val oldestOverdueDate: Long,
    val overduePayments: List<PaymentEntity>,
    val lastPaymentDate: Long?,
    val notificationsSent: Int,
    val riskLevel: RiskLevel
)

enum class RiskLevel(val displayName: String) {
    LOW("Low Risk"),
    MEDIUM("Medium Risk"),
    HIGH("High Risk"),
    CRITICAL("Critical Risk")
}

/**
 * Payment notification
 */
data class PaymentNotification(
    val id: String,
    val userId: String,
    val type: PaymentNotificationType,
    val title: String,
    val message: String,
    val isRead: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val actionUrl: String? = null,
    val metadata: Map<String, Any> = emptyMap(),
    val expiresAt: Long? = null
)

enum class PaymentNotificationType(val displayName: String) {
    PAYMENT_DUE("Payment Due"),
    PAYMENT_SUCCESS("Payment Success"),
    PAYMENT_FAILED("Payment Failed"),
    REFUND_PROCESSED("Refund Processed"),
    BILL_GENERATED("Bill Generated"),
    AUTO_PAY_FAILED("Auto Payment Failed"),
    REMINDER("Payment Reminder"),
    LATE_FEE_APPLIED("Late Fee Applied")
}