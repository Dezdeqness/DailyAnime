package com.dezdeqness.di.source

import com.dezdeqness.contract.auth.SessionManager
import com.dezdeqness.contract.source.SourceConfig
import com.dezdeqness.data.analytics.AnalyticsManager
import com.dezdeqness.di.subcomponents.MainComponent
import com.dezdeqness.di.subcomponents.OnboardingSubcomponent
import com.dezdeqness.di.subcomponents.RoutingComponent
import com.dezdeqness.di.subcomponents.ScreenshotsViewerComponent
import com.dezdeqness.di.subcomponents.SettingsComponent

interface SourceComponent {
    val sourceConfig: SourceConfig

    val sessionManager: SessionManager

    val analyticsManager: AnalyticsManager

    fun mainComponent(): MainComponent.Factory

    fun routingComponent(): RoutingComponent.Factory

    fun settingsComponent(): SettingsComponent.Factory

    fun onboardingComponent(): OnboardingSubcomponent.Factory

    fun screenshotsViewerComponent(): ScreenshotsViewerComponent.Builder
}
