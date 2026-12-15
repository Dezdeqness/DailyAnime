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
fun GeneralEmpty(
    modifier: Modifier = Modifier,
    title: String = stringResource(R.string.empty_state_title),
    description: String? = null,
    actionTitle: String? = null,
    onActionClick: (() -> Unit)? = null,
) {
    StatePlaceholder(
        modifier = modifier,
        animation = R.raw.empty,
        title = title,
        description = description,
        actionTitle = actionTitle,
        onActionClick = onActionClick,
    )
}

@Composable
fun GeneralErrorNotFound(modifier: Modifier = Modifier) {
    GeneralEmpty(
        modifier = modifier,
        title = stringResource(R.string.not_found_state_title),
        description = stringResource(R.string.not_found_state_description),
    )
}

@PreviewLightDark
@Composable
fun GeneralEmptyPreview() {
    AppTheme {
        GeneralEmpty(
            modifier = Modifier
                .background(AppTheme.colors.onPrimary)
                .height(560.dp),
        )
    }
}

@PreviewLightDark
@Composable
fun GeneralEmptyActionPreview() {
    AppTheme {
        GeneralEmpty(
            modifier = Modifier
                .background(AppTheme.colors.onPrimary)
                .height(560.dp),
            description = "Look for anime by title, genre or season",
            actionTitle = "Go to search",
            onActionClick = {},
        )
    }
}

@PreviewLightDark
@Composable
fun GeneralErrorNotFoundPreview() {
    AppTheme {
        GeneralErrorNotFound(
            modifier = Modifier
                .background(AppTheme.colors.onPrimary)
                .height(560.dp),
        )
    }
}
