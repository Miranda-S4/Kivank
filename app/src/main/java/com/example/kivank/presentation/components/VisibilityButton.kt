package com.example.kivank.presentation.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.kivank.R
import com.example.test.visibility
import com.example.test.visibility_off



@Composable
fun VisibilityButton(
    isVisible: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    IconButton(onClick = onClick, modifier = modifier) {
        Icon(
            imageVector = if (isVisible) visibility else visibility_off,
            contentDescription = stringResource(id = if (isVisible) R.string.hide_balance else R.string.show_balance),
            modifier = Modifier.size(28.dp)
        )
    }
}