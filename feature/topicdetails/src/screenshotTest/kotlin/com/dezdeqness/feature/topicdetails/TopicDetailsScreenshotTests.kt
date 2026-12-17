package com.dezdeqness.feature.topicdetails

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.dezdeqness.feature.topicdetails.presentation.composables.LinkedEntityCardPreview
import com.dezdeqness.feature.topicdetails.presentation.composables.TopicCommentsEmptyPreview
import com.dezdeqness.feature.topicdetails.presentation.composables.TopicCommentsPreview
import com.dezdeqness.feature.topicdetails.presentation.composables.TopicDetailsContentPreview
import com.dezdeqness.shared.presentation.feature.topic.composables.blocks.SpoilerBlockPreview

@PreviewLightDark
@Composable
fun LinkedEntityCardTest() {
    LinkedEntityCardPreview()
}

@PreviewLightDark
@Composable
fun TopicDetailsContentTest() {
    TopicDetailsContentPreview()
}

@PreviewLightDark
@Composable
fun TopicCommentsTest() {
    TopicCommentsPreview()
}

@PreviewLightDark
@Composable
fun TopicCommentsEmptyTest() {
    TopicCommentsEmptyPreview()
}

@PreviewLightDark
@Composable
fun SpoilerBlockTest() {
    SpoilerBlockPreview()
}
