package com.dezdeqness.shared.presentation.navigation

import com.dezdeqness.contract.settings.models.InitialSection
import com.dezdeqness.contract.source.SourceCalendar
import com.dezdeqness.contract.source.SourceConfig
import com.dezdeqness.contract.source.SourceHome
import com.dezdeqness.contract.source.SourceNews
import com.dezdeqness.contract.source.SourcePersonalList
import com.dezdeqness.contract.source.SourceSearch
import com.dezdeqness.contract.source.hasFeature

fun availableSections(config: SourceConfig, isCalendarEnabled: Boolean): List<InitialSection> = buildList {
    if (config.hasFeature<SourcePersonalList>()) add(InitialSection.FAVORITES)
    if (config.hasFeature<SourceHome>()) add(InitialSection.HOME)
    if (config.hasFeature<SourceNews>()) add(InitialSection.NEWS)
    if (isCalendarEnabled && config.hasFeature<SourceCalendar>()) add(InitialSection.CALENDAR)
    if (config.hasFeature<SourceSearch>()) add(InitialSection.SEARCH)
    add(InitialSection.PROFILE)
}

fun resolveInitialSection(saved: InitialSection, available: List<InitialSection>): InitialSection =
    saved.takeIf { it in available } ?: available.first()
