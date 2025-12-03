package com.example.laboratorio16.taskmanager.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.laboratorio16.taskmanager.ui.screens.LoginScreen
import com.example.laboratorio16.taskmanager.ui.screens.RegisterScreen
import com.example.laboratorio16.taskmanager.ui.screens.TaskListScreen
import com.example.laboratorio16.taskmanager.ui.screens.TaskScreen
import com.example.laboratorio16.taskmanager.viewmodel.AuthViewModel
import com.example.laboratorio16.taskmanager.viewmodel.TaskViewModel

@Composable
fun TaskManagerApp() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()
    val taskViewModel: TaskViewModel = viewModel()

    val startDestination = if (authViewModel.user.value != null) "task_list" else "login"

    NavHost(navController = navController, startDestination = startDestination) {
        composable("login") {
            LoginScreen(navController, authViewModel)
        }
        composable("register") {
            RegisterScreen(navController, authViewModel)
        }
        composable("task_list") {
            TaskListScreen(navController, taskViewModel, authViewModel)
        }
        composable("task_detail/{taskId}") { backStackEntry ->
            val taskId = backStackEntry.arguments?.getString("taskId")
            TaskScreen(navController, taskViewModel, taskId)
        }
    }
}
