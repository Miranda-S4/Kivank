package com.example.kivank.presentation.transfer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kivank.R
import com.example.kivank.data.repository.FakeAccountRepositoryImpl
import com.example.kivank.presentation.SessionViewModel
import com.example.kivank.presentation.components.ActionButton
import com.example.kivank.presentation.components.ShowMessageAlertDialog

@Composable
fun TransferView(
    navController: NavController,
    sessionViewModel: SessionViewModel,
    viewModel: TransferViewModel = viewModel()
) {
    var toDocument by remember { mutableStateOf("") }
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
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = stringResource(id = R.string.transfer_title),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )


        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = toDocument,
            onValueChange = { toDocument = it },
            label = { Text(stringResource(id = R.string.label_destination_account)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = amountText,
            onValueChange = { amountText = it },
            label = { Text(stringResource(id = R.string.amount_home)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        ActionButton(
            textRes = R.string.btn_transfer,
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                val amount = amountText.toDoubleOrNull() ?: 0.0
                viewModel.transfer(
                    sessionViewModel.identificationNumber,
                    toDocument,
                    amount
                ) { success, msg ->
                    titleDialog = if (success) R.string.dialog_success_title else R.string.dialog_error_title
                    messageDialog = msg
                    showMessageAlert = true
                    if (success) {
                        toDocument = ""
                        amountText = ""
                    }
                }
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedButton(
            onClick = {
                navController.navigate("home")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(id = R.string.back_profile_btn))
        }
    }
}