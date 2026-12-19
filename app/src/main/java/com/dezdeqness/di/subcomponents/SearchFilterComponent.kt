package com.dezdeqness.di.subcomponents

import com.dezdeqness.di.core.BaseComponent
import com.dezdeqness.di.modules.AnimeSearchFilterModule
import dagger.Subcomponent

@Subcomponent(modules = [AnimeSearchFilterModule::class])
interface SearchFilterComponent : BaseComponent {
    @Subcomponent.Factory
    interface Factory {
        fun create(): SearchFilterComponent
    }
}
