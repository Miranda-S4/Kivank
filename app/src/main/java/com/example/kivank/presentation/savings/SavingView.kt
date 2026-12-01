package com.example.kivank.presentation.savings

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kivank.R
import com.example.kivank.presentation.SessionViewModel
import com.example.kivank.presentation.components.ActionButton
import com.example.kivank.presentation.components.ShowMessageAlertDialog
import com.example.kivank.presentation.utils.formatMoney

private const val MutedAlpha = 0.8f
private val ButtonHeight = 52.dp
private val ProgressHeight = 8.dp
private val BorderWidth = 1.dp
private val CardElevation = 2.dp
private val SpaceXxs = 4.dp
private val SpaceXs = 8.dp
private val SpaceSm = 12.dp
private val SpaceMd = 16.dp
private val SpaceLg = 24.dp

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

    val colors = MaterialTheme.colorScheme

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
            shape = MaterialTheme.shapes.extraLarge,
            containerColor = colors.surface,
            title = {
                Text(
                    text = stringResource(id = R.string.create_saving_box),
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                Column {
                    OutlinedTextField(
                        value = boxName,
                        onValueChange = { boxName = it },
                        label = { Text(stringResource(id = R.string.name_saving_box)) },
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(SpaceXs))
                    OutlinedTextField(
                        value = boxTarget,
                        onValueChange = { boxTarget = it },
                        label = { Text(stringResource(id = R.string.saving_box_goal)) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = MaterialTheme.shapes.medium,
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
                }) {
                    Text(stringResource(id = R.string.create_saving_box))
                }
            },
            dismissButton = {
                TextButton(onClick = { showCreateDialog = false }) {
                    Text(
                        text = stringResource(id = R.string.cancel_action),
                        color = colors.onSurfaceVariant
                    )
                }
            }
        )
    }

    if (showDepositDialog) {
        AlertDialog(
            onDismissRequest = { showDepositDialog = false },
            shape = MaterialTheme.shapes.extraLarge,
            containerColor = colors.surface,
            title = {
                Text(
                    text = stringResource(id = R.string.put_money_on_saving_box),
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                OutlinedTextField(
                    value = depositAmount,
                    onValueChange = { depositAmount = it },
                    label = { Text(stringResource(id = R.string.amount_to_saving_box)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    val amount = depositAmount.toDoubleOrNull() ?: 0.0
                    viewModel.depositToBox(
                        sessionViewModel.identificationNumber,
                        selectedBoxId,
                        amount,
                        sessionViewModel
                    ) { success, msg ->
                        titleDialog = if (success) R.string.dialog_success_title else R.string.dialog_error_title
                        messageDialog = msg
                        showMessageAlert = true
                        if (success) {
                            showDepositDialog = false
                            depositAmount = ""
                        }
                    }
                }) {
                    Text(stringResource(id = R.string.put_money_on_saving_box))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDepositDialog = false }) {
                    Text(
                        text = stringResource(id = R.string.cancel_action),
                        color = colors.onSurfaceVariant
                    )
                }
            }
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
            text = stringResource(id = R.string.user_boxes),
            style = MaterialTheme.typography.headlineSmall,
            color = colors.onBackground
        )

        Spacer(modifier = Modifier.height(SpaceMd))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.extraLarge)
                .background(Brush.linearGradient(listOf(colors.primary, colors.secondary)))
                .padding(SpaceLg)
        ) {
            Column {
                Text(
                    text = stringResource(id = R.string.available_balance),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.onPrimary.copy(alpha = MutedAlpha)
                )
                Spacer(modifier = Modifier.height(SpaceXxs))
                Text(
                    text = "$${formatMoney(viewModel.balance)}",
                    style = MaterialTheme.typography.displaySmall,
                    color = colors.onPrimary
                )
            }
        }

        Spacer(modifier = Modifier.height(SpaceLg))

        if (viewModel.boxes.isEmpty()) {
            Text(
                text = stringResource(id = R.string.no_boxes_created),
                style = MaterialTheme.typography.bodyLarge,
                color = colors.onSurfaceVariant
            )
        } else {
            for (box in viewModel.boxes) {
                val progress = if (box.targetAmount > 0) {
                    (box.currentAmount / box.targetAmount).toFloat().coerceIn(0f, 1f)
                } else {
                    0f
                }
                val progressColor = if (progress >= 1f) colors.tertiary else colors.primary

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = colors.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = CardElevation),
                    border = BorderStroke(BorderWidth, colors.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(SpaceMd)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = box.name,
                                style = MaterialTheme.typography.titleMedium,
                                color = colors.onSurface
                            )
                            Text(
                                text = "$${formatMoney(box.currentAmount)} / $${formatMoney(box.targetAmount)}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = progressColor
                            )
                        }

                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = SpaceSm)
                                .height(ProgressHeight)
                                .clip(CircleShape),
                            color = progressColor,
                            trackColor = colors.surfaceVariant
                        )

                        OutlinedButton(
                            onClick = {
                                selectedBoxId = box.id
                                showDepositDialog = true
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(ButtonHeight),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Text(stringResource(id = R.string.put_money_on_saving_box))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(SpaceMd))
            }
        }

        Spacer(modifier = Modifier.height(SpaceMd))

        ActionButton(
            textRes = R.string.create_saving_box,
            onClick = { showCreateDialog = true }
        )

        Spacer(modifier = Modifier.height(SpaceMd))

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