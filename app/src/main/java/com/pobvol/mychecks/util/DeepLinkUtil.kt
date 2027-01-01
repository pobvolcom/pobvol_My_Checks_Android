/*
 *  Copyright © Volker Pobloth, pobvol Software Services. Developed with Google Android Studio and Gemini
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
