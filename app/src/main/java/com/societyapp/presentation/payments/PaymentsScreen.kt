package com.societyapp.presentation.payments

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.societyapp.data.models.Payment
import com.societyapp.data.models.PaymentStatus
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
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
    
    // Load payments when screen opens
    LaunchedEffect(userId) {
        viewModel.loadPayments(userId)
    }
    
    // Handle payment dialog
    if (uiState.showPaymentDialog && viewModel.selectedPayment != null) {
        PaymentDetailDialog(
            payment = viewModel.selectedPayment!!,
            onDismiss = viewModel::dismissPaymentDialog,
            onPayNow = { viewModel.initiatePayment(it) },
            isProcessing = uiState.isProcessingPayment
        )
    }
    
    // Handle success dialog
    if (uiState.showPaymentSuccessDialog) {
        AlertDialog(
            onDismissRequest = viewModel::clearSuccessMessage,
            title = { Text("Payment Successful") },
            text = { Text(uiState.successMessage ?: "Your payment has been processed successfully.") },
            confirmButton = {
                TextButton(onClick = viewModel::clearSuccessMessage) {
                    Text("OK")
                }
            }
        )
    }
    
    // Handle error snackbar
    uiState.error?.let { error ->
        LaunchedEffect(error) {
            // Show snackbar for error
            viewModel.clearError()
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        // Top App Bar
        TopAppBar(
            title = { Text("Payments") },
            navigationIcon = {
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
            },
            actions = {
                IconButton(
                    onClick = { viewModel.syncPayments(userId) },
                    enabled = !uiState.isSyncing
                ) {
                    if (uiState.isSyncing) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            strokeWidth = 2.dp
                        )
                    } else {
                        Icon(Icons.Default.Sync, contentDescription = "Sync")
                    }
                }
            }
        )
        
        // Summary Card
        PaymentSummaryCard(
            totalPending = viewModel.getTotalPendingAmount(),
            overdueCount = viewModel.getOverduePayments().size,
            modifier = Modifier.padding(16.dp)
        )
        
        // Tab Row
        TabRow(
            selectedTabIndex = selectedTab,
            modifier = Modifier.fillMaxWidth()
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }
        
        // Content
        when (selectedTab) {
            0 -> PendingPaymentsTab(
                payments = pendingPayments,
                onPaymentClick = viewModel::selectPayment,
                isLoading = uiState.isLoading,
                modifier = Modifier.fillMaxSize()
            )
            1 -> AllPaymentsTab(
                payments = allPayments,
                onPaymentClick = viewModel::selectPayment,
                isLoading = uiState.isLoading,
                modifier = Modifier.fillMaxSize()
            )
            2 -> PaymentHistoryTab(
                payments = allPayments.filter { it.status == PaymentStatus.PAID },
                isLoading = uiState.isLoading,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
fun PaymentSummaryCard(
    totalPending: Double,
    overdueCount: Int,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Payment Summary",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Total Pending",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "₹${String.format("%.2f", totalPending)}",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                
                Column {
                    Text(
                        text = "Overdue",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (overdueCount > 0) {
                            Icon(
                                Icons.Default.Warning,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                        }
                        Text(
                            text = "$overdueCount",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = if (overdueCount > 0) MaterialTheme.colorScheme.error 
                                   else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PendingPaymentsTab(
    payments: List<Payment>,
    onPaymentClick: (Payment) -> Unit,
    isLoading: Boolean,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center)
            )
        } else if (payments.isEmpty()) {
            Column(
                modifier = Modifier.align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    Icons.Default.CheckCircle,
                    contentDescription = null,
                    modifier = Modifier.size(64.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "No pending payments",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "You're all caught up!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(payments) { payment ->
                    PaymentCard(
                        payment = payment,
                        onClick = { onPaymentClick(payment) },
                        showPayButton = true
                    )
                }
            }
        }
    }
}

@Composable
fun AllPaymentsTab(
    payments: List<Payment>,
    onPaymentClick: (Payment) -> Unit,
    isLoading: Boolean,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(payments) { payment ->
                    PaymentCard(
                        payment = payment,
                        onClick = { onPaymentClick(payment) },
                        showPayButton = payment.status == PaymentStatus.PENDING
                    )
                }
            }
        }
    }
}

@Composable
fun PaymentHistoryTab(
    payments: List<Payment>,
    isLoading: Boolean,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(payments) { payment ->
                    PaymentHistoryCard(payment = payment)
                }
            }
        }
    }
}

@Composable
fun PaymentCard(
    payment: Payment,
    onClick: () -> Unit,
    showPayButton: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        onClick = onClick,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = payment.description,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    Text(
                        text = payment.paymentType.name.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                // Status indicator
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(
                            when (payment.status) {
                                PaymentStatus.PAID -> MaterialTheme.colorScheme.primaryContainer
                                PaymentStatus.PENDING -> MaterialTheme.colorScheme.errorContainer
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            }
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = payment.status.name.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = when (payment.status) {
                            PaymentStatus.PAID -> MaterialTheme.colorScheme.onPrimaryContainer
                            PaymentStatus.PENDING -> MaterialTheme.colorScheme.onErrorContainer
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Column {
                    Text(
                        text = "₹${String.format("%.2f", payment.amount)}",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    
                    Text(
                        text = "Due: ${formatDate(payment.dueDate)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = if (payment.dueDate < System.currentTimeMillis() && payment.status == PaymentStatus.PENDING)
                            MaterialTheme.colorScheme.error
                        else
                            MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                if (showPayButton) {
                    Button(
                        onClick = onClick,
                        modifier = Modifier.height(36.dp)
                    ) {
                        Text("Pay Now")
                    }
                }
            }
        }
    }
}

@Composable
fun PaymentHistoryCard(
    payment: Payment,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = payment.description,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = formatDate(payment.paidDate ?: payment.createdAt),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (payment.transactionId.isNotBlank()) {
                    Text(
                        text = "TXN: ${payment.transactionId}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            
            Text(
                text = "₹${String.format("%.2f", payment.amount)}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun PaymentDetailDialog(
    payment: Payment,
    onDismiss: () -> Unit,
    onPayNow: (Payment) -> Unit,
    isProcessing: Boolean
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Payment Details") },
        text = {
            Column {
                PaymentDetailItem("Description", payment.description)
                PaymentDetailItem("Type", payment.paymentType.name.replaceFirstChar { it.uppercase() })
                PaymentDetailItem("Amount", "₹${String.format("%.2f", payment.amount)}")
                PaymentDetailItem("Due Date", formatDate(payment.dueDate))
                PaymentDetailItem("Status", payment.status.name.uppercase())
            }
        },
        confirmButton = {
            if (payment.status == PaymentStatus.PENDING) {
                Button(
                    onClick = { onPayNow(payment) },
                    enabled = !isProcessing
                ) {
                    if (isProcessing) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            strokeWidth = 2.dp
                        )
                    } else {
                        Text("Pay Now")
                    }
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

@Composable
fun PaymentDetailItem(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )
    }
}

private fun formatDate(timestamp: Long): String {
    val formatter = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
    return formatter.format(Date(timestamp))
}