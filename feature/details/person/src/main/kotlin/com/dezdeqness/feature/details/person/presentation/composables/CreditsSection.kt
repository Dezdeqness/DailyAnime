package com.dezdeqness.feature.details.person.presentation.composables

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dezdeqness.feature.details.person.presentation.models.CreditItem
import com.dezdeqness.feature.details.person.presentation.preview.PersonDetailsPreviewData
import com.dezdeqness.foundation.ui.theme.AppTheme
import com.dezdeqness.foundation.ui.views.header.Header
import com.dezdeqness.foundation.ui.views.image.AppImage

@Composable
fun CreditsSection(
    title: String,
    items: List<CreditItem>,
    onItemClick: (Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Header(
            title = title,
            titleStyle = AppTheme.typography.headlineSmall,
            verticalPadding = 8.dp,
        )
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 16.dp),
        ) {
            items(items) { item ->
                CreditCard(item = item, onClick = { onItemClick(item.id) })
            }
        }
    }
}

@Composable
private fun CreditCard(
    item: CreditItem,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier
            .width(120.dp)
            .clip(RoundedCornerShape(8.dp))
            .clickable(
                enabled = item.isClickable,
                onClick = onClick,
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(color = AppTheme.colors.ripple),
            ),
    ) {
        AppImage(
            data = item.imageUrl,
            modifier = Modifier
                .width(120.dp)
                .height(170.dp),
        )
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = item.title,
                color = AppTheme.colors.textPrimary,
                style = AppTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                overflow = TextOverflow.Ellipsis,
                maxLines = 2,
                modifier = Modifier.fillMaxWidth(),
            )
            Text(
                text = "",
                style = AppTheme.typography.bodyMedium,
                modifier = Modifier.fillMaxWidth(),
                minLines = 2,
            )
        }
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = item.subtitle,
                color = AppTheme.colors.textSecondary,
                style = AppTheme.typography.bodySmall,
                textAlign = TextAlign.Center,
                overflow = TextOverflow.Ellipsis,
                maxLines = 2,
                modifier = Modifier.fillMaxWidth(),
            )
            Text(
                text = "",
                style = AppTheme.typography.bodySmall,
                modifier = Modifier.fillMaxWidth(),
                minLines = 2,
            )
        }
    }
}

@PreviewLightDark
@Composable
fun CreditsSectionPreview() {
    AppTheme {
        Surface(color = AppTheme.colors.background) {
            CreditsSection(
                title = "Работы",
                items = PersonDetailsPreviewData.works,
                onItemClick = {},
            )
        }
    }
}
