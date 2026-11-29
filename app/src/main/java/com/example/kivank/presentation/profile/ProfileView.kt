package com.example.kivank.presentation.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kivank.presentation.SessionViewModel
import com.example.kivank.R

@Composable
fun ProfileView(
    navController: NavController,
    sessionViewModel: SessionViewModel,
    viewModel: ProfileViewModel = viewModel()
) {
    remember {
        viewModel.loadUser(documentNumber = sessionViewModel.identificationNumber)
        true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(40.dp))
        Text(
            text = stringResource(id =R.string.user_profile_title),
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(16.dp)
        ) {

            Text(text = stringResource(id = R.string.name_profile_account), fontSize = 12.sp, color = Color.Gray)
            Text(text = viewModel.fullName, fontSize = 16.sp, fontWeight = FontWeight.Bold)

            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

            Text(text = stringResource(id = R.string.document_profile_account), fontSize = 12.sp, color = Color.Gray)
            Text(text = viewModel.identificationNumber, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

            Text(text = stringResource(id = R.string.email_profile_account), fontSize = 12.sp, color = Color.Gray)
            Text(text = viewModel.email, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

            Text(text = stringResource(id = R.string.phoneNumber_profile_account), fontSize = 12.sp, color = Color.Gray)
            Text(text = viewModel.phoneNumber, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = stringResource(id = R.string.back_profile_btn))
        }
    }
}