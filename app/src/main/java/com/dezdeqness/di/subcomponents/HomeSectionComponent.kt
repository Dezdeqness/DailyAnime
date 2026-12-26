package com.dezdeqness.di.subcomponents

import com.dezdeqness.di.core.BaseComponent
import com.dezdeqness.di.modules.HomeSectionModule
import dagger.BindsInstance
import dagger.Subcomponent
import javax.inject.Named

@Subcomponent(modules = [HomeSectionModule::class])
interface HomeSectionComponent : BaseComponent {
    @Subcomponent.Factory
    interface Factory {
        fun create(@BindsInstance @Named("sectionId") sectionId: String): HomeSectionComponent
    }
}
