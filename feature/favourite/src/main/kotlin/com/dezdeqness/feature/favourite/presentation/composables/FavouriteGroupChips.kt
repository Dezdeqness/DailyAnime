package com.dezdeqness.feature.favourite.presentation.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.dezdeqness.feature.favourite.R
import com.dezdeqness.feature.favourite.presentation.models.FavouriteGroup
import com.dezdeqness.feature.favourite.presentation.models.FavouritesGroupUiModel
import com.dezdeqness.foundation.ui.theme.AppTheme

@Composable
fun FavouriteGroupChips(
    groups: List<FavouritesGroupUiModel>,
    selectedGroup: FavouriteGroup?,
    onGroupSelected: (FavouriteGroup?) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp),
    ) {
        item {
            GroupChip(
                title = stringResource(R.string.favourite_group_all),
                isSelected = selectedGroup == null,
                onClick = { onGroupSelected(null) },
            )
        }
        items(groups, key = { it.group }) { (group, items) ->
            GroupChip(
                title = "${stringResource(group.titleId)} ${items.size}",
                isSelected = selectedGroup == group,
                onClick = { onGroupSelected(group) },
            )
        }
    }
}

@Composable
private fun GroupChip(
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    FilterChip(
        selected = isSelected,
        onClick = onClick,
        label = { Text(text = title, style = AppTheme.typography.bodyMedium) },
        colors = FilterChipDefaults.filterChipColors(
            containerColor = AppTheme.colors.surfaceVariant,
            labelColor = AppTheme.colors.textPrimary,
            selectedContainerColor = AppTheme.colors.primary,
            selectedLabelColor = AppTheme.colors.onPrimary,
        ),
        shape = RoundedCornerShape(50),
        border = null,
    )
}
