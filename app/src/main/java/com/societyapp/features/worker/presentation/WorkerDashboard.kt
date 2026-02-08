package com.societyapp.features.worker.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.societyapp.features.auth.presentation.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkerDashboard(
    onNavigateToAuth: () -> Unit,
    onNavigateToTaskDetails: ((String) -> Unit)? = null
) {
    val authViewModel: AuthViewModel = hiltViewModel()
    val authState by authViewModel.authState
    val user = authState.currentUser
    
    var selectedBottomNavItem by remember { mutableIntStateOf(0) }
    var isOnDuty by remember { mutableStateOf(true) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Service Dashboard",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isOnDuty) "🟢 Available" else "🔴 Off Duty",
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
                    
                    IconButton(
                        onClick = {
                            authViewModel.signOut()
                            onNavigateToAuth()
                        }
                    ) {
                        Icon(
                            Icons.Default.AccountCircle,
                            contentDescription = "Profile"
                        )
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                getWorkerBottomNavItems().forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedBottomNavItem == index,
                        onClick = { selectedBottomNavItem = index },
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) }
                    )
                }
            }
        },
        floatingActionButton = {
            if (selectedBottomNavItem == 0 && isOnDuty) {
                FloatingActionButton(
                    onClick = { /* Start new task or check-in */ }
                ) {
                    Icon(
                        Icons.Default.AddTask,
                        contentDescription = "Check In"
                    )
                }
            }
        }
    ) { paddingValues ->
        when (selectedBottomNavItem) {
            0 -> AssignedTasksContent(
                modifier = Modifier.padding(paddingValues),
                isOnDuty = isOnDuty,
                onTaskClick = { onNavigateToTaskDetails?.invoke(it) }
            )
            1 -> TaskHistoryContent(modifier = Modifier.padding(paddingValues))
            2 -> WorkerProfileContent(
                modifier = Modifier.padding(paddingValues),
                user = user,
                onSignOut = {
                    authViewModel.signOut()
                    onNavigateToAuth()
                }
            )
        }
    }
}

@Composable
private fun AssignedTasksContent(
    modifier: Modifier = Modifier,
    isOnDuty: Boolean,
    onTaskClick: (String) -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Status Card
        item {
            WorkStatusCard(
                isOnDuty = isOnDuty,
                tasksToday = 5,
                completedToday = 2
            )
        }
        
        // Today's Tasks Section
        item {
            Text(
                text = "Today's Tasks",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
        
        // Sample tasks
        items(getSampleTasks()) { task ->
            TaskCard(
                task = task,
                onClick = { onTaskClick(task.id) }
            )
        }
        
        if (!isOnDuty) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Default.Warning,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Off Duty Mode",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "You are currently off duty. Toggle the switch to start receiving new tasks.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TaskHistoryContent(
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Task History",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
        
        items(getSampleCompletedTasks()) { task ->
            CompletedTaskCard(task = task)
        }
    }
}

@Composable
private fun WorkerProfileContent(
    modifier: Modifier = Modifier,
    user: com.societyapp.data.models.User?,
    onSignOut: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Profile Header
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier
                        .size(80.dp)
                        .background(
                            MaterialTheme.colorScheme.primaryContainer,
                            CircleShape
                        )
                        .padding(20.dp),
                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = user?.name ?: "Worker Name",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                
                Text(
                    text = user?.role?.toString() ?: "Service Worker",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                Text(
                    text = user?.phone ?: "+91 98765 43210",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Stats Cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatsCard(
                title = "Tasks Today",
                value = "5",
                modifier = Modifier.weight(1f)
            )
            StatsCard(
                title = "Completed",
                value = "2",
                modifier = Modifier.weight(1f)
            )
            StatsCard(
                title = "Rating",
                value = "4.8★",
                modifier = Modifier.weight(1f)
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Settings Options
        WorkerSettingsSection(onSignOut = onSignOut)
    }
}

@Composable
private fun WorkStatusCard(
    isOnDuty: Boolean,
    tasksToday: Int,
    completedToday: Int
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isOnDuty) 
                MaterialTheme.colorScheme.primaryContainer 
            else 
                MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                if (isOnDuty) Icons.Default.CheckCircle else Icons.Default.Cancel,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = if (isOnDuty) 
                    MaterialTheme.colorScheme.primary 
                else 
                    MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isOnDuty) "On Duty" else "Off Duty",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isOnDuty) 
                        "Ready to receive tasks" 
                    else 
                        "Not accepting tasks",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "$completedToday/$tasksToday",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Tasks Today",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun TaskCard(
    task: WorkerTask,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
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
                        text = task.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    Text(
                        text = "${task.category} • ${task.flatNumber}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                // Priority indicator
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            when (task.priority) {
                                "High" -> MaterialTheme.colorScheme.errorContainer
                                "Medium" -> MaterialTheme.colorScheme.secondaryContainer
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            }
                        )
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = task.priority,
                        style = MaterialTheme.typography.labelSmall,
                        color = when (task.priority) {
                            "High" -> MaterialTheme.colorScheme.onErrorContainer
                            "Medium" -> MaterialTheme.colorScheme.onSecondaryContainer
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = task.description,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Schedule,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = task.scheduledTime,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                Button(
                    onClick = onClick,
                    modifier = Modifier.height(32.dp)
                ) {
                    Text("Start Task")
                }
            }
        }
    }
}

@Composable
private fun CompletedTaskCard(
    task: WorkerTask
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.CheckCircle,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            
            Spacer(modifier = Modifier.width(12.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = "${task.category} • ${task.flatNumber}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Completed at ${task.completedTime}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Text(
                text = task.rating ?: "No rating",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun StatsCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun WorkerSettingsSection(
    onSignOut: () -> Unit
) {
    Column {
        Text(
            text = "Settings",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        SettingItem(
            icon = Icons.Default.Notifications,
            title = "Notifications",
            subtitle = "Task alerts and updates",
            onClick = { }
        )
        
        SettingItem(
            icon = Icons.Default.Schedule,
            title = "Availability",
            subtitle = "Set your working hours",
            onClick = { }
        )
        
        SettingItem(
            icon = Icons.Default.Help,
            title = "Help & Support",
            subtitle = "Get help and contact support",
            onClick = { }
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        SettingItem(
            icon = Icons.Default.Logout,
            title = "Sign Out",
            subtitle = "Sign out of your account",
            onClick = onSignOut,
            isDestructive = true
        )
    }
}

@Composable
private fun SettingItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    isDestructive: Boolean = false
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = if (isDestructive) 
                    MaterialTheme.colorScheme.error 
                else 
                    MaterialTheme.colorScheme.onSurface
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (isDestructive) 
                        MaterialTheme.colorScheme.error 
                    else 
                        MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Icon(
                Icons.Default.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// Data Classes
private data class WorkerTask(
    val id: String,
    val title: String,
    val description: String,
    val category: String,
    val priority: String,
    val flatNumber: String,
    val scheduledTime: String,
    val completedTime: String? = null,
    val rating: String? = null
)

private data class BottomNavItem(
    val label: String,
    val icon: ImageVector
)

// Sample Data
private fun getSampleTasks() = listOf(
    WorkerTask(
        id = "1",
        title = "Fix Kitchen Tap Leak",
        description = "Kitchen tap is leaking continuously. Need immediate attention.",
        category = "Plumbing",
        priority = "High",
        flatNumber = "A-501",
        scheduledTime = "10:00 AM"
    ),
    WorkerTask(
        id = "2", 
        title = "Electrical Socket Repair",
        description = "Bedroom electrical socket not working. No power output.",
        category = "Electrical",
        priority = "Medium",
        flatNumber = "B-203",
        scheduledTime = "2:00 PM"
    ),
    WorkerTask(
        id = "3",
        title = "AC Service",
        description = "Regular AC maintenance and filter cleaning required.",
        category = "HVAC",
        priority = "Low",
        flatNumber = "C-102",
        scheduledTime = "4:00 PM"
    )
)

private fun getSampleCompletedTasks() = listOf(
    WorkerTask(
        id = "c1",
        title = "Bathroom Cleaning",
        description = "Deep cleaning of master bathroom",
        category = "Cleaning",
        priority = "Low",
        flatNumber = "A-301",
        scheduledTime = "9:00 AM",
        completedTime = "10:30 AM",
        rating = "5.0★"
    ),
    WorkerTask(
        id = "c2",
        title = "Door Lock Repair",
        description = "Front door lock mechanism repair",
        category = "Carpentry",
        priority = "Medium",
        flatNumber = "B-105",
        scheduledTime = "11:00 AM", 
        completedTime = "12:15 PM",
        rating = "4.5★"
    )
)

private fun getWorkerBottomNavItems() = listOf(
    BottomNavItem("Tasks", Icons.Default.Assignment),
    BottomNavItem("History", Icons.Default.History),
    BottomNavItem("Profile", Icons.Default.Person)
)