package com.dezdeqness.foundation.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.unit.IntOffset
import kotlin.math.roundToInt

const val NO_SNACKBAR_TOP = Float.POSITIVE_INFINITY

val LocalSnackbarTop = staticCompositionLocalOf<State<Float>> { mutableFloatStateOf(NO_SNACKBAR_TOP) }

@Composable
fun Modifier.liftAboveSnackbar(): Modifier {
    val snackbarTop by LocalSnackbarTop.current
    var restingBottom by remember { mutableFloatStateOf(0f) }
    val lift = animateFloatAsState(
        targetValue = (restingBottom - snackbarTop).coerceAtLeast(0f),
        label = "snackbarLift",
    )

    return this
        .onGloballyPositioned { restingBottom = it.positionInRoot().y + it.size.height }
        .offset { IntOffset(x = 0, y = -lift.value.roundToInt()) }
}
