package com.societyapp.features.resident.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.societyapp.features.auth.presentation.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResidentDashboard(
    onNavigateToAuth: () -> Unit,
    onNavigateToPayments: ((String) -> Unit)? = null,
    userId: String
) {
    val authViewModel: AuthViewModel = hiltViewModel()
    val authState by authViewModel.authState
    val user = authState.currentUser
    
    var selectedBottomNavItem by remember { mutableStateOf(0) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Good ${getTimeOfDay()}!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = user?.name ?: "Resident",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                actions = {
                    // Notification Bell
                    IconButton(
                        onClick = { /* TODO: Navigate to notifications */ }
                    ) {
                        BadgedBox(
                            badge = {
                                Badge {
                                    Text("3")
                                }
                            }
                        ) {
                            Icon(
                                Icons.Default.Notifications,
                                contentDescription = "Notifications"
                            )
                        }
                    }
                    
                    // Profile Menu
                    IconButton(onClick = onNavigateToAuth) {
                        Icon(
                            Icons.Default.AccountCircle,
                            contentDescription = "Profile"
                        )
                    }
                },
                colors = TopAppBarDefaults.mediumTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        bottomBar = {
            NavigationBar {
                val items = getBottomNavItems()
                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = { 
                            Icon(item.icon, contentDescription = item.label)
                        },
                        label = { Text(item.label) },
                        selected = selectedBottomNavItem == index,
                        onClick = { selectedBottomNavItem = index }
                    )
                }
            }
        }
    ) { paddingValues ->
        
        val resolvedUserId = user?.userId ?: userId

        when (selectedBottomNavItem) {
            0 -> HomeContent(
                modifier = Modifier.padding(paddingValues),
                user = user,
                userId = resolvedUserId,
                onNavigateToPayments = onNavigateToPayments
            )
            1 -> VisitorsContent(modifier = Modifier.padding(paddingValues))
            2 -> PaymentsContent(modifier = Modifier.padding(paddingValues))
            3 -> ServicesContent(modifier = Modifier.padding(paddingValues))
            4 -> MoreContent(
                modifier = Modifier.padding(paddingValues),
                onSignOut = onNavigateToAuth
            )
        }
    }
}

@Composable
private fun HomeContent(
    modifier: Modifier = Modifier,
    user: com.societyapp.data.models.User?,
    userId: String,
    onNavigateToPayments: ((String) -> Unit)?
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        
        item {
            // Flat Info Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Home,
                        contentDescription = "Home",
                        modifier = Modifier
                            .size(48.dp)
                            .padding(end = 16.dp),
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Column {
                        Text(
                            text = "Flat ${user?.flatNo}",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = "Tower ${user?.tower}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }
        }
        
        item {
            // Quick Actions
            Text(
                text = "Quick Actions",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(getQuickActions(userId.takeIf { it.isNotBlank() }, onNavigateToPayments)) { action ->
                    QuickActionCard(action = action)
                }
            }
        }
        
        item {
            // Pending Approvals
            Text(
                text = "Pending Visitor Approvals",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        item {
            VisitorApprovalCard(
                visitorName = "John Doe",
                purpose = "Food Delivery",
                time = "5 min ago",
                onApprove = { /* TODO */ },
                onDeny = { /* TODO */ }
            )
        }
        
        item {
            // Recent Activity
            Text(
                text = "Recent Activity",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        item {
            RecentActivityCard(
                activity = "Maintenance payment completed",
                time = "2 hours ago",
                icon = Icons.Default.Payment
            )
        }
        
        item {
            RecentActivityCard(
                activity = "Visitor John Doe exited",
                time = "4 hours ago",
                icon = Icons.Default.ExitToApp
            )
        }
        
        item {
            // Maintenance Due
            MaintenanceDueCard(
                amount = 5500.0,
                dueDate = "Due in 3 days",
                onPayNow = { /* TODO */ }
            )
        }
        
        item {
            // Society Announcements
            Text(
                text = "Society Announcements",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        item {
            AnnouncementCard(
                title = "Water Supply Maintenance",
                content = "Water supply will be interrupted from 10 AM to 2 PM tomorrow.",
                priority = "High",
                time = "Posted 1 hour ago"
            )
        }
    }
}

@Composable
private fun VisitorsContent(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Visitors Management - Coming Soon")
    }
}

@Composable
private fun PaymentsContent(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center  
    ) {
        Text("Payments & Bills - Coming Soon")
    }
}

@Composable
private fun ServicesContent(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Society Services - Coming Soon")
    }
}

@Composable
private fun MoreContent(
    modifier: Modifier = Modifier,
    onSignOut: () -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Settings & More",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        item {
            SettingsItem(
                title = "Emergency Contact", 
                icon = Icons.Default.LocalPhone,
                onClick = { /* TODO */ }
            )
        }
        
        item {
            SettingsItem(
                title = "Complaints", 
                icon = Icons.Default.Report,
                onClick = { /* TODO */ }
            )
        }
        
        item {
            SettingsItem(
                title = "Amenity Booking", 
                icon = Icons.Default.Pool,
                onClick = { /* TODO */ }
            )
        }
        
        item {
            SettingsItem(
                title = "Vehicle Registration", 
                icon = Icons.Default.DirectionsCar,
                onClick = { /* TODO */ }
            )
        }
        
        item {
            SettingsItem(
                title = "Help & Support", 
                icon = Icons.Default.Help,
                onClick = { /* TODO */ }
            )
        }
        
        item {
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = onSignOut,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Icon(Icons.Default.Logout, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Sign Out")
            }
        }
    }
}

// Helper Composables
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun QuickActionCard(action: QuickAction) {
    Card(
        onClick = { action.onClick() },
        modifier = Modifier.width(120.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                action.icon, 
                contentDescription = action.title,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = action.title,
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun VisitorApprovalCard(
    visitorName: String,
    purpose: String,
    time: String,
    onApprove: () -> Unit,
    onDeny: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.Person,
                    contentDescription = "Visitor",
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary)
                        .padding(8.dp),
                    tint = MaterialTheme.colorScheme.onPrimary
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = visitorName,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = purpose,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = time,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onDeny,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Deny")
                }
                Button(
                    onClick = onApprove,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Approve")
                }
            }
        }
    }
}

@Composable
private fun RecentActivityCard(
    activity: String,
    time: String,
    icon: ImageVector
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                icon,
                contentDescription = null,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .padding(8.dp),
                tint = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = activity,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = time,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun MaintenanceDueCard(
    amount: Double,
    dueDate: String,
    onPayNow: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondary
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.Payment,
                contentDescription = "Payment",
                modifier = Modifier.size(32.dp),
                tint = MaterialTheme.colorScheme.onSecondary
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Maintenance Due",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondary
                )
                Text(
                    text = "₹${amount.toInt()}",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondary
                )
                Text(
                    text = dueDate,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondary
                )
            }
            Button(
                onClick = onPayNow,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.onSecondary,
                    contentColor = MaterialTheme.colorScheme.secondary
                )
            ) {
                Text("Pay Now")
            }
        }
    }
}

@Composable
private fun AnnouncementCard(
    title: String,
    content: String,
    priority: String,
    time: String
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (priority == "High") 
                            MaterialTheme.colorScheme.errorContainer
                        else 
                            MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Text(
                        text = priority,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = content,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = time,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SettingsItem(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                icon,
                contentDescription = title,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f)
            )
            Icon(
                Icons.Default.ChevronRight,
                contentDescription = "Navigate"
            )
        }
    }
}

// Data classes and helper functions
private data class QuickAction(
    val title: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)

private data class BottomNavItem(
    val label: String,
    val icon: ImageVector
)

private fun getQuickActions(userId: String?, onNavigateToPayments: ((String) -> Unit)?) = listOf(
    QuickAction("SOS Alert", Icons.Default.Emergency) { },
    QuickAction("Pay Bill", Icons.Default.Payment) { 
        userId?.let { onNavigateToPayments?.invoke(it) }
    },
    QuickAction("Book Amenity", Icons.Default.EventSeat) { },
    QuickAction("Complaint", Icons.Default.Report) { }
)

private fun getBottomNavItems() = listOf(
    BottomNavItem("Home", Icons.Default.Home),
    BottomNavItem("Visitors", Icons.Default.People),
    BottomNavItem("Payments", Icons.Default.Payment),
    BottomNavItem("Services", Icons.Default.HomeRepairService),
    BottomNavItem("More", Icons.Default.MoreVert)
)

private fun getTimeOfDay(): String {
    val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
    return when (hour) {
        in 6..11 -> "Morning"
        in 12..17 -> "Afternoon"
        in 18..21 -> "Evening"
        else -> "Night"
    }
}
