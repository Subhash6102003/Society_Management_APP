package com.societyapp.features.worker.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDetailScreen(
    taskId: String,
    onNavigateBack: () -> Unit,
    onNavigateToCamera: (() -> Unit)? = null,
    viewModel: WorkerViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val assignedTasks by viewModel.assignedTasks.collectAsStateWithLifecycle()
    
    // Find the task by ID
    val task = assignedTasks.find { it.id == taskId } ?: return
    
    var showProgressDialog by remember { mutableStateOf(false) }
    var showCompleteDialog by remember { mutableStateOf(false) }
    var progressNotes by remember { mutableStateOf("") }
    var completionNotes by remember { mutableStateOf("") }
    
    // Handle success/error messages
    uiState.successMessage?.let { message ->
        LaunchedEffect(message) {
            viewModel.clearSuccessMessage()
        }
    }
    
    uiState.error?.let { error ->
        LaunchedEffect(error) {
            viewModel.clearError()
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Task Details") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (task.status == TaskStatus.IN_PROGRESS) {
                        IconButton(onClick = { onNavigateToCamera?.invoke() }) {
                            Icon(Icons.Default.CameraAlt, contentDescription = "Take Photo")
                        }
                    }
                }
            )
        },
        bottomBar = {
            TaskActionButtons(
                task = task,
                onStartTask = { viewModel.startTask(taskId) },
                onUpdateProgress = { showProgressDialog = true },
                onCompleteTask = { showCompleteDialog = true },
                isLoading = uiState.isLoading
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Task Header
            item {
                TaskHeaderCard(task = task)
            }
            
            // Customer Details
            item {
                CustomerDetailsCard(task = task)
            }
            
            // Task Description
            item {
                TaskDescriptionCard(task = task)
            }
            
            // Progress Notes
            if (!task.progressNotes.isNullOrEmpty()) {
                item {
                    ProgressNotesCard(notes = task.progressNotes)
                }
            }
            
            // Attachments
            if (task.attachmentUrls.isNotEmpty()) {
                item {
                    AttachmentsCard(attachments = task.attachmentUrls)
                }
            }
            
            // Timeline
            item {
                TaskTimelineCard(task = task)
            }
        }
    }
    
    // Progress Update Dialog
    if (showProgressDialog) {
        UpdateProgressDialog(
            currentNotes = task.progressNotes ?: "",
            onDismiss = { 
                showProgressDialog = false
                progressNotes = ""
            },
            onConfirm = { notes ->
                viewModel.updateTaskProgress(taskId, notes)
                showProgressDialog = false
                progressNotes = ""
            }
        )
    }
    
    // Complete Task Dialog
    if (showCompleteDialog) {
        CompleteTaskDialog(
            onDismiss = {
                showCompleteDialog = false
                completionNotes = ""
            },
            onConfirm = { notes ->
                viewModel.completeTask(taskId, notes)
                showCompleteDialog = false
                completionNotes = ""
            }
        )
    }
}

@Composable
private fun TaskHeaderCard(
    task: ServiceTaskEntity
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = when (task.priority) {
                TaskPriority.EMERGENCY -> MaterialTheme.colorScheme.errorContainer
                TaskPriority.HIGH -> MaterialTheme.colorScheme.secondaryContainer
                else -> MaterialTheme.colorScheme.surfaceVariant
            }
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = task.title,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    Text(
                        text = "${task.category.displayName} • ${task.flatNumber}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                // Priority and Status badges
                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    PriorityBadge(priority = task.priority)
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    StatusBadge(status = task.status)
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Task metrics
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                TaskMetric(
                    label = "Estimated",
                    value = "${task.estimatedDuration} min"
                )
                
                TaskMetric(
                    label = "Created",
                    value = formatTime(task.createdAt)
                )
                
                if (task.scheduledDate != 0L) {
                    TaskMetric(
                        label = "Scheduled",
                        value = formatTime(task.scheduledDate)
                    )
                }
            }
        }
    }
}

@Composable
private fun CustomerDetailsCard(
    task: ServiceTaskEntity
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Customer Details",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            CustomerDetailItem(
                icon = Icons.Default.Person,
                label = "Requested by",
                value = task.requestedBy
            )
            
            CustomerDetailItem(
                icon = Icons.Default.Home,
                label = "Flat Number",
                value = task.flatNumber
            )
            
            CustomerDetailItem(
                icon = Icons.Default.Phone,
                label = "Contact",
                value = task.contactPhone,
                isClickable = true
            )
        }
    }
}

@Composable
private fun TaskDescriptionCard(
    task: ServiceTaskEntity
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Task Description",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = task.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ProgressNotesCard(
    notes: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.EditNote,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                
                Spacer(modifier = Modifier.width(8.dp))
                
                Text(
                    text = "Progress Notes",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = notes,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

@Composable
private fun AttachmentsCard(
    attachments: List<String>
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Attachments (${attachments.size})",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(attachments) { url ->
                    AsyncImage(
                        model = url,
                        contentDescription = "Task attachment",
                        modifier = Modifier
                            .size(80.dp)
                            .clip(RoundedCornerShape(8.dp)),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
    }
}

@Composable
private fun TaskTimelineCard(
    task: ServiceTaskEntity
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Timeline",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            TimelineItem(
                icon = Icons.Default.Create,
                title = "Task Created",
                timestamp = task.createdAt,
                isCompleted = true
            )
            
            if (task.assignedAt != null) {
                TimelineItem(
                    icon = Icons.Default.Assignment,
                    title = "Assigned to Worker",
                    timestamp = task.assignedAt,
                    isCompleted = true
                )
            }
            
            if (task.startedAt != null) {
                TimelineItem(
                    icon = Icons.Default.PlayArrow,
                    title = "Task Started",
                    timestamp = task.startedAt,
                    isCompleted = true
                )
            }
            
            if (task.completedAt != null) {
                TimelineItem(
                    icon = Icons.Default.CheckCircle,
                    title = "Task Completed",
                    timestamp = task.completedAt,
                    isCompleted = true
                )
            } else if (task.status == TaskStatus.IN_PROGRESS) {
                TimelineItem(
                    icon = Icons.Default.Schedule,
                    title = "In Progress...",
                    timestamp = null,
                    isCompleted = false,
                    isCurrent = true
                )
            }
        }
    }
}

@Composable
private fun TaskActionButtons(
    task: ServiceTaskEntity,
    onStartTask: () -> Unit,
    onUpdateProgress: () -> Unit,
    onCompleteTask: () -> Unit,
    isLoading: Boolean
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        tonalElevation = 8.dp
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (task.status) {
                TaskStatus.ASSIGNED -> {
                    Button(
                        onClick = onStartTask,
                        modifier = Modifier.weight(1f),
                        enabled = !isLoading
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(16.dp),
                                strokeWidth = 2.dp
                            )
                        } else {
                            Icon(Icons.Default.PlayArrow, contentDescription = null)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Start Task")
                        }
                    }
                }
                
                TaskStatus.IN_PROGRESS -> {
                    OutlinedButton(
                        onClick = onUpdateProgress,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.EditNote, contentDescription = null)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Update Progress")
                    }
                    
                    Button(
                        onClick = onCompleteTask,
                        modifier = Modifier.weight(1f),
                        enabled = !isLoading
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(16.dp),
                                strokeWidth = 2.dp
                            )
                        } else {
                            Icon(Icons.Default.CheckCircle, contentDescription = null)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Complete")
                        }
                    }
                }
                
                TaskStatus.COMPLETED -> {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Task Completed",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
                
                else -> {
                    // Other statuses
                }
            }
        }
    }
}

// Helper Composables
@Composable
private fun PriorityBadge(priority: TaskPriority) {
    val (color, textColor) = when (priority) {
        TaskPriority.EMERGENCY -> MaterialTheme.colorScheme.error to MaterialTheme.colorScheme.onError
        TaskPriority.HIGH -> MaterialTheme.colorScheme.secondary to MaterialTheme.colorScheme.onSecondary
        TaskPriority.MEDIUM -> MaterialTheme.colorScheme.tertiary to MaterialTheme.colorScheme.onTertiary
        TaskPriority.LOW -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurfaceVariant
    }
    
    Surface(
        color = color,
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = priority.displayName,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall,
            color = textColor
        )
    }
}

@Composable
private fun StatusBadge(status: TaskStatus) {
    val color = when (status) {
        TaskStatus.ASSIGNED -> MaterialTheme.colorScheme.secondaryContainer
        TaskStatus.IN_PROGRESS -> MaterialTheme.colorScheme.primaryContainer
        TaskStatus.COMPLETED -> MaterialTheme.colorScheme.primaryContainer
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    
    Surface(
        color = color,
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = status.displayName,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@Composable
private fun TaskMetric(
    label: String,
    value: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun CustomerDetailItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    isClickable: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            icon,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = if (isClickable) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
            )
        }
        
        if (isClickable) {
            Icon(
                Icons.Default.Phone,
                contentDescription = "Call",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun TimelineItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    timestamp: Long?,
    isCompleted: Boolean,
    isCurrent: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = androidx.compose.foundation.shape.CircleShape,
            color = when {
                isCurrent -> MaterialTheme.colorScheme.primary
                isCompleted -> MaterialTheme.colorScheme.primaryContainer
                else -> MaterialTheme.colorScheme.surfaceVariant
            },
            modifier = Modifier.size(32.dp)
        ) {
            Icon(
                icon,
                contentDescription = null,
                modifier = Modifier.padding(6.dp),
                tint = when {
                    isCurrent -> MaterialTheme.colorScheme.onPrimary
                    isCompleted -> MaterialTheme.colorScheme.primary
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                }
            )
        }
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Normal
            )
            
            if (timestamp != null) {
                Text(
                    text = formatDateTime(timestamp),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// Dialogs
@Composable
private fun UpdateProgressDialog(
    currentNotes: String,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var notes by remember { mutableStateOf(currentNotes) }
    
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Update Progress") },
        text = {
            Column {
                Text("Add progress notes for this task:")
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    placeholder = { Text("Enter progress notes...") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    maxLines = 5
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(notes) },
                enabled = notes.isNotBlank()
            ) {
                Text("Update")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Composable
private fun CompleteTaskDialog(
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit
) {
    var notes by remember { mutableStateOf("") }
    
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Complete Task") },
        text = {
            Column {
                Text("Add completion notes (optional):")
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    placeholder = { Text("Enter completion notes...") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    maxLines = 5
                )
            }
        },
        confirmButton = {
            Button(onClick = { onConfirm(notes) }) {
                Text("Complete Task")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

// Utility functions
private fun formatTime(timestamp: Long): String {
    return java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault())
        .format(java.util.Date(timestamp))
}

private fun formatDateTime(timestamp: Long): String {
    return java.text.SimpleDateFormat("MMM dd, HH:mm", java.util.Locale.getDefault())
        .format(java.util.Date(timestamp))
}