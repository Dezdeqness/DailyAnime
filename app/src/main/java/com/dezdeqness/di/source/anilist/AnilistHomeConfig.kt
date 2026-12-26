package com.dezdeqness.di.source.anilist

import com.dezdeqness.contract.home.HomeBlock
import com.dezdeqness.contract.home.HomeConfig
import com.dezdeqness.contract.source.HomeSection

object AnilistHomeConfig : HomeConfig {
    override val blocks = listOf(
        HomeBlock.Section(HomeSection.Spotlight),
        HomeBlock.Section(HomeSection.Airing),
        HomeBlock.Section(HomeSection.Trending),
        HomeBlock.Section(HomeSection.Season),
        HomeBlock.Section(HomeSection.Upcoming),
        HomeBlock.Section(HomeSection.Top),
    )
}
