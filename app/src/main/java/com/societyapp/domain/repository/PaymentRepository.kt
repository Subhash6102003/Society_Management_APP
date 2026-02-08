package com.societyapp.domain.repository

import com.societyapp.domain.entity.PaymentEntity
import com.societyapp.domain.entity.PaymentStatus
import com.societyapp.domain.entity.PaymentType
import kotlinx.coroutines.flow.Flow

/**
 * Domain repository interface for payment management
 */
interface PaymentRepository {
    
    /**
     * Create a new payment
     */
    suspend fun createPayment(payment: PaymentEntity): Result<String>
    
    /**
     * Get all payments for a user
     */
    fun getPaymentsByUserId(userId: String): Flow<List<PaymentEntity>>
    
    /**
     * Get pending payments for a user
     */
    fun getPendingPaymentsByUserId(userId: String): Flow<List<PaymentEntity>>
    
    /**
     * Get payments by status
     */
    fun getPaymentsByStatus(status: PaymentStatus): Flow<List<PaymentEntity>>
    
    /**
     * Get payments by type
     */
    fun getPaymentsByType(type: PaymentType): Flow<List<PaymentEntity>>
    
    /**
     * Get overdue payments
     */
    fun getOverduePayments(): Flow<List<PaymentEntity>>
    
    /**
     * Update payment status
     */
    suspend fun updatePaymentStatus(
        paymentId: String,
        status: PaymentStatus,
        transactionId: String? = null,
        paymentMethod: String? = null
    ): Result<Unit>
    
    /**
     * Get payment by ID
     */
    suspend fun getPaymentById(id: String): Result<PaymentEntity?>
    
    /**
     * Process payment with external gateway
     */
    suspend fun processPayment(
        paymentId: String,
        gatewayPaymentId: String,
        gatewayOrderId: String,
        gatewaySignature: String
    ): Result<Unit>
    
    /**
     * Generate payment receipt
     */
    suspend fun generatePaymentReceipt(paymentId: String): Result<String>
    
    /**
     * Get payment statistics for admin
     */
    suspend fun getPaymentStatistics(
        startDate: Long,
        endDate: Long
    ): Result<PaymentStatistics>
    
    /**
     * Sync payments with remote server
     */
    suspend fun syncPayments(userId: String): Result<List<PaymentEntity>>
}

/**
 * Payment statistics data class
 */
data class PaymentStatistics(
    val totalAmount: Double,
    val paidAmount: Double,
    val pendingAmount: Double,
    val overdueAmount: Double,
    val totalPayments: Int,
    val paidPayments: Int,
    val pendingPayments: Int,
    val overduePayments: Int
)