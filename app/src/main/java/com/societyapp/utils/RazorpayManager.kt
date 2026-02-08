package com.societyapp.utils

import android.app.Activity
import android.util.Log
import com.razorpay.Checkout
import com.razorpay.PaymentResultListener
import org.json.JSONObject

class RazorpayManager private constructor() {
    
    companion object {
        private const val TAG = "RazorpayManager"
        const val RAZORPAY_KEY_ID = "rzp_test_1234567890" // Replace with your actual key
        
        @Volatile
        private var INSTANCE: RazorpayManager? = null
        
        fun getInstance(): RazorpayManager {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: RazorpayManager().also { INSTANCE = it }
            }
        }
    }
    
    fun initiatePayment(
        activity: Activity,
        orderId: String,
        amount: Int, // Amount in paise (multiply by 100)
        description: String,
        userEmail: String,
        userPhone: String,
        userName: String,
        listener: PaymentResultListener
    ) {
        try {
            val checkout = Checkout()
            checkout.setKeyID(RAZORPAY_KEY_ID)
            
            val options = JSONObject().apply {
                put("name", "Society Management App")
                put("description", description)
                put("image", "https://your-logo-url.com/logo.png") // Replace with your logo
                put("order_id", orderId) // From Razorpay Orders API
                put("theme.color", "#3F51B5")
                put("currency", "INR")
                put("amount", amount)
                put("retry.enabled", true)
                put("retry.max_count", 3)
                
                // Prefill user data
                put("prefill.email", userEmail)
                put("prefill.contact", userPhone)
                put("prefill.name", userName)
                
                // Notes
                put("notes.app_name", "Society Management")
                put("notes.payment_for", description)
            }
            
            checkout.open(activity, options)
            
        } catch (e: Exception) {
            Log.e(TAG, "Error in payment initiation", e)
            listener.onPaymentError(
                1001,
                "Payment initiation failed: ${e.message}"
            )
        }
    }
    
    /**
     * Create order on Razorpay (This should ideally be done from your backend)
     * For demo purposes, we'll simulate order creation
     */
    fun createOrder(
        amount: Int,
        currency: String = "INR",
        receipt: String,
        callback: (String?, String?) -> Unit
    ) {
        try {
            // In a real application, this should be an API call to your backend
            // which then calls Razorpay Orders API
            
            // Simulated order creation for demo
            val orderId = "order_${System.currentTimeMillis()}"
            callback(orderId, null)
            
            // Real implementation would be:
            // val orderRequest = JSONObject()
            // orderRequest.put("amount", amount)
            // orderRequest.put("currency", currency)
            // orderRequest.put("receipt", receipt)
            // 
            // // Make API call to your backend
            // apiService.createRazorpayOrder(orderRequest) { response ->
            //     if (response.isSuccessful) {
            //         callback(response.orderId, null)
            //     } else {
            //         callback(null, response.error)
            //     }
            // }
            
        } catch (e: Exception) {
            callback(null, "Order creation failed: ${e.message}")
        }
    }
    
    /**
     * Verify payment signature (This MUST be done on your backend for security)
     */
    fun verifyPaymentSignature(
        orderId: String,
        paymentId: String,
        signature: String,
        callback: (Boolean, String?) -> Unit
    ) {
        try {
            // WARNING: This is for demo purposes only
            // In production, NEVER verify signatures on client side
            // Always verify on your secure backend server
            
            // For demo, we'll return true
            // Real implementation should call your backend API:
            // apiService.verifyPayment(orderId, paymentId, signature) { response ->
            //     callback(response.isValid, response.error)
            // }
            
            callback(true, null)
            
        } catch (e: Exception) {
            callback(false, "Verification failed: ${e.message}")
        }
    }
    
    /**
     * Helper function to convert rupees to paise
     */
    fun convertRupeesToPaise(rupees: Double): Int {
        return (rupees * 100).toInt()
    }
    
    /**
     * Helper function to format amount for display
     */
    fun formatAmount(amountInPaise: Int): String {
        val rupees = amountInPaise / 100.0
        return "₹${String.format("%.2f", rupees)}"
    }
}

/**
 * Activity class that handles Razorpay payment callbacks
 * Your activities should implement PaymentResultListener
 */
abstract class BasePaymentActivity : Activity(), PaymentResultListener {
    
    override fun onPaymentSuccess(paymentId: String?) {
        // Handle payment success
        // This method should be overridden in implementing activities
        Log.d("Payment", "Payment successful: $paymentId")
    }
    
    override fun onPaymentError(errorCode: Int, error: String?) {
        // Handle payment error
        // This method should be overridden in implementing activities
        Log.e("Payment", "Payment failed: $error (Code: $errorCode)")
    }
}