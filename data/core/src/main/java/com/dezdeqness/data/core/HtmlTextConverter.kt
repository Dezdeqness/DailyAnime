package com.dezdeqness.data.core

import android.text.Html
import javax.inject.Inject

class HtmlTextConverter @Inject constructor() {

    fun toPlainText(html: String): String = Html.fromHtml(html, Html.FROM_HTML_MODE_COMPACT).toString().trim()
}
