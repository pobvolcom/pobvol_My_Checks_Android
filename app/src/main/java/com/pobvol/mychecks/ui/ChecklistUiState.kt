/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui

import com.pobvol.mychecks.data.local.CategoryEntity
import com.pobvol.mychecks.data.local.ChecklistAnswerEntity
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.data.local.ChecklistSubmissionEntity
import com.pobvol.mychecks.data.local.DeviceEntity
import com.pobvol.mychecks.data.local.LanguageEntity
import com.pobvol.mychecks.data.local.TextBlockEntity
import com.pobvol.mychecks.data.repository.UserSettings
import com.pobvol.mychecks.util.CsvSubmissionImporter
import com.pobvol.mychecks.util.SubmissionSortSpec

data class ChecklistUiState(
    val checklists: List<ChecklistEntity> = emptyList(),
    val allChecklists: List<ChecklistEntity> = emptyList(),
    val searchQuery: String = "",
    val checklistSearchQuery: String = "",
    val submissionSearchQuery: String = "",
    val selectedCategory: String? = null,
    val isAddEditDialogVisible: Boolean = false,
    val checklistToEdit: ChecklistEntity? = null,
    val checklistToDelete: ChecklistEntity? = null,
    val checklistToCopy: ChecklistEntity? = null,
    val selectedChecklistForQuestions: ChecklistEntity? = null,
    val questionsForSelectedChecklist: List<ChecklistQuestionEntity> = emptyList(),
    val allQuestions: List<ChecklistQuestionEntity> = emptyList(),
    val isAddEditQuestionDialogVisible: Boolean = false,
    val questionToEdit: ChecklistQuestionEntity? = null,
    val questionToDelete: ChecklistQuestionEntity? = null,
    val userMessage: String? = null,
    val userSettings: UserSettings = UserSettings(),
    val availableLanguages: List<LanguageEntity> = emptyList(),
    val availableDevices: List<DeviceEntity> = emptyList(),
    val isSettingsMenuVisible: Boolean = false,
    val isInspectorPromptDialogVisible: Boolean = false,
    val isDisplaySettingsVisible: Boolean = false,
    val isManageDatabaseDialogVisible: Boolean = false,
    val isPdfSettingsVisible: Boolean = false,
    val isHelpVisible: Boolean = false,
    val isChecklistHelpVisible: Boolean = false,
    val isLicenseScreenVisible: Boolean = false,
    val categories: List<CategoryEntity> = emptyList(),
    val selectedChecklistToAnswer: ChecklistEntity? = null,
    val submissions: List<ChecklistSubmissionEntity> = emptyList(),
    val totalMatchingSubmissionsCount: Int = 0,
    val submissionLimit: Int = 30,
    val allSubmissions: List<ChecklistSubmissionEntity> = emptyList(),
    val languageSubmissions: List<ChecklistSubmissionEntity> = emptyList(),
    val answers: List<ChecklistAnswerEntity> = emptyList(),
    val isSubmissionsOverviewVisible: Boolean = false,
    val selectedSubmissionToEdit: ChecklistSubmissionEntity? = null,
    val submissionToDelete: ChecklistSubmissionEntity? = null,
    val isChecklistListVisible: Boolean = false,
    val selectedSubmissionStatus: String? = null,
    val selectedSubmissionMonth: String? = null,
    val activeSubmissionSort: SubmissionSortSpec = SubmissionSortSpec(),
    val defaultSubmissionSort: SubmissionSortSpec = SubmissionSortSpec(),
    val isSubmissionSortOverridden: Boolean = false,
    val scannedNfcTag: String? = null,
    val selectedChecklistForSubmissions: ChecklistEntity? = null,
    val selectedChecklistForChart: ChecklistEntity? = null,
    val textBlocks: List<TextBlockEntity> = emptyList(),
    val isTextBlocksVisible: Boolean = false,
    val isAddEditTextBlockDialogVisible: Boolean = false,
    val textBlockToEdit: TextBlockEntity? = null,
    val textBlockToDelete: TextBlockEntity? = null,
    val deepLinkPrefilledAnswers: Map<String, AnswerInput> = emptyMap(),
    val deepLinkPrefilledInspector: String = "",
    val deepLinkPrefilledLocation: String = "",
    val deepLinkPrefilledNotes: String = "",
    val deepLinkPrefilledDate: String = "",
)

data class AnswerInput(
    val value: String = "",
    val notes: String? = null,
    val imageUri: String? = null,
    val imagePath: String? = null,
    val pictureSize: String = "medium",
    val documentUri: String? = null,
    val documentPath: String? = null,
)

data class CsvImportDialogState(
    val isRunning: Boolean = false,
    val progress: CsvSubmissionImporter.ImportProgress? = null,
    val summary: CsvSubmissionImporter.ImportSummary? = null,
    val fatalError: String? = null,
)

