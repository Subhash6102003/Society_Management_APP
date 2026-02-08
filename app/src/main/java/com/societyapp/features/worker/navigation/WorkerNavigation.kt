package com.societyapp.features.worker.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.societyapp.features.worker.presentation.WorkerDashboard
import com.societyapp.features.worker.presentation.WorkerViewModel
import com.societyapp.features.worker.presentation.TaskDetailScreen
import com.societyapp.features.worker.presentation.WorkerProfileScreen
import com.societyapp.features.worker.presentation.WorkerEarningsScreen
import com.societyapp.features.worker.presentation.WorkerScheduleScreen

/**
 * Navigation routes for Worker module
 */
object WorkerNavigation {
    const val ROUTE = "worker"
    const val DASHBOARD = "worker_dashboard"
    const val TASK_DETAIL = "task_detail/{taskId}/{assignmentId}"
    const val PROFILE = "worker_profile"
    const val EARNINGS = "worker_earnings"
    const val SCHEDULE = "worker_schedule"
    const val TASK_HISTORY = "task_history"
    const val EMERGENCY = "worker_emergency"
    
    fun createTaskDetailRoute(taskId: String, assignmentId: String) = 
        "task_detail/$taskId/$assignmentId"
}

/**
 * Worker navigation graph
 */
fun NavGraphBuilder.workerNavigation(
    navController: NavController,
    workerId: String
) {
    navigation(
        startDestination = WorkerNavigation.DASHBOARD,
        route = WorkerNavigation.ROUTE
    ) {
        // Worker Dashboard
        composable(WorkerNavigation.DASHBOARD) {
            WorkerDashboard(
                onNavigateToAuth = { navController.popBackStack() }
            )
        }
        
        // Task Detail Screen
        composable(WorkerNavigation.TASK_DETAIL) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId") ?: ""
            
            TaskDetailScreen(
                taskId = taskId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        // Worker Profile Screen
        composable(WorkerNavigation.PROFILE) {
            WorkerProfileScreen(
                workerId = workerId,
                onBack = { navController.popBackStack() }
            )
        }
        
        // Worker Earnings Screen
        composable(WorkerNavigation.EARNINGS) {
            WorkerEarningsScreen(
                workerId = workerId,
                onBack = { navController.popBackStack() }
            )
        }
        
        // Worker Schedule Screen
        composable(WorkerNavigation.SCHEDULE) {
            WorkerScheduleScreen(
                workerId = workerId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}

/**
 * Worker Profile Screen Composable
 */
@Composable
private fun WorkerProfileScreen(
    workerId: String,
    onBack: () -> Unit
) {
    // Placeholder implementation - you can expand this
    androidx.compose.foundation.layout.Column {
        androidx.compose.material3.Text("Worker Profile Screen")
        androidx.compose.material3.Text("Worker ID: $workerId")
        androidx.compose.material3.Button(onClick = onBack) {
            androidx.compose.material3.Text("Back")
        }
    }
}

/**
 * Worker Earnings Screen Composable
 */
@Composable
private fun WorkerEarningsScreen(
    workerId: String,
    onBack: () -> Unit
) {
    // Placeholder implementation - you can expand this
    androidx.compose.foundation.layout.Column {
        androidx.compose.material3.Text("Worker Earnings Screen")
        androidx.compose.material3.Text("Worker ID: $workerId")
        androidx.compose.material3.Button(onClick = onBack) {
            androidx.compose.material3.Text("Back")
        }
    }
}

/**
 * Worker Schedule Screen Composable
 */
@Composable
private fun WorkerScheduleScreen(
    workerId: String,
    onBack: () -> Unit
) {
    // Placeholder implementation - you can expand this
    androidx.compose.foundation.layout.Column {
        androidx.compose.material3.Text("Worker Schedule Screen")
        androidx.compose.material3.Text("Worker ID: $workerId")
        androidx.compose.material3.Button(onClick = onBack) {
            androidx.compose.material3.Text("Back")
        }
    }
}