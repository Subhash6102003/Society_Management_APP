package com.societyapp.data.database.dao

import androidx.room.*
import com.societyapp.data.models.Payment
import com.societyapp.data.models.PaymentStatus
import com.societyapp.data.models.PaymentType
import kotlinx.coroutines.flow.Flow

@Dao
interface PaymentDao {
    
    @Query("SELECT * FROM payments WHERE userId = :userId ORDER BY createdAt DESC")
    fun getPaymentsByUser(userId: String): Flow<List<Payment>>
    
    @Query("SELECT * FROM payments WHERE flatNo = :flatNo AND tower = :tower ORDER BY createdAt DESC")
    fun getPaymentsByFlat(flatNo: String, tower: String): Flow<List<Payment>>
    
    @Query("SELECT * FROM payments WHERE status = :status ORDER BY dueDate ASC")
    fun getPaymentsByStatus(status: PaymentStatus): Flow<List<Payment>>
    
    @Query("SELECT * FROM payments WHERE paymentType = :type ORDER BY createdAt DESC")
    fun getPaymentsByType(type: PaymentType): Flow<List<Payment>>
    
    @Query("SELECT * FROM payments WHERE paymentId = :paymentId")
    suspend fun getPaymentById(paymentId: String): Payment?
    
    @Query("SELECT * FROM payments WHERE dueDate < :currentTime AND status = :status")
    fun getOverduePayments(currentTime: Long, status: PaymentStatus): Flow<List<Payment>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPayment(payment: Payment)
    
    @Update
    suspend fun updatePayment(payment: Payment)
    
    @Delete
    suspend fun deletePayment(payment: Payment)
    
    @Query("UPDATE payments SET status = :status, paidDate = :paidDate, transactionId = :transactionId WHERE paymentId = :paymentId")
    suspend fun markPaymentPaid(paymentId: String, status: PaymentStatus, paidDate: Long, transactionId: String)
    
    @Query("DELETE FROM payments")
    suspend fun clearAllPayments()
}