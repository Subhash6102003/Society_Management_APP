package com.societyapp.utils

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import android.os.Build
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.societyapp.R
import com.societyapp.presentation.MainActivity

class FCMService : FirebaseMessagingService() {
    
    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)
        
        // Handle FCM messages here
        remoteMessage.notification?.let { notification ->
            sendNotification(
                title = notification.title ?: "Society App",
                body = notification.body ?: "",
                data = remoteMessage.data
            )
        }
    }
    
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        
        // Send token to server
        sendRegistrationToServer(token)
    }
    
    private fun sendRegistrationToServer(token: String) {
        // TODO: Implement server registration
        // This would typically involve:
        // 1. Get current user ID
        // 2. Associate token with user in Firestore
        // 3. Update user's FCM token in database
    }
    
    private fun sendNotification(title: String, body: String, data: Map<String, String>) {
        val intent = Intent(this, MainActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            
            // Add data to intent
            data.forEach { (key, value) ->
                putExtra(key, value)
            }
        }
        
        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or 
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PendingIntent.FLAG_IMMUTABLE else 0
        )
        
        val channelId = when (data["type"]) {
            "visitor_approval" -> VISITOR_CHANNEL_ID
            "payment_reminder" -> PAYMENT_CHANNEL_ID
            "security_alert" -> SECURITY_CHANNEL_ID
            "announcement" -> ANNOUNCEMENT_CHANNEL_ID
            else -> DEFAULT_CHANNEL_ID
        }
        
        val defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        
        val notificationBuilder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(body)
            .setAutoCancel(true)
            .setSound(defaultSoundUri)
            .setContentIntent(pendingIntent)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
        
        // Add custom styling based on notification type
        when (data["type"]) {
            "visitor_approval" -> {
                notificationBuilder
                    .setColor(getColor(R.color.primary))
                    .addAction(
                        R.drawable.ic_check,
                        "Approve",
                        createApprovalPendingIntent(data["visitorId"], true)
                    )
                    .addAction(
                        R.drawable.ic_close,
                        "Deny",
                        createApprovalPendingIntent(data["visitorId"], false)
                    )
            }
            "security_alert" -> {
                notificationBuilder
                    .setColor(getColor(R.color.error))
                    .setPriority(NotificationCompat.PRIORITY_MAX)
            }
            "payment_reminder" -> {
                notificationBuilder
                    .setColor(getColor(R.color.warning))
                    .addAction(
                        R.drawable.ic_payment,
                        "Pay Now",
                        createPaymentPendingIntent(data["paymentId"])
                    )
            }
        }
        
        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        
        // Create notification channels for Android O and above
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            createNotificationChannels(notificationManager)
        }
        
        notificationManager.notify(System.currentTimeMillis().toInt(), notificationBuilder.build())
    }
    
    private fun createApprovalPendingIntent(visitorId: String?, approve: Boolean): PendingIntent {
        val intent = Intent(this, VisitorApprovalReceiver::class.java).apply {
            putExtra("visitorId", visitorId)
            putExtra("approve", approve)
        }
        
        return PendingIntent.getBroadcast(
            this,
            (visitorId?.hashCode() ?: 0) + if (approve) 1 else 2,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or 
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PendingIntent.FLAG_IMMUTABLE else 0
        )
    }
    
    private fun createPaymentPendingIntent(paymentId: String?): PendingIntent {
        val intent = Intent(this, MainActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            putExtra("openPayment", true)
            putExtra("paymentId", paymentId)
        }
        
        return PendingIntent.getActivity(
            this,
            paymentId?.hashCode() ?: 0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or 
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PendingIntent.FLAG_IMMUTABLE else 0
        )
    }
    
    private fun createNotificationChannels(notificationManager: NotificationManager) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            
            // Visitor approval channel
            val visitorChannel = NotificationChannel(
                VISITOR_CHANNEL_ID,
                "Visitor Approvals",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notifications for visitor approval requests"
                enableLights(true)
                lightColor = getColor(R.color.primary)
            }
            
            // Payment reminder channel
            val paymentChannel = NotificationChannel(
                PAYMENT_CHANNEL_ID,
                "Payment Reminders",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Notifications for payment reminders and bills"
                enableLights(true)
                lightColor = getColor(R.color.warning)
            }
            
            // Security alert channel
            val securityChannel = NotificationChannel(
                SECURITY_CHANNEL_ID,
                "Security Alerts",
                NotificationManager.IMPORTANCE_MAX
            ).apply {
                description = "Critical security notifications"
                enableLights(true)
                lightColor = getColor(R.color.error)
                enableVibration(true)
            }
            
            // Announcements channel
            val announcementChannel = NotificationChannel(
                ANNOUNCEMENT_CHANNEL_ID,
                "Society Announcements",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "General society announcements and updates"
            }
            
            // Default channel
            val defaultChannel = NotificationChannel(
                DEFAULT_CHANNEL_ID,
                "General Notifications",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "General app notifications"
            }
            
            // Register channels
            notificationManager.createNotificationChannels(
                listOf(
                    visitorChannel,
                    paymentChannel,
                    securityChannel,
                    announcementChannel,
                    defaultChannel
                )
            )
        }
    }
    
    companion object {
        private const val VISITOR_CHANNEL_ID = "visitor_approvals"
        private const val PAYMENT_CHANNEL_ID = "payment_reminders"
        private const val SECURITY_CHANNEL_ID = "security_alerts"
        private const val ANNOUNCEMENT_CHANNEL_ID = "announcements"
        private const val DEFAULT_CHANNEL_ID = "default_notifications"
    }
}

// Broadcast receiver for visitor approval actions
class VisitorApprovalReceiver : android.content.BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        val visitorId = intent?.getStringExtra("visitorId")
        val approve = intent?.getBooleanExtra("approve", false) == true
        
        // Handle visitor approval/denial
        // This would typically update the database and send confirmation
        
        // Cancel the notification
        val notificationManager = context?.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
        notificationManager?.cancel(visitorId?.hashCode() ?: 0)
    }
}