package com.societyapp.presentation.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.societyapp.data.models.UserRole
import com.societyapp.features.auth.presentation.*
import com.societyapp.features.resident.presentation.ResidentDashboard
import com.societyapp.features.guard.presentation.GuardDashboard
import com.societyapp.features.admin.presentation.AdminDashboard
import com.societyapp.features.worker.navigation.workerNavigation
import com.societyapp.features.worker.navigation.WorkerNavigation
import com.societyapp.features.visitor.presentation.VisitorEntryScreen
import com.societyapp.utils.CameraScreen
import com.societyapp.presentation.payments.PaymentsScreen

@Composable
fun SocietyAppNavigation() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = hiltViewModel()
    val authState by authViewModel.authState
    
    // Check authentication status on app start
    LaunchedEffect(Unit) {
        authViewModel.checkAuthenticationStatus()
    }
    
    NavHost(
        navController = navController,
        startDestination = when {
            authState.isAuthenticated && !authState.needsOnboarding -> {
                when (authState.currentUser?.role) {
                    UserRole.RESIDENT -> "resident_dashboard"
                    UserRole.SECURITY_GUARD -> "guard_dashboard"
                    UserRole.ADMIN -> "admin_dashboard"
                    UserRole.MAINTENANCE_STAFF -> "maintenance_dashboard" 
                    UserRole.WORKER -> WorkerNavigation.ROUTE
                    else -> "login"
                }
            }
            authState.isAuthenticated && authState.needsOnboarding -> "onboarding"
            authState.otpSent -> "otp_verification"
            else -> "login"
        }
    ) {
        
        // Authentication Flow
        composable("login") {
            LoginScreen(
                onNavigateToOTP = {
                    navController.navigate("otp_verification") {
                        popUpTo("login") { inclusive = false }
                    }
                }
            )
        }
        
        composable("otp_verification") {
            OTPVerificationScreen(
                onNavigateToOnboarding = {
                    navController.navigate("onboarding") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onNavigateToDashboard = {
                    val route = when (authState.currentUser?.role) {
                        UserRole.RESIDENT -> "resident_dashboard"
                        UserRole.SECURITY_GUARD -> "guard_dashboard"
                        UserRole.ADMIN -> "admin_dashboard"
                        UserRole.MAINTENANCE_STAFF -> "maintenance_dashboard"
                        UserRole.WORKER -> WorkerNavigation.ROUTE
                        else -> "login"
                    }
                    navController.navigate(route) {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable("onboarding") {
            OnboardingScreen(
                onNavigateToDashboard = {
                    val route = when (authState.currentUser?.role) {
                        UserRole.RESIDENT -> "resident_dashboard"
                        UserRole.SECURITY_GUARD -> "guard_dashboard"
                        UserRole.ADMIN -> "admin_dashboard"
                        UserRole.MAINTENANCE_STAFF -> "maintenance_dashboard"
                        UserRole.WORKER -> WorkerNavigation.ROUTE
                        else -> "login"
                    }
                    navController.navigate(route) {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        // Role-based Dashboards
        composable("resident_dashboard") {
            ResidentDashboard(
                onNavigateToAuth = {
                    authViewModel.signOut()
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onNavigateToPayments = { userId ->
                    navController.navigate("payments/$userId")
                },
                userId = authState.currentUser?.userId ?: ""
            )
        }
        
        composable("guard_dashboard") {
            GuardDashboard(
                onNavigateToAuth = {
                    authViewModel.signOut()
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onNavigateToVisitorEntry = {
                    navController.navigate("visitor_entry")
                },
                onNavigateToCamera = {
                    navController.navigate("camera")
                }
            )
        }
        
        composable("admin_dashboard") {
            AdminDashboard(
                onNavigateToAuth = {
                    authViewModel.signOut()
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        
        // Placeholder for other dashboards
        composable("maintenance_dashboard") {
            PlaceholderDashboard(
                title = "Maintenance Dashboard",
                role = "Maintenance Staff",
                onNavigateToAuth = {
                    authViewModel.signOut()
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        
        composable("worker_dashboard") {
            PlaceholderDashboard(
                title = "Worker Dashboard",
                role = "Service Worker",
                onNavigateToAuth = {
                    authViewModel.signOut()
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        
        // Worker Navigation Graph
        authState.currentUser?.userId?.let { workerId ->
            workerNavigation(
                navController = navController,
                workerId = workerId
            )
        }
        
        // Visitor Management
        composable("visitor_entry") {
            VisitorEntryScreen(
                guardId = authState.currentUser?.userId ?: "",
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable("camera") {
            CameraScreen(
                onImageCaptured = { imageUri ->
                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("captured_image", imageUri)
                    navController.popBackStack()
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        // Payments System
        composable("payments/{userId}") { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: ""
            PaymentsScreen(
                userId = userId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Composable  
private fun PlaceholderDashboard(
    title: String,
    role: String,
    onNavigateToAuth: () -> Unit
) {
    androidx.compose.material3.Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        androidx.compose.foundation.layout.Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            androidx.compose.material3.Text(
                text = "🚧",
                fontSize = 64.sp
            )
            androidx.compose.material3.Text(
                text = title,
                style = androidx.compose.material3.MaterialTheme.typography.headlineMedium,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                modifier = androidx.compose.ui.Modifier.padding(bottom = 8.dp)
            )
            androidx.compose.material3.Text(
                text = "Coming Soon for $role",
                style = androidx.compose.material3.MaterialTheme.typography.bodyLarge,
                modifier = androidx.compose.ui.Modifier.padding(bottom = 32.dp)
            )
            androidx.compose.material3.Button(
                onClick = onNavigateToAuth
            ) {
                androidx.compose.material3.Text("Sign Out")
            }
        }
    }
}