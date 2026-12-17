package com.dezdeqness.feature.userrate.composable

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.dezdeqness.feature.userrate.R
import com.dezdeqness.foundation.ui.theme.AppTheme

@Composable
internal fun DeleteUserRateDialog(
    title: String,
    onConfirmClick: () -> Unit,
    onDismissClick: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismissClick,
        containerColor = AppTheme.colors.onPrimary,
        title = {
            Text(
                text = stringResource(id = R.string.userrate_delete_dialog_title),
                style = AppTheme.typography.titleLarge,
                color = AppTheme.colors.textPrimary,
            )
        },
        text = {
            Text(
                text = stringResource(id = R.string.userrate_delete_dialog_message, title),
                style = AppTheme.typography.bodyMedium,
                color = AppTheme.colors.textSecondary,
            )
        },
        confirmButton = {
            TextButton(
                onClick = onConfirmClick,
                colors = ButtonDefaults.textButtonColors(contentColor = AppTheme.colors.error),
            ) {
                Text(text = stringResource(id = R.string.userrate_delete_dialog_confirm))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismissClick) {
                Text(text = stringResource(id = R.string.userrate_delete_dialog_dismiss))
            }
        },
    )
}

@PreviewLightDark
@Composable
fun DeleteUserRateDialogPreview() {
    AppTheme {
        DeleteUserRateDialog(
            title = "Восстание Лелуша",
            onConfirmClick = {},
            onDismissClick = {},
        )
    }
}
