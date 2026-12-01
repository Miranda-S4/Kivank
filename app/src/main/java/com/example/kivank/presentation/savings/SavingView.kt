package com.example.kivank.presentation.savings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kivank.R
import com.example.kivank.presentation.SessionViewModel
import com.example.kivank.presentation.components.ShowMessageAlertDialog
import com.example.kivank.presentation.utils.formatMoney
import com.example.kivank.ui.theme.AppBackground
import com.example.kivank.ui.theme.GlassCard
import com.example.kivank.ui.theme.GlassTextField
import com.example.kivank.ui.theme.GhostButton
import com.example.kivank.ui.theme.PrimaryButton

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
                    GlassTextField(
                        value = boxName,
                        onValueChange = { boxName = it },
                        label = stringResource(id = R.string.name_saving_box)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    GlassTextField(
                        value = boxTarget,
                        onValueChange = { boxTarget = it },
                        label = stringResource(id = R.string.saving_box_goal),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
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
                GlassTextField(
                    value = depositAmount,
                    onValueChange = { depositAmount = it },
                    label = stringResource(id = R.string.amount_to_saving_box),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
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

    AppBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp)
                .padding(top = 28.dp, bottom = 32.dp)
        ) {
            Text(
                text = stringResource(id = R.string.user_boxes),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = stringResource(id = R.string.available_balance),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = "$${formatMoney(viewModel.balance)}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            if (viewModel.boxes.isEmpty()) {
                GlassCard {
                    Text(
                        text = stringResource(id = R.string.no_boxes_created),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                for (box in viewModel.boxes) {
                    val progress = if (box.targetAmount > 0) (box.currentAmount / box.targetAmount).toFloat() else 0f

                    GlassCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text(
                                    text = box.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "$${formatMoney(box.currentAmount)} / $${formatMoney(box.targetAmount)}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = "${(progress * 100).toInt()}%",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        LinearProgressIndicator(
                            progress = { progress.coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(CircleShape),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        GhostButton(
                            text = stringResource(id = R.string.put_money_on_saving_box),
                            onClick = {
                                selectedBoxId = box.id
                                showDepositDialog = true
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            PrimaryButton(
                text = stringResource(id = R.string.create_saving_box),
                onClick = { showCreateDialog = true }
            )

            Spacer(modifier = Modifier.height(10.dp))

            GhostButton(
                text = stringResource(id = R.string.back_profile_btn),
                onClick = { navController.navigate("home") }
            )
        }
    }
}
