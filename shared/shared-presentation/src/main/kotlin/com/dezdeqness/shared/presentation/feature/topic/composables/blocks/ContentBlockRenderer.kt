package com.dezdeqness.shared.presentation.feature.topic.composables.blocks

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.dezdeqness.shared.presentation.feature.topic.model.ParagraphBlock

private const val MAX_PREVIEW_PARAGRAPHS = 2
private const val MAX_PREVIEW_TEXT_LINES = 6
private const val MAX_PREVIEW_IMAGES = 1

@Composable
fun ContentBlockRenderer(
    blocks: List<ParagraphBlock>,
    modifier: Modifier = Modifier,
    isPreview: Boolean = false,
    onVideoClick: ((String) -> Unit)? = null,
) {
    Column(modifier = modifier) {
        var paragraphCount = 0
        var imageCount = 0
        for (paragraph in blocks) {
            when (paragraph) {
                is ParagraphBlock.InlineContent -> {
                    if (isPreview && paragraphCount >= MAX_PREVIEW_PARAGRAPHS) break
                    InlineContentBlock(
                        blocks = paragraph.blocks,
                        maxLines = if (isPreview) MAX_PREVIEW_TEXT_LINES else Int.MAX_VALUE,
                        overflow = if (isPreview) TextOverflow.Ellipsis else TextOverflow.Clip,
                    )
                    paragraphCount++
                }

                is ParagraphBlock.QuoteContent -> {
                    if (isPreview) continue
                    QuoteBlock(blocks = paragraph.blocks, onVideoClick = onVideoClick)
                }

                is ParagraphBlock.SpoilerContent -> {
                    if (isPreview) continue
                    SpoilerBlock(
                        title = paragraph.title,
                        blocks = paragraph.blocks,
                        onVideoClick = onVideoClick,
                    )
                }

                is ParagraphBlock.VideoContent -> {
                    VideoBlock(
                        thumbnailUrl = paragraph.thumbnailUrl,
                        onClick = paragraph.videoUrl.takeIf { onVideoClick != null }?.let { url ->
                            { onVideoClick?.invoke(url) }
                        },
                    )
                }

                is ParagraphBlock.ImageContent -> {
                    if (isPreview && imageCount >= MAX_PREVIEW_IMAGES) continue
                    ImageBlock(url = paragraph.originalUrl)
                    imageCount++
                }

                is ParagraphBlock.Spacer -> {
                    if (isPreview && paragraphCount >= MAX_PREVIEW_PARAGRAPHS) break
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}
