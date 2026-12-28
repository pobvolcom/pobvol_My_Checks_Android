/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_settings")

class SettingsRepositoryImpl(
    private val context: Context,
) : SettingsRepository {

    private object PreferencesKeys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val PREFERRED_LANGUAGE = stringPreferencesKey("preferred_language")
        val USER_NAME = stringPreferencesKey("user_name")
        val PDF_HEADER_TITLE = stringPreferencesKey("pdf_header_title")
        val PDF_INCLUDE_CHECKLIST_TITLE = booleanPreferencesKey("pdf_include_checklist_title")
        val PDF_INCLUDE_CHECKLIST_DESCRIPTION =
            booleanPreferencesKey("pdf_include_checklist_description")
        val PDF_INCLUDE_DATE = booleanPreferencesKey("pdf_include_date")
        val PDF_INCLUDE_INSPECTOR = booleanPreferencesKey("pdf_include_inspector")
        val PDF_INCLUDE_STATUS = booleanPreferencesKey("pdf_include_status")
        val PDF_INCLUDE_NOTES = booleanPreferencesKey("pdf_include_notes")
        val INCLUDE_TIMESTAMP = booleanPreferencesKey("include_timestamp")
        val PDF_INCLUDE_PAGE_NUMBER = booleanPreferencesKey("pdf_include_page_number")
        val INCLUDE_UNANSWERED_QUESTIONS = booleanPreferencesKey("include_unanswered_questions")
        val PDF_INCLUDE_QUESTION_TITLE = booleanPreferencesKey("pdf_include_question_title")
        val PDF_INCLUDE_QUESTION_DESCRIPTION =
            booleanPreferencesKey("pdf_include_question_description")
        val PDF_INCLUDE_ANSWER_VALUE = booleanPreferencesKey("pdf_include_answer_value")
        val INCLUDE_ANSWER_NOTES = booleanPreferencesKey("include_answer_notes")
        val PDF_INCLUDE_ANSWER_PICTURE = booleanPreferencesKey("pdf_include_answer_picture")
        val PDF_FOOTER_TEXT = stringPreferencesKey("pdf_footer_text")
        val PDF_TEMPLATE_VERSION = stringPreferencesKey("pdf_template_version")
        val AUDIO_FEEDBACK = booleanPreferencesKey("audio_feedback")
        val IS_LICENSE_ACCEPTED = booleanPreferencesKey("is_license_accepted")
        val PICTURE_SIZE = stringPreferencesKey("picture_size")
        val PDF_PICTURE_SIZE = stringPreferencesKey("pdf_picture_size")
        val PDF_PICTURE_SIZE_SMALL = intPreferencesKey("pdf_picture_size_small")
        val PDF_PICTURE_SIZE_MEDIUM = intPreferencesKey("pdf_picture_size_medium")
        val PDF_PICTURE_SIZE_LARGE = intPreferencesKey("pdf_picture_size_large")
        val SIGNATURE_PATH = stringPreferencesKey("signature_path")
        val PDF_DEFAULT_LOCATION = stringPreferencesKey("pdf_default_location")
        val PDF_NOTES_BOLD = booleanPreferencesKey("pdf_notes_bold")
        val PDF_TABLE_HEADER_POS = stringPreferencesKey("pdf_table_header_pos")
        val PDF_TABLE_HEADER_CHECKPOINT = stringPreferencesKey("pdf_table_header_checkpoint")
        val PDF_TABLE_HEADER_RESULT = stringPreferencesKey("pdf_table_header_result")
        val LIGHT_CHECKLIST_CARD_COLOR = longPreferencesKey("light_checklist_card_color")
        val LIGHT_LOG_CARD_COLOR = longPreferencesKey("light_log_card_color")
        val LIGHT_OTHER_CARD_COLOR = longPreferencesKey("light_other_card_color")
        val LIGHT_ACTIVE_BUTTON_COLOR = longPreferencesKey("light_active_button_color")
        val LIGHT_INACTIVE_BUTTON_COLOR = longPreferencesKey("light_inactive_button_color")
        val DARK_CHECKLIST_CARD_COLOR = longPreferencesKey("dark_checklist_card_color")
        val DARK_LOG_CARD_COLOR = longPreferencesKey("dark_log_card_color")
        val DARK_OTHER_CARD_COLOR = longPreferencesKey("dark_other_card_color")
        val DARK_ACTIVE_BUTTON_COLOR = longPreferencesKey("dark_active_button_color")
        val DARK_INACTIVE_BUTTON_COLOR = longPreferencesKey("dark_inactive_button_color")
        val CUSTOM_CHECKLIST_CARD_COLOR = longPreferencesKey("custom_checklist_card_color")
        val CUSTOM_CHECKLIST_CARD_TEXT_COLOR =
            longPreferencesKey("custom_checklist_card_text_color")
        val CUSTOM_LOG_CARD_COLOR = longPreferencesKey("custom_log_card_color")
        val CUSTOM_LOG_CARD_TEXT_COLOR = longPreferencesKey("custom_log_card_text_color")
        val CUSTOM_OTHER_CARD_COLOR = longPreferencesKey("custom_other_card_color")
        val CUSTOM_OTHER_CARD_TEXT_COLOR = longPreferencesKey("custom_other_card_text_color")
        val CUSTOM_ACTIVE_BUTTON_COLOR = longPreferencesKey("custom_active_button_color")
        val CUSTOM_ACTIVE_BUTTON_TEXT_COLOR = longPreferencesKey("custom_active_button_text_color")
        val CUSTOM_INACTIVE_BUTTON_COLOR = longPreferencesKey("custom_inactive_button_color")
        val CUSTOM_INACTIVE_BUTTON_TEXT_COLOR =
            longPreferencesKey("custom_inactive_button_text_color")
        val CUSTOM_INPUT_FIELD_COLOR = longPreferencesKey("custom_input_field_color")
        val CUSTOM_INPUT_FIELD_TEXT_COLOR = longPreferencesKey("custom_input_field_text_color")
        val CUSTOM_TITLE_COLOR = longPreferencesKey("custom_title_color")
        val CUSTOM_TEXT_COLOR = longPreferencesKey("custom_text_color")
        val TITLE_SIZE_SCALE = floatPreferencesKey("title_size_scale")
        val TEXT_SIZE_SCALE = floatPreferencesKey("text_size_scale")
        val TITLES_BOLD = booleanPreferencesKey("titles_bold")
        val TEXTS_BOLD = booleanPreferencesKey("texts_bold")
        val EXPORT_FOLDER_URI = stringPreferencesKey("export_folder_uri")

        data class CardTextStyleKeys(
            val titleColor: Preferences.Key<Long>,
            val textColor: Preferences.Key<Long>,
            val titleSizeScale: Preferences.Key<Float>,
            val textSizeScale: Preferences.Key<Float>,
            val titlesBold: Preferences.Key<Boolean>,
            val textsBold: Preferences.Key<Boolean>,
        )

        private fun buildCardTextStyleKeys(
            mode: DisplayStyleMode,
            cardType: CardType,
        ): CardTextStyleKeys {
            val prefix = "${mode.name.lowercase()}_${cardType.name.lowercase()}"
            return CardTextStyleKeys(
                titleColor = longPreferencesKey("${prefix}_title_color"),
                textColor = longPreferencesKey("${prefix}_text_color"),
                titleSizeScale = floatPreferencesKey("${prefix}_title_size_scale"),
                textSizeScale = floatPreferencesKey("${prefix}_text_size_scale"),
                titlesBold = booleanPreferencesKey("${prefix}_titles_bold"),
                textsBold = booleanPreferencesKey("${prefix}_texts_bold"),
            )
        }

        val CARD_TEXT_STYLE_KEYS: Map<Pair<DisplayStyleMode, CardType>, CardTextStyleKeys> =
            buildMap {
                DisplayStyleMode.entries.forEach { mode ->
                    CardType.entries.forEach { cardType ->
                        put(mode to cardType, buildCardTextStyleKeys(mode, cardType))
                    }
                }
            }

        fun cardTextStyleKeys(mode: DisplayStyleMode, cardType: CardType): CardTextStyleKeys =
            CARD_TEXT_STYLE_KEYS.getValue(mode to cardType)
    }

    override val userSettings: Flow<UserSettings> = context.dataStore.data
        .map { preferences ->
            val prefs = try {
                context.getSharedPreferences("my_checks_prefs", Context.MODE_PRIVATE)
            } catch (_: Exception) {
                null
            }
            val savedThemeStr = prefs?.getString("saved_theme_mode", null)
            val themeModeStr =
                preferences[PreferencesKeys.THEME_MODE] ?: savedThemeStr ?: ThemeMode.SYSTEM.name
            val themeMode = try {
                ThemeMode.valueOf(themeModeStr)
            } catch (e: Exception) {
                ThemeMode.SYSTEM
            }
            val preferredLanguage = preferences[PreferencesKeys.PREFERRED_LANGUAGE] ?: "en"

            try {
                val prefs = context.getSharedPreferences("my_checks_prefs", Context.MODE_PRIVATE)
                if (prefs.getString("saved_language", null) == null) {
                    prefs.edit().putString("saved_language", preferredLanguage).apply()
                }
            } catch (_: Exception) {
            }

            val userName = preferences[PreferencesKeys.USER_NAME] ?: ""
            val pdfHeaderTitle = preferences[PreferencesKeys.PDF_HEADER_TITLE] ?: "My Checks Inspection Report"
            val pdfIncludeChecklistTitle =
                preferences[PreferencesKeys.PDF_INCLUDE_CHECKLIST_TITLE] ?: true
            val pdfIncludeChecklistDescription =
                preferences[PreferencesKeys.PDF_INCLUDE_CHECKLIST_DESCRIPTION] ?: true
            val pdfIncludeDate = preferences[PreferencesKeys.PDF_INCLUDE_DATE] ?: true
            val pdfIncludeInspector = preferences[PreferencesKeys.PDF_INCLUDE_INSPECTOR] ?: true
            val pdfIncludeStatus = preferences[PreferencesKeys.PDF_INCLUDE_STATUS] ?: true
            val pdfIncludeNotes = preferences[PreferencesKeys.PDF_INCLUDE_NOTES] ?: true
            val includeTimestamp = preferences[PreferencesKeys.INCLUDE_TIMESTAMP] ?: true
            val pdfIncludePageNumber = preferences[PreferencesKeys.PDF_INCLUDE_PAGE_NUMBER] ?: true
            val includeUnansweredQuestions =
                preferences[PreferencesKeys.INCLUDE_UNANSWERED_QUESTIONS] ?: false
            val pdfIncludeQuestionTitle =
                preferences[PreferencesKeys.PDF_INCLUDE_QUESTION_TITLE] ?: true
            val pdfIncludeQuestionDescription =
                preferences[PreferencesKeys.PDF_INCLUDE_QUESTION_DESCRIPTION] ?: true
            val pdfIncludeAnswerValue =
                preferences[PreferencesKeys.PDF_INCLUDE_ANSWER_VALUE] ?: true
            val includeAnswerNotes = preferences[PreferencesKeys.INCLUDE_ANSWER_NOTES] ?: true
            val pdfIncludeAnswerPicture =
                preferences[PreferencesKeys.PDF_INCLUDE_ANSWER_PICTURE] ?: true
            val pdfFooterText = preferences[PreferencesKeys.PDF_FOOTER_TEXT] ?: ""
            val pdfTemplateVersion = preferences[PreferencesKeys.PDF_TEMPLATE_VERSION] ?: "V1"
            val audioFeedback = preferences[PreferencesKeys.AUDIO_FEEDBACK] ?: false
            val isLicenseAccepted = preferences[PreferencesKeys.IS_LICENSE_ACCEPTED] ?: false
            val pictureSize = preferences[PreferencesKeys.PICTURE_SIZE] ?: "medium"
            val pdfPictureSize = preferences[PreferencesKeys.PDF_PICTURE_SIZE] ?: "medium"
            val pdfPictureSizeSmall = preferences[PreferencesKeys.PDF_PICTURE_SIZE_SMALL] ?: 75
            val pdfPictureSizeMedium = preferences[PreferencesKeys.PDF_PICTURE_SIZE_MEDIUM] ?: 150
            val pdfPictureSizeLarge = preferences[PreferencesKeys.PDF_PICTURE_SIZE_LARGE] ?: 300
            val signaturePath = preferences[PreferencesKeys.SIGNATURE_PATH] ?: ""
            val pdfDefaultLocation = preferences[PreferencesKeys.PDF_DEFAULT_LOCATION] ?: ""
            val pdfNotesBold = preferences[PreferencesKeys.PDF_NOTES_BOLD] ?: false
            val pdfTableHeaderPos = preferences[PreferencesKeys.PDF_TABLE_HEADER_POS] ?: ""
            val pdfTableHeaderCheckpoint =
                preferences[PreferencesKeys.PDF_TABLE_HEADER_CHECKPOINT] ?: ""
            val pdfTableHeaderResult = preferences[PreferencesKeys.PDF_TABLE_HEADER_RESULT] ?: ""
            val lightChecklistCardColor =
                preferences[PreferencesKeys.LIGHT_CHECKLIST_CARD_COLOR] ?: 0L
            val lightLogCardColor = preferences[PreferencesKeys.LIGHT_LOG_CARD_COLOR] ?: 0L
            val lightOtherCardColor = preferences[PreferencesKeys.LIGHT_OTHER_CARD_COLOR] ?: 0L
            val lightActiveButtonColor =
                preferences[PreferencesKeys.LIGHT_ACTIVE_BUTTON_COLOR] ?: 0L
            val lightInactiveButtonColor =
                preferences[PreferencesKeys.LIGHT_INACTIVE_BUTTON_COLOR] ?: 0L
            val darkChecklistCardColor =
                preferences[PreferencesKeys.DARK_CHECKLIST_CARD_COLOR] ?: 0L
            val darkLogCardColor = preferences[PreferencesKeys.DARK_LOG_CARD_COLOR] ?: 0L
            val darkOtherCardColor = preferences[PreferencesKeys.DARK_OTHER_CARD_COLOR] ?: 0L
            val darkActiveButtonColor = preferences[PreferencesKeys.DARK_ACTIVE_BUTTON_COLOR] ?: 0L
            val darkInactiveButtonColor =
                preferences[PreferencesKeys.DARK_INACTIVE_BUTTON_COLOR] ?: 0L
            val customChecklistCardColor =
                preferences[PreferencesKeys.CUSTOM_CHECKLIST_CARD_COLOR] ?: 0L
            val customChecklistCardTextColor =
                preferences[PreferencesKeys.CUSTOM_CHECKLIST_CARD_TEXT_COLOR] ?: 0L
            val customLogCardColor = preferences[PreferencesKeys.CUSTOM_LOG_CARD_COLOR] ?: 0L
            val customLogCardTextColor =
                preferences[PreferencesKeys.CUSTOM_LOG_CARD_TEXT_COLOR] ?: 0L
            val customOtherCardColor = preferences[PreferencesKeys.CUSTOM_OTHER_CARD_COLOR] ?: 0L
            val customOtherCardTextColor =
                preferences[PreferencesKeys.CUSTOM_OTHER_CARD_TEXT_COLOR] ?: 0L
            val customActiveButtonColor =
                preferences[PreferencesKeys.CUSTOM_ACTIVE_BUTTON_COLOR] ?: 0L
            val customActiveButtonTextColor =
                preferences[PreferencesKeys.CUSTOM_ACTIVE_BUTTON_TEXT_COLOR] ?: 0L
            val customInactiveButtonColor =
                preferences[PreferencesKeys.CUSTOM_INACTIVE_BUTTON_COLOR] ?: 0L
            val customInactiveButtonTextColor =
                preferences[PreferencesKeys.CUSTOM_INACTIVE_BUTTON_TEXT_COLOR] ?: 0L
            val customInputFieldColor =
                preferences[PreferencesKeys.CUSTOM_INPUT_FIELD_COLOR] ?: 0L
            val customInputFieldTextColor =
                preferences[PreferencesKeys.CUSTOM_INPUT_FIELD_TEXT_COLOR] ?: 0L
            val customTitleColor = preferences[PreferencesKeys.CUSTOM_TITLE_COLOR] ?: 0L
            val customTextColor = preferences[PreferencesKeys.CUSTOM_TEXT_COLOR] ?: 0L
            val textSizeScale = preferences[PreferencesKeys.TEXT_SIZE_SCALE] ?: 1.15f
            val titleSizeScale = preferences[PreferencesKeys.TITLE_SIZE_SCALE] ?: textSizeScale
            val titlesBold = preferences[PreferencesKeys.TITLES_BOLD] ?: true
            val textsBold = preferences[PreferencesKeys.TEXTS_BOLD] ?: false
            val savedExportUri = prefs?.getString("saved_export_folder_uri", null)
            val exportFolderUri =
                preferences[PreferencesKeys.EXPORT_FOLDER_URI] ?: savedExportUri ?: ""

            fun readCardTextStyle(
                mode: DisplayStyleMode,
                cardType: CardType,
            ): CardTextStyleSettings {
                val keys = PreferencesKeys.cardTextStyleKeys(mode, cardType)
                val fallbackTitleColor =
                    if (mode == DisplayStyleMode.CUSTOM) customTitleColor else 0L
                val fallbackTextColor = if (mode == DisplayStyleMode.CUSTOM) {
                    val legacyCardText = when (cardType) {
                        CardType.CHECKLIST -> customChecklistCardTextColor
                        CardType.LOG -> customLogCardTextColor
                        CardType.OTHER -> customOtherCardTextColor
                    }
                    if (legacyCardText != 0L) legacyCardText else customTextColor
                } else {
                    0L
                }
                return CardTextStyleSettings(
                    titleColor = preferences[keys.titleColor] ?: fallbackTitleColor,
                    textColor = preferences[keys.textColor] ?: fallbackTextColor,
                    titleSizeScale = preferences[keys.titleSizeScale] ?: titleSizeScale,
                    textSizeScale = preferences[keys.textSizeScale] ?: textSizeScale,
                    titlesBold = preferences[keys.titlesBold] ?: titlesBold,
                    textsBold = preferences[keys.textsBold] ?: textsBold,
                )
            }

            UserSettings(
                themeMode = themeMode,
                preferredLanguage = preferredLanguage,
                userName = userName,
                pdfHeaderTitle = pdfHeaderTitle,
                pdfIncludeChecklistTitle = pdfIncludeChecklistTitle,
                pdfIncludeChecklistDescription = pdfIncludeChecklistDescription,
                pdfIncludeDate = pdfIncludeDate,
                pdfIncludeInspector = pdfIncludeInspector,
                pdfIncludeStatus = pdfIncludeStatus,
                pdfIncludeNotes = pdfIncludeNotes,
                includeTimestamp = includeTimestamp,
                pdfIncludePageNumber = pdfIncludePageNumber,
                includeUnansweredQuestions = includeUnansweredQuestions,
                pdfIncludeQuestionTitle = pdfIncludeQuestionTitle,
                pdfIncludeQuestionDescription = pdfIncludeQuestionDescription,
                pdfIncludeAnswerValue = pdfIncludeAnswerValue,
                pdfIncludeAnswerNotes = includeAnswerNotes,
                pdfIncludeAnswerPicture = pdfIncludeAnswerPicture,
                pdfFooterText = pdfFooterText,
                pdfTemplateVersion = pdfTemplateVersion,
                audioFeedback = audioFeedback,
                isLicenseAccepted = isLicenseAccepted,
                pictureSize = pictureSize,
                pdfPictureSize = pdfPictureSize,
                pdfPictureSizeSmall = pdfPictureSizeSmall,
                pdfPictureSizeMedium = pdfPictureSizeMedium,
                pdfPictureSizeLarge = pdfPictureSizeLarge,
                signaturePath = signaturePath,
                pdfDefaultLocation = pdfDefaultLocation,
                pdfNotesBold = pdfNotesBold,
                pdfTableHeaderPos = pdfTableHeaderPos,
                pdfTableHeaderCheckpoint = pdfTableHeaderCheckpoint,
                pdfTableHeaderResult = pdfTableHeaderResult,
                lightChecklistCardColor = lightChecklistCardColor,
                lightLogCardColor = lightLogCardColor,
                lightOtherCardColor = lightOtherCardColor,
                lightActiveButtonColor = lightActiveButtonColor,
                lightInactiveButtonColor = lightInactiveButtonColor,
                darkChecklistCardColor = darkChecklistCardColor,
                darkLogCardColor = darkLogCardColor,
                darkOtherCardColor = darkOtherCardColor,
                darkActiveButtonColor = darkActiveButtonColor,
                darkInactiveButtonColor = darkInactiveButtonColor,
                customChecklistCardColor = customChecklistCardColor,
                customChecklistCardTextColor = customChecklistCardTextColor,
                customLogCardColor = customLogCardColor,
                customLogCardTextColor = customLogCardTextColor,
                customOtherCardColor = customOtherCardColor,
                customOtherCardTextColor = customOtherCardTextColor,
                customActiveButtonColor = customActiveButtonColor,
                customActiveButtonTextColor = customActiveButtonTextColor,
                customInactiveButtonColor = customInactiveButtonColor,
                customInactiveButtonTextColor = customInactiveButtonTextColor,
                customInputFieldColor = customInputFieldColor,
                customInputFieldTextColor = customInputFieldTextColor,
                customTitleColor = customTitleColor,
                customTextColor = customTextColor,
                titleSizeScale = titleSizeScale,
                textSizeScale = textSizeScale,
                titlesBold = titlesBold,
                textsBold = textsBold,
                lightChecklistTextStyle = readCardTextStyle(
                    DisplayStyleMode.LIGHT,
                    CardType.CHECKLIST,
                ),
                lightLogTextStyle = readCardTextStyle(DisplayStyleMode.LIGHT, CardType.LOG),
                lightOtherTextStyle = readCardTextStyle(DisplayStyleMode.LIGHT, CardType.OTHER),
                darkChecklistTextStyle = readCardTextStyle(
                    DisplayStyleMode.DARK,
                    CardType.CHECKLIST,
                ),
                darkLogTextStyle = readCardTextStyle(DisplayStyleMode.DARK, CardType.LOG),
                darkOtherTextStyle = readCardTextStyle(DisplayStyleMode.DARK, CardType.OTHER),
                customChecklistTextStyle = readCardTextStyle(
                    DisplayStyleMode.CUSTOM,
                    CardType.CHECKLIST,
                ),
                customLogTextStyle = readCardTextStyle(DisplayStyleMode.CUSTOM, CardType.LOG),
                customOtherTextStyle = readCardTextStyle(DisplayStyleMode.CUSTOM, CardType.OTHER),
                exportFolderUri = exportFolderUri,
            )
        }

    override suspend fun updateThemeMode(themeMode: ThemeMode) {
        try {
            context.getSharedPreferences("my_checks_prefs", Context.MODE_PRIVATE)
                .edit()
                .putString("saved_theme_mode", themeMode.name)
                .apply()
        } catch (_: Exception) {
        }
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.THEME_MODE] = themeMode.name
        }
    }

    override suspend fun updatePreferredLanguage(language: String) {
        try {
            context.getSharedPreferences("my_checks_prefs", Context.MODE_PRIVATE)
                .edit()
                .putString("saved_language", language)
                .apply()
        } catch (_: Exception) {
        }

        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PREFERRED_LANGUAGE] = language
        }
    }

    override suspend fun updateUserName(userName: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.USER_NAME] = userName
        }
    }

    override suspend fun updatePdfHeaderTitle(title: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_HEADER_TITLE] = title
        }
    }

    override suspend fun updatePdfIncludeChecklistTitle(include: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_INCLUDE_CHECKLIST_TITLE] = include
        }
    }

    override suspend fun updatePdfIncludeChecklistDescription(include: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_INCLUDE_CHECKLIST_DESCRIPTION] = include
        }
    }

    override suspend fun updatePdfIncludeDate(include: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_INCLUDE_DATE] = include
        }
    }

    override suspend fun updatePdfIncludeInspector(include: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_INCLUDE_INSPECTOR] = include
        }
    }

    override suspend fun updatePdfIncludeStatus(include: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_INCLUDE_STATUS] = include
        }
    }

    override suspend fun updatePdfIncludeNotes(include: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_INCLUDE_NOTES] = include
        }
    }

    override suspend fun updatePdfIncludeTimestamp(include: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.INCLUDE_TIMESTAMP] = include
        }
    }

    override suspend fun updatePdfIncludePageNumber(include: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_INCLUDE_PAGE_NUMBER] = include
        }
    }

    override suspend fun updatePdfIncludeUnansweredQuestions(include: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.INCLUDE_UNANSWERED_QUESTIONS] = include
        }
    }

    override suspend fun updatePdfIncludeQuestionTitle(include: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_INCLUDE_QUESTION_TITLE] = include
        }
    }

    override suspend fun updatePdfIncludeQuestionDescription(include: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_INCLUDE_QUESTION_DESCRIPTION] = include
        }
    }

    override suspend fun updatePdfIncludeAnswerValue(include: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_INCLUDE_ANSWER_VALUE] = include
        }
    }

    override suspend fun updatePdfIncludeAnswerNotes(include: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.INCLUDE_ANSWER_NOTES] = include
        }
    }

    override suspend fun updatePdfIncludeAnswerPicture(include: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_INCLUDE_ANSWER_PICTURE] = include
        }
    }

    override suspend fun updatePdfFooterText(text: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_FOOTER_TEXT] = text
        }
    }

    override suspend fun updatePdfTemplateVersion(version: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_TEMPLATE_VERSION] = version
        }
    }

    override suspend fun updateAudioFeedback(audioFeedback: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.AUDIO_FEEDBACK] = audioFeedback
        }
    }

    override suspend fun acceptLicense() {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.IS_LICENSE_ACCEPTED] = true
        }
    }

    override suspend fun updatePdfPictureSize(size: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_PICTURE_SIZE] = size
        }
    }

    override suspend fun updatePdfPictureSizeSmall(size: Int) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_PICTURE_SIZE_SMALL] = size
        }
    }

    override suspend fun updatePdfPictureSizeMedium(size: Int) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_PICTURE_SIZE_MEDIUM] = size
        }
    }

    override suspend fun updatePdfPictureSizeLarge(size: Int) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_PICTURE_SIZE_LARGE] = size
        }
    }

    override suspend fun updateSignaturePath(path: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.SIGNATURE_PATH] = path
        }
    }

    override suspend fun updatePdfDefaultLocation(location: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_DEFAULT_LOCATION] = location
        }
    }

    override suspend fun updatePdfNotesBold(bold: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_NOTES_BOLD] = bold
        }
    }

    override suspend fun updatePdfTableHeaderPos(text: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_TABLE_HEADER_POS] = text
        }
    }

    override suspend fun updatePdfTableHeaderCheckpoint(text: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_TABLE_HEADER_CHECKPOINT] = text
        }
    }

    override suspend fun updatePdfTableHeaderResult(text: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PDF_TABLE_HEADER_RESULT] = text
        }
    }

    override suspend fun updatePictureSize(size: String) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.PICTURE_SIZE] = size
        }
    }

    override suspend fun updateChecklistCardColor(isDark: Boolean, colorArgb: Long) {
        context.dataStore.edit { preferences ->
            val key =
                if (isDark) PreferencesKeys.DARK_CHECKLIST_CARD_COLOR else PreferencesKeys.LIGHT_CHECKLIST_CARD_COLOR
            preferences[key] = colorArgb
        }
    }

    override suspend fun updateLogCardColor(isDark: Boolean, colorArgb: Long) {
        context.dataStore.edit { preferences ->
            val key =
                if (isDark) PreferencesKeys.DARK_LOG_CARD_COLOR else PreferencesKeys.LIGHT_LOG_CARD_COLOR
            preferences[key] = colorArgb
        }
    }

    override suspend fun updateOtherCardColor(isDark: Boolean, colorArgb: Long) {
        context.dataStore.edit { preferences ->
            val key =
                if (isDark) PreferencesKeys.DARK_OTHER_CARD_COLOR else PreferencesKeys.LIGHT_OTHER_CARD_COLOR
            preferences[key] = colorArgb
        }
    }

    override suspend fun updateActiveButtonColor(isDark: Boolean, colorArgb: Long) {
        context.dataStore.edit { preferences ->
            val key =
                if (isDark) PreferencesKeys.DARK_ACTIVE_BUTTON_COLOR else PreferencesKeys.LIGHT_ACTIVE_BUTTON_COLOR
            preferences[key] = colorArgb
        }
    }

    override suspend fun updateInactiveButtonColor(isDark: Boolean, colorArgb: Long) {
        context.dataStore.edit { preferences ->
            val key =
                if (isDark) PreferencesKeys.DARK_INACTIVE_BUTTON_COLOR else PreferencesKeys.LIGHT_INACTIVE_BUTTON_COLOR
            preferences[key] = colorArgb
        }
    }

    override suspend fun updateCustomColor(slot: CustomColorSlot, colorArgb: Long) {
        context.dataStore.edit { preferences ->
            val key = when (slot) {
                CustomColorSlot.CHECKLIST_CARD_BG -> PreferencesKeys.CUSTOM_CHECKLIST_CARD_COLOR
                CustomColorSlot.CHECKLIST_CARD_TEXT -> PreferencesKeys.CUSTOM_CHECKLIST_CARD_TEXT_COLOR
                CustomColorSlot.LOG_CARD_BG -> PreferencesKeys.CUSTOM_LOG_CARD_COLOR
                CustomColorSlot.LOG_CARD_TEXT -> PreferencesKeys.CUSTOM_LOG_CARD_TEXT_COLOR
                CustomColorSlot.OTHER_CARD_BG -> PreferencesKeys.CUSTOM_OTHER_CARD_COLOR
                CustomColorSlot.OTHER_CARD_TEXT -> PreferencesKeys.CUSTOM_OTHER_CARD_TEXT_COLOR
                CustomColorSlot.ACTIVE_BUTTON_BG -> PreferencesKeys.CUSTOM_ACTIVE_BUTTON_COLOR
                CustomColorSlot.ACTIVE_BUTTON_TEXT -> PreferencesKeys.CUSTOM_ACTIVE_BUTTON_TEXT_COLOR
                CustomColorSlot.INACTIVE_BUTTON_BG -> PreferencesKeys.CUSTOM_INACTIVE_BUTTON_COLOR
                CustomColorSlot.INACTIVE_BUTTON_TEXT -> PreferencesKeys.CUSTOM_INACTIVE_BUTTON_TEXT_COLOR
                CustomColorSlot.INPUT_FIELD_BG -> PreferencesKeys.CUSTOM_INPUT_FIELD_COLOR
                CustomColorSlot.INPUT_FIELD_TEXT -> PreferencesKeys.CUSTOM_INPUT_FIELD_TEXT_COLOR
                CustomColorSlot.TITLE_COLOR -> PreferencesKeys.CUSTOM_TITLE_COLOR
                CustomColorSlot.TEXT_COLOR -> PreferencesKeys.CUSTOM_TEXT_COLOR
            }
            preferences[key] = colorArgb
        }
    }

    override suspend fun updateTitleSizeScale(scale: Float) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.TITLE_SIZE_SCALE] = scale
        }
    }

    override suspend fun updateTextSizeScale(scale: Float) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.TEXT_SIZE_SCALE] = scale
        }
    }

    override suspend fun updateTitlesBold(bold: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.TITLES_BOLD] = bold
        }
    }

    override suspend fun updateTextsBold(bold: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.TEXTS_BOLD] = bold
        }
    }

    override suspend fun updateCardTextStyle(
        mode: DisplayStyleMode,
        cardType: CardType,
        style: CardTextStyleSettings,
    ) {
        context.dataStore.edit { preferences ->
            val keys = PreferencesKeys.cardTextStyleKeys(mode, cardType)
            preferences[keys.titleColor] = style.titleColor
            preferences[keys.textColor] = style.textColor
            preferences[keys.titleSizeScale] = style.titleSizeScale
            preferences[keys.textSizeScale] = style.textSizeScale
            preferences[keys.titlesBold] = style.titlesBold
            preferences[keys.textsBold] = style.textsBold
        }
    }

    override suspend fun resetDisplaySettings() {
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.LIGHT_CHECKLIST_CARD_COLOR] = 0L
            preferences[PreferencesKeys.LIGHT_LOG_CARD_COLOR] = 0L
            preferences[PreferencesKeys.LIGHT_OTHER_CARD_COLOR] = 0L
            preferences[PreferencesKeys.LIGHT_ACTIVE_BUTTON_COLOR] = 0L
            preferences[PreferencesKeys.LIGHT_INACTIVE_BUTTON_COLOR] = 0L
            preferences[PreferencesKeys.DARK_CHECKLIST_CARD_COLOR] = 0L
            preferences[PreferencesKeys.DARK_LOG_CARD_COLOR] = 0L
            preferences[PreferencesKeys.DARK_OTHER_CARD_COLOR] = 0L
            preferences[PreferencesKeys.DARK_ACTIVE_BUTTON_COLOR] = 0L
            preferences[PreferencesKeys.DARK_INACTIVE_BUTTON_COLOR] = 0L
            preferences[PreferencesKeys.CUSTOM_CHECKLIST_CARD_COLOR] = 0L
            preferences[PreferencesKeys.CUSTOM_CHECKLIST_CARD_TEXT_COLOR] = 0L
            preferences[PreferencesKeys.CUSTOM_LOG_CARD_COLOR] = 0L
            preferences[PreferencesKeys.CUSTOM_LOG_CARD_TEXT_COLOR] = 0L
            preferences[PreferencesKeys.CUSTOM_OTHER_CARD_COLOR] = 0L
            preferences[PreferencesKeys.CUSTOM_OTHER_CARD_TEXT_COLOR] = 0L
            preferences[PreferencesKeys.CUSTOM_ACTIVE_BUTTON_COLOR] = 0L
            preferences[PreferencesKeys.CUSTOM_ACTIVE_BUTTON_TEXT_COLOR] = 0L
            preferences[PreferencesKeys.CUSTOM_INACTIVE_BUTTON_COLOR] = 0L
            preferences[PreferencesKeys.CUSTOM_INACTIVE_BUTTON_TEXT_COLOR] = 0L
            preferences[PreferencesKeys.CUSTOM_INPUT_FIELD_COLOR] = 0L
            preferences[PreferencesKeys.CUSTOM_INPUT_FIELD_TEXT_COLOR] = 0L
            preferences[PreferencesKeys.CUSTOM_TITLE_COLOR] = 0L
            preferences[PreferencesKeys.CUSTOM_TEXT_COLOR] = 0L
            preferences[PreferencesKeys.TITLE_SIZE_SCALE] = 1.15f
            preferences[PreferencesKeys.TEXT_SIZE_SCALE] = 1.15f
            preferences[PreferencesKeys.TITLES_BOLD] = true
            preferences[PreferencesKeys.TEXTS_BOLD] = false
            val defaultStyle = CardTextStyleSettings()
            DisplayStyleMode.entries.forEach { mode ->
                CardType.entries.forEach { cardType ->
                    val keys = PreferencesKeys.cardTextStyleKeys(mode, cardType)
                    preferences[keys.titleColor] = defaultStyle.titleColor
                    preferences[keys.textColor] = defaultStyle.textColor
                    preferences[keys.titleSizeScale] = defaultStyle.titleSizeScale
                    preferences[keys.textSizeScale] = defaultStyle.textSizeScale
                    preferences[keys.titlesBold] = defaultStyle.titlesBold
                    preferences[keys.textsBold] = defaultStyle.textsBold
                }
            }
        }
    }

    override suspend fun updateExportFolderUri(uri: String) {
        try {
            context.getSharedPreferences("my_checks_prefs", Context.MODE_PRIVATE)
                .edit()
                .putString("saved_export_folder_uri", uri)
                .apply()
        } catch (_: Exception) {
        }
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.EXPORT_FOLDER_URI] = uri
        }
    }

    override suspend fun importSettings(settings: UserSettings) {
        try {
            context.getSharedPreferences("my_checks_prefs", Context.MODE_PRIVATE)
                .edit()
                .putString("saved_theme_mode", settings.themeMode.name)
                .putString("saved_language", settings.preferredLanguage)
                .apply()
        } catch (_: Exception) {
        }
        context.dataStore.edit { preferences ->
            preferences[PreferencesKeys.THEME_MODE] = settings.themeMode.name
            preferences[PreferencesKeys.PREFERRED_LANGUAGE] = settings.preferredLanguage
            preferences[PreferencesKeys.USER_NAME] = settings.userName
            preferences[PreferencesKeys.AUDIO_FEEDBACK] = settings.audioFeedback
            preferences[PreferencesKeys.PDF_HEADER_TITLE] = settings.pdfHeaderTitle
            preferences[PreferencesKeys.PDF_INCLUDE_CHECKLIST_TITLE] =
                settings.pdfIncludeChecklistTitle
            preferences[PreferencesKeys.PDF_INCLUDE_CHECKLIST_DESCRIPTION] =
                settings.pdfIncludeChecklistDescription
            preferences[PreferencesKeys.PDF_INCLUDE_DATE] = settings.pdfIncludeDate
            preferences[PreferencesKeys.PDF_INCLUDE_INSPECTOR] = settings.pdfIncludeInspector
            preferences[PreferencesKeys.PDF_INCLUDE_STATUS] = settings.pdfIncludeStatus
            preferences[PreferencesKeys.PDF_INCLUDE_NOTES] = settings.pdfIncludeNotes
            preferences[PreferencesKeys.INCLUDE_TIMESTAMP] = settings.includeTimestamp
            preferences[PreferencesKeys.PDF_INCLUDE_PAGE_NUMBER] = settings.pdfIncludePageNumber
            preferences[PreferencesKeys.INCLUDE_UNANSWERED_QUESTIONS] =
                settings.includeUnansweredQuestions
            preferences[PreferencesKeys.PDF_INCLUDE_QUESTION_TITLE] =
                settings.pdfIncludeQuestionTitle
            preferences[PreferencesKeys.PDF_INCLUDE_QUESTION_DESCRIPTION] =
                settings.pdfIncludeQuestionDescription
            preferences[PreferencesKeys.PDF_INCLUDE_ANSWER_VALUE] = settings.pdfIncludeAnswerValue
            preferences[PreferencesKeys.INCLUDE_ANSWER_NOTES] = settings.pdfIncludeAnswerNotes
            preferences[PreferencesKeys.PDF_INCLUDE_ANSWER_PICTURE] =
                settings.pdfIncludeAnswerPicture
            preferences[PreferencesKeys.PDF_FOOTER_TEXT] = settings.pdfFooterText
            preferences[PreferencesKeys.PDF_TEMPLATE_VERSION] = settings.pdfTemplateVersion
            preferences[PreferencesKeys.PICTURE_SIZE] = settings.pictureSize
            preferences[PreferencesKeys.PDF_PICTURE_SIZE] = settings.pdfPictureSize
            preferences[PreferencesKeys.PDF_PICTURE_SIZE_SMALL] = settings.pdfPictureSizeSmall
            preferences[PreferencesKeys.PDF_PICTURE_SIZE_MEDIUM] = settings.pdfPictureSizeMedium
            preferences[PreferencesKeys.PDF_PICTURE_SIZE_LARGE] = settings.pdfPictureSizeLarge
            preferences[PreferencesKeys.SIGNATURE_PATH] = settings.signaturePath
            preferences[PreferencesKeys.PDF_DEFAULT_LOCATION] = settings.pdfDefaultLocation
            preferences[PreferencesKeys.PDF_NOTES_BOLD] = settings.pdfNotesBold
            preferences[PreferencesKeys.PDF_TABLE_HEADER_POS] = settings.pdfTableHeaderPos
            preferences[PreferencesKeys.PDF_TABLE_HEADER_CHECKPOINT] =
                settings.pdfTableHeaderCheckpoint
            preferences[PreferencesKeys.PDF_TABLE_HEADER_RESULT] = settings.pdfTableHeaderResult
            preferences[PreferencesKeys.LIGHT_CHECKLIST_CARD_COLOR] =
                settings.lightChecklistCardColor
            preferences[PreferencesKeys.LIGHT_LOG_CARD_COLOR] = settings.lightLogCardColor
            preferences[PreferencesKeys.LIGHT_OTHER_CARD_COLOR] = settings.lightOtherCardColor
            preferences[PreferencesKeys.LIGHT_ACTIVE_BUTTON_COLOR] = settings.lightActiveButtonColor
            preferences[PreferencesKeys.LIGHT_INACTIVE_BUTTON_COLOR] =
                settings.lightInactiveButtonColor
            preferences[PreferencesKeys.DARK_CHECKLIST_CARD_COLOR] = settings.darkChecklistCardColor
            preferences[PreferencesKeys.DARK_LOG_CARD_COLOR] = settings.darkLogCardColor
            preferences[PreferencesKeys.DARK_OTHER_CARD_COLOR] = settings.darkOtherCardColor
            preferences[PreferencesKeys.DARK_ACTIVE_BUTTON_COLOR] = settings.darkActiveButtonColor
            preferences[PreferencesKeys.DARK_INACTIVE_BUTTON_COLOR] =
                settings.darkInactiveButtonColor
            preferences[PreferencesKeys.CUSTOM_CHECKLIST_CARD_COLOR] =
                settings.customChecklistCardColor
            preferences[PreferencesKeys.CUSTOM_CHECKLIST_CARD_TEXT_COLOR] =
                settings.customChecklistCardTextColor
            preferences[PreferencesKeys.CUSTOM_LOG_CARD_COLOR] = settings.customLogCardColor
            preferences[PreferencesKeys.CUSTOM_LOG_CARD_TEXT_COLOR] =
                settings.customLogCardTextColor
            preferences[PreferencesKeys.CUSTOM_OTHER_CARD_COLOR] = settings.customOtherCardColor
            preferences[PreferencesKeys.CUSTOM_OTHER_CARD_TEXT_COLOR] =
                settings.customOtherCardTextColor
            preferences[PreferencesKeys.CUSTOM_ACTIVE_BUTTON_COLOR] =
                settings.customActiveButtonColor
            preferences[PreferencesKeys.CUSTOM_ACTIVE_BUTTON_TEXT_COLOR] =
                settings.customActiveButtonTextColor
            preferences[PreferencesKeys.CUSTOM_INACTIVE_BUTTON_COLOR] =
                settings.customInactiveButtonColor
            preferences[PreferencesKeys.CUSTOM_INACTIVE_BUTTON_TEXT_COLOR] =
                settings.customInactiveButtonTextColor
            preferences[PreferencesKeys.CUSTOM_INPUT_FIELD_COLOR] = settings.customInputFieldColor
            preferences[PreferencesKeys.CUSTOM_INPUT_FIELD_TEXT_COLOR] =
                settings.customInputFieldTextColor
            preferences[PreferencesKeys.CUSTOM_TITLE_COLOR] = settings.customTitleColor
            preferences[PreferencesKeys.CUSTOM_TEXT_COLOR] = settings.customTextColor
            preferences[PreferencesKeys.TITLE_SIZE_SCALE] = settings.titleSizeScale
            preferences[PreferencesKeys.TEXT_SIZE_SCALE] = settings.textSizeScale
            preferences[PreferencesKeys.TITLES_BOLD] = settings.titlesBold
            preferences[PreferencesKeys.TEXTS_BOLD] = settings.textsBold
            DisplayStyleMode.entries.forEach { mode ->
                CardType.entries.forEach { cardType ->
                    val style = settings.cardTextStyle(mode, cardType)
                    val keys = PreferencesKeys.cardTextStyleKeys(mode, cardType)
                    preferences[keys.titleColor] = style.titleColor
                    preferences[keys.textColor] = style.textColor
                    preferences[keys.titleSizeScale] = style.titleSizeScale
                    preferences[keys.textSizeScale] = style.textSizeScale
                    preferences[keys.titlesBold] = style.titlesBold
                    preferences[keys.textsBold] = style.textsBold
                }
            }
        }
    }
}
