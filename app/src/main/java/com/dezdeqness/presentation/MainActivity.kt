package com.dezdeqness.presentation

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.annotation.DrawableRes
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.dezdeqness.R
import com.dezdeqness.appComponent
import com.dezdeqness.contract.settings.models.InitialSection
import com.dezdeqness.contract.settings.models.InitialSectionPreference
import com.dezdeqness.contract.settings.models.NightThemePreference
import com.dezdeqness.contract.settings.models.ThemeMode
import com.dezdeqness.contract.source.SourceAuth
import com.dezdeqness.contract.source.SourceConfig
import com.dezdeqness.contract.source.hasFeature
import com.dezdeqness.data.analytics.AnalyticsManager
import com.dezdeqness.data.core.config.ConfigManager
import com.dezdeqness.feature.searchfilter.presentation.SearchGenre
import com.dezdeqness.feature.stats.presentation.anime.deserializeListFromString
import com.dezdeqness.foundation.message.MessageEvent.MessageEventStatus
import com.dezdeqness.foundation.ui.theme.AppTheme
import com.dezdeqness.foundation.utils.collectEvents
import com.dezdeqness.presentation.event.LanguageDisclaimer
import com.dezdeqness.presentation.event.NavigateToOnboarding
import com.dezdeqness.presentation.features.achievements.AchievementsStandalonePage
import com.dezdeqness.presentation.features.animechronology.AnimeChronologyStandalonePage
import com.dezdeqness.presentation.features.animedetails.AnimeDetailsStandalonePage
import com.dezdeqness.presentation.features.animelist.SearchPageStandalone
import com.dezdeqness.presentation.features.animesimilar.AnimeSimilarStandalonePage
import com.dezdeqness.presentation.features.animestats.AnimeStatsStandalonePage
import com.dezdeqness.presentation.features.calendar.CalendarStandalonePage
import com.dezdeqness.presentation.features.characterdetails.CharacterDetailsStandalonePage
import com.dezdeqness.presentation.features.favourite.FavouriteStandalonePage
import com.dezdeqness.presentation.features.forum.ForumStandalonePage
import com.dezdeqness.presentation.features.forum.ForumTopicsStandalonePage
import com.dezdeqness.presentation.features.history.HistoryStandalonePage
import com.dezdeqness.presentation.features.home.HomePageStandalone
import com.dezdeqness.presentation.features.personallist.PersonalHostStandalonePage
import com.dezdeqness.presentation.features.persondetails.PersonDetailsStandalonePage
import com.dezdeqness.presentation.features.profile.AccountlessProfileStandalonePage
import com.dezdeqness.presentation.features.profile.ProfilePageStandalone
import com.dezdeqness.presentation.features.screenshotsviewer.ScreenshotsViewerStandalone
import com.dezdeqness.presentation.features.settings.SettingsPageStandalone
import com.dezdeqness.presentation.features.stats.StatsStandalonePage
import com.dezdeqness.presentation.features.topicdetails.TopicDetailsStandalonePage
import com.dezdeqness.presentation.features.useroboarding.OnboardingActivity
import com.dezdeqness.presentation.features.useroboarding.selectgenres.SelectGenresStandalonePage
import com.dezdeqness.presentation.routing.slideInFromBottom
import com.dezdeqness.presentation.routing.slideInFromStart
import com.dezdeqness.presentation.routing.slideInFromTop
import com.dezdeqness.presentation.routing.slideOutToBottom
import com.dezdeqness.presentation.routing.slideOutToStart
import com.dezdeqness.presentation.routing.slideOutToTop
import com.dezdeqness.shared.presentation.navigation.availableSections
import com.dezdeqness.shared.presentation.navigation.resolveInitialSection
import com.dezdeqness.sourceComponent
import com.dezdeqness.ui.CustomSnackbarVisuals
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private val themeModeFlow = MutableStateFlow<ThemeMode?>(null)

    @Inject
    lateinit var viewModelFactory: ViewModelProvider.Factory

    @Inject
    lateinit var analyticsManager: AnalyticsManager

    @Inject
    lateinit var configManager: ConfigManager

    @Inject
    lateinit var sourceConfig: SourceConfig

    private val mainViewModel by viewModels<MainViewModel>(
        factoryProducer = {
            viewModelFactory
        },
    )

    private val initialSectionFlow = MutableStateFlow<InitialSection?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        application
            .sourceComponent
            .mainComponent()
            .create()
            .inject(this)

        lifecycleScope.launch {
            val mode = application
                .appComponent
                .settingsRepository()
                .getPreference(NightThemePreference)

            applyTheme(mode)
        }

        lifecycleScope.launch {
            application
                .appComponent
                .settingsRepository()
                .observePreference(NightThemePreference)
                .drop(1)
                .collect { mode ->
                    applyTheme(mode)
                }
        }

        lifecycleScope.launch {
            val section = application
                .appComponent
                .settingsRepository()
                .getPreference(InitialSectionPreference)

            initialSectionFlow.value = section
        }

        setContent {
            val rootController = rememberNavController()
            val snackbarHostState = remember { SnackbarHostState() }

            val navBackStackEntry by rootController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            val coroutineScope = rememberCoroutineScope()

            val themeMode by themeModeFlow.collectAsStateWithLifecycle()

            AppContentTheme(themeMode = themeMode) {
                val section by initialSectionFlow.collectAsStateWithLifecycle()
                val tabSections = remember {
                    availableSections(sourceConfig, configManager.isCalendarEnabled)
                }

                Box(modifier = Modifier.fillMaxSize()) {
                    NavHost(
                        navController = rootController,
                        startDestination = RootRoute,
                        modifier = Modifier.fillMaxSize(),
                    ) {
                        composable<RootRoute> {
                            val navController = rememberNavController()

                            Scaffold(
                                contentWindowInsets = WindowInsets(0.dp),
                                bottomBar = {
                                    NavigationBar(
                                        containerColor = MaterialTheme.colorScheme.background,
                                        tonalElevation = 0.dp,
                                    ) {
                                        val navBackStackEntry =
                                            navController.currentBackStackEntryAsState().value
                                        val currentDestination = navBackStackEntry?.destination

                                        tabSections.forEach { tabSection ->
                                            val route = sectionToRoute(tabSection)
                                            val isSelected =
                                                currentDestination?.hierarchy?.any {
                                                    it.hasRoute(route::class)
                                                } == true

                                            NavigationBarItem(
                                                selected = isSelected,
                                                colors = NavigationBarItemDefaults.colors(
                                                    indicatorColor = AppTheme.colors.border,
                                                ),
                                                onClick = {
                                                    if (currentDestination != route) {
                                                        navController.navigate(route) {
                                                            popUpTo(navController.graph.findStartDestination().id) {
                                                                saveState = true
                                                            }
                                                            launchSingleTop = true
                                                            restoreState = true
                                                        }
                                                    }
                                                },
                                                icon = {
                                                    Icon(
                                                        painterResource(sectionIcon(tabSection)),
                                                        contentDescription = null,
                                                        modifier = Modifier.size(24.dp),
                                                    )
                                                },
                                            )
                                        }
                                    }
                                },
                                containerColor = AppTheme.colors.background,
                            ) { padding ->
                                val localSection = section ?: return@Scaffold

                                NavHost(
                                    navController = navController,
                                    startDestination = sectionToRoute(resolveInitialSection(localSection, tabSections)),
                                    modifier = Modifier
                                        .padding(padding)
                                        .fillMaxSize(),
                                ) {
                                    composable<BottomBarNav.PersonalList> {
                                        PersonalHostStandalonePage(
                                            modifier = Modifier.fillMaxSize(),
                                            navController = navController,
                                            rootController = rootController,
                                        )
                                    }
                                    composable<BottomBarNav.Home>(
                                        enterTransition = {
                                            slideInFromTop()
                                        },
                                        popExitTransition = {
                                            slideOutToTop()
                                        },
                                    ) {
                                        HomePageStandalone(
                                            modifier = Modifier.fillMaxSize(),
                                            navController = navController,
                                            rootController = rootController,
                                        )
                                    }
                                    composable<BottomBarNav.Calendar>(
                                        enterTransition = {
                                            slideInFromTop()
                                        },
                                        popExitTransition = {
                                            slideOutToTop()
                                        },
                                    ) {
                                        CalendarStandalonePage(
                                            modifier = Modifier.fillMaxSize(),
                                            navController = rootController,
                                        )
                                    }
                                    composable<BottomBarNav.News>(
                                        enterTransition = {
                                            slideInFromTop()
                                        },
                                        popExitTransition = {
                                            slideOutToTop()
                                        },
                                    ) {
                                        ForumStandalonePage(
                                            modifier = Modifier.fillMaxSize(),
                                            navController = rootController,
                                        )
                                    }
                                    composable<BottomBarNav.Search>(
                                        enterTransition = {
                                            slideInFromTop()
                                        },
                                        popExitTransition = {
                                            slideOutToTop()
                                        },
                                    ) {
                                        SearchPageStandalone(
                                            modifier = Modifier.fillMaxSize(),
                                            navController = rootController,
                                        )
                                    }
                                    composable<BottomBarNav.Profile>(
                                        enterTransition = {
                                            slideInFromTop()
                                        },
                                        popExitTransition = {
                                            slideOutToTop()
                                        },
                                    ) {
                                        if (sourceConfig.hasFeature<SourceAuth>()) {
                                            ProfilePageStandalone(
                                                modifier = Modifier.fillMaxSize(),
                                                navController = rootController,
                                            )
                                        } else {
                                            AccountlessProfileStandalonePage(
                                                modifier = Modifier.fillMaxSize(),
                                                navController = rootController,
                                            )
                                        }
                                    }
                                }
                            }

                            mainViewModel.events.collectEvents { event ->
                                when (event) {
                                    is LanguageDisclaimer -> {
                                        showLanguageDisclaimer()
                                    }

                                    is NavigateToOnboarding -> {
                                        startActivity(
                                            OnboardingActivity.newIntent(this@MainActivity),
                                        )
                                        @Suppress("DEPRECATION")
                                        overridePendingTransition(R.anim.onboarding_slide_in_up, 0)
                                    }

                                    else -> {}
                                }
                            }
                        }

                        composable<History>(
                            enterTransition = {
                                slideInFromStart()
                            },
                            popExitTransition = {
                                slideOutToStart()
                            },
                        ) {
                            HistoryStandalonePage(
                                modifier = Modifier.fillMaxSize(),
                                navController = rootController,
                            )
                        }
                        composable<Settings>(
                            enterTransition = {
                                slideInFromBottom()
                            },
                            popExitTransition = {
                                slideOutToBottom()
                            },
                        ) {
                            SettingsPageStandalone(
                                modifier = Modifier.fillMaxSize(),
                                navController = rootController,
                            )
                        }
                        composable<SelectGenres>(
                            enterTransition = {
                                slideInFromBottom()
                            },
                            popExitTransition = {
                                slideOutToBottom()
                            },
                        ) {
                            SelectGenresStandalonePage(
                                modifier = Modifier.fillMaxSize(),
                                navController = rootController,
                            )
                        }
                        composable<Stats>(
                            enterTransition = {
                                slideInFromStart()
                            },
                            popExitTransition = {
                                slideOutToStart()
                            },
                        ) {
                            StatsStandalonePage(
                                modifier = Modifier.fillMaxSize(),
                                navController = rootController,
                            )
                        }
                        composable<AnimeDetails>(
                            enterTransition = { slideInFromStart() },
                            popExitTransition = { slideOutToStart() },
                        ) { backStackEntry ->
                            val route = backStackEntry.toRoute<AnimeDetails>()
                            AnimeDetailsStandalonePage(
                                modifier = Modifier.fillMaxSize(),
                                navController = rootController,
                                animeId = route.id,
                            )
                        }
                        composable<GenreSearch>(
                            enterTransition = { slideInFromStart() },
                            popExitTransition = { slideOutToStart() },
                        ) { backStackEntry ->
                            val route = backStackEntry.toRoute<GenreSearch>()

                            val searchGenre = SearchGenre(id = route.id, name = route.name)
                            SearchPageStandalone(
                                navController = rootController,
                                genre = searchGenre,
                                onBackClicked = { rootController.popBackStack() },
                            )
                        }
                        composable<CharacterDetails>(
                            enterTransition = { slideInFromStart() },
                            popExitTransition = { slideOutToStart() },
                        ) { backStackEntry ->
                            val route = backStackEntry.toRoute<CharacterDetails>()
                            CharacterDetailsStandalonePage(
                                modifier = Modifier.fillMaxSize(),
                                navController = rootController,
                                characterId = route.id,
                            )
                        }
                        composable<PersonDetails>(
                            enterTransition = { slideInFromStart() },
                            popExitTransition = { slideOutToStart() },
                        ) { backStackEntry ->
                            val route = backStackEntry.toRoute<PersonDetails>()
                            PersonDetailsStandalonePage(
                                modifier = Modifier.fillMaxSize(),
                                navController = rootController,
                                personId = route.id,
                            )
                        }
                        composable<TopicDetails>(
                            enterTransition = {
                                slideInFromStart()
                            },
                            popExitTransition = {
                                slideOutToStart()
                            },
                        ) { backStackEntry ->
                            val topicDetails = backStackEntry.toRoute<TopicDetails>()

                            TopicDetailsStandalonePage(
                                modifier = Modifier.fillMaxSize(),
                                navController = rootController,
                                topicId = topicDetails.id,
                            )
                        }
                        composable<Achievements>(
                            enterTransition = {
                                slideInFromStart()
                            },
                            popExitTransition = {
                                slideOutToStart()
                            },
                        ) { backStackEntry ->
                            val achievements = backStackEntry.toRoute<Achievements>()

                            AchievementsStandalonePage(
                                modifier = Modifier.fillMaxSize(),
                                navController = rootController,
                                userId = achievements.userId,
                            )
                        }
                        composable<Favourites>(
                            enterTransition = {
                                slideInFromStart()
                            },
                            popExitTransition = {
                                slideOutToStart()
                            },
                        ) { backStackEntry ->
                            val favourites = backStackEntry.toRoute<Favourites>()

                            FavouriteStandalonePage(
                                modifier = Modifier.fillMaxSize(),
                                navController = rootController,
                                userId = favourites.userId,
                            )
                        }

                        composable<Similar>(
                            enterTransition = {
                                slideInFromStart()
                            },
                            popExitTransition = {
                                slideOutToStart()
                            },
                        ) { backStackEntry ->
                            val similar = backStackEntry.toRoute<Similar>()

                            AnimeSimilarStandalonePage(
                                modifier = Modifier.fillMaxSize(),
                                navController = rootController,
                                animeId = similar.id,
                            )
                        }

                        composable<Chronology>(
                            enterTransition = {
                                slideInFromStart()
                            },
                            popExitTransition = {
                                slideOutToStart()
                            },
                        ) { backStackEntry ->
                            val chronology = backStackEntry.toRoute<Chronology>()

                            AnimeChronologyStandalonePage(
                                modifier = Modifier.fillMaxSize(),
                                navController = rootController,
                                animeId = chronology.id,
                            )
                        }

                        composable<DetailsStats>(
                            enterTransition = {
                                slideInFromStart()
                            },
                            popExitTransition = {
                                slideOutToStart()
                            },
                        ) { backStackEntry ->
                            val detailsStats = backStackEntry.toRoute<DetailsStats>()

                            val scoreList = deserializeListFromString(detailsStats.scoreString)
                            val statusesList =
                                deserializeListFromString(detailsStats.statusesString)

                            AnimeStatsStandalonePage(
                                modifier = Modifier.fillMaxSize(),
                                navController = rootController,
                                scoreList = scoreList,
                                statusesList = statusesList,
                            )
                        }

                        composable<Screenshots>(
                            enterTransition = {
                                slideInFromStart()
                            },
                            popExitTransition = {
                                slideOutToStart()
                            },
                        ) { backStackEntry ->
                            val screenshots = backStackEntry.toRoute<Screenshots>()

                            ScreenshotsViewerStandalone(
                                modifier = Modifier.fillMaxSize(),
                                navController = rootController,
                                screenshots = screenshots.screenshots,
                                index = screenshots.index,
                            )
                        }

                        composable<Forum>(
                            enterTransition = {
                                slideInFromStart()
                            },
                            popExitTransition = {
                                slideOutToStart()
                            },
                        ) {
                            ForumStandalonePage(
                                modifier = Modifier.fillMaxSize(),
                                navController = rootController,
                            )
                        }

                        composable<ForumTopics>(
                            enterTransition = {
                                slideInFromStart()
                            },
                            popExitTransition = {
                                slideOutToStart()
                            },
                        ) { backStackEntry ->
                            val forumTopics = backStackEntry.toRoute<ForumTopics>()

                            ForumTopicsStandalonePage(
                                modifier = Modifier.fillMaxSize(),
                                navController = rootController,
                                permalink = forumTopics.permalink,
                                title = forumTopics.title,
                            )
                        }
                    }

                    SnackbarHost(
                        hostState = snackbarHostState,
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 56.dp),
                        snackbar = { data ->
                            val visuals = (data.visuals as? CustomSnackbarVisuals)
                                ?: return@SnackbarHost

                            val color = when (visuals.messageStatus) {
                                MessageEventStatus.Success -> AppTheme.colors.success
                                MessageEventStatus.Error -> AppTheme.colors.error
                                MessageEventStatus.Unknown -> AppTheme.colors.background
                            }

                            Snackbar(
                                snackbarData = data,
                                containerColor = color,
                                actionColor = Color.Transparent,
                                contentColor = Color.White,
                            )
                        },
                    )
                }

                val isNotScreenshots =
                    currentRoute?.contains(Screenshots::class.simpleName.toString()) == false

                if (isNotScreenshots) {
                    StatusBarProtection()
                }

                mainViewModel.messageState.collectEvents { event ->
                    coroutineScope.launch {
                        snackbarHostState.showSnackbar(
                            CustomSnackbarVisuals(
                                message = event.text,
                                messageStatus = event.status,
                            ),
                        )
                    }
                }
            }
        }
    }

    private fun applyTheme(mode: ThemeMode) {
        val themeMode = when (mode) {
            ThemeMode.SYSTEM -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
            ThemeMode.LIGHT -> AppCompatDelegate.MODE_NIGHT_NO
            ThemeMode.DARK, ThemeMode.AMOLED -> AppCompatDelegate.MODE_NIGHT_YES
        }
        AppCompatDelegate.setDefaultNightMode(themeMode)

        themeModeFlow.value = mode
    }

    private fun sectionToRoute(section: InitialSection) = when (section) {
        InitialSection.FAVORITES -> BottomBarNav.PersonalList
        InitialSection.HOME -> BottomBarNav.Home
        InitialSection.CALENDAR -> BottomBarNav.Calendar
        InitialSection.SEARCH -> BottomBarNav.Search
        InitialSection.PROFILE -> BottomBarNav.Profile
        InitialSection.NEWS -> BottomBarNav.News
    }

    @DrawableRes
    private fun sectionIcon(section: InitialSection) = when (section) {
        InitialSection.FAVORITES -> R.drawable.ic_personal_list_filled
        InitialSection.HOME -> R.drawable.ic_personal_home_filled
        InitialSection.NEWS -> R.drawable.ic_news_filled
        InitialSection.CALENDAR -> R.drawable.ic_calendar_filled
        InitialSection.SEARCH -> R.drawable.ic_search_v2
        InitialSection.PROFILE -> R.drawable.ic_user_filled
    }

    private fun showLanguageDisclaimer() {
        val dialog = MaterialAlertDialogBuilder(this)
            .setTitle(resources.getString(R.string.language_disclaimer_title))
            .setMessage(resources.getString(R.string.language_disclaimer_description))
            .setPositiveButton(resources.getString(R.string.language_disclaimer_positive)) { _, _ ->
            }
            .show()
        dialog.setCanceledOnTouchOutside(false)
    }

    companion object {
        fun newIntent(context: Context) = Intent(context, MainActivity::class.java)
    }
}

@Composable
private fun StatusBarProtection(
    color: Color = AppTheme.colors.onPrimary,
    heightProvider: () -> Float = calculateGradientHeight(),
) {
    Canvas(Modifier.fillMaxSize()) {
        val calculatedHeight = heightProvider()
        val gradient = Brush.verticalGradient(
            colors = listOf(
                color.copy(alpha = 1f),
                color.copy(alpha = .8f),
                Color.Transparent,
            ),
            startY = 0f,
            endY = calculatedHeight,
        )
        drawRect(
            brush = gradient,
            size = Size(size.width, calculatedHeight),
        )
    }
}

@Composable
private fun calculateGradientHeight(): () -> Float {
    val statusBars = WindowInsets.statusBars
    val density = LocalDensity.current
    return { statusBars.getTop(density).times(1.2f) }
}
