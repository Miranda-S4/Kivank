package com.example.kivank.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kivank.presentation.home.HomeView
import com.example.kivank.presentation.login.LoginView
import com.example.kivank.presentation.register.RegisterView

@Composable
fun AppNavigation(){

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login"){
            LoginView(navController = navController)
        }

        composable("register"){
            RegisterView(navController = navController)
        }

        composable("home"){
            HomeView(navController = navController)
        }

    }
}