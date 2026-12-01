package com.example.kivank.presentation.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kivank.R
import com.example.kivank.presentation.SessionViewModel

private val ButtonHeight = 52.dp
private val AvatarSize = 88.dp
private val BorderWidth = 1.dp
private val CardElevation = 2.dp
private val SpaceXxs = 4.dp
private val SpaceSm = 12.dp
private val SpaceMd = 16.dp
private val SpaceLg = 24.dp
private val SpaceXl = 32.dp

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

    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(colors.background, colors.surfaceVariant)))
            .verticalScroll(rememberScrollState())
            .padding(SpaceLg),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(SpaceXl))

        Text(
            text = stringResource(id = R.string.user_profile_title),
            style = MaterialTheme.typography.headlineSmall,
            color = colors.onBackground,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(SpaceLg))

        Box(
            modifier = Modifier
                .size(AvatarSize)
                .background(color = colors.primaryContainer, shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = viewModel.fullName.firstOrNull()?.uppercase().orEmpty(),
                style = MaterialTheme.typography.displaySmall,
                color = colors.onPrimaryContainer
            )
        }

        Spacer(modifier = Modifier.height(SpaceLg))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = colors.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = CardElevation),
            border = BorderStroke(BorderWidth, colors.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(SpaceMd)) {
                ProfileField(R.string.name_profile_account, viewModel.fullName)
                ProfileDivider()
                ProfileField(R.string.document_profile_account, viewModel.identificationNumber)
                ProfileDivider()
                ProfileField(R.string.email_profile_account, viewModel.email)
                ProfileDivider()
                ProfileField(R.string.phoneNumber_profile_account, viewModel.phoneNumber)
            }
        }

        Spacer(modifier = Modifier.height(SpaceXl))

        OutlinedButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .fillMaxWidth()
                .height(ButtonHeight),
            shape = MaterialTheme.shapes.medium
        ) {
            Text(text = stringResource(id = R.string.back_profile_btn))
        }
    }
}

@Composable
private fun ProfileField(labelRes: Int, value: String) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(SpaceXxs)
    ) {
        Text(
            text = stringResource(id = labelRes),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun ProfileDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(vertical = SpaceSm),
        color = MaterialTheme.colorScheme.outlineVariant
    )
}