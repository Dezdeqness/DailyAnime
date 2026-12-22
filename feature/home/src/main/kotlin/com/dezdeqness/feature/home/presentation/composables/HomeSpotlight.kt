package com.dezdeqness.feature.home.presentation.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.dezdeqness.feature.home.presentation.models.HomeItemUiModel
import com.dezdeqness.foundation.ui.theme.AppTheme
import com.dezdeqness.foundation.ui.views.image.AppImage
import com.dezdeqness.foundation.ui.views.shimmer

private const val SPOTLIGHT_ASPECT_RATIO = 2.2f
private const val SCRIM_ALPHA = 0.75f
private val SpotlightShape = RoundedCornerShape(16.dp)

@Composable
fun HomeSpotlight(
    label: String,
    item: HomeItemUiModel,
    onAnimeClicked: (Long, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth()
            .aspectRatio(SPOTLIGHT_ASPECT_RATIO)
            .clip(SpotlightShape)
            .clickable { onAnimeClicked(item.id, item.title) },
    ) {
        AppImage(
            data = item.imageUrl,
            shape = SpotlightShape,
            modifier = Modifier.fillMaxSize(),
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(AppTheme.colors.black.copy(alpha = 0f), AppTheme.colors.black.copy(alpha = SCRIM_ALPHA)),
                    ),
                )
                .padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 14.dp),
        ) {
            Text(
                text = label,
                style = AppTheme.typography.labelMedium,
                color = AppTheme.colors.accent,
            )
            Text(
                text = item.title,
                style = AppTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = AppTheme.colors.white,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun ShimmerHomeSpotlight(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth()
            .aspectRatio(SPOTLIGHT_ASPECT_RATIO)
            .shimmer(shape = SpotlightShape),
    )
}

@PreviewLightDark
@Composable
fun HomeSpotlightPreview() {
    AppTheme {
        Column(modifier = Modifier.background(AppTheme.colors.onPrimary)) {
            HomeSpotlight(
                label = "№ 1 в тренде",
                item = HomeItemUiModel(id = 154587L, title = "Sousou no Frieren", imageUrl = ""),
                onAnimeClicked = { _, _ -> },
            )
            ShimmerHomeSpotlight()
        }
    }
}
