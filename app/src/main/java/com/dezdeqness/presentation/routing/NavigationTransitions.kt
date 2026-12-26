package com.dezdeqness.presentation.routing

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDestination.Companion.hasRoute
import com.dezdeqness.presentation.Screenshots
import com.dezdeqness.presentation.Settings

private typealias NavTransitionScope = AnimatedContentTransitionScope<NavBackStackEntry>

private const val SCREEN_DURATION = 300
private const val SCREEN_FADE_OUT_DURATION = 90
private const val TAB_DURATION = 200
private const val TAB_FADE_OUT_DURATION = 60
private const val MODAL_ENTER_DURATION = 350
private const val MODAL_EXIT_DURATION = 250
private const val VIEWER_DURATION = 250
private const val VIEWER_SCALE = 0.92f
private const val SLIDE_FRACTION = 0.1f

private val StandardEasing = CubicBezierEasing(0.2f, 0f, 0f, 1f)
private val DecelerateEasing = CubicBezierEasing(0f, 0f, 0f, 1f)
private val AccelerateEasing = CubicBezierEasing(0.3f, 0f, 1f, 1f)

fun NavTransitionScope.screenEnter(): EnterTransition = when {
    targetState.isViewer() -> viewerEnter()
    targetState.isModal() -> modalEnter()
    else -> sharedAxisEnter(SlideDirection.Start)
}

fun NavTransitionScope.screenExit(): ExitTransition =
    if (targetState.isOverlay()) {
        ExitTransition.KeepUntilTransitionsFinished
    } else {
        sharedAxisExit(SlideDirection.Start)
    }

fun NavTransitionScope.screenPopEnter(): EnterTransition =
    if (initialState.isOverlay()) EnterTransition.None else sharedAxisEnter(SlideDirection.End)

fun NavTransitionScope.screenPopExit(): ExitTransition = when {
    initialState.isViewer() -> viewerExit()
    initialState.isModal() -> modalExit()
    else -> sharedAxisExit(SlideDirection.End)
}

fun tabEnter(): EnterTransition = fadeThroughEnter(TAB_DURATION, TAB_FADE_OUT_DURATION)

fun tabExit(): ExitTransition = fadeThroughExit(TAB_FADE_OUT_DURATION)

private fun NavTransitionScope.sharedAxisEnter(direction: SlideDirection): EnterTransition =
    fadeThroughEnter(SCREEN_DURATION, SCREEN_FADE_OUT_DURATION) +
        slideIntoContainer(
            towards = direction,
            animationSpec = tween(SCREEN_DURATION, easing = StandardEasing),
            initialOffset = { (it * SLIDE_FRACTION).toInt() },
        )

private fun NavTransitionScope.sharedAxisExit(direction: SlideDirection): ExitTransition =
    fadeThroughExit(SCREEN_FADE_OUT_DURATION) +
        slideOutOfContainer(
            towards = direction,
            animationSpec = tween(SCREEN_DURATION, easing = StandardEasing),
            targetOffset = { (it * SLIDE_FRACTION).toInt() },
        )

private fun fadeThroughEnter(duration: Int, fadeOutDuration: Int): EnterTransition = fadeIn(
    animationSpec = tween(
        durationMillis = duration - fadeOutDuration,
        delayMillis = fadeOutDuration,
        easing = DecelerateEasing,
    ),
)

private fun fadeThroughExit(duration: Int): ExitTransition =
    fadeOut(animationSpec = tween(duration, easing = AccelerateEasing))

private fun NavTransitionScope.modalEnter(): EnterTransition = slideIntoContainer(
    towards = SlideDirection.Up,
    animationSpec = tween(MODAL_ENTER_DURATION, easing = StandardEasing),
)

private fun NavTransitionScope.modalExit(): ExitTransition = slideOutOfContainer(
    towards = SlideDirection.Down,
    animationSpec = tween(MODAL_EXIT_DURATION, easing = AccelerateEasing),
)

private fun viewerEnter(): EnterTransition =
    fadeIn(animationSpec = tween(VIEWER_DURATION, easing = StandardEasing)) +
        scaleIn(
            animationSpec = tween(VIEWER_DURATION, easing = StandardEasing),
            initialScale = VIEWER_SCALE,
        )

private fun viewerExit(): ExitTransition =
    fadeOut(animationSpec = tween(VIEWER_DURATION, easing = StandardEasing)) +
        scaleOut(
            animationSpec = tween(VIEWER_DURATION, easing = StandardEasing),
            targetScale = VIEWER_SCALE,
        )

private fun NavBackStackEntry.isOverlay(): Boolean = isViewer() || isModal()

private fun NavBackStackEntry.isModal(): Boolean = destination.hasRoute<Settings>()

private fun NavBackStackEntry.isViewer(): Boolean = destination.hasRoute<Screenshots>()
