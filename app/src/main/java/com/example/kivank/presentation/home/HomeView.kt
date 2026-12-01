package com.example.kivank.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kivank.R
import com.example.kivank.presentation.SessionViewModel
import com.example.kivank.presentation.components.ConfirmLogout
import com.example.kivank.presentation.components.ProfileButton
import com.example.kivank.presentation.components.ShowMessageAlertDialog
import com.example.kivank.presentation.components.VisibilityButton
import com.example.kivank.presentation.utils.formatMoney
import com.example.kivank.ui.theme.AmountText
import com.example.kivank.ui.theme.ThemeIcons
import com.example.kivank.ui.theme.AppBackground
import com.example.kivank.ui.theme.GlassCard
import com.example.kivank.ui.theme.GlassTextField
import com.example.kivank.ui.theme.GhostButton
import com.example.kivank.ui.theme.HairlineDivider
import com.example.kivank.ui.theme.PrimaryButton
import com.example.kivank.ui.theme.SectionHeader
import com.example.kivank.ui.theme.StatusChip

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

    AppBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp)
                .padding(top = 28.dp, bottom = 36.dp),
            horizontalAlignment = Alignment.Start
        ) {

            /* ── Cabecera ───────────────────────────────────────────── */
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        text = stringResource(id = R.string.greeting_home),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = viewModel.fullName,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                ProfileButton(
                    onClick = {
                        navController.navigate("profile") {
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            StatusChip(
                text = "${stringResource(id = R.string.account_type_home)} ${viewModel.accountType}"
            )

            Spacer(modifier = Modifier.height(18.dp))

            /* ── Saldo ──────────────────────────────────────────────── */
            GlassCard(shape = MaterialTheme.shapes.extraLarge) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            text = stringResource(id = R.string.home_balance),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        AmountText(
                            amount = if (mostrarSaldo) {
                                "$${formatMoney(sessionViewModel.currentBalance)}"
                            } else {
                                "$***,***"
                            },
                            style = MaterialTheme.typography.displayMedium
                        )
                    }
                    VisibilityButton(
                        isVisible = mostrarSaldo,
                        onClick = { mostrarSaldo = !mostrarSaldo }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            /* ── Monto ──────────────────────────────────────────────── */
            GlassTextField(
                value = amountText,
                onValueChange = { amountText = it },
                placeholder = stringResource(id = R.string.amount_home),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            /* ── Depósito / Retiro ──────────────────────────────────── */
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PrimaryButton(
                    text = stringResource(id = R.string.btn_deposit),
                    icon = ThemeIcons.Add,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        val amount = amountText.toDoubleOrNull() ?: 0.0
                        viewModel.deposit(
                            sessionViewModel.identificationNumber,
                            amount,
                            sessionViewModel
                        ) { success, msg ->
                            titleDialog =
                                if (success) R.string.dialog_success_title else R.string.dialog_error_title
                            messageDialog = msg
                            showMessageAlert = true
                            amountText = ""
                        }
                    }
                )
                GhostButton(
                    text = stringResource(id = R.string.btn_withdraw),
                    modifier = Modifier.weight(1f),
                    onClick = {
                        val amount = amountText.toDoubleOrNull() ?: 0.0
                        viewModel.withdraw(
                            sessionViewModel.identificationNumber,
                            amount,
                            sessionViewModel
                        ) { success, msg ->
                            titleDialog =
                                if (success) R.string.dialog_success_title else R.string.dialog_error_title
                            messageDialog = msg
                            showMessageAlert = true
                            amountText = ""
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            /* ── Transferir / Cajas ─────────────────────────────────── */
            PrimaryButton(
                text = stringResource(id = R.string.transfer_title),
                icon = ThemeIcons.Send,
                onClick = { navController.navigate("transfer") }
            )

            Spacer(modifier = Modifier.height(10.dp))

            GhostButton(
                text = stringResource(id = R.string.user_boxes),
                onClick = { navController.navigate("savings") }
            )

            Spacer(modifier = Modifier.height(32.dp))

            /* ── Historial ─────────────────────────────────────────── */
            SectionHeader(title = stringResource(id = R.string.transaction_history))

            Spacer(modifier = Modifier.height(12.dp))

            if (viewModel.transactions.isEmpty()) {
                GlassCard(contentPadding = PaddingValues(horizontal = 18.dp, vertical = 22.dp)) {
                    Text(
                        text = stringResource(id = R.string.empty_history),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                GlassCard(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp)) {
                    val transactions = viewModel.transactions.reversed()
                    transactions.forEachIndexed { index, transaction ->
                        TransactionItem(
                            type = stringResource(id = transaction.typeRes),
                            balance = "${stringResource(id = R.string.home_balance)} $${formatMoney(transaction.balanceAfter)}",
                            date = transaction.date,
                            amount = "$${formatMoney(transaction.amount)}"
                        )
                        if (index < transactions.lastIndex) {
                            HairlineDivider()
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            /* ── Cerrar sesión ─────────────────────────────────────── */
            GhostButton(
                text = stringResource(id = R.string.log_Out),
                onClick = { showLogoutDialog = true }
            )
        }
    }
}

/**
 * Fila de un movimiento dentro del historial: tipo, saldo resultante, fecha e
 * importe. Si el importe viene con signo negativo se resalta en el color de
 * gasto; en cualquier otro caso se mantiene el color de superficie.
 */
@Composable
private fun TransactionItem(
    type: String,
    balance: String,
    date: String,
    amount: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary)
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 12.dp)
        ) {
            Text(
                text = type,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = balance,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = date,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Text(
            text = amount,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.End,
            modifier = Modifier.padding(start = 10.dp)
        )
    }
}
