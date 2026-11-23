package com.example.kivank.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kivank.presentation.SessionViewModel


@Composable
fun HomeView(
    navController: NavController,
    sessionViewModel: SessionViewModel,
    viewModel: HomeViewModel = viewModel()
) {
    remember {
        viewModel.loadUser(sessionViewModel.identificationNumber)
        viewModel.loadAccount(sessionViewModel.identificationNumber)
        true
    }

    if (viewModel.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Hola, ${viewModel.fullName}", fontSize = 28.sp)
        Text(text = "tipo de cuenta: ${viewModel.accountType}")
        Text(text = "Saldo disponible:${viewModel.balance}")
        Spacer(modifier = Modifier.height(16.dp))

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = {
            navController.navigate("login") {
                popUpTo(0) { inclusive = true }
            }
        }) {
            Text("Cerrar sesión")
        }
    }
}