package com.dezdeqness.feature.topicdetails.presentation.composables

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dezdeqness.architecture.store.paging.PageFooter
import com.dezdeqness.architecture.store.paging.PagedContent
import com.dezdeqness.feature.topicdetails.R
import com.dezdeqness.feature.topicdetails.presentation.preview.TopicDetailsPreviewData
import com.dezdeqness.foundation.ui.theme.AppTheme
import com.dezdeqness.foundation.ui.views.buttons.AppTextButton
import com.dezdeqness.foundation.ui.views.header.Header
import com.dezdeqness.shared.presentation.feature.topic.composables.TopicUserInfoRow
import com.dezdeqness.shared.presentation.feature.topic.composables.blocks.ContentBlockRenderer
import com.dezdeqness.shared.presentation.feature.topic.model.TopicCommentPresentationModel

internal fun LazyListScope.topicComments(
    count: Long,
    comments: PagedContent<TopicCommentPresentationModel>,
    onRetryClick: () -> Unit,
    onVideoClick: (String) -> Unit,
) {
    item(key = "comments_header") {
        Header(
            title = if (count > 0) {
                stringResource(R.string.topic_details_comments_count, count)
            } else {
                stringResource(R.string.topic_details_comments)
            },
            titleStyle = AppTheme.typography.headlineSmall,
            verticalPadding = 8.dp,
        )
    }

    when (comments) {
        PagedContent.Loading -> item(key = "comments_footer") { CommentsLoading() }

        PagedContent.Empty -> item(key = "comments_footer") {
            Text(
                text = stringResource(R.string.topic_details_comments_empty),
                color = AppTheme.colors.textSecondary,
                style = AppTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
            )
        }

        PagedContent.Error -> item(key = "comments_footer") { CommentsError(onRetryClick = onRetryClick) }

        is PagedContent.Items -> {
            items(comments.items.distinctBy { it.id }, key = { "comment_${it.id}" }) { comment ->
                TopicCommentItem(comment = comment, onVideoClick = onVideoClick)
            }

            when (comments.footer) {
                PageFooter.Failed -> item(key = "comments_footer") { CommentsError(onRetryClick = onRetryClick) }
                PageFooter.End -> Unit
                PageFooter.Loading, PageFooter.CanLoadMore -> item(key = "comments_footer") { CommentsLoading() }
            }
        }
    }
}

@Composable
private fun TopicCommentItem(
    comment: TopicCommentPresentationModel,
    onVideoClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        TopicUserInfoRow(
            userAvatarUrl = comment.userAvatarUrl,
            userNickname = comment.userNickname,
            date = comment.date,
        )
        Spacer(modifier = Modifier.height(8.dp))
        ContentBlockRenderer(
            blocks = comment.contentBlocks,
            onVideoClick = onVideoClick,
        )
        HorizontalDivider(
            color = AppTheme.colors.border,
            modifier = Modifier.padding(top = 12.dp),
        )
    }
}

@Composable
private fun CommentsLoading() {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
    ) {
        CircularProgressIndicator(
            color = AppTheme.colors.accent,
            modifier = Modifier.size(32.dp),
        )
    }
}

@Composable
private fun CommentsError(onRetryClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
    ) {
        Text(
            text = stringResource(R.string.topic_details_comments_error),
            color = AppTheme.colors.textSecondary,
            style = AppTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
        )
        AppTextButton(
            title = stringResource(R.string.topic_details_comments_retry),
            onClick = onRetryClick,
        )
    }
}

@PreviewLightDark
@Composable
fun TopicCommentsPreview() {
    TopicCommentsPreviewContent(PagedContent.Items(TopicDetailsPreviewData.comments, PageFooter.Failed))
}

@PreviewLightDark
@Composable
fun TopicCommentsEmptyPreview() {
    TopicCommentsPreviewContent(PagedContent.Empty)
}

@Composable
private fun TopicCommentsPreviewContent(comments: PagedContent<TopicCommentPresentationModel>) {
    AppTheme {
        Surface(color = AppTheme.colors.background) {
            LazyColumn {
                topicComments(
                    count = (comments as? PagedContent.Items)?.items?.size?.toLong() ?: 0L,
                    comments = comments,
                    onRetryClick = {},
                    onVideoClick = {},
                )
            }
        }
    }
}
