package com.dezdeqness.presentation.features.topicdetails

import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.net.toUri
import androidx.lifecycle.HasDefaultViewModelProviderFactory
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.MutableCreationExtras
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.dezdeqness.di.source.NewsSourceComponent
import com.dezdeqness.feature.topicdetails.presentation.TopicDetailsActions
import com.dezdeqness.feature.topicdetails.presentation.TopicDetailsPage
import com.dezdeqness.feature.topicdetails.presentation.TopicDetailsViewModel
import com.dezdeqness.feature.topicdetails.presentation.TopicIdKey
import com.dezdeqness.feature.topicdetails.presentation.models.LinkedEntityUiModel
import com.dezdeqness.feature.topicdetails.presentation.store.TopicDetailsNamespace
import com.dezdeqness.foundation.utils.collectEvents
import com.dezdeqness.presentation.AnimeDetails
import com.dezdeqness.presentation.CharacterDetails
import com.dezdeqness.requireSourceComponent

@Composable
fun TopicDetailsStandalonePage(
    topicId: Long,
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val topicDetailsComponent = remember {
        context.requireSourceComponent<NewsSourceComponent>()
            .topicDetailsComponent()
            .create()
    }

    val owner = LocalViewModelStoreOwner.current
    val extras = if (owner is HasDefaultViewModelProviderFactory) {
        owner.defaultViewModelCreationExtras
    } else {
        CreationExtras.Empty
    }

    val viewModel = viewModel<TopicDetailsViewModel>(
        key = "topic_details_$topicId",
        factory = topicDetailsComponent.viewModelFactory(),
        extras = MutableCreationExtras(extras).apply {
            set(TopicIdKey, topicId)
        },
    )

    TopicDetailsPage(
        modifier = modifier,
        stateFlow = viewModel.state,
        commentsFlow = viewModel.comments,
        actions = object : TopicDetailsActions {
            override fun onBackPressed() {
                navController.popBackStack()
            }

            override fun onPullDownRefreshed() {
                viewModel.onPullDownRefreshed()
            }

            override fun onLinkedEntityClicked(entity: LinkedEntityUiModel) {
                when (entity) {
                    is LinkedEntityUiModel.Anime -> navController.navigate(AnimeDetails(entity.id))
                    is LinkedEntityUiModel.Character -> navController.navigate(CharacterDetails(entity.id))
                }
            }

            override fun onLoadMoreComments() {
                viewModel.onLoadMoreComments()
            }

            override fun onVideoClicked(url: String) {
                context.startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
            }
        },
    )

    viewModel.effects.collectEvents {
        when (it) {
            TopicDetailsNamespace.Effect.Error -> {
                viewModel.onErrorMessage()
            }
        }
    }
}
