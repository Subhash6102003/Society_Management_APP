package com.societyapp.features.payment.domain.entity

/**
 * Payment entity for society management
 */
data class PaymentEntity(
    val id: String,
    val userId: String,
    val userName: String,
    val societyId: String,
    val amount: Double,
    val paymentType: PaymentType,
    val paymentMethod: PaymentMethod,
    val status: PaymentStatus = PaymentStatus.PENDING,
    val description: String,
    val dueDate: Long,
    val paidDate: Long? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val transactionId: String? = null,
    val receiptUrl: String? = null,
    val lateFeesApplied: Double = 0.0,
    val discountApplied: Double = 0.0,
    val taxAmount: Double = 0.0,
    val finalAmount: Double = amount + lateFeesApplied - discountApplied + taxAmount,
    val paymentGateway: String? = null,
    val billingPeriod: String? = null, // e.g., "January 2024"
    val unitNumber: String? = null,
    val approvedBy: String? = null,
    val approvedAt: Long? = null,
    val refundAmount: Double = 0.0,
    val refundReason: String? = null,
    val installmentNumber: Int? = null,
    val totalInstallments: Int? = null,
    val nextDueDate: Long? = null
)

/**
 * Payment types in society management
 */
enum class PaymentType(val displayName: String) {
    MAINTENANCE_FEE("Maintenance Fee"),
    ELECTRICITY_BILL("Electricity Bill"),
    WATER_BILL("Water Bill"),
    PARKING_FEE("Parking Fee"),
    GUEST_PARKING("Guest Parking"),
    AMENITY_BOOKING("Amenity Booking"),
    SECURITY_DEPOSIT("Security Deposit"),
    LATE_FEE("Late Fee"),
    PENALTY("Penalty"),
    REPAIR_CHARGES("Repair Charges"),
    FESTIVAL_CONTRIBUTION("Festival Contribution"),
    CLEANING_CHARGES("Cleaning Charges"),
    LIFT_MAINTENANCE("Lift Maintenance"),
    GENERATOR_CHARGES("Generator Charges"),
    COMMON_AREA_MAINTENANCE("Common Area Maintenance"),
    INSURANCE_PREMIUM("Insurance Premium"),
    MISCELLANEOUS("Miscellaneous")
}

/**
 * Payment methods available
 */
enum class PaymentMethod(val displayName: String) {
    UPI("UPI Payment"),
    CREDIT_CARD("Credit Card"),
    DEBIT_CARD("Debit Card"),
    NET_BANKING("Net Banking"),
    WALLET("Digital Wallet"),
    CASH("Cash Payment"),
    CHEQUE("Cheque"),
    BANK_TRANSFER("Bank Transfer"),
    EMI("EMI"),
    AUTO_DEBIT("Auto Debit")
}

/**
 * Payment status tracking
 */
enum class PaymentStatus(val displayName: String) {
    PENDING("Pending"),
    PROCESSING("Processing"),
    COMPLETED("Completed"),
    FAILED("Failed"),
    CANCELLED("Cancelled"),
    REFUNDED("Refunded"),
    PARTIAL_REFUND("Partial Refund"),
    DISPUTED("Disputed"),
    EXPIRED("Expired"),
    OVERDUE("Overdue")
}

/**
 * Monthly bill summary
 */
data class MonthlyBillEntity(
    val id: String,
    val userId: String,
    val societyId: String,
    val month: Int,
    val year: Int,
    val billingPeriod: String,
    val totalAmount: Double,
    val paidAmount: Double = 0.0,
    val pendingAmount: Double = totalAmount - paidAmount,
    val dueDate: Long,
    val status: BillStatus = BillStatus.GENERATED,
    val generatedAt: Long = System.currentTimeMillis(),
    val payments: List<String> = emptyList(), // Payment IDs
    val lineItems: List<BillLineItem> = emptyList(),
    val discounts: List<BillDiscount> = emptyList(),
    val lateFeesApplied: Double = 0.0,
    val finalAmount: Double = totalAmount + lateFeesApplied - discounts.sumOf { it.amount },
    val notes: String? = null,
    val approvedBy: String? = null,
    val approvedAt: Long? = null
)

/**
 * Bill status
 */
enum class BillStatus(val displayName: String) {
    DRAFT("Draft"),
    GENERATED("Generated"),
    SENT("Sent"),
    VIEWED("Viewed"),
    PARTIAL_PAID("Partially Paid"),
    PAID("Paid"),
    OVERDUE("Overdue"),
    CANCELLED("Cancelled")
}

/**
 * Individual line item in a bill
 */
data class BillLineItem(
    val id: String,
    val description: String,
    val amount: Double,
    val paymentType: PaymentType,
    val quantity: Int = 1,
    val unitPrice: Double = amount,
    val taxRate: Double = 0.0,
    val taxAmount: Double = amount * taxRate / 100,
    val totalAmount: Double = (amount * quantity) + taxAmount,
    val isRecurring: Boolean = false,
    val startDate: Long? = null,
    val endDate: Long? = null,
    val meterReading: MeterReading? = null
)

/**
 * Bill discounts and offers
 */
data class BillDiscount(
    val id: String,
    val type: DiscountType,
    val description: String,
    val amount: Double,
    val percentage: Double? = null,
    val applicableOn: List<PaymentType> = emptyList(),
    val validUntil: Long? = null,
    val conditions: String? = null
)

enum class DiscountType(val displayName: String) {
    EARLY_PAYMENT("Early Payment"),
    SENIOR_CITIZEN("Senior Citizen"),
    BULK_PAYMENT("Bulk Payment"),
    LOYALTY("Loyalty Discount"),
    FESTIVAL_OFFER("Festival Offer"),
    REFERRAL("Referral Discount"),
    FIRST_TIME("First Time Discount")
}

/**
 * Meter readings for utility bills
 */
data class MeterReading(
    val meterId: String,
    val meterType: MeterType,
    val previousReading: Double,
    val currentReading: Double,
    val consumedUnits: Double = currentReading - previousReading,
    val ratePerUnit: Double,
    val readingDate: Long,
    val readBy: String,
    val imageUrl: String? = null,
    val notes: String? = null
)

enum class MeterType(val displayName: String) {
    ELECTRICITY("Electricity"),
    WATER("Water"),
    GAS("Gas")
}

/**
 * Payment receipt entity
 */
data class PaymentReceiptEntity(
    val id: String,
    val paymentId: String,
    val receiptNumber: String,
    val dateIssued: Long = System.currentTimeMillis(),
    val paidBy: String,
    val paidTo: String = "Society Management",
    val amount: Double,
    val amountInWords: String,
    val paymentMethod: PaymentMethod,
    val transactionId: String?,
    val description: String,
    val societyDetails: SocietyDetails,
    val userDetails: UserPaymentDetails,
    val signatureUrl: String? = null,
    val stampUrl: String? = null,
    val isDigitallySigned: Boolean = false,
    val validationHash: String? = null
)

/**
 * Society details for receipts
 */
data class SocietyDetails(
    val name: String,
    val address: String,
    val phone: String,
    val email: String?,
    val registrationNumber: String?,
    val gstNumber: String?,
    val panNumber: String?,
    val accountNumber: String?,
    val ifscCode: String?,
    val bankName: String?
)

/**
 * User payment details
 */
data class UserPaymentDetails(
    val name: String,
    val unitNumber: String,
    val phone: String,
    val email: String?,
    val address: String
)

/**
 * Auto-pay configuration
 */
data class AutoPayEntity(
    val id: String,
    val userId: String,
    val paymentTypes: List<PaymentType>,
    val paymentMethod: PaymentMethod,
    val maxAmount: Double,
    val isEnabled: Boolean = false,
    val dayBeforeDue: Int = 3, // Auto-pay X days before due date
    val mandateId: String? = null,
    val bankAccountId: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val lastExecutedAt: Long? = null,
    val failureCount: Int = 0,
    val nextAttemptAt: Long? = null,
    val suspendedUntil: Long? = null,
    val suspensionReason: String? = null
)

/**
 * Payment reminder entity
 */
data class PaymentReminderEntity(
    val id: String,
    val userId: String,
    val paymentId: String,
    val reminderType: ReminderType,
    val scheduledAt: Long,
    val sentAt: Long? = null,
    val status: ReminderStatus = ReminderStatus.SCHEDULED,
    val channel: NotificationChannel,
    val message: String,
    val isRead: Boolean = false,
    val actionTaken: Boolean = false
)

enum class ReminderType(val displayName: String) {
    DUE_SOON("Due Soon"),
    DUE_TODAY("Due Today"),
    OVERDUE("Overdue"),
    FINAL_NOTICE("Final Notice"),
    PAYMENT_CONFIRMATION("Payment Confirmation"),
    AUTO_PAY_FAILED("Auto Payment Failed")
}

enum class ReminderStatus(val displayName: String) {
    SCHEDULED("Scheduled"),
    SENT("Sent"),
    DELIVERED("Delivered"),
    FAILED("Failed"),
    CANCELLED("Cancelled")
}

enum class NotificationChannel(val displayName: String) {
    PUSH_NOTIFICATION("Push Notification"),
    SMS("SMS"),
    EMAIL("Email"),
    WHATSAPP("WhatsApp"),
    IN_APP("In-App Notification")
}