package com.dezdeqness.feature.search.presentation.composables

import android.content.res.Configuration.ORIENTATION_LANDSCAPE
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp

private const val PORTRAIT_MAX_CELLS = 3
private const val LANDSCAPE_MAX_CELLS = 6

@Composable
internal fun searchCellCount(): Int =
    if (LocalConfiguration.current.orientation == ORIENTATION_LANDSCAPE) {
        LANDSCAPE_MAX_CELLS
    } else {
        PORTRAIT_MAX_CELLS
    }

internal fun calculateItemPadding(index: Int, cellCount: Int): PaddingValues {
    val column = index % cellCount
    val left = 8.dp - 8.dp * column / cellCount
    val right = 8.dp * (column + 1) / cellCount
    return PaddingValues(start = left, end = right, top = 8.dp)
}
