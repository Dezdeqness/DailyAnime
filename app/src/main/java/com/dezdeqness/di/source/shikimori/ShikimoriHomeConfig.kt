package com.dezdeqness.di.source.shikimori

import com.dezdeqness.contract.home.HomeBlock
import com.dezdeqness.contract.home.HomeConfig
import com.dezdeqness.contract.source.HomeSection

object ShikimoriHomeConfig : HomeConfig {
    override val blocks = listOf(
        HomeBlock.Section(HomeSection.NewThisWeek),
        HomeBlock.LatestHistory,
        HomeBlock.Genres(limit = 3),
    )
}
