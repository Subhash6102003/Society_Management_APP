@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.societyapp.features.visitor.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.societyapp.data.models.VisitorPurpose
import com.societyapp.utils.CameraScreen
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VisitorEntryScreen(
    guardId: String,
    onNavigateBack: () -> Unit
) {
    val viewModel: VisitorViewModel = hiltViewModel()
    val entryState by viewModel.visitorEntryState
    
    var showCamera by remember { mutableStateOf(false) }
    var showSuccessDialog by remember { mutableStateOf(false) }
    
    LaunchedEffect(entryState.successMessage) {
        if (entryState.successMessage != null) {
            showSuccessDialog = true
        }
    }
    
    when {
        showCamera -> {
            CameraScreen(
                onImageCaptured = { imagePath ->
                    viewModel.setVisitorPhoto(imagePath)
                    showCamera = false
                },
                onNavigateBack = { showCamera = false },
                title = "Capture Visitor Photo"
            )
        }
        
        entryState.showDetailsForm -> {
            VisitorDetailsForm(
                entryState = entryState,
                onUpdateDetails = { name, phone, purpose, flatNo, tower, vehicle, remarks ->
                    viewModel.updateVisitorDetails(name, phone, purpose, flatNo, tower, vehicle, remarks)
                },
                onSubmit = { viewModel.submitVisitorEntry() },
                onNavigateBack = {
                    viewModel.clearState()
                    onNavigateBack()
                },
                onRetakePhoto = { showCamera = true }
            )
        }
        
        else -> {
            VisitorEntryLanding(
                guardId = guardId,
                onStartEntry = {
                    viewModel.startVisitorEntry(guardId)
                    showCamera = true
                },
                onNavigateBack = onNavigateBack
            )
        }
    }
    
    // Success Dialog
    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = {
                showSuccessDialog = false
                viewModel.clearState()
                onNavigateBack()
            },
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.CheckCircle,
                        contentDescription = "Success",
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Entry Successful")
                }
            },
            text = {
                Text(entryState.successMessage ?: "")
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSuccessDialog = false
                        viewModel.clearState()
                        onNavigateBack()
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }
    
    // Error handling
    entryState.error?.let { error ->
        LaunchedEffect(error) {
            // Show error snackbar or dialog
            // For now, we'll just clear it after showing
            kotlinx.coroutines.delay(3000)
            viewModel.clearError()
        }
    }
}

@Composable
private fun VisitorEntryLanding(
    guardId: String,
    onStartEntry: () -> Unit,
    onNavigateBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Visitor Entry") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            
            // Camera Icon
            Card(
                modifier = Modifier
                    .size(120.dp)
                    .padding(bottom = 32.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Icon(
                        Icons.Default.CameraAlt,
                        contentDescription = "Camera",
                        modifier = Modifier.size(48.dp),
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
            
            Text(
                text = "New Visitor Entry",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "Capture visitor photo and details for security log",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(48.dp))
            
            Button(
                onClick = onStartEntry,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Icon(Icons.Default.CameraAlt, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Start Entry Process", style = MaterialTheme.typography.titleMedium)
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Quick instructions
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "📋 Entry Process",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    val steps = listOf(
                        "1. Capture visitor photo",
                        "2. Fill in visitor details",
                        "3. Select flat number",
                        "4. Submit for resident approval"
                    )
                    
                    steps.forEach { step ->
                        Text(
                            text = step,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun VisitorDetailsForm(
    entryState: VisitorEntryState,
    onUpdateDetails: (String?, String?, VisitorPurpose?, String?, String?, String?, String?) -> Unit,
    onSubmit: () -> Unit,
    onNavigateBack: () -> Unit,
    onRetakePhoto: () -> Unit
) {
    var expandedPurpose by remember { mutableStateOf(false) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Visitor Details") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            
            item {
                // Photo Preview
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Visitor Photo",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        Box(
                            modifier = Modifier
                                .size(120.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.surfaceVariant)
                                .clickable { onRetakePhoto() },
                            contentAlignment = Alignment.Center
                        ) {
                            if (entryState.photoPath.isNotEmpty()) {
                                AsyncImage(
                                    model = File(entryState.photoPath),
                                    contentDescription = "Visitor Photo",
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(RoundedCornerShape(12.dp))
                                )
                            } else {
                                Icon(
                                    Icons.Default.Person,
                                    contentDescription = "No Photo",
                                    modifier = Modifier.size(48.dp),
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        TextButton(onClick = onRetakePhoto) {
                            Text("Retake Photo")
                        }
                    }
                }
            }
            
            item {
                // Visitor Name
                OutlinedTextField(
                    value = entryState.visitorName,
                    onValueChange = { onUpdateDetails(it, null, null, null, null, null, null) },
                    label = { Text("Visitor Name*") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            
            item {
                // Phone Number
                OutlinedTextField(
                    value = entryState.phoneNumber,
                    onValueChange = { onUpdateDetails(null, it, null, null, null, null, null) },
                    label = { Text("Phone Number*") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    prefix = { Text("+91 ") }
                )
            }
            
            item {
                // Purpose Dropdown
                ExposedDropdownMenuBox(
                    expanded = expandedPurpose,
                    onExpandedChange = { expandedPurpose = !expandedPurpose }
                ) {
                    OutlinedTextField(
                        value = entryState.purpose.name,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Purpose of Visit*") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedPurpose) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )
                    
                    ExposedDropdownMenu(
                        expanded = expandedPurpose,
                        onDismissRequest = { expandedPurpose = false }
                    ) {
                        VisitorPurpose.values().forEach { purpose ->
                            DropdownMenuItem(
                                text = { Text(getPurposeDisplayName(purpose)) },
                                onClick = {
                                    onUpdateDetails(null, null, purpose, null, null, null, null)
                                    expandedPurpose = false
                                }
                            )
                        }
                    }
                }
            }
            
            item {
                // Flat and Tower
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = entryState.flatNo,
                        onValueChange = { onUpdateDetails(null, null, null, it, null, null, null) },
                        label = { Text("Flat No*") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    
                    OutlinedTextField(
                        value = entryState.tower,
                        onValueChange = { onUpdateDetails(null, null, null, null, it, null, null) },
                        label = { Text("Tower*") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            
            item {
                // Vehicle Number
                OutlinedTextField(
                    value = entryState.vehicleNumber,
                    onValueChange = { onUpdateDetails(null, null, null, null, null, it, null) },
                    label = { Text("Vehicle Number (Optional)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            
            item {
                // Remarks
                OutlinedTextField(
                    value = entryState.remarks,
                    onValueChange = { onUpdateDetails(null, null, null, null, null, null, it) },
                    label = { Text("Remarks (Optional)") },
                    maxLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            
            item {
                Spacer(modifier = Modifier.height(16.dp))
                
                Button(
                    onClick = onSubmit,
                    enabled = !entryState.isLoading,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                ) {
                    if (entryState.isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    } else {
                        Icon(Icons.Default.Send, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Submit Entry")
                    }
                }
            }
            
            item {
                // Info Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "🔔 What happens next?",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "• Notification sent to residents\n• Visitor waits for approval\n• Entry logged in system\n• Security informed of status",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

private fun getPurposeDisplayName(purpose: VisitorPurpose): String {
    return when (purpose) {
        VisitorPurpose.GUEST -> "Guest Visit"
        VisitorPurpose.DELIVERY -> "Delivery"
        VisitorPurpose.WORKER -> "Service Worker"
        VisitorPurpose.MAINTENANCE -> "Maintenance"
        VisitorPurpose.VENDOR -> "Vendor/Supplier"
        VisitorPurpose.OTHER -> "Other"
    }
}