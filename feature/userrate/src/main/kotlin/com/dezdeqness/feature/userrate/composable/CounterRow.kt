package com.dezdeqness.feature.userrate.composable

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dezdeqness.feature.userrate.R
import com.dezdeqness.foundation.ui.theme.AppTheme

@Composable
internal fun CounterRow(
    title: String,
    value: Long,
    onDecrementClick: () -> Unit,
    onIncrementClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = title,
            style = AppTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
            ),
            color = AppTheme.colors.textPrimary,
        )

        IconButton(onClick = onDecrementClick) {
            Icon(
                painter = painterResource(id = R.drawable.ic_minus),
                contentDescription = null,
                tint = AppTheme.colors.primary,
            )
        }

        Text(
            text = value.toString(),
            style = AppTheme.typography.titleMedium,
            color = AppTheme.colors.textPrimary,
            maxLines = 1,
            modifier = Modifier.padding(horizontal = 12.dp),
        )

        IconButton(onClick = onIncrementClick) {
            Icon(
                painter = painterResource(id = R.drawable.ic_plus),
                contentDescription = null,
                tint = AppTheme.colors.primary,
            )
        }
    }
}

@PreviewLightDark
@Composable
fun CounterRowPreview() {
    AppTheme {
        Surface(color = AppTheme.colors.onPrimary) {
            CounterRow(
                title = "Просмотрено:",
                value = 12,
                onDecrementClick = {},
                onIncrementClick = {},
            )
        }
    }
}
