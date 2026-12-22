package com.dezdeqness.feature.home.presentation.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dezdeqness.feature.home.presentation.models.HomeItemUiModel
import com.dezdeqness.foundation.ui.views.header.Header

@Composable
fun HomeSection(
    modifier: Modifier = Modifier,
    title: String,
    items: List<HomeItemUiModel>,
    onAnimeClicked: (Long, String) -> Unit,
    onHeaderClicked: (() -> Unit)? = null,
) {
    Column(modifier = modifier) {
        Header(title = title, onClick = onHeaderClicked)
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            modifier = Modifier,
        ) {
            items(
                count = items.size,
                key = { index -> items[index].id },
            ) { index ->
                val item = items[index]

                val paddingStart = if (index == 0) 0.dp else 4.dp
                val paddingEnd = if (index < items.size - 1) 4.dp else 0.dp

                SectionAnimeItem(
                    modifier = Modifier.padding(start = paddingStart, end = paddingEnd),
                    item = item,
                    onClick = onAnimeClicked,
                )
            }
        }
    }
}
