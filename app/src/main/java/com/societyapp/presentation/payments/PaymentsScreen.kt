@file:OptIn(ExperimentalMaterial3Api::class)

package com.societyapp.presentation.payments

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.societyapp.features.payment.domain.entity.PaymentEntity
import com.societyapp.features.payment.domain.entity.PaymentStatus
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun PaymentsScreen(
    userId: String,
    onNavigateBack: () -> Unit,
    viewModel: PaymentViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val pendingPayments by viewModel.pendingPayments.collectAsStateWithLifecycle()
    val allPayments by viewModel.allPayments.collectAsStateWithLifecycle()

    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Pending", "All Payments", "History")

    LaunchedEffect(userId) {
        viewModel.loadPayments(userId)
    }

    if (uiState.showPaymentDialog && viewModel.selectedPayment != null) {
        PaymentDetailDialog(
            payment = viewModel.selectedPayment!!,
            onDismiss = viewModel::dismissPaymentDialog,
            onPayNow = viewModel::initiatePayment,
            isProcessing = uiState.isProcessingPayment
        )
    }

    if (uiState.showPaymentSuccessDialog) {
        AlertDialog(
            onDismissRequest = viewModel::clearSuccessMessage,
            title = { Text("Payment Successful") },
            text = { Text(uiState.successMessage ?: "Payment completed successfully") },
            confirmButton = {
                TextButton(onClick = viewModel::clearSuccessMessage) {
                    Text("OK")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        TopAppBar(
            title = { Text("Payments") },
            navigationIcon = {
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
            }
        )

        PaymentSummaryCard(
            totalPending = viewModel.getTotalPendingAmount(),
            overdueCount = viewModel.getOverduePayments().size,
            modifier = Modifier.padding(16.dp)
        )

        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        when (selectedTab) {
            0 -> PendingPaymentsTab(
                payments = pendingPayments,
                isLoading = uiState.isLoading,
                onPaymentClick = viewModel::selectPayment
            )

            1 -> AllPaymentsTab(
                payments = allPayments,
                isLoading = uiState.isLoading,
                onPaymentClick = viewModel::selectPayment
            )

            2 -> PaymentHistoryTab(
                payments = allPayments.filter { it.status != PaymentStatus.PENDING },
                isLoading = uiState.isLoading
            )
        }
    }
}

/* ---------------- SUMMARY ---------------- */

@Composable
fun PaymentSummaryCard(
    totalPending: Double,
    overdueCount: Int,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text("Payment Summary", fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text("Total Pending: ₹${"%.2f".format(totalPending)}")
            Text("Overdue: $overdueCount")
        }
    }
}

/* ---------------- TABS ---------------- */

@Composable
fun PendingPaymentsTab(
    payments: List<PaymentEntity>,
    isLoading: Boolean,
    onPaymentClick: (PaymentEntity) -> Unit
) {
    PaymentsList(payments, isLoading, true, onPaymentClick)
}

@Composable
fun AllPaymentsTab(
    payments: List<PaymentEntity>,
    isLoading: Boolean,
    onPaymentClick: (PaymentEntity) -> Unit
) {
    PaymentsList(payments, isLoading, false, onPaymentClick)
}

@Composable
fun PaymentHistoryTab(
    payments: List<PaymentEntity>,
    isLoading: Boolean
) {
    if (isLoading) {
        Box(Modifier.fillMaxSize(), Alignment.Center) {
            CircularProgressIndicator()
        }
    } else {
        LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp)) {
            items(payments) {
                PaymentHistoryCard(it)
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

/* ---------------- LIST ---------------- */

@Composable
fun PaymentsList(
    payments: List<PaymentEntity>,
    isLoading: Boolean,
    showPayButton: Boolean,
    onPaymentClick: (PaymentEntity) -> Unit
) {
    when {
        isLoading -> Box(Modifier.fillMaxSize(), Alignment.Center) {
            CircularProgressIndicator()
        }

        payments.isEmpty() -> Box(Modifier.fillMaxSize(), Alignment.Center) {
            Text("No payments found")
        }

        else -> LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp)) {
            items(payments) { payment ->
                PaymentCard(
                    payment = payment,
                    showPayButton = showPayButton && payment.status == PaymentStatus.PENDING,
                    onClick = { onPaymentClick(payment) }
                )
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

/* ---------------- CARDS ---------------- */

@Composable
fun PaymentCard(
    payment: PaymentEntity,
    showPayButton: Boolean,
    onClick: () -> Unit
) {
    Card(onClick = onClick) {
        Column(Modifier.padding(16.dp)) {
            Text(
                payment.description,
                fontWeight = FontWeight.Medium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(6.dp))

            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                Text("₹${"%.2f".format(payment.amount)}", fontWeight = FontWeight.Bold)

                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(payment.status.name)
                }
            }

            if (showPayButton) {
                Spacer(Modifier.height(8.dp))
                Button(onClick = onClick) {
                    Text("Pay Now")
                }
            }
        }
    }
}

@Composable
fun PaymentHistoryCard(payment: PaymentEntity) {
    Card {
        Column(Modifier.padding(16.dp)) {
            Text(payment.description, fontWeight = FontWeight.Medium)
            Text(formatDate(payment.paidDate ?: payment.createdAt))
            Text("₹${"%.2f".format(payment.amount)}", fontWeight = FontWeight.Bold)
        }
    }
}

/* ---------------- DIALOG ---------------- */

@Composable
fun PaymentDetailDialog(
    payment: PaymentEntity,
    onDismiss: () -> Unit,
    onPayNow: (PaymentEntity) -> Unit,
    isProcessing: Boolean
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Payment Details") },
        text = {
            Column {
                Text("Description: ${payment.description}")
                Text("Amount: ₹${"%.2f".format(payment.amount)}")
                Text("Status: ${payment.status}")
            }
        },
        confirmButton = {
            if (payment.status == PaymentStatus.PENDING) {
                Button(onClick = { onPayNow(payment) }, enabled = !isProcessing) {
                    Text("Pay Now")
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}

/* ---------------- UTIL ---------------- */

private fun formatDate(timestamp: Long): String {
    val formatter = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
    return formatter.format(Date(timestamp))
}
