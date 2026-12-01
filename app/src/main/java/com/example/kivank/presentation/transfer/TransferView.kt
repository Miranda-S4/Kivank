package com.example.kivank.presentation.transfer

import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kivank.R
import com.example.kivank.presentation.SessionViewModel
import com.example.kivank.presentation.components.ActionButton
import com.example.kivank.presentation.components.ShowMessageAlertDialog

private val ButtonHeight = 52.dp
private val BorderWidth = 1.dp
private val CardElevation = 2.dp
private val SpaceMd = 16.dp
private val SpaceLg = 24.dp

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

    val colors = MaterialTheme.colorScheme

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
            .background(Brush.verticalGradient(listOf(colors.background, colors.surfaceVariant)))
            .verticalScroll(rememberScrollState())
            .padding(SpaceLg)
    ) {
        Spacer(modifier = Modifier.height(SpaceLg))

        Text(
            text = stringResource(id = R.string.transfer_title),
            style = MaterialTheme.typography.headlineSmall,
            color = colors.onBackground
        )

        Spacer(modifier = Modifier.height(SpaceLg))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = colors.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = CardElevation),
            border = BorderStroke(BorderWidth, colors.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(SpaceMd)) {
                OutlinedTextField(
                    value = toDocument,
                    onValueChange = { toDocument = it },
                    label = { Text(stringResource(id = R.string.label_destination_account)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(SpaceMd))

                OutlinedTextField(
                    value = amountText,
                    onValueChange = { amountText = it },
                    label = { Text(stringResource(id = R.string.amount_home)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(SpaceLg))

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
            }
        }

        Spacer(modifier = Modifier.height(SpaceLg))

        OutlinedButton(
            onClick = { navController.navigate("home") },
            modifier = Modifier
                .fillMaxWidth()
                .height(ButtonHeight),
            shape = MaterialTheme.shapes.medium
        ) {
            Text(stringResource(id = R.string.back_profile_btn))
        }
    }
}