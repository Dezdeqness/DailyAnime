package com.dezdeqness.foundation.ui.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dezdeqness.foundation.ui.R
import com.dezdeqness.foundation.ui.theme.AppTheme

@Composable
fun GeneralError(
    modifier: Modifier = Modifier,
    title: String = stringResource(R.string.error_state_title),
    description: String? = stringResource(R.string.error_state_description),
    onRetryClick: (() -> Unit)? = null,
) {
    StatePlaceholder(
        modifier = modifier,
        animation = R.raw.error,
        title = title,
        description = description,
        actionTitle = stringResource(R.string.error_state_retry),
        onActionClick = onRetryClick,
    )
}

@PreviewLightDark
@Composable
fun GeneralErrorPreview() {
    AppTheme {
        GeneralError(
            modifier = Modifier
                .background(AppTheme.colors.onPrimary)
                .height(560.dp),
        )
    }
}

@PreviewLightDark
@Composable
fun GeneralErrorRetryPreview() {
    AppTheme {
        GeneralError(
            modifier = Modifier
                .background(AppTheme.colors.onPrimary)
                .height(560.dp),
            onRetryClick = {},
        )
    }
}
