/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import android.net.Uri

data class DeepLinkData(
    val checklistIdOrTitle: String? = null,
    val deviceId: String? = null,
    val location: String? = null,
    val inspector: String? = null,
    val notes: String? = null,
    val date: String? = null,
    val extraParams: Map<String, String> = emptyMap(),
)

object DeepLinkUtil {

    fun parseUri(uri: Uri?): DeepLinkData? {
        if (uri == null) return null
        val scheme = uri.scheme?.lowercase() ?: ""
        if (scheme != "mychecks" && scheme != "pobvolmychecks") return null

        val host = uri.host?.lowercase() ?: ""
        if (host != "fill" && host != "open") return null

        val checklistParam = uri.getQueryParameter("checklistId")
            ?: uri.getQueryParameter("checklist")
            ?: uri.getQueryParameter("id")
            ?: uri.getQueryParameter("title")

        val deviceParam = uri.getQueryParameter("deviceId")
            ?: uri.getQueryParameter("device")
            ?: uri.getQueryParameter("snr")
            ?: uri.getQueryParameter("serial")
            ?: uri.getQueryParameter("seriennummer")

        val locationParam = uri.getQueryParameter("location")
            ?: uri.getQueryParameter("standort")
            ?: uri.getQueryParameter("halle")
            ?: uri.getQueryParameter("pruefort")
            ?: uri.getQueryParameter("prüfort")

        val inspectorParam = uri.getQueryParameter("inspector")
            ?: uri.getQueryParameter("pruefer")
            ?: uri.getQueryParameter("prüfer")

        val notesParam = uri.getQueryParameter("notes")
            ?: uri.getQueryParameter("notizen")
            ?: uri.getQueryParameter("comment")
            ?: uri.getQueryParameter("bemerkung")
            ?: uri.getQueryParameter("hinweis")

        val dateParam = uri.getQueryParameter("date")
            ?: uri.getQueryParameter("datum")

        val extras = mutableMapOf<String, String>()
        try {
            uri.queryParameterNames.forEach { name ->
                val value = uri.getQueryParameter(name)
                if (!value.isNullOrBlank()) {
                    extras[name] = value
                }
            }
        } catch (_: Exception) {
        }

        return DeepLinkData(
            checklistIdOrTitle = checklistParam,
            deviceId = deviceParam,
            location = locationParam,
            inspector = inspectorParam,
            notes = notesParam,
            date = dateParam,
            extraParams = extras,
        )
    }
}
