/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.data.repository

import kotlinx.coroutines.flow.Flow

enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK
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
)

interface SettingsRepository {
    val userSettings: Flow<UserSettings>
    suspend fun updateThemeMode(themeMode: ThemeMode)
    suspend fun updatePreferredLanguage(language: String)
    suspend fun updateUserName(userName: String)
    suspend fun updatePdfDefaultLocation(location: String)
    suspend fun updatePdfNotesBold(bold: Boolean)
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
}
