package com.dezdeqness.shared.presentation.feature.topic.parser

import android.graphics.Typeface
import android.text.Html
import android.text.Spanned
import android.text.style.StyleSpan
import android.text.style.UnderlineSpan
import com.dezdeqness.shared.presentation.feature.topic.model.ContentBlock
import com.dezdeqness.shared.presentation.utils.UrlNormalizer
import javax.inject.Inject
import org.json.JSONObject

class HtmlParser @Inject constructor(
    private val htmlFragmentParser: HtmlFragmentParser,
    private val urlNormalizer: UrlNormalizer,
) {

    private val imageAnchorClassPattern = Regex("""\bclass="(?:[^"]*\s)?b-image(?:\s[^"]*)?"""")

    private val imgSrcPattern = Regex(
        """<img\b[^>]*?\bsrc="([^"]*)"[^>]*?/?>""",
        RegexOption.DOT_MATCHES_ALL,
    )

    fun parse(htmlBody: String): List<ContentBlock> =
        htmlFragmentParser.parse(htmlBody).flatMap(::toBlocks).trimBreaks()

    private fun toBlocks(fragment: HtmlFragment): List<ContentBlock> = when (fragment) {
        is HtmlFragment.Inline -> parseInlineHtml(fragment.html)

        is HtmlFragment.Quote -> listOf(ContentBlock.Quote(blocks = parse(fragment.html)))

        is HtmlFragment.Spoiler -> listOf(
            ContentBlock.Spoiler(title = stripHtmlTags(fragment.title), blocks = parse(fragment.html)),
        )

        is HtmlFragment.Video -> listOf(
            ContentBlock.Video(
                thumbnailUrl = urlNormalizer.normalize(fragment.thumbnailUrl),
                videoUrl = urlNormalizer.normalize(fragment.url),
                title = "",
                platform = fragment.platform,
            ),
        )
    }

    private fun parseInlineHtml(html: String): List<ContentBlock> {
        val blocks = mutableListOf<ContentBlock>()

        @Suppress("ktlint:standard:max-line-length")
        val linkPattern = Regex(
            """<a\s[^>]*?(?:data-attrs="([^"]*)")?[^>]*?href="([^"]*)"[^>]*?(?:data-attrs="([^"]*)")?[^>]*?>(.*?)</a>""",
            RegexOption.DOT_MATCHES_ALL,
        )

        var remaining = html
        while (remaining.isNotEmpty()) {
            val linkMatch = linkPattern.find(remaining)
            if (linkMatch != null) {
                val beforeLink = remaining.substring(0, linkMatch.range.first)
                if (beforeLink.isNotBlank()) {
                    blocks.addAll(parseTextWithBreaks(beforeLink))
                }

                val matchValue = linkMatch.value
                val openTagEnd = matchValue.indexOf('>')
                val openTag = if (openTagEnd != -1) matchValue.substring(0, openTagEnd) else matchValue
                val href = linkMatch.groupValues[2]
                val innerHtml = linkMatch.groupValues[4]

                val imageBlock = tryParseImageAnchor(openTag, innerHtml, href)
                if (imageBlock != null) {
                    blocks.add(imageBlock)
                    remaining = remaining.substring(linkMatch.range.last + 1)
                    continue
                }

                val dataAttrsRaw = (linkMatch.groupValues[1].ifEmpty { linkMatch.groupValues[3] })
                    .replace("&quot;", "\"")
                    .replace("&amp;", "&")
                val linkText = stripHtmlTags(innerHtml)

                var entityType: String? = null
                var entityId: Long? = null

                if (dataAttrsRaw.isNotEmpty()) {
                    try {
                        val json = JSONObject(dataAttrsRaw)
                        entityType = json.optString("type", null)
                        entityId = json.optLong("id", 0).takeIf { it != 0L }
                    } catch (_: Exception) {
                    }
                }

                if (linkText.isNotBlank()) {
                    blocks.add(
                        ContentBlock.Link(
                            text = linkText,
                            url = href,
                            entityType = entityType,
                            entityId = entityId,
                        ),
                    )
                }

                remaining = remaining.substring(linkMatch.range.last + 1)
            } else {
                blocks.addAll(parseTextWithBreaks(remaining))
                remaining = ""
            }
        }

        return blocks
    }

    private fun tryParseImageAnchor(openTag: String, innerHtml: String, href: String): ContentBlock.Image? {
        if (!imageAnchorClassPattern.containsMatchIn(openTag)) return null
        val imgSrc = imgSrcPattern.find(innerHtml)?.groupValues?.get(1).orEmpty()
        if (imgSrc.isBlank()) return null
        return ContentBlock.Image(
            previewUrl = urlNormalizer.normalize(imgSrc),
            originalUrl = urlNormalizer.normalize(href.ifBlank { imgSrc }),
        )
    }

    private fun parseTextWithBreaks(html: String): List<ContentBlock> {
        val blocks = mutableListOf<ContentBlock>()
        val brParagraphPattern = Regex("""<br\s+class="br"\s*/?>""")

        val parts = brParagraphPattern.split(html)
        parts.forEachIndexed { index, part ->
            if (index > 0) {
                blocks.add(ContentBlock.ParagraphBreak)
            }
            val brPattern = Regex("""<br\s*/?>""")
            val subParts = brPattern.split(part)
            subParts.forEachIndexed { subIndex, subPart ->
                if (subIndex > 0) {
                    blocks.add(ContentBlock.LineBreak)
                }
                val textBlocks = parseStyledText(subPart)
                blocks.addAll(textBlocks)
            }
        }

        return blocks
    }

    private fun parseStyledText(html: String): List<ContentBlock> {
        val stripped = html
            .replace(Regex("""<span\s+class="name-en">[^<]*</span>"""), "")
            .replace(Regex("""<span\s+class="name-ru">([^<]*)</span>"""), "$1")
            .replace(Regex("""<img[^>]*alt="([^"]*)"[^>]*class="smiley"[^>]*>"""), "$1")
            .replace(Regex("<img[^>]*>"), "")

        val spanned: Spanned = Html.fromHtml(stripped, Html.FROM_HTML_MODE_COMPACT)
        val rawText = spanned.toString()
        val text = rawText.trim()
        if (text.isEmpty()) return emptyList()
        val trimmedStart = rawText.indexOfFirst { !it.isWhitespace() }

        val blocks = mutableListOf<ContentBlock>()
        val styleSpans = spanned.getSpans(0, spanned.length, StyleSpan::class.java)
        val underlineSpans = spanned.getSpans(0, spanned.length, UnderlineSpan::class.java)

        data class StyledRange(
            val start: Int,
            val end: Int,
            val bold: Boolean,
            val italic: Boolean,
            val underline: Boolean,
        )

        val ranges = mutableListOf<StyledRange>()
        for (span in styleSpans) {
            val start = spanned.getSpanStart(span) - trimmedStart
            val end = spanned.getSpanEnd(span) - trimmedStart
            val bold = span.style == Typeface.BOLD || span.style == Typeface.BOLD_ITALIC
            val italic = span.style == Typeface.ITALIC || span.style == Typeface.BOLD_ITALIC
            ranges.add(StyledRange(start, end, bold, italic, false))
        }
        for (span in underlineSpans) {
            val start = spanned.getSpanStart(span) - trimmedStart
            val end = spanned.getSpanEnd(span) - trimmedStart
            ranges.add(StyledRange(start, end, false, false, true))
        }

        if (ranges.isEmpty()) {
            blocks.add(ContentBlock.Text(text = text))
        } else {
            val sortedRanges = ranges.sortedBy { it.start }
            var pos = 0
            for (range in sortedRanges) {
                val start = range.start.coerceIn(pos, text.length)
                val end = range.end.coerceIn(start, text.length)
                if (start > pos) {
                    blocks.add(ContentBlock.Text(text = text.substring(pos, start)))
                }
                val styledText = text.substring(start, end)
                if (styledText.isNotEmpty()) {
                    blocks.add(
                        ContentBlock.Text(
                            text = styledText,
                            bold = range.bold,
                            italic = range.italic,
                            underline = range.underline,
                        ),
                    )
                }
                pos = end
            }
            if (pos < text.length) {
                blocks.add(ContentBlock.Text(text = text.substring(pos)))
            }
        }

        return blocks
    }

    private fun stripHtmlTags(html: String): String {
        return html
            .replace(Regex("""<span\s+class="name-en">[^<]*</span>"""), "")
            .replace(Regex("""<span\s+class="name-ru">([^<]*)</span>"""), "$1")
            .replace(Regex("<[^>]*>"), "")
            .replace("&quot;", "\"")
            .replace("&amp;", "&")
            .replace("&lt;", "<")
            .replace("&gt;", ">")
            .trim()
    }

    private fun List<ContentBlock>.trimBreaks(): List<ContentBlock> {
        return this
            .dropWhile { it is ContentBlock.ParagraphBreak || it is ContentBlock.LineBreak }
            .dropLastWhile { it is ContentBlock.ParagraphBreak || it is ContentBlock.LineBreak }
    }
}
