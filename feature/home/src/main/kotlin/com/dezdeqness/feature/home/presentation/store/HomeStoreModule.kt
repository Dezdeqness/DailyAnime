package com.dezdeqness.feature.home.presentation.store

import com.dezdeqness.architecture.store.CompositeActor
import com.dezdeqness.architecture.store.CompositeReducer
import com.dezdeqness.architecture.store.FeatureActor
import com.dezdeqness.architecture.store.FeatureReducer
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.Effect
import com.dezdeqness.feature.home.presentation.store.HomeNamespace.State
import com.dezdeqness.feature.home.presentation.store.actor.HomeHeaderActor
import com.dezdeqness.feature.home.presentation.store.actor.HomeHistoryAvailabilityActor
import com.dezdeqness.feature.home.presentation.store.actor.HomeHistoryRefreshActor
import com.dezdeqness.feature.home.presentation.store.actor.HomeSectionsActor
import com.dezdeqness.feature.home.presentation.store.actor.HomeSectionsRefreshActor
import com.dezdeqness.feature.home.presentation.store.reducer.HomeHeaderReducer
import com.dezdeqness.feature.home.presentation.store.reducer.HomeHistoryReducer
import com.dezdeqness.feature.home.presentation.store.reducer.HomeNavigationReducer
import com.dezdeqness.feature.home.presentation.store.reducer.HomeSectionsReducer
import dagger.Module
import dagger.Provides
import dagger.multibindings.IntoSet
import javax.inject.Qualifier
import money.vivid.elmslie.core.store.ElmStore

@Qualifier
@Retention(AnnotationRetention.RUNTIME)
annotation class HomeStore

@Module
object HomeStoreModule {

    @HomeStore
    @IntoSet
    @Provides
    fun provideSectionsReducer(reducer: HomeSectionsReducer): FeatureReducer<*, State, Effect, Any> = reducer

    @HomeStore
    @IntoSet
    @Provides
    fun provideHeaderReducer(reducer: HomeHeaderReducer): FeatureReducer<*, State, Effect, Any> = reducer

    @HomeStore
    @IntoSet
    @Provides
    fun provideNavigationReducer(reducer: HomeNavigationReducer): FeatureReducer<*, State, Effect, Any> = reducer

    @HomeStore
    @IntoSet
    @Provides
    fun provideSectionsActor(actor: HomeSectionsActor): FeatureActor<*, Any> = actor

    @HomeStore
    @IntoSet
    @Provides
    fun provideSectionsRefreshActor(actor: HomeSectionsRefreshActor): FeatureActor<*, Any> = actor

    @HomeStore
    @IntoSet
    @Provides
    fun provideHeaderActor(actor: HomeHeaderActor): FeatureActor<*, Any> = actor

    @HomeStore
    @IntoSet
    @Provides
    fun provideHistoryReducer(reducer: HomeHistoryReducer): FeatureReducer<*, State, Effect, Any> = reducer

    @HomeStore
    @IntoSet
    @Provides
    fun provideHistoryAvailabilityActor(actor: HomeHistoryAvailabilityActor): FeatureActor<*, Any> = actor

    @HomeStore
    @IntoSet
    @Provides
    fun provideHistoryRefreshActor(actor: HomeHistoryRefreshActor): FeatureActor<*, Any> = actor

    @HomeStore
    @Provides
    fun provideStore(
        @HomeStore reducers: Set<@JvmSuppressWildcards FeatureReducer<*, State, Effect, Any>>,
        @HomeStore actors: Set<@JvmSuppressWildcards FeatureActor<*, Any>>,
    ): ElmStore<Any, State, Effect, Any> = ElmStore(
        initialState = State(),
        reducer = CompositeReducer(reducers),
        actor = CompositeActor(actors),
    )
}
