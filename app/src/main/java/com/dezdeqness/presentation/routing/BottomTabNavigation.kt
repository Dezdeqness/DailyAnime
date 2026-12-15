package com.dezdeqness.presentation.routing

import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import com.dezdeqness.presentation.BottomBarNav

fun NavHostController.navigateToTab(tab: BottomBarNav) {
    navigate(tab) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
