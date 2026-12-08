package com.Sushefa7.Nugpiz.presentation.dialog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.Sushefa7.Nugpiz.R
import com.Sushefa7.Nugpiz.core.theme.DangerRose
import com.Sushefa7.Nugpiz.core.theme.SurfaceCard
import com.Sushefa7.Nugpiz.core.theme.TextPrimary
import com.Sushefa7.Nugpiz.core.theme.TextSecondary
import com.Sushefa7.Nugpiz.core.ui.PrimaryButton
import com.Sushefa7.Nugpiz.core.ui.SecondaryButton

@Composable
fun ConfirmResetDialog(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = SurfaceCard,
        shape = RoundedCornerShape(22.dp),
        title = {
            Text(
                text = stringResource(R.string.reset_title),
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary
            )
        },
        text = {
            Text(
                text = stringResource(R.string.reset_body),
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary
            )
        },
        confirmButton = {
            Column(
                modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                PrimaryButton(
                    text = stringResource(R.string.reset_confirm),
                    onClick = onConfirm,
                    height = 56,
                    fontSize = 18,
                    accentStart = DangerRose,
                    accentEnd = DangerRose
                )
                SecondaryButton(
                    text = stringResource(R.string.reset_cancel),
                    onClick = onDismiss,
                    height = 50
                )
            }
        }
    )
}
