package com.example.kivank.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kivank.presentation.SessionViewModel
import com.example.kivank.presentation.home.HomeView
import com.example.kivank.presentation.login.LoginView
import com.example.kivank.presentation.profile.ProfileView
import com.example.kivank.presentation.register.RegisterView
import com.example.kivank.presentation.savings.SavingsView
import com.example.kivank.presentation.transfer.TransferView

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val sessionViewModel: SessionViewModel = viewModel()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginView(navController = navController, sessionViewModel = sessionViewModel)
        }
        composable("register") {
            RegisterView(navController = navController)
        }
        composable("home") {
            HomeView(navController = navController, sessionViewModel = sessionViewModel)
        }
        composable(route = "profile"){
            ProfileView(navController = navController, sessionViewModel = sessionViewModel)
        }
        composable(route = "transfer"){
            TransferView(navController = navController, sessionViewModel = sessionViewModel)
        }
        composable(route = "savings"){
            SavingsView(navController = navController, sessionViewModel = sessionViewModel)
        }
    }
}