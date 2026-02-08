package com.societyapp.features.admin.presentation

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
import androidx.hilt.navigation.compose.hiltViewModel
import com.societyapp.features.auth.presentation.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboard(
    onNavigateToAuth: () -> Unit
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
                            text = "Admin Dashboard",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Society Management",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    // Notifications
                    IconButton(
                        onClick = { /* TODO: Navigate to notifications */ }
                    ) {
                        BadgedBox(
                            badge = {
                                Badge {
                                    Text("5")
                                }
                            }
                        ) {
                            Icon(
                                Icons.Default.Notifications,
                                contentDescription = "Notifications"
                            )
                        }
                    }
                    
                    // Settings  
                    IconButton(onClick = { /* TODO: Settings */ }) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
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
                val items = getAdminBottomNavItems()
                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = { 
                            if (item.label == "Users" && index == 1) {
                                BadgedBox(
                                    badge = {
                                        Badge {
                                            Text("3")
                                        }
                                    }
                                ) {
                                    Icon(item.icon, contentDescription = item.label)
                                }
                            } else {
                                Icon(item.icon, contentDescription = item.label)
                            }
                        },
                        label = { Text(item.label) },
                        selected = selectedBottomNavItem == index,
                        onClick = { selectedBottomNavItem = index }
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* TODO: Quick admin action based on current tab */ },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                val icon = when (selectedBottomNavItem) {
                    0 -> Icons.Default.Add // Dashboard - Add announcement
                    1 -> Icons.Default.PersonAdd // Users - Add user
                    2 -> Icons.Default.Security // Security - Add camera
                    3 -> Icons.Default.Assignment // Reports - Generate report
                    else -> Icons.Default.Add
                }
                Icon(icon, contentDescription = "Quick Action")
            }
        }
    ) { paddingValues ->
        
        when (selectedBottomNavItem) {
            0 -> AdminOverviewContent(modifier = Modifier.padding(paddingValues))
            1 -> UsersManagementContent(modifier = Modifier.padding(paddingValues))
            2 -> SecurityContent(modifier = Modifier.padding(paddingValues))
            3 -> ReportsContent(modifier = Modifier.padding(paddingValues))
        }
    }
}

@Composable
private fun AdminOverviewContent(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        
        item {
            // Key Metrics Row
            Text(
                text = "Society Overview",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
        
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AdminStatCard(
                    title = "Total Flats",
                    value = "120",
                    icon = Icons.Default.Home,
                    modifier = Modifier.weight(1f)
                )
                AdminStatCard(
                    title = "Occupied",
                    value = "98",
                    icon = Icons.Default.People,
                    modifier = Modifier.weight(1f)
                )
            }
        }
        
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AdminStatCard(
                    title = "Today's Visitors",
                    value = "47",
                    icon = Icons.Default.Login,
                    modifier = Modifier.weight(1f)
                )
                AdminStatCard(
                    title = "Active Workers",
                    value = "12",
                    icon = Icons.Default.Work,
                    modifier = Modifier.weight(1f)
                )
            }
        }
        
        item {
            // Pending Actions
            Text(
                text = "Urgent Actions Required",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        item {
            UrgentActionCard(
                title = "User Approvals Pending",
                subtitle = "3 new registrations waiting",
                icon = Icons.Default.PersonAdd,
                urgencyLevel = UrgencyLevel.HIGH,
                onClick = { /* TODO */ }
            )
        }
        
        item {
            UrgentActionCard(
                title = "Maintenance Due Alerts",
                subtitle = "24 residents have overdue payments",
                icon = Icons.Default.Warning,
                urgencyLevel = UrgencyLevel.MEDIUM,
                onClick = { /* TODO */ }
            )
        }
        
        item {
            UrgentActionCard(
                title = "Security Incident",
                subtitle = "Unidentified person reported at Gate 2",
                icon = Icons.Default.Security,
                urgencyLevel = UrgencyLevel.HIGH,
                onClick = { /* TODO */ }
            )
        }
        
        item {
            // Quick Management Tools
            Text(
                text = "Quick Management",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(getQuickManagementActions()) { action ->
                    AdminQuickActionCard(action = action)
                }
            }
        }
        
        item {
            // Recent Activity
            Text(
                text = "Recent System Activity",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        items(getRecentAdminActivity()) { activity ->
            AdminActivityCard(activity = activity)
        }
        
        item {
            // Financial Summary
            Text(
                text = "Financial Summary",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        item {
            FinancialSummaryCard()
        }
    }
}

@Composable
private fun UsersManagementContent(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "User Management",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
        
        item {
            // User Stats
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AdminStatCard(
                    title = "Total Users",
                    value = "147",
                    icon = Icons.Default.People,
                    modifier = Modifier.weight(1f)
                )
                AdminStatCard(
                    title = "Pending Approval",
                    value = "3",
                    icon = Icons.Default.HourglassEmpty,
                    modifier = Modifier.weight(1f),
                    isAlert = true
                )
            }
        }
        
        item {
            Text(
                text = "Pending User Approvals",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        items(getPendingUsers()) { user ->
            PendingUserCard(user = user)
        }
        
        item {
            Text(
                text = "Recent User Activity", 
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        items(getRecentUserActivity()) { activity ->
            UserActivityCard(activity = activity)
        }
    }
}

@Composable
private fun SecurityContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🔒",
            style = MaterialTheme.typography.displayLarge
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Security Management",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Camera monitoring, incident reports, and security configurations",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp)
        )
    }
}

@Composable
private fun ReportsContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "📊",
            style = MaterialTheme.typography.displayLarge
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Reports & Analytics",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Financial reports, visitor analytics, and society insights",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp)
        )
    }
}

// Helper Composables
@Composable
private fun AdminStatCard(
    title: String,
    value: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    isAlert: Boolean = false
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = if (isAlert) 
                MaterialTheme.colorScheme.errorContainer
            else 
                MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                icon,
                contentDescription = title,
                modifier = Modifier.size(32.dp),
                tint = if (isAlert)
                    MaterialTheme.colorScheme.onErrorContainer
                else
                    MaterialTheme.colorScheme.onPrimaryContainer
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = if (isAlert)
                    MaterialTheme.colorScheme.onErrorContainer
                else
                    MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = if (isAlert)
                    MaterialTheme.colorScheme.onErrorContainer
                else
                    MaterialTheme.colorScheme.onPrimaryContainer,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun UrgentActionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    urgencyLevel: UrgencyLevel,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = when (urgencyLevel) {
                UrgencyLevel.HIGH -> MaterialTheme.colorScheme.errorContainer
                UrgencyLevel.MEDIUM -> MaterialTheme.colorScheme.tertiaryContainer
                UrgencyLevel.LOW -> MaterialTheme.colorScheme.surfaceVariant
            }
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                icon,
                contentDescription = title,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(
                        when (urgencyLevel) {
                            UrgencyLevel.HIGH -> MaterialTheme.colorScheme.error
                            UrgencyLevel.MEDIUM -> MaterialTheme.colorScheme.tertiary
                            UrgencyLevel.LOW -> MaterialTheme.colorScheme.outline
                        }
                    )
                    .padding(8.dp),
                tint = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                Icons.Default.ChevronRight,
                contentDescription = "Action",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun AdminQuickActionCard(action: AdminQuickAction) {
    Card(
        modifier = Modifier
            .width(120.dp)
            .clickable { action.onClick() },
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
private fun AdminActivityCard(activity: AdminActivity) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                activity.icon,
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
                    text = activity.description,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = activity.time,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun FinancialSummaryCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "This Month",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Collections",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = "₹6,42,000",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "Pending",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = "₹1,18,000",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            LinearProgressIndicator(
                progress = 0.84f,
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.3f)
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "84% collection efficiency",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}

@Composable
private fun PendingUserCard(user: PendingUser) {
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
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = "User",
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = user.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "${user.role} • ${user.flatNo}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Applied ${user.appliedDate}",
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
                    onClick = { /* TODO: Reject user */ },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Reject")
                }
                Button(
                    onClick = { /* TODO: Approve user */ },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Approve")
                }
            }
        }
    }
}

@Composable
private fun UserActivityCard(activity: UserActivity) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(
                        when (activity.type) {
                            UserActivityType.JOINED -> MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                            UserActivityType.PAYMENT -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f)
                            UserActivityType.COMPLAINT -> MaterialTheme.colorScheme.error.copy(alpha = 0.2f)
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    activity.icon,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = when (activity.type) {
                        UserActivityType.JOINED -> MaterialTheme.colorScheme.primary
                        UserActivityType.PAYMENT -> MaterialTheme.colorScheme.secondary
                        UserActivityType.COMPLAINT -> MaterialTheme.colorScheme.error
                    }
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = activity.description,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = activity.time,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// Data classes and enums
private enum class UrgencyLevel {
    HIGH, MEDIUM, LOW
}

private data class AdminBottomNavItem(
    val label: String,
    val icon: ImageVector
)

private data class AdminQuickAction(
    val title: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)

private data class AdminActivity(
    val description: String,
    val time: String,
    val icon: ImageVector
)

private data class PendingUser(
    val name: String,
    val role: String,
    val flatNo: String,
    val appliedDate: String
)

private data class UserActivity(
    val description: String,
    val time: String,
    val type: UserActivityType,
    val icon: ImageVector
)

private enum class UserActivityType {
    JOINED, PAYMENT, COMPLAINT
}

// Helper functions
private fun getAdminBottomNavItems() = listOf(
    AdminBottomNavItem("Overview", Icons.Default.Dashboard),
    AdminBottomNavItem("Users", Icons.Default.People),
    AdminBottomNavItem("Security", Icons.Default.Security),
    AdminBottomNavItem("Reports", Icons.Default.Assessment)
)

private fun getQuickManagementActions() = listOf(
    AdminQuickAction("Announcements", Icons.Default.Campaign) { },
    AdminQuickAction("Billing", Icons.Default.Receipt) { },
    AdminQuickAction("Workers", Icons.Default.Work) { },
    AdminQuickAction("Amenities", Icons.Default.Pool) { }
)

private fun getRecentAdminActivity() = listOf(
    AdminActivity(
        description = "New resident registration approved",
        time = "2 hours ago",
        icon = Icons.Default.PersonAdd
    ),
    AdminActivity(
        description = "Monthly maintenance bills generated",
        time = "4 hours ago",
        icon = Icons.Default.Receipt
    ),
    AdminActivity(
        description = "Security incident reported and resolved",
        time = "6 hours ago",
        icon = Icons.Default.Security
    )
)

private fun getPendingUsers() = listOf(
    PendingUser(
        name = "Rajesh Kumar",
        role = "Resident",
        flatNo = "A-305",
        appliedDate = "2 days ago"
    ),
    PendingUser(
        name = "Maria Garcia",
        role = "Worker - Cleaning",
        flatNo = "Multiple",
        appliedDate = "1 day ago"
    ),
    PendingUser(
        name = "Ahmed Ali",
        role = "Security Guard",
        flatNo = "Admin",
        appliedDate = "3 hours ago"
    )
)

private fun getRecentUserActivity() = listOf(
    UserActivity(
        description = "Priya Sharma joined as new resident",
        time = "1 hour ago", 
        type = UserActivityType.JOINED,
        icon = Icons.Default.PersonAdd
    ),
    UserActivity(
        description = "John Doe completed maintenance payment",
        time = "3 hours ago",
        type = UserActivityType.PAYMENT,
        icon = Icons.Default.Payment
    ),
    UserActivity(
        description = "Sarah Johnson reported noise complaint",
        time = "5 hours ago",
        type = UserActivityType.COMPLAINT,
        icon = Icons.Default.Report
    )
)