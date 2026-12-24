package com.dezdeqness.feature.home.presentation

import com.dezdeqness.contract.auth.model.SessionState
import com.dezdeqness.contract.history.model.HistoryEntity
import com.dezdeqness.contract.home.HomeBlock
import com.dezdeqness.contract.home.HomeConfig
import com.dezdeqness.contract.home.model.HomeItemEntity
import com.dezdeqness.contract.source.HomeSection
import com.dezdeqness.contract.source.SourceCalendar
import com.dezdeqness.contract.source.SourceConfig
import com.dezdeqness.contract.source.hasFeature
import com.dezdeqness.data.core.HtmlTextConverter
import com.dezdeqness.data.core.config.ConfigManager
import com.dezdeqness.data.utils.ImageUrlUtils
import com.dezdeqness.feature.history.presentation.models.HistoryModel
import com.dezdeqness.feature.home.R
import com.dezdeqness.feature.home.presentation.models.AuthorizedState
import com.dezdeqness.feature.home.presentation.models.HomeItemUiModel
import com.dezdeqness.feature.home.presentation.models.HomeSlot
import com.dezdeqness.feature.home.presentation.models.HomeUiSection
import com.dezdeqness.foundation.provider.ResourceProvider
import javax.inject.Inject

class HomeComposer @Inject constructor(
    private val resourceProvider: ResourceProvider,
    private val htmlTextConverter: HtmlTextConverter,
    private val sourceConfig: SourceConfig,
    private val homeConfig: HomeConfig,
    private val configManager: ConfigManager,
    private val imageUrlUtils: ImageUrlUtils,
) {

    fun composeSlots(sections: List<HomeSection>): List<HomeSlot> = homeConfig.blocks.flatMap { block ->
        when (block) {
            is HomeBlock.Section -> sections.filter { it == block.section }.map { HomeSlot.Section(it.key) }
            is HomeBlock.Genres -> sections.filterIsInstance<HomeSection.Genre>().map { HomeSlot.Section(it.key) }
            HomeBlock.LatestHistory -> listOf(HomeSlot.History)
        }
    }

    fun composeHeader(session: SessionState): HomeUiSection.Header? = when (session) {
        SessionState.Loading -> null
        SessionState.Unauthenticated -> HomeUiSection.Header(AuthorizedState())
        is SessionState.Authenticated -> HomeUiSection.Header(
            AuthorizedState(isAuthorized = true, userName = session.nickname, avatarUrl = session.avatar),
        )
    }

    fun compose(section: HomeSection, items: List<HomeItemEntity>?): HomeUiSection? =
        if (items?.isEmpty() == true) null else composeSection(section, items?.map(::mapItem))

    fun composeHistory(history: List<HistoryEntity>?): HomeUiSection? =
        if (history?.isEmpty() == true) {
            null
        } else {
            HomeUiSection.LatestHistory(
                title = resourceProvider.getString(R.string.home_section_latest_history),
                item = history?.first()?.let(::mapHistory),
            )
        }

    private fun composeSection(section: HomeSection, items: List<HomeItemUiModel>?): HomeUiSection = when (section) {
        HomeSection.Spotlight -> HomeUiSection.Spotlight(
            label = resourceProvider.getString(R.string.home_section_spotlight),
            item = items?.first(),
        )

        HomeSection.NewThisWeek -> HomeUiSection.Carousel(
            title = resourceProvider.getString(R.string.home_section_new_this_week),
            items = items,
            isHeaderClickable = configManager.isCalendarEnabled && sourceConfig.hasFeature<SourceCalendar>(),
        )

        HomeSection.Airing -> HomeUiSection.Carousel(
            title = resourceProvider.getString(R.string.home_section_airing),
            items = items,
            isHeaderClickable = false,
        )

        is HomeSection.Genre -> HomeUiSection.AnimeRow(title = section.name, items = items, genreId = section.id)
        HomeSection.Trending -> composeRow(R.string.home_section_trending, items)
        HomeSection.Season -> composeRow(R.string.home_section_season, items)
        HomeSection.Upcoming -> composeRow(R.string.home_section_upcoming, items)
        HomeSection.Top -> composeRow(R.string.home_section_top, items)
    }

    private fun composeRow(titleId: Int, items: List<HomeItemUiModel>?) =
        HomeUiSection.AnimeRow(title = resourceProvider.getString(titleId), items = items)

    private fun mapHistory(item: HistoryEntity) = HistoryModel.HistoryUiModel(
        name = item.itemRussian.ifEmpty { item.itemName },
        action = htmlTextConverter.toPlainText(item.description),
        imageUrl = imageUrlUtils.getImageWithBaseUrl(item.image),
    )

    private fun mapItem(item: HomeItemEntity) = HomeItemUiModel(
        id = item.id,
        title = item.title,
        imageUrl = item.imageUrl,
        description = htmlTextConverter.toPlainText(item.description),
    )
}
