package com.dezdeqness.feature.search.presentation.composables

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExpandedFullScreenSearchBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.SearchBarDefaults.inputFieldColors
import androidx.compose.material3.SearchBarScrollBehavior
import androidx.compose.material3.SearchBarState
import androidx.compose.material3.SearchBarValue
import androidx.compose.material3.Text
import androidx.compose.material3.TopSearchBar
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.dezdeqness.feature.search.R
import com.dezdeqness.foundation.ui.theme.AppTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimeSearch(
    modifier: Modifier = Modifier,
    scrollBehavior: SearchBarScrollBehavior,
    onQueryChanged: (String) -> Unit,
    onBackClicked: (() -> Unit)? = null,
    historyContent: @Composable ColumnScope.(TextFieldState, SearchBarState) -> Unit,
) {
    val shape = RoundedCornerShape(16.dp)

    val searchBarState = rememberSearchBarState()

    val textFieldState = rememberTextFieldState()

    val scope = rememberCoroutineScope()

    LaunchedEffect(searchBarState.currentValue, textFieldState.text) {
        if (searchBarState.currentValue == SearchBarValue.Collapsed && textFieldState.text.isEmpty()) {
            onQueryChanged("")
        }
    }

    val inputField =
        @Composable {
            SearchBarDefaults.InputField(
                modifier = modifier,
                searchBarState = searchBarState,
                shape = shape,
                textFieldState = textFieldState,
                textStyle = AppTheme.typography.titleMedium.copy(
                    color = AppTheme.colors.textPrimary,
                ),
                colors = inputFieldColors().copy(
                    unfocusedContainerColor = AppTheme.colors.surfaceVariant,
                    focusedContainerColor = AppTheme.colors.surfaceVariant,
                ),
                onSearch = {
                    onQueryChanged(textFieldState.text.toString())
                    scope.launch { searchBarState.animateToCollapsed() }
                },
                placeholder = {
                    Text(
                        text = stringResource(id = R.string.search_placeholder_hint),
                        style = AppTheme.typography.titleMedium.copy(
                            color = AppTheme.colors.textPrimary.copy(alpha = 0.8f),
                        ),
                    )
                },
                leadingIcon = {
                    if (searchBarState.currentValue == SearchBarValue.Expanded || onBackClicked != null) {
                        IconButton(
                            onClick = {
                                if (searchBarState.currentValue == SearchBarValue.Expanded) {
                                    scope.launch { searchBarState.animateToCollapsed() }
                                } else {
                                    onBackClicked?.invoke()
                                }
                            },
                        ) {
                            Icon(
                                Icons.AutoMirrored.Default.ArrowBack,
                                contentDescription = null,
                                tint = AppTheme.colors.onSurface,
                            )
                        }
                    } else {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_search),
                            contentDescription = null,
                            tint = AppTheme.colors.onSurface,
                        )
                    }
                },
                trailingIcon = {
                    if (textFieldState.text.isNotEmpty()) {
                        IconButton(
                            onClick = {
                                if (searchBarState.currentValue == SearchBarValue.Collapsed) {
                                    onQueryChanged("")
                                }
                                textFieldState.setTextAndPlaceCursorAtEnd("")
                            },
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_close),
                                contentDescription = null,
                                tint = AppTheme.colors.onSurface,
                            )
                        }
                    }
                },
            )
        }

    TopSearchBar(
        shape = shape,
        scrollBehavior = scrollBehavior,
        state = searchBarState,
        inputField = inputField,
        colors = SearchBarDefaults.colors(
            containerColor = AppTheme.colors.onPrimary,
        ),
    )
    ExpandedFullScreenSearchBar(
        state = searchBarState,
        inputField = inputField,
        colors = SearchBarDefaults.colors(containerColor = AppTheme.colors.surfaceVariant),
    ) {
        historyContent(textFieldState, searchBarState)
    }
}
