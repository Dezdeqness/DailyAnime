package com.dezdeqness.presentation

import kotlinx.serialization.Serializable

@Serializable
object RootRoute

@Serializable
sealed interface BottomBarNav {
    @Serializable
    object PersonalList : BottomBarNav

    @Serializable
    object Home : BottomBarNav

    @Serializable
    object Calendar : BottomBarNav

    @Serializable
    object Search : BottomBarNav

    @Serializable
    object Profile : BottomBarNav

    @Serializable
    object News : BottomBarNav
}

@Serializable
object History

@Serializable
data class Achievements(val userId: Long)

@Serializable
data class Favourites(val userId: Long)

@Serializable
object Settings

@Serializable
object SelectGenres

@Serializable
object Stats

@Serializable
data class AnimeDetails(val id: Long)

@Serializable
data class GenreSearch(
    val id: String,
    val name: String,
)

@Serializable
data class CharacterDetails(val id: Long)

@Serializable
data class PersonDetails(val id: Long)

@Serializable
data class TopicDetails(
    val id: Long,
)

@Serializable
data class DetailsStats(
    val scoreString: String,
    val statusesString: String,
)

@Serializable
data class Similar(
    val id: Long,
)

@Serializable
data class Chronology(
    val id: Long,
)

@Serializable
data class Screenshots(
    val screenshots: List<String>,
    val index: Int,
)

@Serializable
object Forum

@Serializable
data class ForumTopics(
    val permalink: String,
    val title: String,
)
