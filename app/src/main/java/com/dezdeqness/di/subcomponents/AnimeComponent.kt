package com.dezdeqness.di.subcomponents

import com.dezdeqness.di.core.BaseComponent
import com.dezdeqness.di.modules.AnimeListModule
import com.dezdeqness.di.modules.SearchInitialFiltersModule
import com.dezdeqness.feature.searchfilter.presentation.SearchGenre
import dagger.BindsInstance
import dagger.Subcomponent

@Subcomponent(modules = [AnimeListModule::class, SearchInitialFiltersModule::class])
interface AnimeComponent : BaseComponent {
    @Subcomponent.Factory
    interface Factory {
        fun create(@BindsInstance genre: SearchGenre?): AnimeComponent
    }
}
