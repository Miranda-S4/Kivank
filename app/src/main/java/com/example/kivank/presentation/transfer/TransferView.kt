package com.example.kivank.presentation.transfer

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kivank.R
import com.example.kivank.presentation.SessionViewModel
import com.example.kivank.presentation.components.ShowMessageAlertDialog
import com.example.kivank.ui.theme.AmountText
import com.example.kivank.ui.theme.ThemeIcons
import com.example.kivank.ui.theme.AppBackground
import com.example.kivank.ui.theme.GlassCard
import com.example.kivank.ui.theme.GlassTextField
import com.example.kivank.ui.theme.GhostButton
import com.example.kivank.ui.theme.PrimaryButton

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
                text = stringResource(id = R.string.transfer_title),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(18.dp))

            GlassCard(shape = MaterialTheme.shapes.extraLarge) {
                Text(
                    text = stringResource(id = R.string.amount_home),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                AmountText(
                    amount = if (amountText.isNotBlank()) "$${amountText}" else "$ —",
                    style = MaterialTheme.typography.displayMedium
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            GlassTextField(
                value = toDocument,
                onValueChange = { toDocument = it },
                label = stringResource(id = R.string.label_destination_account),
                leadingIcon = ThemeIcons.Person,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            GlassTextField(
                value = amountText,
                onValueChange = { amountText = it },
                label = stringResource(id = R.string.amount_home),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            PrimaryButton(
                text = stringResource(id = R.string.btn_transfer),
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

            Spacer(modifier = Modifier.height(10.dp))

            GhostButton(
                text = stringResource(id = R.string.back_profile_btn),
                onClick = { navController.navigate("home") }
            )
        }
    }
}
