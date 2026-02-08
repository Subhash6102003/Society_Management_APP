package com.societyapp.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.messaging.FirebaseMessaging
import com.societyapp.data.database.dao.PaymentDao
import com.societyapp.data.models.Payment
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PaymentRepository @Inject constructor(
    private val paymentDao: PaymentDao,
    private val firestore: FirebaseFirestore,
    private val fcm: FirebaseMessaging
) {
    
    fun getAllPayments(userId: String): Flow<List<Payment>> {
        return paymentDao.getPaymentsByUser(userId)
    }
    
    fun getPendingPayments(userId: String): Flow<List<Payment>> {
        return paymentDao.getPaymentsByUser(userId)
    }
    
    suspend fun createPayment(payment: Payment): Result<String> {
        return try {
            // Insert locally first
            paymentDao.insertPayment(payment)
            
            // Sync to Firebase
            val docRef = firestore.collection("payments").add(payment.toMap()).await()
            
            // Update local record with Firebase ID
            paymentDao.updatePayment(payment.copy(paymentId = docRef.id))
            
            // Send push notification to user
            sendPaymentNotification(payment)
            
            Result.success(docRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun updatePaymentStatus(paymentId: String, status: String, transactionId: String? = null): Result<Unit> {
        return try {
            // Update in Firebase
            val updates = mutableMapOf<String, Any>(
                "status" to status,
                "updatedAt" to System.currentTimeMillis()
            )
            
            transactionId?.let { updates["transactionId"] = it }
            
            firestore.collection("payments")
                .document(paymentId)
                .update(updates)
                .await()
            
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun processRazorpayPayment(
        paymentId: String,
        razorpayPaymentId: String,
        razorpayOrderId: String,
        razorpaySignature: String
    ): Result<Unit> {
        return try {
            // Verify payment signature here (implement signature verification)
            val isValidSignature = verifyPaymentSignature(
                razorpayOrderId,
                razorpayPaymentId,
                razorpaySignature
            )
            
            if (isValidSignature) {
                updatePaymentStatus(paymentId, "paid", razorpayPaymentId)
                Result.success(Unit)
            } else {
                Result.failure(Exception("Invalid payment signature"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun syncPayments(userId: String): Result<List<Payment>> {
        return try {
            val remotePayments = firestore.collection("payments")
                .whereEqualTo("userId", userId)
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .get()
                .await()
                .toObjects(Payment::class.java)
            
            // Update local database
            remotePayments.forEach { payment ->
                paymentDao.insertPayment(payment)
            }
            
            Result.success(remotePayments)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    private suspend fun sendPaymentNotification(payment: Payment) {
        try {
            // This would typically be done server-side, but for demo purposes:
            val notificationData = mapOf(
                "type" to "payment_reminder",
                "paymentId" to payment.paymentId,
                "title" to "New Payment Due",
                "body" to "You have a new payment of ₹${payment.amount} due for ${payment.description}"
            )
            
            // In a real app, you'd send this through your backend to FCM
            // For now, this is a placeholder for the notification logic
        } catch (e: Exception) {
            // Log error but don't fail the payment creation
        }
    }
    
    private fun verifyPaymentSignature(
        orderId: String,
        paymentId: String,
        signature: String
    ): Boolean {
        // Implement Razorpay signature verification
        // This should be done server-side for security
        // For demo purposes, we'll return true
        // In production, make API call to your backend for verification
        
        return try {
            // Pseudo-code for signature verification:
            // val expectedSignature = hmac_sha256("$orderId|$paymentId", RAZORPAY_SECRET)
            // expectedSignature == signature
            
            true // Placeholder - implement proper verification
        } catch (e: Exception) {
            false
        }
    }
    
    // Extension function to convert Payment to Map for Firebase
    private fun Payment.toMap(): Map<String, Any> {
        return mapOf(
            "paymentId" to paymentId,
            "userId" to userId,
            "amount" to amount,
            "description" to description,
            "paymentType" to paymentType,
            "status" to status,
            "dueDate" to dueDate,
            "createdAt" to createdAt,
            "paidDate" to (paidDate ?: 0L),
            "transactionId" to (transactionId ?: "")
        )
    }
}