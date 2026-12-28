/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import android.content.ContentUris
import android.content.ContentValues
import android.content.Context
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import com.pobvol.mychecks.data.repository.CardTextStyleSettings
import com.pobvol.mychecks.data.repository.CardType
import com.pobvol.mychecks.data.repository.DisplayStyleMode
import com.pobvol.mychecks.data.repository.ThemeMode
import com.pobvol.mychecks.data.repository.UserSettings
import org.json.JSONObject
import java.io.File
import java.nio.charset.StandardCharsets

object SettingsExporter {

    const val SETTINGS_FILE_NAME = "mychecks_settings.json"
    private const val FORMAT_VERSION = 2
    private const val APP_IDENTIFIER = "MyChecks"
    private const val MIME_TYPE_JSON = "application/json"

    data class ExportResult(
        val success: Boolean,
        val displayPath: String,
    )

    enum class ImportStatus {
        SUCCESS,
        NOT_FOUND,
        INVALID_FORMAT,
        ERROR,
    }

    data class ImportResult(
        val status: ImportStatus,
        val settings: UserSettings? = null,
        val displayPath: String = "",
    )

    fun toJsonString(settings: UserSettings): String {
        val root = JSONObject().apply {
            put("app", APP_IDENTIFIER)
            put("formatVersion", FORMAT_VERSION)
            put("exportedAtMillis", System.currentTimeMillis())

            put("themeMode", settings.themeMode.name)
            put("preferredLanguage", settings.preferredLanguage)
            put("userName", settings.userName)
            put("audioFeedback", settings.audioFeedback)

            put("pdfHeaderTitle", settings.pdfHeaderTitle)
            put("pdfDefaultLocation", settings.pdfDefaultLocation)
            put("pdfIncludeChecklistTitle", settings.pdfIncludeChecklistTitle)
            put("pdfIncludeChecklistDescription", settings.pdfIncludeChecklistDescription)
            put("pdfIncludeDate", settings.pdfIncludeDate)
            put("pdfIncludeInspector", settings.pdfIncludeInspector)
            put("pdfIncludeStatus", settings.pdfIncludeStatus)
            put("pdfIncludeNotes", settings.pdfIncludeNotes)
            put("pdfNotesBold", settings.pdfNotesBold)
            put("pdfTableHeaderPos", settings.pdfTableHeaderPos)
            put("pdfTableHeaderCheckpoint", settings.pdfTableHeaderCheckpoint)
            put("pdfTableHeaderResult", settings.pdfTableHeaderResult)
            put("includeTimestamp", settings.includeTimestamp)
            put("pdfIncludePageNumber", settings.pdfIncludePageNumber)
            put("includeUnansweredQuestions", settings.includeUnansweredQuestions)
            put("pdfIncludeQuestionTitle", settings.pdfIncludeQuestionTitle)
            put("pdfIncludeQuestionDescription", settings.pdfIncludeQuestionDescription)
            put("pdfIncludeAnswerValue", settings.pdfIncludeAnswerValue)
            put("pdfIncludeAnswerNotes", settings.pdfIncludeAnswerNotes)
            put("pdfIncludeAnswerPicture", settings.pdfIncludeAnswerPicture)
            put("pdfFooterText", settings.pdfFooterText)
            put("pdfTemplateVersion", settings.pdfTemplateVersion)
            put("pictureSize", settings.pictureSize)
            put("pdfPictureSize", settings.pdfPictureSize)
            put("pdfPictureSizeSmall", settings.pdfPictureSizeSmall)
            put("pdfPictureSizeMedium", settings.pdfPictureSizeMedium)
            put("pdfPictureSizeLarge", settings.pdfPictureSizeLarge)
            put("signaturePath", settings.signaturePath)

            put("lightChecklistCardColor", settings.lightChecklistCardColor)
            put("lightLogCardColor", settings.lightLogCardColor)
            put("lightOtherCardColor", settings.lightOtherCardColor)
            put("lightActiveButtonColor", settings.lightActiveButtonColor)
            put("lightInactiveButtonColor", settings.lightInactiveButtonColor)
            put("darkChecklistCardColor", settings.darkChecklistCardColor)
            put("darkLogCardColor", settings.darkLogCardColor)
            put("darkOtherCardColor", settings.darkOtherCardColor)
            put("darkActiveButtonColor", settings.darkActiveButtonColor)
            put("darkInactiveButtonColor", settings.darkInactiveButtonColor)
            put("customChecklistCardColor", settings.customChecklistCardColor)
            put("customChecklistCardTextColor", settings.customChecklistCardTextColor)
            put("customLogCardColor", settings.customLogCardColor)
            put("customLogCardTextColor", settings.customLogCardTextColor)
            put("customOtherCardColor", settings.customOtherCardColor)
            put("customOtherCardTextColor", settings.customOtherCardTextColor)
            put("customActiveButtonColor", settings.customActiveButtonColor)
            put("customActiveButtonTextColor", settings.customActiveButtonTextColor)
            put("customInactiveButtonColor", settings.customInactiveButtonColor)
            put("customInactiveButtonTextColor", settings.customInactiveButtonTextColor)
            put("customInputFieldColor", settings.customInputFieldColor)
            put("customInputFieldTextColor", settings.customInputFieldTextColor)
            put("customTitleColor", settings.customTitleColor)
            put("customTextColor", settings.customTextColor)
            put("titleSizeScale", settings.titleSizeScale.toDouble())
            put("textSizeScale", settings.textSizeScale.toDouble())
            put("titlesBold", settings.titlesBold)
            put("textsBold", settings.textsBold)

            val cardTextStylesJson = JSONObject()
            DisplayStyleMode.entries.forEach { mode ->
                val modeJson = JSONObject()
                CardType.entries.forEach { cardType ->
                    val style = settings.cardTextStyle(mode, cardType)
                    modeJson.put(
                        cardType.name.lowercase(),
                        JSONObject().apply {
                            put("titleColor", style.titleColor)
                            put("textColor", style.textColor)
                            put("titleSizeScale", style.titleSizeScale.toDouble())
                            put("textSizeScale", style.textSizeScale.toDouble())
                            put("titlesBold", style.titlesBold)
                            put("textsBold", style.textsBold)
                        },
                    )
                }
                cardTextStylesJson.put(mode.name.lowercase(), modeJson)
            }
            put("cardTextStyles", cardTextStylesJson)
        }
        return root.toString(2)
    }

    fun fromJsonString(json: String, currentSettings: UserSettings): UserSettings? {
        return try {
            val obj = JSONObject(json)
            val appTag = obj.optString("app", "")
            val hasRecognizedKey = obj.has("themeMode") ||
                    obj.has("preferredLanguage") ||
                    obj.has("pdfHeaderTitle") ||
                    obj.has("textSizeScale") ||
                    obj.has("cardTextStyles")
            if (appTag.isNotBlank() && !appTag.equals(APP_IDENTIFIER, ignoreCase = true)) {
                return null
            }
            if (!hasRecognizedKey) {
                return null
            }

            val parsedThemeMode = obj.optString("themeMode", currentSettings.themeMode.name)
                .let { modeName ->
                    try {
                        ThemeMode.valueOf(modeName)
                    } catch (_: Exception) {
                        currentSettings.themeMode
                    }
                }

            val parsedLang = obj.optString("preferredLanguage", currentSettings.preferredLanguage)
                .ifBlank { currentSettings.preferredLanguage }

            val parsedTextScale = obj.optDouble(
                "textSizeScale",
                currentSettings.textSizeScale.toDouble(),
            ).toFloat().coerceIn(0.7f, 1.5f)
            val parsedTitleScale = if (obj.has("titleSizeScale")) {
                obj.optDouble("titleSizeScale", parsedTextScale.toDouble())
                    .toFloat()
                    .coerceIn(0.7f, 1.5f)
            } else {
                parsedTextScale
            }

            val parsedSmall = obj.optInt("pdfPictureSizeSmall", currentSettings.pdfPictureSizeSmall)
                .coerceIn(25, 600)
            val parsedMedium =
                obj.optInt("pdfPictureSizeMedium", currentSettings.pdfPictureSizeMedium)
                    .coerceIn(25, 800)
            val parsedLarge = obj.optInt("pdfPictureSizeLarge", currentSettings.pdfPictureSizeLarge)
                .coerceIn(25, 1200)

            val parsedTitlesBold = obj.optBoolean("titlesBold", currentSettings.titlesBold)
            val parsedTextsBold = obj.optBoolean("textsBold", currentSettings.textsBold)
            val parsedCustomChecklistCardTextColor = obj.optLong(
                "customChecklistCardTextColor",
                currentSettings.customChecklistCardTextColor,
            )
            val parsedCustomLogCardTextColor = obj.optLong(
                "customLogCardTextColor",
                currentSettings.customLogCardTextColor,
            )
            val parsedCustomOtherCardTextColor = obj.optLong(
                "customOtherCardTextColor",
                currentSettings.customOtherCardTextColor,
            )
            val parsedCustomTitleColor = obj.optLong(
                "customTitleColor",
                currentSettings.customTitleColor,
            )
            val parsedCustomTextColor = obj.optLong(
                "customTextColor",
                currentSettings.customTextColor,
            )

            val cardTextStylesObj = obj.optJSONObject("cardTextStyles")
            fun parseCardTextStyle(
                mode: DisplayStyleMode,
                cardType: CardType,
            ): CardTextStyleSettings {
                val currentStyle = currentSettings.cardTextStyle(mode, cardType)
                val fallbackTitleColor =
                    if (mode == DisplayStyleMode.CUSTOM) parsedCustomTitleColor else 0L
                val fallbackTextColor = if (mode == DisplayStyleMode.CUSTOM) {
                    val legacyCardText = when (cardType) {
                        CardType.CHECKLIST -> parsedCustomChecklistCardTextColor
                        CardType.LOG -> parsedCustomLogCardTextColor
                        CardType.OTHER -> parsedCustomOtherCardTextColor
                    }
                    if (legacyCardText != 0L) legacyCardText else parsedCustomTextColor
                } else {
                    0L
                }
                val modeObj = cardTextStylesObj?.optJSONObject(mode.name.lowercase())
                val styleObj = modeObj?.optJSONObject(cardType.name.lowercase())
                return if (styleObj != null) {
                    CardTextStyleSettings(
                        titleColor = styleObj.optLong("titleColor", currentStyle.titleColor),
                        textColor = styleObj.optLong("textColor", currentStyle.textColor),
                        titleSizeScale = styleObj.optDouble(
                            "titleSizeScale",
                            currentStyle.titleSizeScale.toDouble(),
                        ).toFloat().coerceIn(0.7f, 1.5f),
                        textSizeScale = styleObj.optDouble(
                            "textSizeScale",
                            currentStyle.textSizeScale.toDouble(),
                        ).toFloat().coerceIn(0.7f, 1.5f),
                        titlesBold = styleObj.optBoolean("titlesBold", currentStyle.titlesBold),
                        textsBold = styleObj.optBoolean("textsBold", currentStyle.textsBold),
                    )
                } else {
                    CardTextStyleSettings(
                        titleColor = fallbackTitleColor,
                        textColor = fallbackTextColor,
                        titleSizeScale = parsedTitleScale,
                        textSizeScale = parsedTextScale,
                        titlesBold = parsedTitlesBold,
                        textsBold = parsedTextsBold,
                    )
                }
            }

            currentSettings.copy(
                themeMode = parsedThemeMode,
                preferredLanguage = parsedLang,
                userName = obj.optString("userName", currentSettings.userName),
                audioFeedback = obj.optBoolean("audioFeedback", currentSettings.audioFeedback),
                pdfHeaderTitle = obj.optString("pdfHeaderTitle", currentSettings.pdfHeaderTitle),
                pdfDefaultLocation = obj.optString(
                    "pdfDefaultLocation",
                    currentSettings.pdfDefaultLocation,
                ),
                pdfIncludeChecklistTitle = obj.optBoolean(
                    "pdfIncludeChecklistTitle",
                    currentSettings.pdfIncludeChecklistTitle,
                ),
                pdfIncludeChecklistDescription = obj.optBoolean(
                    "pdfIncludeChecklistDescription",
                    currentSettings.pdfIncludeChecklistDescription,
                ),
                pdfIncludeDate = obj.optBoolean("pdfIncludeDate", currentSettings.pdfIncludeDate),
                pdfIncludeInspector = obj.optBoolean(
                    "pdfIncludeInspector",
                    currentSettings.pdfIncludeInspector,
                ),
                pdfIncludeStatus = obj.optBoolean(
                    "pdfIncludeStatus",
                    currentSettings.pdfIncludeStatus,
                ),
                pdfIncludeNotes = obj.optBoolean(
                    "pdfIncludeNotes",
                    currentSettings.pdfIncludeNotes,
                ),
                pdfNotesBold = obj.optBoolean("pdfNotesBold", currentSettings.pdfNotesBold),
                pdfTableHeaderPos = obj.optString(
                    "pdfTableHeaderPos",
                    currentSettings.pdfTableHeaderPos,
                ),
                pdfTableHeaderCheckpoint = obj.optString(
                    "pdfTableHeaderCheckpoint",
                    currentSettings.pdfTableHeaderCheckpoint,
                ),
                pdfTableHeaderResult = obj.optString(
                    "pdfTableHeaderResult",
                    currentSettings.pdfTableHeaderResult,
                ),
                includeTimestamp = obj.optBoolean(
                    "includeTimestamp",
                    currentSettings.includeTimestamp,
                ),
                pdfIncludePageNumber = obj.optBoolean(
                    "pdfIncludePageNumber",
                    currentSettings.pdfIncludePageNumber,
                ),
                includeUnansweredQuestions = obj.optBoolean(
                    "includeUnansweredQuestions",
                    currentSettings.includeUnansweredQuestions,
                ),
                pdfIncludeQuestionTitle = obj.optBoolean(
                    "pdfIncludeQuestionTitle",
                    currentSettings.pdfIncludeQuestionTitle,
                ),
                pdfIncludeQuestionDescription = obj.optBoolean(
                    "pdfIncludeQuestionDescription",
                    currentSettings.pdfIncludeQuestionDescription,
                ),
                pdfIncludeAnswerValue = obj.optBoolean(
                    "pdfIncludeAnswerValue",
                    currentSettings.pdfIncludeAnswerValue,
                ),
                pdfIncludeAnswerNotes = obj.optBoolean(
                    "pdfIncludeAnswerNotes",
                    currentSettings.pdfIncludeAnswerNotes,
                ),
                pdfIncludeAnswerPicture = obj.optBoolean(
                    "pdfIncludeAnswerPicture",
                    currentSettings.pdfIncludeAnswerPicture,
                ),
                pdfFooterText = obj.optString("pdfFooterText", currentSettings.pdfFooterText),
                pdfTemplateVersion = obj.optString(
                    "pdfTemplateVersion",
                    currentSettings.pdfTemplateVersion,
                ),
                pictureSize = obj.optString("pictureSize", currentSettings.pictureSize),
                pdfPictureSize = obj.optString("pdfPictureSize", currentSettings.pdfPictureSize),
                pdfPictureSizeSmall = parsedSmall,
                pdfPictureSizeMedium = parsedMedium,
                pdfPictureSizeLarge = parsedLarge,
                signaturePath = obj.optString("signaturePath", currentSettings.signaturePath),
                lightChecklistCardColor = obj.optLong(
                    "lightChecklistCardColor",
                    currentSettings.lightChecklistCardColor,
                ),
                lightLogCardColor = obj.optLong(
                    "lightLogCardColor",
                    currentSettings.lightLogCardColor,
                ),
                lightOtherCardColor = obj.optLong(
                    "lightOtherCardColor",
                    currentSettings.lightOtherCardColor,
                ),
                lightActiveButtonColor = obj.optLong(
                    "lightActiveButtonColor",
                    currentSettings.lightActiveButtonColor,
                ),
                lightInactiveButtonColor = obj.optLong(
                    "lightInactiveButtonColor",
                    currentSettings.lightInactiveButtonColor,
                ),
                darkChecklistCardColor = obj.optLong(
                    "darkChecklistCardColor",
                    currentSettings.darkChecklistCardColor,
                ),
                darkLogCardColor = obj.optLong(
                    "darkLogCardColor",
                    currentSettings.darkLogCardColor,
                ),
                darkOtherCardColor = obj.optLong(
                    "darkOtherCardColor",
                    currentSettings.darkOtherCardColor,
                ),
                darkActiveButtonColor = obj.optLong(
                    "darkActiveButtonColor",
                    currentSettings.darkActiveButtonColor,
                ),
                darkInactiveButtonColor = obj.optLong(
                    "darkInactiveButtonColor",
                    currentSettings.darkInactiveButtonColor,
                ),
                customChecklistCardColor = obj.optLong(
                    "customChecklistCardColor",
                    currentSettings.customChecklistCardColor,
                ),
                customChecklistCardTextColor = parsedCustomChecklistCardTextColor,
                customLogCardColor = obj.optLong(
                    "customLogCardColor",
                    currentSettings.customLogCardColor,
                ),
                customLogCardTextColor = parsedCustomLogCardTextColor,
                customOtherCardColor = obj.optLong(
                    "customOtherCardColor",
                    currentSettings.customOtherCardColor,
                ),
                customOtherCardTextColor = parsedCustomOtherCardTextColor,
                customActiveButtonColor = obj.optLong(
                    "customActiveButtonColor",
                    currentSettings.customActiveButtonColor,
                ),
                customActiveButtonTextColor = obj.optLong(
                    "customActiveButtonTextColor",
                    currentSettings.customActiveButtonTextColor,
                ),
                customInactiveButtonColor = obj.optLong(
                    "customInactiveButtonColor",
                    currentSettings.customInactiveButtonColor,
                ),
                customInactiveButtonTextColor = obj.optLong(
                    "customInactiveButtonTextColor",
                    currentSettings.customInactiveButtonTextColor,
                ),
                customInputFieldColor = obj.optLong(
                    "customInputFieldColor",
                    currentSettings.customInputFieldColor,
                ),
                customInputFieldTextColor = obj.optLong(
                    "customInputFieldTextColor",
                    currentSettings.customInputFieldTextColor,
                ),
                customTitleColor = parsedCustomTitleColor,
                customTextColor = parsedCustomTextColor,
                titleSizeScale = parsedTitleScale,
                textSizeScale = parsedTextScale,
                titlesBold = parsedTitlesBold,
                textsBold = parsedTextsBold,
                lightChecklistTextStyle = parseCardTextStyle(
                    DisplayStyleMode.LIGHT,
                    CardType.CHECKLIST,
                ),
                lightLogTextStyle = parseCardTextStyle(DisplayStyleMode.LIGHT, CardType.LOG),
                lightOtherTextStyle = parseCardTextStyle(DisplayStyleMode.LIGHT, CardType.OTHER),
                darkChecklistTextStyle = parseCardTextStyle(
                    DisplayStyleMode.DARK,
                    CardType.CHECKLIST,
                ),
                darkLogTextStyle = parseCardTextStyle(DisplayStyleMode.DARK, CardType.LOG),
                darkOtherTextStyle = parseCardTextStyle(DisplayStyleMode.DARK, CardType.OTHER),
                customChecklistTextStyle = parseCardTextStyle(
                    DisplayStyleMode.CUSTOM,
                    CardType.CHECKLIST,
                ),
                customLogTextStyle = parseCardTextStyle(DisplayStyleMode.CUSTOM, CardType.LOG),
                customOtherTextStyle = parseCardTextStyle(DisplayStyleMode.CUSTOM, CardType.OTHER),
                // Always keep device-local fields intact
                isLicenseAccepted = currentSettings.isLicenseAccepted,
                exportFolderUri = currentSettings.exportFolderUri,
            )
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun exportSettings(context: Context, settings: UserSettings): ExportResult {
        val displayFolder =
            AppStorageManager.getDisplayFolderPath(context, settings.exportFolderUri)
        val displayPath = "$displayFolder/$SETTINGS_FILE_NAME"
        val bytes = toJsonString(settings).toByteArray(StandardCharsets.UTF_8)

        val duplicateRegex =
            Regex("""^mychecks_settings\s*\(\d+\)\.json$""", RegexOption.IGNORE_CASE)

        val safUri = AppStorageManager.writeRootFile(
            context = context,
            fileName = SETTINGS_FILE_NAME,
            mimeType = MIME_TYPE_JSON,
            bytes = bytes,
            cleanDuplicatePredicate = { name -> duplicateRegex.matches(name) },
        )
        if (safUri != null) {
            return ExportResult(success = true, displayPath = displayPath)
        }

        // Fallback when no SAF export folder has been confirmed yet
        return try {
            val saved = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                writeViaMediaStore(context, bytes)
            } else {
                val rootDir = File(
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
                    AppStorageManager.DEFAULT_ROOT_FOLDER_NAME,
                )
                if (!rootDir.exists()) rootDir.mkdirs()
                val file = File(rootDir, SETTINGS_FILE_NAME)
                file.writeBytes(bytes)
                true
            }
            ExportResult(success = saved, displayPath = displayPath)
        } catch (e: Exception) {
            e.printStackTrace()
            ExportResult(success = false, displayPath = displayPath)
        }
    }

    fun importSettings(context: Context, currentSettings: UserSettings): ImportResult {
        val displayFolder =
            AppStorageManager.getDisplayFolderPath(context, currentSettings.exportFolderUri)
        val displayPath = "$displayFolder/$SETTINGS_FILE_NAME"

        return try {
            val bytes = AppStorageManager.readRootFileBytes(context, SETTINGS_FILE_NAME)
                ?: readFallbackBytes(context)
                ?: return ImportResult(
                    status = ImportStatus.NOT_FOUND,
                    displayPath = displayPath,
                )

            val json = bytes.toString(StandardCharsets.UTF_8)
            val parsed = fromJsonString(json, currentSettings)
                ?: return ImportResult(
                    status = ImportStatus.INVALID_FORMAT,
                    displayPath = displayPath,
                )

            ImportResult(
                status = ImportStatus.SUCCESS,
                settings = parsed,
                displayPath = displayPath,
            )
        } catch (e: Exception) {
            e.printStackTrace()
            ImportResult(status = ImportStatus.ERROR, displayPath = displayPath)
        }
    }

    private fun writeViaMediaStore(context: Context, bytes: ByteArray): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) return false
        val resolver = context.contentResolver
        val relativePath =
            "${Environment.DIRECTORY_DOWNLOADS}/${AppStorageManager.DEFAULT_ROOT_FOLDER_NAME}"

        // Delete any existing entry owned by this app so we overwrite instead of creating (1)
        try {
            resolver.query(
                MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                arrayOf(MediaStore.MediaColumns._ID),
                "${MediaStore.MediaColumns.DISPLAY_NAME} = ? AND ${MediaStore.MediaColumns.RELATIVE_PATH} LIKE ?",
                arrayOf(SETTINGS_FILE_NAME, "$relativePath%"),
                null,
            )?.use { cursor ->
                val idIdx = cursor.getColumnIndex(MediaStore.MediaColumns._ID)
                while (cursor.moveToNext()) {
                    if (idIdx >= 0) {
                        val id = cursor.getLong(idIdx)
                        val existingUri =
                            ContentUris.withAppendedId(
                                MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                                id
                            )
                        try {
                            resolver.delete(existingUri, null, null)
                        } catch (_: Exception) {
                        }
                    }
                }
            }
        } catch (_: Exception) {
        }

        val values = ContentValues().apply {
            put(MediaStore.MediaColumns.DISPLAY_NAME, SETTINGS_FILE_NAME)
            put(MediaStore.MediaColumns.MIME_TYPE, MIME_TYPE_JSON)
            put(MediaStore.MediaColumns.RELATIVE_PATH, relativePath)
        }
        val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values) ?: return false
        return resolver.openOutputStream(uri, "wt")?.use { out ->
            out.write(bytes)
            out.flush()
            true
        } ?: false
    }

    private fun readFallbackBytes(context: Context): ByteArray? {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            try {
                val resolver = context.contentResolver
                val relativePath =
                    "${Environment.DIRECTORY_DOWNLOADS}/${AppStorageManager.DEFAULT_ROOT_FOLDER_NAME}"
                resolver.query(
                    MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                    arrayOf(MediaStore.MediaColumns._ID),
                    "${MediaStore.MediaColumns.DISPLAY_NAME} = ? AND ${MediaStore.MediaColumns.RELATIVE_PATH} LIKE ?",
                    arrayOf(SETTINGS_FILE_NAME, "$relativePath%"),
                    "${MediaStore.MediaColumns.DATE_MODIFIED} DESC",
                )?.use { cursor ->
                    if (cursor.moveToFirst()) {
                        val idIdx = cursor.getColumnIndex(MediaStore.MediaColumns._ID)
                        if (idIdx >= 0) {
                            val uri = ContentUris.withAppendedId(
                                MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                                cursor.getLong(idIdx),
                            )
                            val bytes = resolver.openInputStream(uri)?.use { it.readBytes() }
                            if (bytes != null && bytes.isNotEmpty()) return bytes
                        }
                    }
                }
            } catch (_: Exception) {
            }
        }

        return try {
            val file = File(
                File(
                    Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
                    AppStorageManager.DEFAULT_ROOT_FOLDER_NAME,
                ),
                SETTINGS_FILE_NAME,
            )
            if (file.exists() && file.isFile && file.canRead()) {
                file.readBytes()
            } else {
                null
            }
        } catch (_: Exception) {
            null
        }
    }
}
