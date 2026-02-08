package com.societyapp.features.payment.domain.usecase

import com.societyapp.features.payment.domain.entity.*
import com.societyapp.features.payment.domain.repository.*
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use case for creating a new payment
 */
class CreatePaymentUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(payment: PaymentEntity): Result<String> {
        return paymentRepository.createPayment(payment)
    }
}

/**
 * Use case for getting user payments
 */
class GetUserPaymentsUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    operator fun invoke(userId: String): Flow<List<PaymentEntity>> {
        return paymentRepository.getUserPayments(userId)
    }
}

/**
 * Use case for getting pending payments
 */
class GetPendingPaymentsUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(userId: String): Result<List<PaymentEntity>> {
        return paymentRepository.getUserPendingPayments(userId)
    }
}

/**
 * Use case for getting overdue payments
 */
class GetOverduePaymentsUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(userId: String): Result<List<PaymentEntity>> {
        return paymentRepository.getUserOverduePayments(userId)
    }
}

/**
 * Use case for initiating payment
 */
class InitiatePaymentUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(
        paymentId: String, 
        paymentMethod: PaymentMethod
    ): Result<PaymentProcessResult> {
        return paymentRepository.initiatePayment(paymentId, paymentMethod)
    }
}

/**
 * Use case for verifying payment
 */
class VerifyPaymentUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(transactionId: String): Result<PaymentVerificationResult> {
        return paymentRepository.verifyPayment(transactionId)
    }
}

/**
 * Use case for generating monthly bill
 */
class GenerateMonthlyBillUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(userId: String, billingPeriod: String): Result<MonthlyBillEntity> {
        return paymentRepository.generateMonthlyBill(userId, billingPeriod)
    }
}

/**
 * Use case for getting user bills
 */
class GetUserBillsUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    operator fun invoke(userId: String): Flow<List<MonthlyBillEntity>> {
        return paymentRepository.getUserBills(userId)
    }
}

/**
 * Use case for generating receipt
 */
class GenerateReceiptUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(paymentId: String): Result<PaymentReceiptEntity> {
        return paymentRepository.generateReceipt(paymentId)
    }
}

/**
 * Use case for getting user receipts
 */
class GetUserReceiptsUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    operator fun invoke(userId: String): Flow<List<PaymentReceiptEntity>> {
        return paymentRepository.getUserReceipts(userId)
    }
}

/**
 * Use case for setting up auto-pay
 */
class SetupAutoPayUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(autoPay: AutoPayEntity): Result<String> {
        return paymentRepository.setupAutoPay(autoPay)
    }
}

/**
 * Use case for getting auto-pay configuration
 */
class GetAutoPayUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(userId: String): Result<AutoPayEntity?> {
        return paymentRepository.getAutoPay(userId)
    }
}

/**
 * Use case for processing refund
 */
class ProcessRefundUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(
        paymentId: String,
        amount: Double,
        reason: String
    ): Result<RefundResult> {
        return paymentRepository.processRefund(paymentId, amount, reason)
    }
}

/**
 * Use case for getting payment analytics
 */
class GetPaymentAnalyticsUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(
        societyId: String,
        startDate: Long,
        endDate: Long
    ): Result<PaymentAnalytics> {
        return paymentRepository.getPaymentAnalytics(societyId, startDate, endDate)
    }
}

/**
 * Use case for downloading receipt
 */
class DownloadReceiptUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(receiptId: String): Result<ByteArray> {
        return paymentRepository.downloadReceipt(receiptId)
    }
}

/**
 * Use case for emailing receipt
 */
class EmailReceiptUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(receiptId: String, emailAddress: String): Result<Unit> {
        return paymentRepository.emailReceipt(receiptId, emailAddress)
    }
}

/**
 * Use case for scheduling payment reminder
 */
class SchedulePaymentReminderUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(reminder: PaymentReminderEntity): Result<String> {
        return paymentRepository.scheduleReminder(reminder)
    }
}

/**
 * Use case for getting user payment reminders
 */
class GetUserRemindersUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    operator fun invoke(userId: String): Flow<List<PaymentReminderEntity>> {
        return paymentRepository.getUserReminders(userId)
    }
}

/**
 * Use case for adding meter reading
 */
class AddMeterReadingUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(reading: MeterReading): Result<String> {
        return paymentRepository.addMeterReading(reading)
    }
}

/**
 * Use case for getting meter readings
 */
class GetMeterReadingsUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(
        meterId: String,
        startDate: Long,
        endDate: Long
    ): Result<List<MeterReading>> {
        return paymentRepository.getMeterReadings(meterId, startDate, endDate)
    }
}

/**
 * Use case for creating payment session
 */
class CreatePaymentSessionUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(request: PaymentSessionRequest): Result<PaymentSession> {
        return paymentRepository.createPaymentSession(request)
    }
}

/**
 * Use case for getting available payment methods
 */
class GetAvailablePaymentMethodsUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(amount: Double): Result<List<PaymentMethodInfo>> {
        return paymentRepository.getAvailablePaymentMethods(amount)
    }
}

/**
 * Use case for validating payment gateway response
 */
class ValidatePaymentGatewayResponseUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(response: PaymentGatewayResponse): Result<PaymentValidationResult> {
        return paymentRepository.validatePaymentGatewayResponse(response)
    }
}

/**
 * Use case for executing auto-pay
 */
class ExecuteAutoPayUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(userId: String): Result<List<PaymentResult>> {
        return paymentRepository.executeAutoPay(userId)
    }
}

/**
 * Use case for getting defaulters report
 */
class GetDefaultersReportUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(societyId: String): Result<List<DefaulterInfo>> {
        return paymentRepository.getDefaultersReport(societyId)
    }
}

/**
 * Use case for generating payment report
 */
class GeneratePaymentReportUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(request: PaymentReportRequest): Result<PaymentReport> {
        return paymentRepository.generatePaymentReport(request)
    }
}

/**
 * Use case for exporting payment data
 */
class ExportPaymentDataUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(request: PaymentExportRequest): Result<ByteArray> {
        return paymentRepository.exportPaymentData(request)
    }
}

/**
 * Use case for getting society payment stats
 */
class GetSocietyPaymentStatsUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(societyId: String, period: String): Result<PaymentStats> {
        return paymentRepository.getSocietyPaymentStats(societyId, period)
    }
}

/**
 * Use case for bulk creating payments
 */
class BulkCreatePaymentsUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(payments: List<PaymentEntity>): Result<List<String>> {
        return paymentRepository.bulkCreatePayments(payments)
    }
}

/**
 * Use case for bulk updating payment status
 */
class BulkUpdatePaymentStatusUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(
        paymentIds: List<String>,
        status: PaymentStatus
    ): Result<Unit> {
        return paymentRepository.bulkUpdatePaymentStatus(paymentIds, status)
    }
}

/**
 * Use case for generating monthly bills for entire society
 */
class GenerateMonthlyBillsForSocietyUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(societyId: String, billingPeriod: String): Result<List<String>> {
        return paymentRepository.generateMonthlyBillsForSociety(societyId, billingPeriod)
    }
}

/**
 * Use case for calculating late fees
 */
class CalculateLateFeeUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(billId: String): Result<Double> {
        return paymentRepository.calculateLateFees(billId)
    }
}

/**
 * Use case for applying discount to bill
 */
class ApplyBillDiscountUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(billId: String, discount: BillDiscount): Result<Unit> {
        return paymentRepository.applyDiscount(billId, discount)
    }
}

/**
 * Use case for sending payment notification
 */
class SendPaymentNotificationUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(
        userId: String,
        type: String,
        message: String
    ): Result<Unit> {
        return paymentRepository.sendPaymentNotification(userId, type, message)
    }
}

/**
 * Use case for getting payment notifications
 */
class GetPaymentNotificationsUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    operator fun invoke(userId: String): Flow<List<PaymentNotification>> {
        return paymentRepository.getPaymentNotifications(userId)
    }
}

/**
 * Use case for disabling auto-pay
 */
class DisableAutoPayUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(userId: String): Result<Unit> {
        return paymentRepository.disableAutoPay(userId)
    }
}

/**
 * Use case for canceling payment
 */
class CancelPaymentUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(paymentId: String, reason: String): Result<Unit> {
        return paymentRepository.cancelPayment(paymentId, reason)
    }
}

/**
 * Use case for updating payment
 */
class UpdatePaymentUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(payment: PaymentEntity): Result<Unit> {
        return paymentRepository.updatePayment(payment)
    }
}

/**
 * Use case for getting latest meter reading
 */
class GetLatestMeterReadingUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend operator fun invoke(meterId: String): Result<MeterReading?> {
        return paymentRepository.getLatestMeterReading(meterId)
    }
}