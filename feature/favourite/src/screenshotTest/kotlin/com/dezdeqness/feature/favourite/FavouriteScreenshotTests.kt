package com.dezdeqness.feature.favourite

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.dezdeqness.feature.favourite.presentation.FavouritesPageErrorPreview
import com.dezdeqness.feature.favourite.presentation.FavouritesPageGroupPreview
import com.dezdeqness.feature.favourite.presentation.FavouritesPagePreview

@PreviewLightDark
@Composable
fun FavouritesPageTest() {
    FavouritesPagePreview()
}

@PreviewLightDark
@Composable
fun FavouritesPageGroupTest() {
    FavouritesPageGroupPreview()
}

@PreviewLightDark
@Composable
fun FavouritesPageErrorTest() {
    FavouritesPageErrorPreview()
}
