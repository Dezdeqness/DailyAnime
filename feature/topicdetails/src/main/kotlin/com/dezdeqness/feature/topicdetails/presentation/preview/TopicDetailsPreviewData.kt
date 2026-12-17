package com.dezdeqness.feature.topicdetails.presentation.preview

import com.dezdeqness.feature.topicdetails.presentation.models.LinkedEntityState
import com.dezdeqness.feature.topicdetails.presentation.models.LinkedEntityUiModel
import com.dezdeqness.shared.presentation.feature.topic.model.ContentBlock
import com.dezdeqness.shared.presentation.feature.topic.model.ParagraphBlock
import com.dezdeqness.shared.presentation.feature.topic.model.TopicCommentPresentationModel
import com.dezdeqness.shared.presentation.feature.topic.preview.TopicPreviewData

object TopicDetailsPreviewData {

    val topic = TopicPreviewData.detailedTopic

    val linkedEntityCard = LinkedEntityUiModel.Anime(
        id = 16498,
        imageUrl = "",
        title = "Атака титанов: Финал",
        status = "Вышло",
        type = "TV Сериал",
    )

    val linkedEntityState = LinkedEntityState.Loaded(entity = linkedEntityCard)

    val comments = listOf(
        TopicCommentPresentationModel(
            id = 1L,
            userNickname = "Лизочек",
            userAvatarUrl = "",
            date = "15 дек. 2026, 00:27",
            contentBlocks = listOf(
                ParagraphBlock.QuoteContent(
                    blocks = listOf(
                        ParagraphBlock.InlineContent(listOf(ContentBlock.Text("Как вам финал?"))),
                    ),
                ),
                ParagraphBlock.InlineContent(
                    listOf(
                        ContentBlock.Text("Студия", bold = true),
                        ContentBlock.Link(text = "MAPPA", url = ""),
                        ContentBlock.Text("справилась отлично, но концовка спорная:"),
                    ),
                ),
                ParagraphBlock.SpoilerContent(
                    title = "",
                    blocks = listOf(ParagraphBlock.InlineContent(listOf(ContentBlock.Text("Скрытый текст")))),
                ),
            ),
        ),
        TopicCommentPresentationModel(
            id = 2L,
            userNickname = "valeriesq",
            userAvatarUrl = "",
            date = "14 дек. 2026, 22:10",
            contentBlocks = listOf(
                ParagraphBlock.InlineContent(listOf(ContentBlock.Text("Пересматриваю третий раз."))),
            ),
        ),
    )
}
