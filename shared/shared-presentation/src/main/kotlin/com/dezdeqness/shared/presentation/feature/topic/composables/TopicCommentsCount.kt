package com.dezdeqness.shared.presentation.feature.topic.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dezdeqness.foundation.ui.theme.AppTheme
import com.dezdeqness.shared.presentation.R

@Composable
fun TopicCommentsCount(
    count: Long,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_topic_comments),
            contentDescription = stringResource(R.string.topic_comments_count_description),
            tint = AppTheme.colors.textSecondary,
            modifier = Modifier.size(16.dp),
        )
        Text(
            text = count.toString(),
            color = AppTheme.colors.textSecondary,
            fontSize = 13.sp,
        )
    }
}
