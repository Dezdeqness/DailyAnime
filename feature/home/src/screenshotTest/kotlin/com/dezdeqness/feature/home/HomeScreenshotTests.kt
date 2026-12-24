package com.dezdeqness.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.dezdeqness.feature.home.presentation.HomePageAnilistContentPreview
import com.dezdeqness.feature.home.presentation.HomePageEmptyPreview
import com.dezdeqness.feature.home.presentation.HomePageLoadingPreview
import com.dezdeqness.feature.home.presentation.HomePagePreview
import com.dezdeqness.feature.home.presentation.HomePageSectionLoadingPreview
import com.dezdeqness.feature.home.presentation.composables.HomeSpotlightPreview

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
fun HomePageEmptyTest() {
    HomePageEmptyPreview()
}

@PreviewLightDark
@Composable
fun HomePageSectionLoadingTest() {
    HomePageSectionLoadingPreview()
}

@PreviewLightDark
@Composable
fun HomePageAnilistContentTest() {
    HomePageAnilistContentPreview()
}

@PreviewLightDark
@Composable
fun HomeSpotlightTest() {
    HomeSpotlightPreview()
}
