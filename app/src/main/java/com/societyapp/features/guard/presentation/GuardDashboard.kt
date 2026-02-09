@file:OptIn(ExperimentalMaterial3Api::class)
package com.societyapp.features.guard.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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

@Composable
fun GuardDashboard(
    onNavigateToAuth: () -> Unit,
    onNavigateToVisitorEntry: (() -> Unit)? = null,
    onNavigateToCamera: (() -> Unit)? = null
) {
    val authViewModel: AuthViewModel = hiltViewModel()
    val authState by authViewModel.authState
    val user = authState.currentUser
    
    var selectedBottomNavItem by remember { mutableStateOf(0) }
    var isOnDuty by remember { mutableStateOf(true) }
    
    Scaffold(
        topBar = {
            MediumTopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Security Dashboard",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isOnDuty) "🟢 On Duty" else "🔴 Off Duty",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    // Duty Toggle
                    Switch(
                        checked = isOnDuty,
                        onCheckedChange = { isOnDuty = it },
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    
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
                val items = getGuardBottomNavItems()
                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = { 
                            if (item.label == "Entry" && index == 0) {
                                BadgedBox(
                                    badge = {
                                        Badge {
                                            Text("2")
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
            if (selectedBottomNavItem == 0) {
                FloatingActionButton(
                    onClick = { 
                        onNavigateToVisitorEntry?.invoke()
                    },
                    containerColor = MaterialTheme.colorScheme.primary
                ) {
                    Icon(
                        Icons.Default.CameraAlt,
                        contentDescription = "New Visitor Entry"
                    )
                }
            }
        }
    ) { paddingValues ->
        
        when (selectedBottomNavItem) {
            0 -> VisitorEntryContent(
                modifier = Modifier.padding(paddingValues),
                isOnDuty = isOnDuty
            )
            1 -> ActiveVisitorsContent(modifier = Modifier.padding(paddingValues))
            2 -> LogsContent(modifier = Modifier.padding(paddingValues))
            3 -> IncidentsContent(modifier = Modifier.padding(paddingValues))
        }
    }
}

@Composable
private fun VisitorEntryContent(
    modifier: Modifier = Modifier,
    isOnDuty: Boolean
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        
        item {
            // Quick Stats Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    title = "Today's Entries",
                    value = "23",
                    icon = Icons.Default.Login,
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    title = "Active Visitors",
                    value = "8",
                    icon = Icons.Default.People,
                    modifier = Modifier.weight(1f)
                )
            }
        }
        
        if (!isOnDuty) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Warning,
                            contentDescription = "Warning",
                            tint = MaterialTheme.colorScheme.onErrorContainer
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "You are currently off duty. Toggle the switch to start accepting visitors.",
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
        
        item {
            // Quick Action Buttons
            Text(
                text = "Quick Actions",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                GuardActionButton(
                    title = "New Entry",
                    subtitle = "Capture visitor",
                    icon = Icons.Default.CameraAlt,
                    enabled = isOnDuty,
                    modifier = Modifier.weight(1f),
                    onClick = { /* TODO */ }
                )
                GuardActionButton(
                    title = "Mark Exit",
                    subtitle = "Visitor leaving",
                    icon = Icons.Default.ExitToApp,
                    enabled = isOnDuty,
                    modifier = Modifier.weight(1f),
                    onClick = { /* TODO */ }
                )
            }
        }
        
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                GuardActionButton(
                    title = "Emergency",
                    subtitle = "Alert admin",
                    icon = Icons.Default.Emergency,
                    enabled = isOnDuty,
                    modifier = Modifier.weight(1f),
                    onClick = { /* TODO */ },
                    isEmergency = true
                )
                GuardActionButton(
                    title = "Call Resident",
                    subtitle = "Quick dial",
                    icon = Icons.Default.Call,
                    enabled = isOnDuty,
                    modifier = Modifier.weight(1f),
                    onClick = { /* TODO */ }
                )
            }
        }
        
        item {
            // Pending Approvals
            Text(
                text = "Pending Approvals",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        
        item {
            PendingVisitorCard(
                visitorName = "Unknown Person",
                purpose = "Delivery",
                flatNo = "A-101",
                waitTime = "3 min",
                photoUrl = null,
                onCall = { /* TODO */ }
            )
        }
        
        item {
            PendingVisitorCard(
                visitorName = "Rajesh Kumar",
                purpose = "Plumbing Work",
                flatNo = "B-205",
                waitTime = "1 min",
                photoUrl = null,
                onCall = { /* TODO */ }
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
        
        items(getRecentGuardActivity()) { activity ->
            GuardActivityCard(activity = activity)
        }
    }
}

@Composable
private fun ActiveVisitorsContent(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize() 
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Active Visitors (8)",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
        
        items(getActiveVisitors()) { visitor ->
            ActiveVisitorCard(visitor = visitor)
        }
    }
}

@Composable
private fun LogsContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "📋",
            style = MaterialTheme.typography.displayLarge
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Entry/Exit Logs",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Coming Soon",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun IncidentsContent(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🚨",
            style = MaterialTheme.typography.displayLarge
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Incident Reports",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Coming Soon",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

// Helper Composables
@Composable
private fun StatCard(
    title: String,
    value: String,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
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
                tint = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun GuardActionButton(
    title: String,
    subtitle: String,
    icon: ImageVector,
    enabled: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    isEmergency: Boolean = false
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = if (isEmergency && enabled) 
                MaterialTheme.colorScheme.errorContainer
            else if (enabled)
                MaterialTheme.colorScheme.surface
            else
                MaterialTheme.colorScheme.surfaceVariant
        ),
        onClick = { if (enabled) onClick() }
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                icon,
                contentDescription = title,
                modifier = Modifier.size(32.dp),
                tint = if (isEmergency && enabled)
                    MaterialTheme.colorScheme.onErrorContainer
                else if (enabled)
                    MaterialTheme.colorScheme.onSurface
                else
                    MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = if (enabled)
                    MaterialTheme.colorScheme.onSurface
                else
                    MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                textAlign = TextAlign.Center
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = if (enabled)
                    MaterialTheme.colorScheme.onSurfaceVariant
                else
                    MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun PendingVisitorCard(
    visitorName: String,
    purpose: String,
    flatNo: String,
    waitTime: String,
    photoUrl: String?,
    onCall: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Photo or placeholder
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Person,
                    contentDescription = "Visitor",
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(24.dp)
                )
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = visitorName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "$purpose • $flatNo",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Waiting for $waitTime",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
            
            IconButton(
                onClick = onCall,
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Icon(Icons.Default.Call, contentDescription = "Call")
            }
        }
    }
}

@Composable 
private fun GuardActivityCard(activity: GuardActivity) {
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
                    .background(
                        when (activity.type) {
                            ActivityType.ENTRY -> MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                            ActivityType.EXIT -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f)
                            ActivityType.DENIED -> MaterialTheme.colorScheme.error.copy(alpha = 0.2f)
                        }
                    )
                    .padding(8.dp),
                tint = when (activity.type) {
                    ActivityType.ENTRY -> MaterialTheme.colorScheme.primary
                    ActivityType.EXIT -> MaterialTheme.colorScheme.secondary  
                    ActivityType.DENIED -> MaterialTheme.colorScheme.error
                }
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = activity.description,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = "${activity.flatNo} • ${activity.time}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun ActiveVisitorCard(visitor: ActiveVisitor) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Photo placeholder
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Person,
                    contentDescription = "Visitor",
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(24.dp)
                )
            }
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = visitor.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "${visitor.purpose} • ${visitor.flatNo}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Entered at ${visitor.entryTime}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            OutlinedButton(
                onClick = { /* TODO: Mark exit */ },
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text("Mark Exit")
            }
        }
    }
}

// Data classes
private data class GuardBottomNavItem(
    val label: String,
    val icon: ImageVector
)

private data class GuardActivity(
    val description: String,
    val flatNo: String,
    val time: String,
    val type: ActivityType,
    val icon: ImageVector
)

private enum class ActivityType {
    ENTRY, EXIT, DENIED
}

private data class ActiveVisitor(
    val name: String,
    val purpose: String,
    val flatNo: String,
    val entryTime: String
)

// Helper functions
private fun getGuardBottomNavItems() = listOf(
    GuardBottomNavItem("Entry", Icons.Default.Login),
    GuardBottomNavItem("Active", Icons.Default.People),
    GuardBottomNavItem("Logs", Icons.Default.List),
    GuardBottomNavItem("Incidents", Icons.Default.Report)
)

private fun getRecentGuardActivity() = listOf(
    GuardActivity(
        description = "John Doe - Food Delivery",
        flatNo = "A-101", 
        time = "5 min ago",
        type = ActivityType.ENTRY,
        icon = Icons.Default.Login
    ),
    GuardActivity(
        description = "Maria Garcia - Visitor Exit",
        flatNo = "B-205",
        time = "12 min ago", 
        type = ActivityType.EXIT,
        icon = Icons.Default.ExitToApp
    ),
    GuardActivity(
        description = "Unknown Person - Access Denied",
        flatNo = "C-304",
        time = "20 min ago",
        type = ActivityType.DENIED,
        icon = Icons.Default.Block
    )
)

private fun getActiveVisitors() = listOf(
    ActiveVisitor("Rajesh Kumar", "Plumbing", "A-101", "10:30 AM"),
    ActiveVisitor("Priya Sharma", "Guest", "B-205", "11:15 AM"),
    ActiveVisitor("Ahmed Ali", "Delivery", "C-304", "11:45 AM"),
    ActiveVisitor("Sarah Johnson", "Cleaning", "D-102", "12:00 PM"),
    ActiveVisitor("Ram Singh", "Cook", "A-105", "12:30 PM"),
    ActiveVisitor("Lisa Chen", "Guest", "B-301", "1:00 PM"),
    ActiveVisitor("David Wilson", "Maintenance", "C-201", "1:15 PM"),
    ActiveVisitor("Anjali Patel", "Babysitter", "D-405", "1:30 PM")
)