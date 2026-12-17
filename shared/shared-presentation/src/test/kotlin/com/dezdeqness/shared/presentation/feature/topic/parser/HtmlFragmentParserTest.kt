package com.dezdeqness.shared.presentation.feature.topic.parser

import org.junit.Assert.assertEquals
import org.junit.Test

class HtmlFragmentParserTest {

    private val parser = HtmlFragmentParser()

    @Test
    fun `WHEN html is blank SHOULD return nothing`() {
        assertEquals(emptyList<HtmlFragment>(), parser.parse("  "))
    }

    @Test
    fun `WHEN replies block is present SHOULD remove it`() {
        val html = """Text<div class="b-replies single" data-text-ru="Ответы: "><a href="/comments/1">Name</a></div>"""

        assertEquals(listOf(HtmlFragment.Inline("Text")), parser.parse(html))
    }

    @Test
    fun `WHEN quote has attributes SHOULD extract its content and keep the text after it`() {
        val quotes = listOf(
            """<div class="b-quote" data-attrs="c1;2;Name"><div class="quoteable">Name</div>""" +
                """<div class="quote-content">Quote</div></div>After""",
            """<blockquote class="b-quote-v2" data-attrs='c1;2;Name'><div class="quoteable">Name</div>""" +
                """<div class="quote-content">Quote</div></blockquote>After""",
        )

        quotes.forEach { html ->
            assertEquals(listOf(HtmlFragment.Quote("Quote"), HtmlFragment.Inline("After")), parser.parse(html))
        }
    }

    @Test
    fun `WHEN quotes are nested SHOULD return the outer one with the inner html`() {
        val inner = """<div class="b-quote"><div class="quote-content">Inner</div></div>"""
        val html = """<div class="b-quote"><div class="quote-content">${inner}Outer</div></div>"""

        assertEquals(listOf(HtmlFragment.Quote("${inner}Outer")), parser.parse(html))
    }

    @Test
    fun `WHEN spoiler is present SHOULD hide its content under the title`() {
        val spoilers = listOf(
            """<div class="b-spoiler_block to-process" data-dynamic="spoiler_block">""" +
                """<span tabindex="0">Title</span><div>Secret</div></div>""",
            """<div class="b-spoiler unprocessed"><label>Title</label><div class="content">""" +
                """<div class="before"></div><div class="inner">Secret</div><div class="after"></div></div></div>""",
        )

        spoilers.forEach { html ->
            assertEquals(
                listOf(
                    HtmlFragment.Inline("Before"),
                    HtmlFragment.Spoiler(title = "Title", html = "Secret"),
                    HtmlFragment.Inline("After"),
                ),
                parser.parse("Before${html}After"),
            )
        }
    }

    @Test
    fun `WHEN spoiler is inline SHOULD extract it without a title`() {
        val html = "Before <span class='b-spoiler_inline to-process' tabindex='0'><span>Secret</span></span>. After"

        assertEquals(
            listOf(
                HtmlFragment.Inline("Before "),
                HtmlFragment.Spoiler(title = "", html = "Secret"),
                HtmlFragment.Inline(". After"),
            ),
            parser.parse(html),
        )
    }

    @Test
    fun `WHEN video is present SHOULD take its page url and thumbnail`() {
        val html = """<div class="b-video unprocessed youtube"><a class="video-link" """ +
            """href="https://youtu.be/1?a=1&amp;b=2" data-href="//youtube.com/embed/1">""" +
            """<img src="//img.youtube.com/1.jpg" alt=""></a><span class="marker">youtube</span></div>"""

        assertEquals(
            listOf(
                HtmlFragment.Video(
                    url = "https://youtu.be/1?a=1&b=2",
                    thumbnailUrl = "//img.youtube.com/1.jpg",
                    platform = "youtube",
                ),
            ),
            parser.parse(html),
        )
    }

    @Test
    fun `WHEN container is not closed SHOULD keep the rest as inline`() {
        val html = """Text<div class="b-quote"><div class="quote-content">Quote"""

        assertEquals(listOf(HtmlFragment.Inline(html)), parser.parse(html))
    }
}
