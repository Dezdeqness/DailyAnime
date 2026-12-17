package com.dezdeqness.shared.presentation.feature.topic.parser

sealed interface HtmlFragment {
    data class Inline(val html: String) : HtmlFragment
    data class Quote(val html: String) : HtmlFragment
    data class Spoiler(val title: String, val html: String) : HtmlFragment
    data class Video(val url: String, val thumbnailUrl: String, val platform: String) : HtmlFragment
}
