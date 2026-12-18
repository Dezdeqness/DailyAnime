package com.dezdeqness.presentation.features.profile

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import com.dezdeqness.feature.profile.presentation.AccountlessProfileActions
import com.dezdeqness.feature.profile.presentation.AccountlessProfilePage
import com.dezdeqness.presentation.Settings
import com.dezdeqness.sourceComponent

@Composable
fun AccountlessProfileStandalonePage(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val sourceComponent = remember { context.sourceComponent }
    val analyticsManager = sourceComponent.analyticsManager

    AccountlessProfilePage(
        modifier = modifier,
        sourceName = sourceComponent.sourceConfig.type.displayName,
        actions = object : AccountlessProfileActions {
            override fun onSettingIconClicked() {
                analyticsManager.settingsTracked()
                navController.navigate(Settings)
            }
        },
    )
}
