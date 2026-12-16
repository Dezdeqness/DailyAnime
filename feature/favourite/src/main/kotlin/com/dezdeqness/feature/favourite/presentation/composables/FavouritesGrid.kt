package com.dezdeqness.feature.favourite.presentation.composables

import android.content.res.Configuration.ORIENTATION_PORTRAIT
import android.content.res.Configuration.ORIENTATION_UNDEFINED
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.times
import com.dezdeqness.feature.favourite.presentation.models.FavouritesGroupUiModel
import com.dezdeqness.feature.favourite.presentation.models.FavouritesUiModel
import com.dezdeqness.foundation.ui.theme.AppTheme

private const val PORTRAIT_MAX_CELLS = 3
private const val LANDSCAPE_MAX_CELLS = 6

@Composable
fun FavouritesGrid(
    groups: List<FavouritesGroupUiModel>,
    isHeaderVisible: Boolean,
    onItemClicked: (FavouritesUiModel) -> Unit,
    modifier: Modifier = Modifier,
) {
    val gridState = rememberLazyGridState()
    val configuration = LocalConfiguration.current

    val cellCount = remember(configuration.orientation) {
        if (configuration.orientation == ORIENTATION_PORTRAIT ||
            configuration.orientation == ORIENTATION_UNDEFINED
        ) {
            PORTRAIT_MAX_CELLS
        } else {
            LANDSCAPE_MAX_CELLS
        }
    }
    LazyVerticalGrid(
        state = gridState,
        columns = GridCells.Fixed(cellCount),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        groups.forEach { (group, items) ->
            if (isHeaderVisible) {
                item(
                    key = group,
                    span = { GridItemSpan(maxLineSpan) },
                ) {
                    GroupHeader(
                        title = stringResource(group.titleId),
                        count = items.size,
                        modifier = Modifier.animateItem(),
                    )
                }
            }

            items(
                items = items,
                key = { item -> "${group}_${item.id}" },
            ) { item ->
                FavouriteCell(
                    item = item,
                    onClick = { onItemClicked(item) },
                    modifier = Modifier.animateItem(),
                )
            }
        }
    }
}

@Composable
private fun GroupHeader(
    title: String,
    count: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.padding(top = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = title,
            style = AppTheme.typography.titleMedium,
            color = AppTheme.colors.textPrimary,
        )
        Text(
            text = count.toString(),
            style = AppTheme.typography.bodyMedium,
            color = AppTheme.colors.textPrimary.copy(alpha = 0.6f),
        )
    }
}
