package com.example.kivank.presentation.register

import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.kivank.R
import com.example.kivank.presentation.components.RegisterButton
import com.example.kivank.presentation.components.RegisterTextField
import com.example.kivank.presentation.components.ShowLoadingAlertDialog
import com.example.kivank.presentation.components.ShowMessageAlertDialog

private val BorderWidth = 1.dp
private val SpaceXs = 8.dp
private val CardElevation = 2.dp
private val SpaceMd = 16.dp
private val SpaceLg = 24.dp
private val SpaceXl = 32.dp

@Composable
fun RegisterView(
    viewModel: RegisterViewModel = viewModel(),
    navController: NavController
) {
    var fullName by remember { mutableStateOf("") }
    var identificationNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var showLoadingAlert by remember { mutableStateOf(false) }
    var showMessageAlert by remember { mutableStateOf(false) }

    var titleDialog by remember { mutableIntStateOf(0) }
    var messageDialog by remember { mutableIntStateOf(0) }

    val colors = MaterialTheme.colorScheme

    if (showLoadingAlert) {
        ShowLoadingAlertDialog()
    }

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
            .padding(SpaceLg),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(id = R.string.app_name),
            style = MaterialTheme.typography.displaySmall.copy(
                brush = Brush.linearGradient(listOf(colors.primary, colors.secondary))
            ),
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(SpaceXs))

        Text(
            text = stringResource(id = R.string.register_title),
            style = MaterialTheme.typography.titleMedium,
            color = colors.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(SpaceLg))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = colors.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = CardElevation),
            border = BorderStroke(BorderWidth, colors.outlineVariant)
        ) {
            Column(
                modifier = Modifier.padding(SpaceMd),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                RegisterTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    labelRes = R.string.label_full_name
                )
                RegisterTextField(
                    value = identificationNumber,
                    onValueChange = { identificationNumber = it },
                    labelRes = R.string.label_document_number,
                    keyboardType = KeyboardType.Number
                )
                RegisterTextField(
                    value = email,
                    onValueChange = { email = it },
                    labelRes = R.string.label_email,
                    keyboardType = KeyboardType.Email
                )
                RegisterTextField(
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it },
                    labelRes = R.string.label_phone_number,
                    keyboardType = KeyboardType.Number
                )
                RegisterTextField(
                    value = password,
                    onValueChange = { password = it },
                    labelRes = R.string.label_password,
                    isPassword = true
                )
                RegisterTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    labelRes = R.string.label_confirm_password,
                    isPassword = true
                )

                Spacer(modifier = Modifier.height(SpaceXl))

                RegisterButton(
                    textRes = R.string.btn_register,
                    enabled = !showLoadingAlert,
                    onClick = {
                        showLoadingAlert = true
                        viewModel.register(
                            fullName,
                            identificationNumber,
                            email,
                            phoneNumber,
                            password,
                            confirmPassword
                        ) { success, message ->
                            titleDialog = if (success) {
                                R.string.dialog_success_title
                            } else {
                                R.string.dialog_error_title
                            }
                            messageDialog = message
                            showLoadingAlert = false
                            showMessageAlert = true
                        }
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(SpaceMd))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = stringResource(id = R.string.text_already_have_account),
                style = MaterialTheme.typography.bodyMedium,
                color = colors.onSurfaceVariant
            )
            TextButton(onClick = { navController.popBackStack() }) {
                Text(
                    text = stringResource(id = R.string.text_login_here),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterViewPreview() {
    val navController = rememberNavController()
    RegisterView(navController = navController)
}