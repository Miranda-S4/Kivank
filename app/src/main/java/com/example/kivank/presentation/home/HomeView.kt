package com.example.kivank.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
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
import com.example.kivank.presentation.components.ConfirmLogout
import com.example.kivank.presentation.components.ProfileButton
import com.example.kivank.presentation.components.ShowMessageAlertDialog
import com.example.kivank.presentation.components.VisibilityButton
import com.example.kivank.presentation.utils.formatMoney

@Composable
fun HomeView(
    navController: NavController,
    sessionViewModel: SessionViewModel,
    viewModel: HomeViewModel = viewModel()
) {
    remember {
        viewModel.loadUser(sessionViewModel.identificationNumber)
        viewModel.loadAccount(sessionViewModel.identificationNumber, sessionViewModel)
        true
    }

    var amountText by remember { mutableStateOf("") }
    var showMessageAlert by remember { mutableStateOf(false) }
    var titleDialog by remember { mutableIntStateOf(0) }
    var messageDialog by remember { mutableIntStateOf(0) }
    var mostrarSaldo by remember { mutableStateOf(true) }
    var showLogoutDialog by remember { mutableStateOf(false) }

    if (showMessageAlert) {
        ShowMessageAlertDialog(
            onConfirmation = { showMessageAlert = false },
            dialogTitle = titleDialog,
            dialogText = messageDialog
        )
    }

    if (showLogoutDialog) {
        ConfirmLogout(
            onConfirm = {
                showLogoutDialog = false
                sessionViewModel.identificationNumber = ""
                navController.navigate("login")
            },
            onDismiss = { showLogoutDialog = false }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.Start
    ) {
        Spacer(modifier = Modifier.height(30.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            ProfileButton(
                onClick = {
                    navController.navigate("profile") {
                    }
                }
            )
        }
        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "${stringResource(id = R.string.greeting_home)} ${viewModel.fullName}",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "${stringResource(id = R.string.account_type_home)} ${viewModel.accountType}",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (mostrarSaldo) "$${formatMoney(sessionViewModel.currentBalance)}" else "$***,***",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            VisibilityButton(
                isVisible = mostrarSaldo,
                onClick = { mostrarSaldo = !mostrarSaldo }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = amountText,
            onValueChange = { amountText = it },
            label = { Text(text = stringResource(id = R.string.amount_home)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ActionButton(
                textRes = R.string.btn_deposit,
                modifier = Modifier.weight(1f),
                onClick = {
                    val amount = amountText.toDoubleOrNull() ?: 0.0
                    viewModel.deposit(
                        sessionViewModel.identificationNumber,
                        amount,
                        sessionViewModel // 👈 Pásalo aquí
                    ) { success, msg ->
                        titleDialog = if (success) R.string.dialog_success_title else R.string.dialog_error_title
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
                    viewModel.withdraw(
                        sessionViewModel.identificationNumber,
                        amount,
                        sessionViewModel // 👈 Pásalo aquí
                    ) { success, msg ->
                        titleDialog = if (success) R.string.dialog_success_title else R.string.dialog_error_title
                        messageDialog = msg
                        showMessageAlert = true
                        amountText = ""
                    }
                }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = { navController.navigate("transfer") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = stringResource(id = R.string.transfer_title))
        }

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedButton(
            onClick = { navController.navigate("savings") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Mis Cajas de Ahorro")
        }
        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = stringResource(id = R.string.transaction_history),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (viewModel.transactions.isEmpty()) {
            Text(
                text = stringResource(id = R.string.empty_history),
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            for (t in viewModel.transactions.reversed()) {
                val tipo = stringResource(id = t.typeRes)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(text = tipo, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        Text(
                            text = "${stringResource(id = R.string.home_balance)} $${formatMoney(t.balanceAfter)}",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = t.date,
                            fontSize = 10.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = "$${formatMoney(t.amount)}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                HorizontalDivider()
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedButton(
            onClick = { showLogoutDialog = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = stringResource(id = R.string.log_Out))
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}