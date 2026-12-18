package com.dezdeqness.feature.profile.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dezdeqness.feature.profile.R
import com.dezdeqness.foundation.ui.theme.AppTheme
import com.dezdeqness.foundation.ui.views.toolbar.AppToolbar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountlessProfilePage(
    sourceName: String,
    actions: AccountlessProfileActions,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        topBar = {
            AppToolbar(
                navigationIcon = null,
                actions = {
                    IconButton(onClick = actions::onSettingIconClicked) {
                        Icon(
                            Icons.Outlined.Settings,
                            tint = AppTheme.colors.onSurface,
                            contentDescription = null,
                        )
                    }
                },
            )
        },
    ) { padding ->
        Column(
            modifier = modifier
                .padding(top = padding.calculateTopPadding())
                .fillMaxSize()
                .background(AppTheme.colors.onPrimary),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(AppTheme.colors.surfaceVariant),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    Icons.Filled.Person,
                    tint = AppTheme.colors.textSecondary,
                    contentDescription = null,
                    modifier = Modifier.size(48.dp),
                )
            }

            Text(
                text = stringResource(R.string.profile_guest),
                style = AppTheme.typography.titleLarge,
                color = AppTheme.colors.textPrimary,
                modifier = Modifier.padding(top = 16.dp, bottom = 8.dp),
            )

            Text(
                text = sourceName,
                style = AppTheme.typography.labelMedium,
                color = AppTheme.colors.textSecondary,
                modifier = Modifier
                    .border(1.dp, AppTheme.colors.border, RoundedCornerShape(50))
                    .padding(horizontal = 12.dp, vertical = 4.dp),
            )
        }
    }
}

@PreviewLightDark
@Composable
fun AccountlessProfilePagePreview() {
    AppTheme {
        AccountlessProfilePage(
            sourceName = "AniList",
            actions = object : AccountlessProfileActions {
                override fun onSettingIconClicked() = Unit
            },
        )
    }
}
