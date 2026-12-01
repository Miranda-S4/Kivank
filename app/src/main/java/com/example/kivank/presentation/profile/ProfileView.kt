package com.example.kivank.presentation.profile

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kivank.R
import com.example.kivank.presentation.SessionViewModel
import com.example.kivank.ui.theme.AppBackground
import com.example.kivank.ui.theme.GlassCard
import com.example.kivank.ui.theme.GhostButton
import com.example.kivank.ui.theme.HairlineDivider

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

    val initials = remember(viewModel.fullName) {
        viewModel.fullName
            .split(" ")
            .filter { it.isNotBlank() }
            .take(2)
            .joinToString("") { it.first().uppercase() }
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
                text = stringResource(id = R.string.user_profile_title),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(20.dp))

            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(
                                    listOf(
                                        MaterialTheme.colorScheme.primary,
                                        MaterialTheme.colorScheme.tertiary
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = initials,
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.size(14.dp))

                    Text(
                        text = viewModel.fullName,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                HairlineDivider()

                Spacer(modifier = Modifier.height(14.dp))

                ProfileField(
                    label = stringResource(id = R.string.name_profile_account),
                    value = viewModel.fullName
                )

                HairlineDivider()

                ProfileField(
                    label = stringResource(id = R.string.document_profile_account),
                    value = viewModel.identificationNumber
                )

                HairlineDivider()

                ProfileField(
                    label = stringResource(id = R.string.email_profile_account),
                    value = viewModel.email
                )

                HairlineDivider()

                ProfileField(
                    label = stringResource(id = R.string.phoneNumber_profile_account),
                    value = viewModel.phoneNumber
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            GhostButton(
                text = stringResource(id = R.string.back_profile_btn),
                onClick = { navController.popBackStack() }
            )
        }
    }
}

/** Dato del perfil: etiqueta arriba, valor abajo. */
@Composable
private fun ProfileField(
    label: String,
    value: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
