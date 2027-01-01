/*
 *  Copyright © Volker Pobloth, pobvol Software Services. Developed with Google Android Studio and Gemini
 */

package com.pobvol.mychecks.util

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.core.net.toUri
import com.pobvol.mychecks.R

object UrlUtil {
    fun extractUrl(text: String?): String? {
        if (text.isNullOrBlank()) return null
        val trimmed = text.trim()
        if (trimmed.startsWith("http://", ignoreCase = true) || trimmed.startsWith(
                "https://",
                ignoreCase = true
            )
        ) {
            return trimmed
        }
        if (trimmed.startsWith("www.", ignoreCase = true)) {
            return "https://$trimmed"
        }
        val regex = Regex("""https?://[^\s]+""", RegexOption.IGNORE_CASE)
        val match = regex.find(trimmed)
        return match?.value
    }

    fun openInBrowser(context: Context, url: String) {
        val targetUrl = extractUrl(url) ?: url.trim()
        try {
            val uri = targetUrl.toUri()
            val intent = Intent(Intent.ACTION_VIEW, uri).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(
                context,
                context.getString(R.string.msg_cannot_open_browser),
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
