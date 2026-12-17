package com.dezdeqness.shared.presentation.feature.topic.parser

import javax.inject.Inject

class HtmlFragmentParser @Inject constructor() {

    fun parse(html: String): List<HtmlFragment> = buildList {
        val source = normalize(html)
        var position = 0

        while (position < source.length) {
            val start = containerRegex.find(source, position)
            val container = start?.let { findElement(source, it) }

            if (start == null || container == null) {
                addInline(source.substring(position))
                break
            }

            addInline(source.substring(position, start.range.first))
            add(
                parseContainer(
                    type = start.groupValues[TYPE_GROUP],
                    openTag = start.value,
                    content = container.content,
                ),
            )
            position = container.endIndex
        }
    }

    private fun MutableList<HtmlFragment>.addInline(html: String) {
        if (html.isNotBlank()) {
            add(HtmlFragment.Inline(html))
        }
    }

    private fun normalize(html: String) = html
        .trim()
        .replace(singleQuotedClassRegex, "class=\"$1\"")
        .replace(repliesRegex, "")
        .replace(inlineSpoilerRegex, "<div class=\"b-spoiler_block\"><span></span><div>$1</div></div>")

    private fun parseContainer(type: String, openTag: String, content: String): HtmlFragment = when (type) {
        "b-spoiler" -> HtmlFragment.Spoiler(
            title = labelRegex.find(content)?.groupValues?.get(1).orEmpty(),
            html = findContent(content, spoilerInnerRegex) ?: content,
        )

        "b-spoiler_block" -> HtmlFragment.Spoiler(
            title = spanRegex.find(content)?.groupValues?.get(1).orEmpty(),
            html = findContent(content, divRegex) ?: content,
        )

        "b-video" -> HtmlFragment.Video(
            url = hrefRegex.find(content)?.groupValues?.get(1).orEmpty().replace("&amp;", "&"),
            thumbnailUrl = imgSrcRegex.find(content)?.groupValues?.get(1).orEmpty(),
            platform = platformRegex.find(openTag)?.groupValues?.get(1).orEmpty(),
        )

        else -> HtmlFragment.Quote(html = findContent(content, quoteContentRegex) ?: content)
    }

    private fun findContent(html: String, openTagRegex: Regex): String? =
        openTagRegex.find(html)?.let { findElement(html, it)?.content }

    private fun findElement(html: String, openTag: MatchResult): Element? {
        val contentStart = openTag.range.last + 1
        val tag = if (openTag.value.startsWith("<blockquote")) "blockquote" else "div"
        var depth = 1

        for (match in Regex("</?$tag\\b[^>]*>").findAll(html, contentStart)) {
            depth += if (match.value.startsWith("</")) -1 else 1
            if (depth == 0) {
                return Element(
                    content = html.substring(contentStart, match.range.first),
                    endIndex = match.range.last + 1,
                )
            }
        }
        return null
    }

    private data class Element(val content: String, val endIndex: Int)

    private companion object {
        const val TYPE_GROUP = 1

        val containerRegex = Regex(
            """<(?:div|blockquote)\s+class="(b-quote-v2|b-quote|b-spoiler_block|b-spoiler|b-video)""" +
                """(?:\s[^"]*)?"[^>]*>""",
        )
        val singleQuotedClassRegex = Regex("""class='([^'"]*)'""")
        val repliesRegex = Regex("""<div class="b-replies[^>]*>.*?</div>""", RegexOption.DOT_MATCHES_ALL)
        val inlineSpoilerRegex = Regex(
            """<span class="b-spoiler_inline[^>]*><span>(.*?)</span></span>""",
            RegexOption.DOT_MATCHES_ALL,
        )
        val quoteContentRegex = Regex("""<div\s+class="quote-content"[^>]*>""")
        val spoilerInnerRegex = Regex("""<div\s+class="inner"[^>]*>""")
        val divRegex = Regex("""<div\b[^>]*>""")
        val labelRegex = Regex("""<label[^>]*>(.*?)</label>""", RegexOption.DOT_MATCHES_ALL)
        val spanRegex = Regex("""<span[^>]*>(.*?)</span>""", RegexOption.DOT_MATCHES_ALL)
        val hrefRegex = Regex("""\shref="([^"]*)"""")
        val imgSrcRegex = Regex("""<img\b[^>]*?\ssrc="([^"]*)"""")
        val platformRegex = Regex("""unprocessed\s+(\w+)""")
    }
}
