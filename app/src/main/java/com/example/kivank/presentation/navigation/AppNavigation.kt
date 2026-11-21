package com.example.kivank.presentation.navigation

import androidx.navigation.compose.rememberNavController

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