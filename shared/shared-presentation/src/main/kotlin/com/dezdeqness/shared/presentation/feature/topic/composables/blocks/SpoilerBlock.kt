package com.dezdeqness.shared.presentation.feature.topic.composables.blocks

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dezdeqness.foundation.ui.theme.AppTheme
import com.dezdeqness.shared.presentation.R
import com.dezdeqness.shared.presentation.feature.topic.model.ContentBlock
import com.dezdeqness.shared.presentation.feature.topic.model.ParagraphBlock

@Composable
fun SpoilerBlock(
    title: String,
    blocks: List<ParagraphBlock>,
    modifier: Modifier = Modifier,
    isInitiallyExpanded: Boolean = false,
    onVideoClick: ((String) -> Unit)? = null,
) {
    var isExpanded by rememberSaveable { mutableStateOf(isInitiallyExpanded) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clip(AppTheme.shapes.small)
            .background(AppTheme.colors.border.copy(alpha = 0.4f)),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clickable(role = Role.Button) { isExpanded = !isExpanded }
                .padding(horizontal = 12.dp, vertical = 8.dp),
        ) {
            Text(
                text = title.ifBlank { stringResource(R.string.topic_spoiler_title) },
                color = AppTheme.colors.textPrimary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f),
            )
            Icon(
                imageVector = if (isExpanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                contentDescription = null,
                tint = AppTheme.colors.textSecondary,
            )
        }

        if (isExpanded) {
            ContentBlockRenderer(
                blocks = blocks,
                modifier = Modifier.padding(start = 12.dp, end = 12.dp, bottom = 8.dp),
                onVideoClick = onVideoClick,
            )
        }
    }
}

@PreviewLightDark
@Composable
fun SpoilerBlockPreview() {
    AppTheme {
        Surface(color = AppTheme.colors.background) {
            Column(modifier = Modifier.padding(16.dp)) {
                val blocks = listOf(
                    ParagraphBlock.InlineContent(blocks = listOf(ContentBlock.Text("Эрен всё это время знал."))),
                )
                SpoilerBlock(title = "", blocks = blocks)
                SpoilerBlock(title = "Концовка манги", blocks = blocks, isInitiallyExpanded = true)
            }
        }
    }
}
