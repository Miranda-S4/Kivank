package com.example.kivank.presentation.login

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
import androidx.compose.material3.Button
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
import com.example.kivank.presentation.SessionViewModel
import com.example.kivank.presentation.components.LoginTextField
import com.example.kivank.presentation.components.ShowMessageAlertDialog

private val ButtonHeight = 52.dp
private val BorderWidth = 1.dp
private val SpaceXs = 8.dp
private val CardElevation = 2.dp
private val SpaceMd = 16.dp
private val SpaceLg = 24.dp
private val SpaceXl = 32.dp

@Composable
fun LoginView(
    sessionViewModel: SessionViewModel,
    navController: NavController,
    viewModel: LoginViewModel = viewModel()
) {
    var identificationNumber by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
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
            text = stringResource(id = R.string.login_title),
            style = MaterialTheme.typography.titleMedium,
            color = colors.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(SpaceXl))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = colors.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = CardElevation),
            border = BorderStroke(BorderWidth, colors.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(SpaceLg)) {
                LoginTextField(
                    value = identificationNumber,
                    onValueChange = { identificationNumber = it },
                    labelRes = R.string.label_document_number,
                    keyboardType = KeyboardType.Number
                )

                Spacer(modifier = Modifier.height(SpaceMd))

                LoginTextField(
                    value = password,
                    onValueChange = { password = it },
                    labelRes = R.string.label_password_login
                )

                Spacer(modifier = Modifier.height(SpaceLg))

                Button(
                    onClick = {
                        viewModel.login(identificationNumber, password) { success, message ->
                            if (success) {
                                sessionViewModel.identificationNumber = identificationNumber
                                navController.navigate("home")
                            } else {
                                titleDialog = R.string.dialog_error_title
                                messageDialog = message
                                showMessageAlert = true
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(ButtonHeight),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Text(
                        text = stringResource(id = R.string.btn_login),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(SpaceMd))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = stringResource(id = R.string.text_no_account),
                style = MaterialTheme.typography.bodyMedium,
                color = colors.onSurfaceVariant
            )
            TextButton(onClick = { navController.navigate("register") }) {
                Text(
                    text = stringResource(id = R.string.text_register),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginViewPreview() {
    val navController = rememberNavController()
    LoginView(
        sessionViewModel = viewModel(),
        navController = navController
    )
}