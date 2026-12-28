/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.data.repository

import kotlinx.coroutines.flow.Flow

enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK,
    CUSTOM,
}

enum class DisplayStyleMode {
    LIGHT,
    DARK,
    CUSTOM,
}

enum class CardType {
    CHECKLIST,
    LOG,
    OTHER,
}

data class CardTextStyleSettings(
    val titleColor: Long = 0L,
    val textColor: Long = 0L,
    val titleSizeScale: Float = 1.15f,
    val textSizeScale: Float = 1.15f,
    val titlesBold: Boolean = true,
    val textsBold: Boolean = false,
)

enum class CustomColorSlot {
    CHECKLIST_CARD_BG,
    CHECKLIST_CARD_TEXT,
    LOG_CARD_BG,
    LOG_CARD_TEXT,
    OTHER_CARD_BG,
    OTHER_CARD_TEXT,
    ACTIVE_BUTTON_BG,
    ACTIVE_BUTTON_TEXT,
    INACTIVE_BUTTON_BG,
    INACTIVE_BUTTON_TEXT,
    INPUT_FIELD_BG,
    INPUT_FIELD_TEXT,
    TITLE_COLOR,
    TEXT_COLOR,
}

data class UserSettings(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val preferredLanguage: String = "en",
    val userName: String = "",
    val pdfHeaderTitle: String = "My Checks Inspection Report",
    val pdfIncludeChecklistTitle: Boolean = true,
    val pdfIncludeChecklistDescription: Boolean = true,
    val pdfIncludeDate: Boolean = true,
    val pdfIncludeInspector: Boolean = true,
    val pdfIncludeStatus: Boolean = true,
    val pdfIncludeNotes: Boolean = true,
    val includeTimestamp: Boolean = true,
    val pdfIncludePageNumber: Boolean = true,
    val includeUnansweredQuestions: Boolean = true,
    val pdfIncludeQuestionTitle: Boolean = true,
    val pdfIncludeQuestionDescription: Boolean = false,
    val pdfIncludeAnswerValue: Boolean = true,
    val pdfIncludeAnswerNotes: Boolean = true,
    val pdfIncludeAnswerPicture: Boolean = true,
    val pdfFooterText: String = "",
    val audioFeedback: Boolean = false,
    val pdfTemplateVersion: String = "V1",
    val isLicenseAccepted: Boolean = false,
    val pictureSize: String = "medium",
    val pdfPictureSize: String = "medium",
    val pdfPictureSizeSmall: Int = 100,
    val pdfPictureSizeMedium: Int = 200,
    val pdfPictureSizeLarge: Int = 300,
    val signaturePath: String = "",
    val pdfDefaultLocation: String = "",
    val pdfNotesBold: Boolean = false,
    val pdfTableHeaderPos: String = "",
    val pdfTableHeaderCheckpoint: String = "",
    val pdfTableHeaderResult: String = "",
    // Display & Theme customization (0L = theme default)
    val lightChecklistCardColor: Long = 0L,
    val lightLogCardColor: Long = 0L,
    val lightOtherCardColor: Long = 0L,
    val lightActiveButtonColor: Long = 0L,
    val lightInactiveButtonColor: Long = 0L,
    val darkChecklistCardColor: Long = 0L,
    val darkLogCardColor: Long = 0L,
    val darkOtherCardColor: Long = 0L,
    val darkActiveButtonColor: Long = 0L,
    val darkInactiveButtonColor: Long = 0L,
    // User-defined custom theme colors (0L = automatic / default)
    val customChecklistCardColor: Long = 0L,
    val customChecklistCardTextColor: Long = 0L,
    val customLogCardColor: Long = 0L,
    val customLogCardTextColor: Long = 0L,
    val customOtherCardColor: Long = 0L,
    val customOtherCardTextColor: Long = 0L,
    val customActiveButtonColor: Long = 0L,
    val customActiveButtonTextColor: Long = 0L,
    val customInactiveButtonColor: Long = 0L,
    val customInactiveButtonTextColor: Long = 0L,
    val customInputFieldColor: Long = 0L,
    val customInputFieldTextColor: Long = 0L,
    val customTitleColor: Long = 0L,
    val customTextColor: Long = 0L,
    val titleSizeScale: Float = 1.15f,
    val textSizeScale: Float = 1.15f,
    val titlesBold: Boolean = true,
    val textsBold: Boolean = false,
    // Per-display-mode & per-card-type typography customization
    val lightChecklistTextStyle: CardTextStyleSettings = CardTextStyleSettings(),
    val lightLogTextStyle: CardTextStyleSettings = CardTextStyleSettings(),
    val lightOtherTextStyle: CardTextStyleSettings = CardTextStyleSettings(),
    val darkChecklistTextStyle: CardTextStyleSettings = CardTextStyleSettings(),
    val darkLogTextStyle: CardTextStyleSettings = CardTextStyleSettings(),
    val darkOtherTextStyle: CardTextStyleSettings = CardTextStyleSettings(),
    val customChecklistTextStyle: CardTextStyleSettings = CardTextStyleSettings(),
    val customLogTextStyle: CardTextStyleSettings = CardTextStyleSettings(),
    val customOtherTextStyle: CardTextStyleSettings = CardTextStyleSettings(),
    val exportFolderUri: String = "",
) {
    fun cardTextStyle(mode: DisplayStyleMode, cardType: CardType): CardTextStyleSettings =
        when (mode) {
            DisplayStyleMode.LIGHT -> when (cardType) {
                CardType.CHECKLIST -> lightChecklistTextStyle
                CardType.LOG -> lightLogTextStyle
                CardType.OTHER -> lightOtherTextStyle
            }

            DisplayStyleMode.DARK -> when (cardType) {
                CardType.CHECKLIST -> darkChecklistTextStyle
                CardType.LOG -> darkLogTextStyle
                CardType.OTHER -> darkOtherTextStyle
            }

            DisplayStyleMode.CUSTOM -> when (cardType) {
                CardType.CHECKLIST -> customChecklistTextStyle
                CardType.LOG -> customLogTextStyle
                CardType.OTHER -> customOtherTextStyle
            }
        }

    fun withCardTextStyle(
        mode: DisplayStyleMode,
        cardType: CardType,
        style: CardTextStyleSettings,
    ): UserSettings = when (mode) {
        DisplayStyleMode.LIGHT -> when (cardType) {
            CardType.CHECKLIST -> copy(lightChecklistTextStyle = style)
            CardType.LOG -> copy(lightLogTextStyle = style)
            CardType.OTHER -> copy(lightOtherTextStyle = style)
        }

        DisplayStyleMode.DARK -> when (cardType) {
            CardType.CHECKLIST -> copy(darkChecklistTextStyle = style)
            CardType.LOG -> copy(darkLogTextStyle = style)
            CardType.OTHER -> copy(darkOtherTextStyle = style)
        }

        DisplayStyleMode.CUSTOM -> when (cardType) {
            CardType.CHECKLIST -> copy(customChecklistTextStyle = style)
            CardType.LOG -> copy(customLogTextStyle = style)
            CardType.OTHER -> copy(customOtherTextStyle = style)
        }
    }
}

interface SettingsRepository {
    val userSettings: Flow<UserSettings>
    suspend fun updateThemeMode(themeMode: ThemeMode)
    suspend fun updatePreferredLanguage(language: String)
    suspend fun updateUserName(userName: String)
    suspend fun updatePdfDefaultLocation(location: String)
    suspend fun updatePdfNotesBold(bold: Boolean)
    suspend fun updatePdfTableHeaderPos(text: String)
    suspend fun updatePdfTableHeaderCheckpoint(text: String)
    suspend fun updatePdfTableHeaderResult(text: String)
    suspend fun updatePdfHeaderTitle(title: String)
    suspend fun updatePdfIncludeChecklistTitle(include: Boolean)
    suspend fun updatePdfIncludeChecklistDescription(include: Boolean)
    suspend fun updatePdfIncludeDate(include: Boolean)
    suspend fun updatePdfIncludeInspector(include: Boolean)
    suspend fun updatePdfIncludeStatus(include: Boolean)
    suspend fun updatePdfIncludeNotes(include: Boolean)
    suspend fun updatePdfIncludeTimestamp(include: Boolean)
    suspend fun updatePdfIncludePageNumber(include: Boolean)
    suspend fun updatePdfIncludeUnansweredQuestions(include: Boolean)
    suspend fun updatePdfIncludeQuestionTitle(include: Boolean)
    suspend fun updatePdfIncludeQuestionDescription(include: Boolean)
    suspend fun updatePdfIncludeAnswerValue(include: Boolean)
    suspend fun updatePdfIncludeAnswerNotes(include: Boolean)
    suspend fun updatePdfIncludeAnswerPicture(include: Boolean)
    suspend fun updatePdfFooterText(text: String)
    suspend fun updatePdfTemplateVersion(version: String)
    suspend fun updateAudioFeedback(audioFeedback: Boolean)
    suspend fun acceptLicense()
    suspend fun updatePictureSize(size: String)
    suspend fun updatePdfPictureSize(size: String)
    suspend fun updatePdfPictureSizeSmall(size: Int)
    suspend fun updatePdfPictureSizeMedium(size: Int)
    suspend fun updatePdfPictureSizeLarge(size: Int)
    suspend fun updateSignaturePath(path: String)
    suspend fun updateChecklistCardColor(isDark: Boolean, colorArgb: Long)
    suspend fun updateLogCardColor(isDark: Boolean, colorArgb: Long)
    suspend fun updateOtherCardColor(isDark: Boolean, colorArgb: Long)
    suspend fun updateActiveButtonColor(isDark: Boolean, colorArgb: Long)
    suspend fun updateInactiveButtonColor(isDark: Boolean, colorArgb: Long)
    suspend fun updateCustomColor(slot: CustomColorSlot, colorArgb: Long)
    suspend fun updateTitleSizeScale(scale: Float)
    suspend fun updateTextSizeScale(scale: Float)
    suspend fun updateTitlesBold(bold: Boolean)
    suspend fun updateTextsBold(bold: Boolean)
    suspend fun updateCardTextStyle(
        mode: DisplayStyleMode,
        cardType: CardType,
        style: CardTextStyleSettings,
    )
    suspend fun resetDisplaySettings()
    suspend fun updateExportFolderUri(uri: String)
    suspend fun importSettings(settings: UserSettings)
}
