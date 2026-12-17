package com.dezdeqness.feature.search.presentation.composables

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dezdeqness.foundation.ui.views.shimmer

private const val ROW_COUNT = 5

@Composable
fun ShimmerSearchLoading(modifier: Modifier = Modifier) {
    val cellCount = searchCellCount()

    LazyVerticalGrid(
        columns = GridCells.Fixed(cellCount),
        modifier = modifier.fillMaxSize(),
        userScrollEnabled = false,
    ) {
        items(count = cellCount * ROW_COUNT) { index ->
            ShimmerSearchItem(modifier = Modifier.padding(calculateItemPadding(index, cellCount)))
        }
    }
}

@Composable
fun ShimmerSearchItemLoading(modifier: Modifier = Modifier) {
    ShimmerSearchItem(modifier)
}

@Composable
private fun ShimmerSearchItem(modifier: Modifier = Modifier) {
    Box(modifier = modifier) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .shimmer(),
            )

            Column(
                modifier = Modifier
                    .padding(horizontal = 8.dp, vertical = 4.dp),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .shimmer(),
                )

                Spacer(modifier = Modifier.size(4.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .shimmer(),
                )
            }
        }
    }
}
