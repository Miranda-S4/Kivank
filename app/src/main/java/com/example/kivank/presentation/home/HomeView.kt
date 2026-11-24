package com.example.kivank.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kivank.R
import com.example.kivank.presentation.SessionViewModel
import com.example.kivank.presentation.components.ActionButton
import com.example.kivank.presentation.components.ShowMessageAlertDialog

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
    var amountText by remember { mutableStateOf("") }
    var showMessageAlert by remember { mutableStateOf(false) }
    var titleDialog by remember { mutableIntStateOf(0) }
    var messageDialog by remember { mutableIntStateOf(0) }


    if (showMessageAlert) {
        ShowMessageAlertDialog(
            onConfirmation = { showMessageAlert = false },
            dialogTitle = titleDialog,
            dialogText = messageDialog
        )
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
        OutlinedTextField(
            value = amountText,
            onValueChange = { amountText = it },
            label = { Text("Monto") },
            modifier = Modifier.fillMaxWidth()
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ActionButton(
                textRes = R.string.btn_deposit,
                modifier = Modifier.weight(1f),
                onClick = {
                    val amount = amountText.toDoubleOrNull() ?: 0.0
                    viewModel.deposit(sessionViewModel.identificationNumber,amount){success, msg -> titleDialog = if (success) R.string.dialog_success_title else R.string.dialog_error_title
                        messageDialog = msg
                        showMessageAlert = true
                        amountText = ""
                    }
                }

            )

            ActionButton(
                textRes = R.string.btn_withdraw,
                modifier = Modifier.weight(1f),
                onClick = {
                    val amount = amountText.toDoubleOrNull() ?: 0.0
                    viewModel.withdraw(sessionViewModel.identificationNumber,amount){success, msg -> titleDialog = if (success) R.string.dialog_success_title else R.string.dialog_error_title
                        messageDialog = msg
                        showMessageAlert = true
                        amountText = ""
                    }
                }

            )


        }

        Spacer(modifier = Modifier.height(24.dp))

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = {
            sessionViewModel.identificationNumber = ""
            navController.navigate("login")
        }) {
            Text("Cerrar sesión")
        }
    }
}