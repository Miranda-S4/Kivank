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

    // Diálogo para CREAR caja
    if (showCreateDialog) {
        AlertDialog(
            onDismissRequest = { showCreateDialog = false },
            title = { Text("Nueva Caja de Ahorro") },
            text = {
                Column {
                    OutlinedTextField(
                        value = boxName,
                        onValueChange = { boxName = it },
                        label = { Text("Nombre (Ej. Viaje)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = boxTarget,
                        onValueChange = { boxTarget = it },
                        label = { Text("Meta") },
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
                }) { Text("Crear") }
            },
            dismissButton = { TextButton(onClick = { showCreateDialog = false }) { Text("Cancelar") } }
        )
    }

    if (showDepositDialog) {
        AlertDialog(
            onDismissRequest = { showDepositDialog = false },
            title = { Text("Abonar a la caja") },
            text = {
                OutlinedTextField(
                    value = depositAmount,
                    onValueChange = { depositAmount = it },
                    label = { Text("Monto a abonar") },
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
                }) { Text("Abonar") }
            },
            dismissButton = { TextButton(onClick = { showDepositDialog = false }) { Text("Cancelar") } }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(text = "Mis Cajas de Ahorro", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Saldo disponible: $${formatMoney(viewModel.balance)}", fontSize = 14.sp)
        Spacer(modifier = Modifier.height(24.dp))

        if (viewModel.boxes.isEmpty()) {
            Text("Aún no tienes cajas de ahorro. ¡Crea una!")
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
                    Text("Abonar dinero")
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
            onClick = { navController.navigate("home") }, // 👈 Navega al home directamente
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver")
        }
    }
}