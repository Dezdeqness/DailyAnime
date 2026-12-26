package com.dezdeqness.contract.home

import com.dezdeqness.contract.source.HomeSection

interface HomeConfig {
    val blocks: List<HomeBlock>
}

sealed interface HomeBlock {
    data class Section(val section: HomeSection) : HomeBlock

    data class Genres(val limit: Int) : HomeBlock

    data object LatestHistory : HomeBlock
}
