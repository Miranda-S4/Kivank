package com.example.kivank.presentation.login

import androidx.compose.runtime.Composable

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.kivank.presentation.components.ShowLoadingAlertDialog
import com.example.kivank.presentation.components.ShowMessageAlertDialog
import com.example.kivank.R
import com.example.kivank.presentation.SessionViewModel
import com.example.kivank.presentation.components.LoginTextField

@Composable
fun LoginView(
    sessionViewModel: SessionViewModel,
    navController: NavController,
    viewModel: LoginViewModel = viewModel()
){

    var identificationNumber by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showLoadingAlert by remember { mutableStateOf(false) }
    var showMessageAlert by remember { mutableStateOf(false) }

    var titleDialog by remember { mutableIntStateOf(0) }
    var messageDialog by remember { mutableIntStateOf(0) }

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
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(id = R.string.login_title),
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(48.dp))

        LoginTextField(
            value = identificationNumber,
            onValueChange = {identificationNumber = it},
            labelRes = R.string.label_document_number,
            keyboardType = KeyboardType.Number
            )

        Spacer(modifier = Modifier.height(16.dp))

        LoginTextField(
            value = password,
            onValueChange = {password = it},
            labelRes = R.string.label_password_login
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                showLoadingAlert = true
                viewModel.login(identificationNumber, password) { success, message ->
                    showLoadingAlert = false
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
                .height(50.dp),
            shape = MaterialTheme.shapes.medium
        ) {
            Text(text = stringResource(id = R.string.btn_login), fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextButton(onClick = { }) {
            Text(text = stringResource(id = R.string.btn_forgot_password))
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = stringResource(id = R.string.text_no_account))
            TextButton(onClick = { navController.navigate("register")}) {
                Text(text = stringResource(id = R.string.text_register), fontWeight = FontWeight.Bold)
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