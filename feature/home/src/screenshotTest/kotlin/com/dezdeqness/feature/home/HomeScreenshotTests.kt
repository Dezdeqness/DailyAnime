package com.dezdeqness.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.dezdeqness.feature.home.presentation.HomePageEmptyPreview
import com.dezdeqness.feature.home.presentation.HomePageErrorPreview
import com.dezdeqness.feature.home.presentation.HomePageLoadingPreview
import com.dezdeqness.feature.home.presentation.HomePagePreview

@PreviewLightDark
@Composable
fun HomePageTest() {
    HomePagePreview()
}

@PreviewLightDark
@Composable
fun HomePageLoadingTest() {
    HomePageLoadingPreview()
}

@PreviewLightDark
@Composable
fun HomePageErrorTest() {
    HomePageErrorPreview()
}

@PreviewLightDark
@Composable
fun HomePageEmptyTest() {
    HomePageEmptyPreview()
}
