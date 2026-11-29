package com.example.kivank.presentation.savings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kivank.R
import com.example.kivank.presentation.SessionViewModel
import com.example.kivank.presentation.components.ActionButton
import com.example.kivank.presentation.components.ShowMessageAlertDialog
import com.example.kivank.presentation.utils.formatMoney

@Composable
fun SavingsView(
    navController: NavController,
    sessionViewModel: SessionViewModel,
    viewModel: SavingsViewModel = viewModel()
) {
    remember {
        viewModel.loadData(sessionViewModel.identificationNumber)
        true
    }

    var showCreateDialog by remember { mutableStateOf(false) }
    var showMessageAlert by remember { mutableStateOf(false) }
    var titleDialog by remember { mutableIntStateOf(0) }
    var messageDialog by remember { mutableIntStateOf(0) }

    var boxName by remember { mutableStateOf("") }
    var boxTarget by remember { mutableStateOf("") }

    var showDepositDialog by remember { mutableStateOf(false) }
    var depositAmount by remember { mutableStateOf("") }
    var selectedBoxId by remember { mutableStateOf("") }

    if (showMessageAlert) {
        ShowMessageAlertDialog(
            onConfirmation = { showMessageAlert = false },
            dialogTitle = titleDialog,
            dialogText = messageDialog
        )
    }

    if (showCreateDialog) {
        AlertDialog(
            onDismissRequest = { showCreateDialog = false },
            title = {Text(stringResource(id = R.string.create_saving_box))
            },
            text = {
                Column {
                    OutlinedTextField(
                        value = boxName,
                        onValueChange = { boxName = it },
                        label = {Text(stringResource(id = R.string.name_saving_box))
                             },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = boxTarget,
                        onValueChange = { boxTarget = it },
                        label = { Text(stringResource(id = R.string.saving_box_goal))},
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val target = boxTarget.toDoubleOrNull() ?: 0.0
                    viewModel.createBox(sessionViewModel.identificationNumber, boxName, target) { success, msg ->
                        titleDialog = if (success) R.string.dialog_success_title else R.string.dialog_error_title
                        messageDialog = msg
                        showMessageAlert = true
                        if (success) {
                            showCreateDialog = false
                            boxName = ""
                            boxTarget = ""
                        }
                    }
                }) { Text(stringResource(id = R.string.create_saving_box)) }
            },
            dismissButton = { TextButton(onClick = { showCreateDialog = false }) { Text(stringResource(id = R.string.cancel_action))
            } }
        )
    }

    if (showDepositDialog) {
        AlertDialog(
            onDismissRequest = { showDepositDialog = false },
            title = {Text(stringResource(id = R.string.put_money_on_saving_box))
            },
            text = {
                OutlinedTextField(
                    value = depositAmount,
                    onValueChange = { depositAmount = it },
                    label = {Text(stringResource(id = R.string.amount_to_saving_box))
                    },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    val amount = depositAmount.toDoubleOrNull() ?: 0.0
                    viewModel.depositToBox(sessionViewModel.identificationNumber, selectedBoxId, amount, sessionViewModel //
                    ) { success, msg ->
                        titleDialog = if (success) R.string.dialog_success_title else R.string.dialog_error_title
                        messageDialog = msg
                        showMessageAlert = true
                        if (success) {
                            showDepositDialog = false
                            depositAmount = ""
                        }
                    }
                }) {Text(stringResource(id = R.string.put_money_on_saving_box))
                }
            },
            dismissButton = { TextButton(onClick = { showDepositDialog = false }) { Text(stringResource(id = R.string.cancel_action)) } }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(stringResource(id = R.string.user_boxes), fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "${stringResource(id = R.string.available_balance)} $${formatMoney(viewModel.balance)}", fontSize = 14.sp)
        Spacer(modifier = Modifier.height(24.dp))

        if (viewModel.boxes.isEmpty()) {
            Text(stringResource(id = R.string.no_boxes_created))

        } else {
            for (box in viewModel.boxes) {
                val progress = if (box.targetAmount > 0) (box.currentAmount / box.targetAmount).toFloat() else 0f

                Text(text = box.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(text = "$${formatMoney(box.currentAmount)} / $${formatMoney(box.targetAmount)}", fontSize = 14.sp)

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                )

                OutlinedButton(
                    onClick = {
                        selectedBoxId = box.id
                        showDepositDialog = true
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(id = R.string.put_money_on_saving_box))
                }

                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        ActionButton(
            textRes = R.string.create_saving_box,
            onClick = { showCreateDialog = true }
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(
            onClick = { navController.navigate("home") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(id = R.string.back_profile_btn))
        }
    }
}