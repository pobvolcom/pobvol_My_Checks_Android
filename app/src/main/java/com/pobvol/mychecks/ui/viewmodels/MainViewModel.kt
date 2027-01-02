/*
 *  Copyright © Volker Pobloth, pobvol Software Services. Developed with Google Android Studio and Gemini
 */

package com.pobvol.mychecks.ui.viewmodels

import android.app.Application
import android.content.Context
import android.net.Uri
import androidx.core.net.toUri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.pobvol.mychecks.data.local.AppDatabase
import com.pobvol.mychecks.data.local.ChecklistAnswerEntity
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.data.local.ChecklistSubmissionEntity
import com.pobvol.mychecks.data.local.TextBlockEntity
import com.pobvol.mychecks.data.repository.CategoryRepository
import com.pobvol.mychecks.data.repository.ChecklistAnswerRepository
import com.pobvol.mychecks.data.repository.ChecklistQuestionRepository
import com.pobvol.mychecks.data.repository.ChecklistRepository
import com.pobvol.mychecks.data.repository.ChecklistSubmissionRepository
import com.pobvol.mychecks.data.repository.DeviceRepository
import com.pobvol.mychecks.data.repository.LanguageRepository
import com.pobvol.mychecks.data.repository.SettingsRepository
import com.pobvol.mychecks.data.repository.TextBlockRepository
import com.pobvol.mychecks.ui.AnswerInput
import com.pobvol.mychecks.ui.ChecklistUiState
import com.pobvol.mychecks.ui.CsvImportDialogState
import com.pobvol.mychecks.util.AppLogManager
import com.pobvol.mychecks.util.CsvSubmissionImporter
import com.pobvol.mychecks.util.DateUtil
import com.pobvol.mychecks.util.OverviewSummaryUtil
import com.pobvol.mychecks.util.PdfExporter
import com.pobvol.mychecks.util.SqlExporter
import com.pobvol.mychecks.util.SubmissionSortDirection
import com.pobvol.mychecks.util.SubmissionSortSpec
import com.pobvol.mychecks.util.SubmissionSortUtil
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainViewModel(
    private val repository: ChecklistRepository,
    private val questionRepository: ChecklistQuestionRepository,
    private val deviceRepository: DeviceRepository,
    private val languageRepository: LanguageRepository,
    private val settingsRepository: SettingsRepository,
    private val categoryRepository: CategoryRepository,
    private val submissionRepository: ChecklistSubmissionRepository,
    private val answerRepository: ChecklistAnswerRepository,
    private val textBlockRepository: TextBlockRepository,
    application: Application,
) : AndroidViewModel(application) {

    private val context: Context
        get() = getApplication<Application>()

    private val _checklistSearchQuery = MutableStateFlow("")
    private val _submissionSearchQuery = MutableStateFlow("")
    private val _selectedCategory = MutableStateFlow<String?>(null)
    private val _userMessage = MutableStateFlow<String?>(null)

    private val _isAddEditChecklistDialogVisible = MutableStateFlow(false)
    private val _checklistToEdit = MutableStateFlow<ChecklistEntity?>(null)
    private val _checklistToDelete = MutableStateFlow<ChecklistEntity?>(null)
    private val _checklistToCopy = MutableStateFlow<ChecklistEntity?>(null)

    private val _selectedChecklistForQuestions = MutableStateFlow<ChecklistEntity?>(null)
    private val _selectedChecklistToAnswer = MutableStateFlow<ChecklistEntity?>(null)
    private val _selectedChecklistForChart = MutableStateFlow<ChecklistEntity?>(null)
    private val _selectedSubmissionToEdit = MutableStateFlow<ChecklistSubmissionEntity?>(null)

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    private val _activeChecklistId = combine(
        _selectedChecklistForQuestions,
        _selectedChecklistToAnswer,
        _selectedSubmissionToEdit,
        _selectedChecklistForChart,
    ) { qChecklist, fillChecklist, editSubmission, chartChecklist ->
        qChecklist?.id ?: fillChecklist?.id ?: editSubmission?.checklistid ?: chartChecklist?.id
    }

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    private val _questions = _activeChecklistId.flatMapLatest { checklistId ->
        if (checklistId.isNullOrBlank()) flowOf(emptyList())
        else questionRepository.getChecklistQuestionsByChecklistId(checklistId)
    }

    private val _isAddEditQuestionDialogVisible = MutableStateFlow(false)
    private val _questionToEdit = MutableStateFlow<ChecklistQuestionEntity?>(null)
    private val _questionToDelete = MutableStateFlow<ChecklistQuestionEntity?>(null)

    private val _selectedChecklistForSubmissions = MutableStateFlow<ChecklistEntity?>(null)
    private val _selectedSubmissionStatus = MutableStateFlow<String?>(null)
    private val _selectedSubmissionMonth = MutableStateFlow<String?>(null)
    private val _submissionSortOverride = MutableStateFlow<SubmissionSortSpec?>(null)

    private val _isSettingsMenuVisible = MutableStateFlow(false)
    private val _isInspectorPromptDialogVisible = MutableStateFlow(false)
    private val _isDisplaySettingsVisible = MutableStateFlow(false)
    private val _isPdfSettingsVisible = MutableStateFlow(false)
    private val _isSubmissionsOverviewVisible = MutableStateFlow(false)
    private val _isChecklistListVisible = MutableStateFlow(false)
    private val _isTextBlocksVisible = MutableStateFlow(false)
    private val _isHelpVisible = MutableStateFlow(false)
    private val _isChecklistHelpVisible = MutableStateFlow(false)
    private val _isLicenseScreenVisible = MutableStateFlow(false)
    private val _isManageDatabaseDialogVisible = MutableStateFlow(false)

    private val _submissionToDelete = MutableStateFlow<ChecklistSubmissionEntity?>(null)
    private val _submissionLimit = MutableStateFlow(30)
    private val _scannedNfcTag = MutableStateFlow<String?>(null)

    private val _isAddEditTextBlockDialogVisible = MutableStateFlow(false)
    private val _textBlockToEdit = MutableStateFlow<TextBlockEntity?>(null)
    private val _textBlockToDelete = MutableStateFlow<TextBlockEntity?>(null)
    private val isSavingSubmission = java.util.concurrent.atomic.AtomicBoolean(false)
    private val isImportingCsv = java.util.concurrent.atomic.AtomicBoolean(false)
    private val _csvImportDialogState = MutableStateFlow<CsvImportDialogState?>(null)
    val csvImportDialogState: StateFlow<CsvImportDialogState?> = _csvImportDialogState.asStateFlow()

    private val _deepLinkPrefilledAnswers = MutableStateFlow<Map<String, AnswerInput>>(emptyMap())
    private val _deepLinkPrefilledInspector = MutableStateFlow("")
    private val _deepLinkPrefilledLocation = MutableStateFlow("")
    private val _deepLinkPrefilledNotes = MutableStateFlow("")
    private val _deepLinkPrefilledDate = MutableStateFlow("")

    init {
        viewModelScope.launch {
            val settings = settingsRepository.userSettings.first()
            if (settings.userName.isBlank()) {
                _isInspectorPromptDialogVisible.value = true
            }
        }
    }

    val uiState: StateFlow<ChecklistUiState> = combine(
        repository.getAllChecklists(),
        _checklistSearchQuery,
        _submissionSearchQuery,
        _selectedCategory,
        settingsRepository.userSettings,
        submissionRepository.getAllChecklistSubmissions(),
        answerRepository.getAllChecklistAnswers(),
        categoryRepository.getAllCategories(),
        textBlockRepository.getAllTextBlocks(),
        languageRepository.getAllLanguages(),
        deviceRepository.getDeviceId(),
        _isChecklistListVisible,
        _isSubmissionsOverviewVisible,
        _isTextBlocksVisible,
        _isHelpVisible,
        _isChecklistHelpVisible,
        _isLicenseScreenVisible,
        _isManageDatabaseDialogVisible,
        _selectedChecklistForQuestions,
        _selectedChecklistToAnswer,
        _selectedChecklistForChart,
        _selectedChecklistForSubmissions,
        _selectedSubmissionToEdit,
        _submissionToDelete,
        _isSettingsMenuVisible,
        _isPdfSettingsVisible,
        _isAddEditChecklistDialogVisible,
        _checklistToEdit,
        _checklistToDelete,
        _checklistToCopy,
        _questions,
        _isAddEditQuestionDialogVisible,
        _questionToEdit,
        _questionToDelete,
        _selectedSubmissionStatus,
        _submissionLimit,
        _userMessage,
        _isAddEditTextBlockDialogVisible,
        _textBlockToEdit,
        _textBlockToDelete,
        _scannedNfcTag,
        questionRepository.getAllChecklistQuestions(),
        _deepLinkPrefilledAnswers,
        _deepLinkPrefilledInspector,
        _deepLinkPrefilledLocation,
        _deepLinkPrefilledNotes,
        _deepLinkPrefilledDate,
        _selectedSubmissionMonth,
        _submissionSortOverride,
        _isDisplaySettingsVisible,
        _isInspectorPromptDialogVisible,
    ) { flows ->
        @Suppress("UNCHECKED_CAST")
        val checklists = flows[0] as List<ChecklistEntity>
        val checklistQuery = flows[1] as String
        val submissionQuery = flows[2] as String
        val category = flows[3] as String?
        val userSettings = flows[4] as com.pobvol.mychecks.data.repository.UserSettings

        @Suppress("UNCHECKED_CAST")
        val rawSubmissions = flows[5] as List<ChecklistSubmissionEntity>

        @Suppress("UNCHECKED_CAST")
        val answers = flows[6] as List<ChecklistAnswerEntity>

        @Suppress("UNCHECKED_CAST")
        val categories = flows[7] as List<com.pobvol.mychecks.data.local.CategoryEntity>

        @Suppress("UNCHECKED_CAST")
        val textBlocks = flows[8] as List<TextBlockEntity>

        @Suppress("UNCHECKED_CAST")
        val languages = flows[9] as List<com.pobvol.mychecks.data.local.LanguageEntity>

        @Suppress("UNCHECKED_CAST")
        val devices = flows[10] as List<com.pobvol.mychecks.data.local.DeviceEntity>

        val isChecklistListVisible = flows[11] as Boolean
        val isSubmissionsOverviewVisible = flows[12] as Boolean
        val isTextBlocksVisible = flows[13] as Boolean
        val isHelpVisible = flows[14] as Boolean
        val isChecklistHelpVisible = flows[15] as Boolean
        val isLicenseScreenVisible = flows[16] as Boolean
        val isManageDbVisible = flows[17] as Boolean
        val selectedChecklistForQuestions = flows[18] as ChecklistEntity?
        val selectedChecklistToAnswer = flows[19] as ChecklistEntity?
        val selectedChecklistForChart = flows[20] as ChecklistEntity?
        val selectedChecklistSub = flows[21] as ChecklistEntity?
        val selectedSubmissionToEdit = flows[22] as ChecklistSubmissionEntity?
        val submissionToDelete = flows[23] as ChecklistSubmissionEntity?
        val isSettingsMenuVisible = flows[24] as Boolean
        val isPdfSettingsVisible = flows[25] as Boolean
        val isAddEditChecklistDialogVisible = flows[26] as Boolean
        val checklistToEdit = flows[27] as ChecklistEntity?
        val checklistToDelete = flows[28] as ChecklistEntity?
        val checklistToCopy = flows[29] as ChecklistEntity?

        @Suppress("UNCHECKED_CAST")
        val questions = flows[30] as List<ChecklistQuestionEntity>
        val isAddEditQuestionDialogVisible = flows[31] as Boolean
        val questionToEdit = flows[32] as ChecklistQuestionEntity?
        val questionToDelete = flows[33] as ChecklistQuestionEntity?
        val selectedStatus = flows[34] as String?
        val limit = flows[35] as Int
        val userMessage = flows[36] as String?
        val isAddEditTextBlockDialogVisible = flows[37] as Boolean
        val textBlockToEdit = flows[38] as TextBlockEntity?
        val textBlockToDelete = flows[39] as TextBlockEntity?
        val scannedNfcTag = flows[40] as String?

        @Suppress("UNCHECKED_CAST")
        val allQuestionsList = flows[41] as List<ChecklistQuestionEntity>

        @Suppress("UNCHECKED_CAST")
        val deepLinkPrefilledAnswers = flows[42] as Map<String, AnswerInput>
        val deepLinkPrefilledInspector = flows[43] as String
        val deepLinkPrefilledLocation = flows[44] as String
        val deepLinkPrefilledNotes = flows[45] as String
        val deepLinkPrefilledDate = flows[46] as String
        val selectedMonth = flows[47] as String?
        val submissionSortOverride = flows[48] as SubmissionSortSpec?
        val isDisplaySettingsVisible = flows[49] as Boolean
        val isInspectorPromptDialogVisible = flows[50] as Boolean

        val targetLangCode = normalizeLanguage(userSettings.preferredLanguage)
        val effectiveChecklists =
            checklists.filter { normalizeLanguage(it.language) == targetLangCode }
        val effectiveCategories = categories
            .filter { normalizeLanguage(it.language) == targetLangCode }
            .sortedBy { it.title.ifBlank { it.category }.lowercase() }
        val languageChecklistIds = effectiveChecklists.map { it.id }.toSet()

        val selectedCatCanonical = AppDatabase.canonicalStandardCategoryKey(category)
        val filteredChecklists = effectiveChecklists.filter { checklist ->
            val resolvedCategoryTitle = AppDatabase.resolveCategoryDisplayTitle(
                checklist.category,
                effectiveCategories
            )
            val checklistCatCanonical = AppDatabase.canonicalStandardCategoryKey(
                checklist.category
            )

            val matchesQuery = checklistQuery.isBlank() ||
                    checklist.title.contains(checklistQuery, ignoreCase = true) ||
                    checklist.description.contains(checklistQuery, ignoreCase = true) ||
                    checklist.category.contains(checklistQuery, ignoreCase = true) ||
                    resolvedCategoryTitle.contains(checklistQuery, ignoreCase = true)

            val matchesCategory = category == null ||
                    checklist.category.equals(category, ignoreCase = true) ||
                    resolvedCategoryTitle.equals(category, ignoreCase = true) ||
                    effectiveCategories.any { cat ->
                        val isSelected = cat.title.equals(category, ignoreCase = true) ||
                                cat.category.equals(category, ignoreCase = true) ||
                                (selectedCatCanonical != null && cat.category.equals(
                                    selectedCatCanonical,
                                    ignoreCase = true
                                ))
                        val matchesRow = checklist.category.equals(cat.category, ignoreCase = true) ||
                                checklist.category.equals(cat.title, ignoreCase = true) ||
                                (checklistCatCanonical != null && cat.category.equals(
                                    checklistCatCanonical,
                                    ignoreCase = true
                                ))
                        isSelected && matchesRow
                    }

            matchesQuery && matchesCategory
        }

        val checklistMap = checklists.associateBy { it.id }
        val parsedDateBySubId = HashMap<String, Long>(rawSubmissions.size)
        for (sub in rawSubmissions) {
            parsedDateBySubId[sub.id] =
                parseSubmissionDate(sub.date, userSettings.preferredLanguage)
        }
        val sortedSubmissions = rawSubmissions.sortedWith(
            compareByDescending<ChecklistSubmissionEntity> { parsedDateBySubId[it.id] ?: 0L }
                .thenByDescending { it.timestamp }
        )

        val languageSubmissions = sortedSubmissions.filter {
            it.checklistid in languageChecklistIds
        }

        val overviewQuestionsByChecklist: Map<String, List<ChecklistQuestionEntity>>
        val answersBySubmissionAndQuestion: Map<String, Map<String, ChecklistAnswerEntity>>
        if (submissionQuery.isNotBlank()) {
            overviewQuestionsByChecklist = allQuestionsList
                .filter {
                    !it.displayInOverview.equals("NO", ignoreCase = true) &&
                            !it.displayInOverview.equals("false", ignoreCase = true) &&
                            !it.displayInOverview.equals("0", ignoreCase = true)
                }
                .groupBy { it.checklistid }
            answersBySubmissionAndQuestion = answers
                .groupBy { it.submissionid }
                .mapValues { (_, list) -> list.associateBy { it.questionid } }
        } else {
            overviewQuestionsByChecklist = emptyMap()
            answersBySubmissionAndQuestion = emptyMap()
        }

        val filteredSubmissions = sortedSubmissions.filter { submission ->
            val matchesChecklist = if (selectedChecklistSub != null) {
                submission.checklistid == selectedChecklistSub.id
            } else {
                submission.checklistid in languageChecklistIds
            }

            if (!matchesChecklist) return@filter false

            val matchesStatus =
                selectedStatus == null || selectedStatus.equals("All", ignoreCase = true) ||
                        submission.status.equals(selectedStatus, ignoreCase = true)
            if (!matchesStatus) return@filter false

            val matchesMonth = selectedMonth == null ||
                    DateUtil.toIsoDate(submission.date, userSettings.preferredLanguage)
                        .startsWith("$selectedMonth-")
            if (!matchesMonth) return@filter false

            if (submissionQuery.isBlank()) return@filter true

            val matchesBasicSearch =
                submission.inspector?.contains(submissionQuery, ignoreCase = true) == true ||
                        submission.notes?.contains(submissionQuery, ignoreCase = true) == true ||
                        submission.date.contains(submissionQuery, ignoreCase = true) ||
                        (checklistMap[submission.checklistid]?.title?.contains(
                            submissionQuery,
                            ignoreCase = true
                        ) == true)

            if (matchesBasicSearch) return@filter true

            val overviewQs = overviewQuestionsByChecklist[submission.checklistid].orEmpty()
            val subAnswers = answersBySubmissionAndQuestion[submission.id].orEmpty()
            overviewQs.any { q ->
                val ans = subAnswers[q.id]
                val rawVal = ans?.value ?: ""
                if (rawVal.isNotBlank()) {
                    val formattedVal = when (q.type.lowercase()) {
                        "checkbox" -> if (rawVal.equals(
                                "true",
                                ignoreCase = true
                            ) || rawVal.equals("yes", ignoreCase = true) || rawVal.equals(
                                "ja",
                                ignoreCase = true
                            )
                        ) "✓" else rawVal

                        "date" -> DateUtil.formatDateForDisplay(
                            rawVal,
                            userSettings.preferredLanguage
                        )

                        "date_time", "datetime" -> DateUtil.formatDateTimeForDisplay(
                            rawVal,
                            userSettings.preferredLanguage
                        )

                        "number" -> DateUtil.formatNumberForPdf(
                            rawVal,
                            userSettings.preferredLanguage
                        )

                        else -> rawVal
                    }
                    val titleMatches = OverviewSummaryUtil.includesTitleInOverview(
                        q.displayInOverview
                    ) && q.title.contains(submissionQuery, ignoreCase = true)
                    titleMatches || rawVal.contains(
                        submissionQuery,
                        ignoreCase = true
                    ) || formattedVal.contains(submissionQuery, ignoreCase = true)
                } else false
            }
        }

        val defaultSubmissionSort = SubmissionSortUtil.resolveDefaultSortForChecklist(
            allQuestions = allQuestionsList,
            checklistId = selectedChecklistSub?.id,
        )
        val validOverride = submissionSortOverride?.takeIf { spec ->
            spec.questionId == null || allQuestionsList.any { q ->
                q.id == spec.questionId &&
                        !q.type.equals("header", ignoreCase = true) &&
                        (selectedChecklistSub == null || q.checklistid == selectedChecklistSub.id)
            }
        }
        val activeSubmissionSort = validOverride ?: defaultSubmissionSort
        val isSubmissionSortOverridden =
            validOverride != null && validOverride != defaultSubmissionSort

        val questionsById = allQuestionsList.associateBy { it.id }
        val sortedFilteredSubmissions = SubmissionSortUtil.sortSubmissions(
            submissions = filteredSubmissions,
            answers = answers,
            questionsById = questionsById,
            sortSpec = activeSubmissionSort,
            preferredLang = userSettings.preferredLanguage,
        )

        val effectiveTextBlocks = textBlocks.filter {
            normalizeLanguage(it.language) == targetLangCode
        }.sortedBy { it.sortno }

        ChecklistUiState(
            checklists = filteredChecklists,
            allChecklists = checklists,
            checklistSearchQuery = checklistQuery,
            submissionSearchQuery = submissionQuery,
            selectedCategory = category,
            isAddEditDialogVisible = isAddEditChecklistDialogVisible,
            checklistToEdit = checklistToEdit,
            checklistToDelete = checklistToDelete,
            checklistToCopy = checklistToCopy,
            selectedChecklistForQuestions = selectedChecklistForQuestions,
            questionsForSelectedChecklist = questions,
            isAddEditQuestionDialogVisible = isAddEditQuestionDialogVisible,
            questionToEdit = questionToEdit,
            questionToDelete = questionToDelete,
            allQuestions = allQuestionsList,
            userMessage = userMessage,
            userSettings = userSettings,
            categories = effectiveCategories,
            selectedChecklistToAnswer = selectedChecklistToAnswer,
            submissions = sortedFilteredSubmissions.take(limit),
            totalMatchingSubmissionsCount = sortedFilteredSubmissions.size,
            submissionLimit = limit,
            allSubmissions = sortedSubmissions,
            languageSubmissions = languageSubmissions,
            answers = answers,
            isSubmissionsOverviewVisible = isSubmissionsOverviewVisible,
            selectedSubmissionToEdit = selectedSubmissionToEdit,
            submissionToDelete = submissionToDelete,
            isChecklistListVisible = isChecklistListVisible,
            selectedSubmissionStatus = selectedStatus,
            selectedSubmissionMonth = selectedMonth,
            activeSubmissionSort = activeSubmissionSort,
            defaultSubmissionSort = defaultSubmissionSort,
            isSubmissionSortOverridden = isSubmissionSortOverridden,
            scannedNfcTag = scannedNfcTag,
            selectedChecklistForSubmissions = selectedChecklistSub,
            selectedChecklistForChart = selectedChecklistForChart,
            textBlocks = effectiveTextBlocks,
            isTextBlocksVisible = isTextBlocksVisible,
            isAddEditTextBlockDialogVisible = isAddEditTextBlockDialogVisible,
            textBlockToEdit = textBlockToEdit,
            textBlockToDelete = textBlockToDelete,
            isHelpVisible = isHelpVisible,
            isChecklistHelpVisible = isChecklistHelpVisible,
            isLicenseScreenVisible = isLicenseScreenVisible,
            isManageDatabaseDialogVisible = isManageDbVisible,
            isSettingsMenuVisible = isSettingsMenuVisible,
            isInspectorPromptDialogVisible = isInspectorPromptDialogVisible,
            isDisplaySettingsVisible = isDisplaySettingsVisible,
            isPdfSettingsVisible = isPdfSettingsVisible,
            deepLinkPrefilledAnswers = deepLinkPrefilledAnswers,
            deepLinkPrefilledInspector = deepLinkPrefilledInspector,
            deepLinkPrefilledLocation = deepLinkPrefilledLocation,
            deepLinkPrefilledNotes = deepLinkPrefilledNotes,
            deepLinkPrefilledDate = deepLinkPrefilledDate,
        )
    }.flowOn(Dispatchers.Default).stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ChecklistUiState()
    )

    private fun normalizeLanguage(lang: String): String {
        val trimmed = lang.trim()
        return when {
            trimmed.startsWith("de", ignoreCase = true) -> "de"
            trimmed.startsWith("en", ignoreCase = true) -> "en"
            trimmed.startsWith("es", ignoreCase = true) -> "es"
            trimmed.startsWith("fr", ignoreCase = true) -> "fr"
            else -> trimmed
        }
    }

    private fun parseSubmissionDate(dateStr: String, preferredLang: String = "de"): Long {
        val iso = DateUtil.toIsoDate(dateStr, preferredLang)
        try {
            val parts = iso.split("-")
            if (parts.size >= 3) {
                val year = parts[0].toLongOrNull() ?: 0L
                val month = parts[1].toLongOrNull() ?: 0L
                val day = parts[2].toLongOrNull() ?: 0L
                return year * 10000L + month * 100L + day
            }
        } catch (_: Exception) {
        }
        return 0L
    }

    fun userMessageShown() {
        _userMessage.value = null
    }

    fun onChecklistSearchQueryChange(q: String) {
        _checklistSearchQuery.value = q
    }

    fun onSubmissionSearchQueryChange(q: String) {
        _submissionSearchQuery.value = q
    }

    fun onCategoryFilterChange(c: String?) {
        _selectedCategory.value = c
    }

    fun onSubmissionStatusFilterChange(s: String?) {
        _selectedSubmissionStatus.value = s
    }

    fun openAddDialog() {
        _checklistToEdit.value = null; _isAddEditChecklistDialogVisible.value = true
    }

    fun openEditDialog(c: ChecklistEntity) {
        _checklistToEdit.value = c; _isAddEditChecklistDialogVisible.value = true
    }

    fun dismissAddEditDialog() {
        _isAddEditChecklistDialogVisible.value = false; _checklistToEdit.value = null
    }

    fun requestDeleteConfirmation(c: ChecklistEntity) {
        _checklistToDelete.value = c
    }

    fun dismissDeleteConfirmation() {
        _checklistToDelete.value = null
    }

    fun openCopyChecklistDialog(c: ChecklistEntity) {
        _checklistToCopy.value = c
    }

    fun dismissCopyChecklistDialog() {
        _checklistToCopy.value = null
    }

    fun openChecklistsScreen() {
        _isChecklistListVisible.value = true
    }

    fun closeChecklistsScreen() {
        _isChecklistListVisible.value = false
    }

    fun openSubmissionsOverview() {
        openSubmissionsOverviewWithStatus(null)
    }

    fun openSubmissionsOverviewWithStatus(status: String?) {
        _selectedChecklistForSubmissions.value = null
        _submissionSearchQuery.value = ""
        _selectedSubmissionStatus.value = status
        _selectedSubmissionMonth.value = null
        _submissionSortOverride.value = null
        _isSubmissionsOverviewVisible.value = true
    }

    fun openSubmissionsOverviewForMonth(yearMonth: String) {
        _selectedChecklistForSubmissions.value = null
        _submissionSearchQuery.value = ""
        _selectedSubmissionStatus.value = null
        _selectedSubmissionMonth.value = yearMonth
        _submissionSortOverride.value = null
        _isSubmissionsOverviewVisible.value = true
    }

    fun closeSubmissionsOverview() {
        _isSubmissionsOverviewVisible.value = false
        _selectedChecklistForSubmissions.value = null
        _selectedSubmissionStatus.value = null
        _selectedSubmissionMonth.value = null
        _submissionSortOverride.value = null
    }

    fun clearChecklistSubmissionsFilter() {
        _selectedChecklistForSubmissions.value = null
        _submissionSortOverride.value = null
    }

    fun clearMonthSubmissionsFilter() {
        _selectedSubmissionMonth.value = null
    }

    fun openSubmissionsForChecklist(c: ChecklistEntity) {
        _selectedChecklistForSubmissions.value = c
        _selectedSubmissionMonth.value = null
        _submissionSortOverride.value = null
        _isSubmissionsOverviewVisible.value = true
    }

    fun onSubmissionSortChange(questionId: String?, direction: SubmissionSortDirection) {
        _submissionSortOverride.value = SubmissionSortSpec(questionId, direction)
    }

    fun onToggleSubmissionSortDirection() {
        val current = uiState.value.activeSubmissionSort
        _submissionSortOverride.value = current.copy(direction = current.direction.toggle())
    }

    fun resetSubmissionSortToDefault() {
        _submissionSortOverride.value = null
    }

    fun openChartForChecklist(c: ChecklistEntity) {
        _selectedChecklistForChart.value = c
    }

    fun closeChartScreen() {
        _selectedChecklistForChart.value = null
    }

    fun openHelpScreen() {
        _isHelpVisible.value = true
    }

    fun closeHelpScreen() {
        _isHelpVisible.value = false
    }

    fun openLicenseScreen() {
        _isLicenseScreenVisible.value = true
    }

    fun closeLicenseScreen() {
        _isLicenseScreenVisible.value = false
    }

    fun openTextBlocksScreen() {
        _isTextBlocksVisible.value = true
    }

    fun closeTextBlocksScreen() {
        _isTextBlocksVisible.value = false
    }

    fun openManageDatabaseDialog() {
        _isManageDatabaseDialogVisible.value = true
    }

    fun closeManageDatabaseDialog() {
        _isManageDatabaseDialogVisible.value = false
    }

    fun openQuestionsForChecklist(c: ChecklistEntity) {
        _selectedChecklistForQuestions.value = c
    }

    fun closeQuestionsScreen() {
        _selectedChecklistForQuestions.value = null
    }

    fun openAddQuestionDialog() {
        _questionToEdit.value = null; _isAddEditQuestionDialogVisible.value = true
    }

    fun openEditQuestionDialog(q: ChecklistQuestionEntity) {
        _questionToEdit.value = q; _isAddEditQuestionDialogVisible.value = true
    }

    fun dismissAddEditQuestionDialog() {
        _isAddEditQuestionDialogVisible.value = false; _questionToEdit.value = null
    }

    fun requestDeleteQuestionConfirmation(q: ChecklistQuestionEntity) {
        _questionToDelete.value = q
    }

    fun dismissDeleteQuestionConfirmation() {
        _questionToDelete.value = null
    }

    fun openFillChecklist(c: ChecklistEntity) {
        _selectedChecklistToAnswer.value = c
    }

    fun closeFillChecklist() {
        _selectedChecklistToAnswer.value = null
    }

    fun openEditSubmission(s: ChecklistSubmissionEntity) {
        _selectedSubmissionToEdit.value = s
    }

    fun closeEditSubmission() {
        _selectedSubmissionToEdit.value = null
    }

    fun requestDeleteSubmission(s: ChecklistSubmissionEntity) {
        _submissionToDelete.value = s
    }

    fun dismissDeleteSubmission() {
        _submissionToDelete.value = null
    }

    fun loadMoreSubmissions() {
        _submissionLimit.value += 30
    }

    fun clearNfcTag() {
        _scannedNfcTag.value = null
    }

    fun onNfcTagScanned(tag: String) {
        _scannedNfcTag.value = tag
    }

    fun acceptLicense() {
        viewModelScope.launch { settingsRepository.acceptLicense() }
    }

    fun updatePreferredLanguage(lang: String) {
        _selectedCategory.value = null
        viewModelScope.launch { settingsRepository.updatePreferredLanguage(lang) }
    }

    fun updateThemeMode(theme: com.pobvol.mychecks.data.repository.ThemeMode) {
        viewModelScope.launch { settingsRepository.updateThemeMode(theme) }
    }

    fun updateUserName(name: String) {
        viewModelScope.launch { settingsRepository.updateUserName(name) }
    }

    fun updateAudioFeedback(audio: Boolean) {
        viewModelScope.launch { settingsRepository.updateAudioFeedback(audio) }
    }

    fun addCategory(cat: String) {
        if (cat.isBlank()) return
        viewModelScope.launch(Dispatchers.IO) {
            val t = cat.trim()
            val lang = AppDatabase.normalizeCategoryLanguage(
                settingsRepository.userSettings.first().preferredLanguage
            )
            categoryRepository.insertCategory(
                com.pobvol.mychecks.data.local.CategoryEntity(
                    category = t,
                    title = t,
                    language = lang,
                )
            )
        }
    }

    fun deleteCategory(cat: com.pobvol.mychecks.data.local.CategoryEntity) {
        viewModelScope.launch(Dispatchers.IO) { categoryRepository.deleteCategory(cat) }
    }

    fun openSettingsMenu() {
        _isSettingsMenuVisible.value = true
    }

    fun closeSettingsMenu() {
        _isSettingsMenuVisible.value = false
    }

    fun dismissInspectorPromptDialog() {
        _isInspectorPromptDialogVisible.value = false
    }

    fun openDisplaySettings() {
        _isDisplaySettingsVisible.value = true
    }

    fun closeDisplaySettings() {
        _isDisplaySettingsVisible.value = false
    }

    fun updateChecklistCardColor(isDark: Boolean, colorArgb: Long) {
        viewModelScope.launch { settingsRepository.updateChecklistCardColor(isDark, colorArgb) }
    }

    fun updateLogCardColor(isDark: Boolean, colorArgb: Long) {
        viewModelScope.launch { settingsRepository.updateLogCardColor(isDark, colorArgb) }
    }

    fun updateOtherCardColor(isDark: Boolean, colorArgb: Long) {
        viewModelScope.launch { settingsRepository.updateOtherCardColor(isDark, colorArgb) }
    }

    fun updateActiveButtonColor(isDark: Boolean, colorArgb: Long) {
        viewModelScope.launch { settingsRepository.updateActiveButtonColor(isDark, colorArgb) }
    }

    fun updateInactiveButtonColor(isDark: Boolean, colorArgb: Long) {
        viewModelScope.launch { settingsRepository.updateInactiveButtonColor(isDark, colorArgb) }
    }

    fun updateCustomColor(
        slot: com.pobvol.mychecks.data.repository.CustomColorSlot,
        colorArgb: Long,
    ) {
        viewModelScope.launch { settingsRepository.updateCustomColor(slot, colorArgb) }
    }

    fun updateTitleSizeScale(scale: Float) {
        viewModelScope.launch { settingsRepository.updateTitleSizeScale(scale) }
    }

    fun updateTextSizeScale(scale: Float) {
        viewModelScope.launch { settingsRepository.updateTextSizeScale(scale) }
    }

    fun updateTitlesBold(bold: Boolean) {
        viewModelScope.launch { settingsRepository.updateTitlesBold(bold) }
    }

    fun updateTextsBold(bold: Boolean) {
        viewModelScope.launch { settingsRepository.updateTextsBold(bold) }
    }

    fun updateCardTextStyle(
        mode: com.pobvol.mychecks.data.repository.DisplayStyleMode,
        cardType: com.pobvol.mychecks.data.repository.CardType,
        style: com.pobvol.mychecks.data.repository.CardTextStyleSettings,
    ) {
        viewModelScope.launch { settingsRepository.updateCardTextStyle(mode, cardType, style) }
    }

    fun resetDisplaySettings() {
        viewModelScope.launch { settingsRepository.resetDisplaySettings() }
    }

    fun updateExportFolderUri(uri: String) {
        viewModelScope.launch { settingsRepository.updateExportFolderUri(uri) }
    }

    fun exportAllSettings(c: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val currentSettings = settingsRepository.userSettings.first()
                val result =
                    com.pobvol.mychecks.util.SettingsExporter.exportSettings(c, currentSettings)
                _userMessage.value = if (result.success) {
                    c.getString(
                        com.pobvol.mychecks.R.string.msg_settings_exported,
                        result.displayPath
                    )
                } else {
                    c.getString(com.pobvol.mychecks.R.string.msg_settings_export_failed)
                }
            } catch (e: Exception) {
                e.printStackTrace()
                _userMessage.value =
                    c.getString(com.pobvol.mychecks.R.string.msg_settings_export_failed)
            }
        }
    }

    fun importAllSettings(c: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val currentSettings = settingsRepository.userSettings.first()
                val result =
                    com.pobvol.mychecks.util.SettingsExporter.importSettings(c, currentSettings)
                when (result.status) {
                    com.pobvol.mychecks.util.SettingsExporter.ImportStatus.SUCCESS -> {
                        val imported = result.settings
                        if (imported != null) {
                            settingsRepository.importSettings(imported)
                            _userMessage.value = c.getString(
                                com.pobvol.mychecks.R.string.msg_settings_imported,
                                result.displayPath,
                            )
                        } else {
                            _userMessage.value = c.getString(
                                com.pobvol.mychecks.R.string.msg_settings_import_failed,
                            )
                        }
                    }

                    com.pobvol.mychecks.util.SettingsExporter.ImportStatus.NOT_FOUND -> {
                        _userMessage.value = c.getString(
                            com.pobvol.mychecks.R.string.msg_settings_file_not_found,
                            result.displayPath,
                        )
                    }

                    com.pobvol.mychecks.util.SettingsExporter.ImportStatus.INVALID_FORMAT -> {
                        _userMessage.value = c.getString(
                            com.pobvol.mychecks.R.string.msg_settings_import_invalid,
                        )
                    }

                    com.pobvol.mychecks.util.SettingsExporter.ImportStatus.ERROR -> {
                        _userMessage.value = c.getString(
                            com.pobvol.mychecks.R.string.msg_settings_import_failed,
                        )
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                _userMessage.value =
                    c.getString(com.pobvol.mychecks.R.string.msg_settings_import_failed)
            }
        }
    }

    fun openPdfSettings() {
        _isPdfSettingsVisible.value = true
    }

    fun closePdfSettings() {
        _isPdfSettingsVisible.value = false
    }

    fun updatePdfHeaderTitle(t: String) {
        viewModelScope.launch { settingsRepository.updatePdfHeaderTitle(t) }
    }

    fun updatePdfDefaultLocation(loc: String) {
        viewModelScope.launch { settingsRepository.updatePdfDefaultLocation(loc) }
    }

    fun updatePdfIncludeChecklistTitle(i: Boolean) {
        viewModelScope.launch { settingsRepository.updatePdfIncludeChecklistTitle(i) }
    }

    fun updatePdfIncludeChecklistDescription(i: Boolean) {
        viewModelScope.launch { settingsRepository.updatePdfIncludeChecklistDescription(i) }
    }

    fun updatePdfIncludeDate(i: Boolean) {
        viewModelScope.launch { settingsRepository.updatePdfIncludeDate(i) }
    }

    fun updatePdfIncludeInspector(i: Boolean) {
        viewModelScope.launch { settingsRepository.updatePdfIncludeInspector(i) }
    }

    fun updatePdfIncludeStatus(i: Boolean) {
        viewModelScope.launch { settingsRepository.updatePdfIncludeStatus(i) }
    }

    fun updatePdfIncludeNotes(i: Boolean) {
        viewModelScope.launch { settingsRepository.updatePdfIncludeNotes(i) }
    }

    fun updatePdfNotesBold(b: Boolean) {
        viewModelScope.launch { settingsRepository.updatePdfNotesBold(b) }
    }

    fun updatePdfTableHeaderPos(t: String) {
        viewModelScope.launch { settingsRepository.updatePdfTableHeaderPos(t) }
    }

    fun updatePdfTableHeaderCheckpoint(t: String) {
        viewModelScope.launch { settingsRepository.updatePdfTableHeaderCheckpoint(t) }
    }

    fun updatePdfTableHeaderResult(t: String) {
        viewModelScope.launch { settingsRepository.updatePdfTableHeaderResult(t) }
    }

    fun updatePdfIncludeTimestamp(i: Boolean) {
        viewModelScope.launch { settingsRepository.updatePdfIncludeTimestamp(i) }
    }

    fun updatePdfIncludePageNumber(i: Boolean) {
        viewModelScope.launch { settingsRepository.updatePdfIncludePageNumber(i) }
    }

    fun updatePdfIncludeUnansweredQuestions(i: Boolean) {
        viewModelScope.launch { settingsRepository.updatePdfIncludeUnansweredQuestions(i) }
    }

    fun updatePdfIncludeQuestionTitle(i: Boolean) {
        viewModelScope.launch { settingsRepository.updatePdfIncludeQuestionTitle(i) }
    }

    fun updatePdfIncludeQuestionDescription(i: Boolean) {
        viewModelScope.launch { settingsRepository.updatePdfIncludeQuestionDescription(i) }
    }

    fun updatePdfIncludeAnswerValue(i: Boolean) {
        viewModelScope.launch { settingsRepository.updatePdfIncludeAnswerValue(i) }
    }

    fun updatePdfIncludeAnswerNotes(i: Boolean) {
        viewModelScope.launch { settingsRepository.updatePdfIncludeAnswerNotes(i) }
    }

    fun updatePdfIncludeAnswerPicture(i: Boolean) {
        viewModelScope.launch { settingsRepository.updatePdfIncludeAnswerPicture(i) }
    }

    fun updatePdfFooterText(t: String) {
        viewModelScope.launch { settingsRepository.updatePdfFooterText(t) }
    }

    fun updatePdfTemplateVersion(v: String) {
        viewModelScope.launch { settingsRepository.updatePdfTemplateVersion(v) }
    }

    fun updatePdfPictureSizeSmall(s: Int) {
        viewModelScope.launch { settingsRepository.updatePdfPictureSizeSmall(s) }
    }

    fun updatePdfPictureSizeMedium(s: Int) {
        viewModelScope.launch { settingsRepository.updatePdfPictureSizeMedium(s) }
    }

    fun updatePdfPictureSizeLarge(s: Int) {
        viewModelScope.launch { settingsRepository.updatePdfPictureSizeLarge(s) }
    }

    fun updateSignaturePath(p: String) {
        viewModelScope.launch { settingsRepository.updateSignaturePath(p) }
    }

    fun confirmDelete() {
        val target = _checklistToDelete.value ?: return
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteChecklist(target)
            withContext(Dispatchers.Main) {
                _checklistToDelete.value = null
                _userMessage.value =
                    context.getString(com.pobvol.mychecks.R.string.msg_checklist_deleted)
            }
        }
    }

    fun confirmDeleteSubmission() {
        val target = _submissionToDelete.value ?: return
        viewModelScope.launch(Dispatchers.IO) {
            submissionRepository.deleteChecklistSubmission(target)
            withContext(Dispatchers.Main) {
                _submissionToDelete.value = null
                _userMessage.value =
                    context.getString(com.pobvol.mychecks.R.string.msg_submission_deleted)
            }
        }
    }

    fun confirmDeleteQuestion() {
        val target = _questionToDelete.value ?: return
        viewModelScope.launch(Dispatchers.IO) {
            questionRepository.deleteChecklistQuestion(target)
            withContext(Dispatchers.Main) {
                _questionToDelete.value = null
                _userMessage.value =
                    context.getString(com.pobvol.mychecks.R.string.msg_question_deleted)
            }
        }
    }

    fun saveChecklist(
        title: String,
        language: String,
        description: String,
        category: String,
        icon: String?,
        templateChecklistId: String? = null
    ) {
        val currentEdit = _checklistToEdit.value
        viewModelScope.launch(Dispatchers.IO) {
            if (currentEdit == null) {
                val newChecklist = ChecklistEntity(
                    title = title,
                    language = language,
                    description = description,
                    category = category,
                    icon = icon,
                )
                repository.insertChecklist(newChecklist)
                if (!templateChecklistId.isNullOrBlank()) {
                    val templateQuestions =
                        questionRepository.getQuestionsListByChecklistId(templateChecklistId)
                    templateQuestions.forEach { q ->
                        questionRepository.insertChecklistQuestion(
                            ChecklistQuestionEntity(
                                checklistid = newChecklist.id,
                                title = q.title,
                                description = q.description,
                                type = q.type,
                                options = q.options,
                                required = q.required,
                                sortno = q.sortno,
                                minValue = q.minValue,
                                maxValue = q.maxValue,
                                pos = q.pos,
                                displayInOverview = q.displayInOverview,
                                showInCharts = q.showInCharts,
                                sortInOverview = q.sortInOverview,
                            )
                        )
                    }
                }
            } else {
                val updated = currentEdit.copy(
                    title = title,
                    language = language,
                    description = description,
                    category = category,
                    icon = icon,
                    timestamp = System.currentTimeMillis(),
                )
                repository.updateChecklist(updated)
            }
            withContext(Dispatchers.Main) {
                _isAddEditChecklistDialogVisible.value = false
                _checklistToEdit.value = null
                _userMessage.value = if (currentEdit == null) {
                    context.getString(com.pobvol.mychecks.R.string.msg_checklist_added)
                } else {
                    context.getString(com.pobvol.mychecks.R.string.msg_checklist_updated)
                }
            }
        }
    }

    fun copyChecklist(sourceChecklist: ChecklistEntity, newTitle: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val allChecklists = repository.getAllChecklists().first()
            var uniqueTitle = newTitle.trim()
            var copyIndex = 2
            while (allChecklists.any { it.title.trim().equals(uniqueTitle, ignoreCase = true) }) {
                uniqueTitle = "${newTitle.trim()} ($copyIndex)"
                copyIndex++
            }

            val newChecklist = ChecklistEntity(
                title = uniqueTitle,
                language = sourceChecklist.language,
                description = sourceChecklist.description,
                category = sourceChecklist.category,
                icon = sourceChecklist.icon,
            )
            repository.insertChecklist(newChecklist)
            val sourceQuestions =
                questionRepository.getQuestionsListByChecklistId(sourceChecklist.id)
            val idMap =
                sourceQuestions.associate { it.id to java.util.UUID.randomUUID().toString() }
            sourceQuestions.forEach { q ->
                val remappedOptions = if (q.type.equals("formula", ignoreCase = true)) {
                    com.pobvol.mychecks.util.FormulaUtil.remapQuestionIds(q.options, idMap)
                } else {
                    q.options
                }
                questionRepository.insertChecklistQuestion(
                    ChecklistQuestionEntity(
                        id = idMap[q.id] ?: java.util.UUID.randomUUID().toString(),
                        checklistid = newChecklist.id,
                        title = q.title,
                        description = q.description,
                        type = q.type,
                        options = remappedOptions,
                        required = q.required,
                        sortno = q.sortno,
                        minValue = q.minValue,
                        maxValue = q.maxValue,
                        pos = q.pos,
                        displayInOverview = q.displayInOverview,
                        showInCharts = q.showInCharts,
                        sortInOverview = q.sortInOverview,
                    )
                )
            }
            withContext(Dispatchers.Main) {
                _checklistToCopy.value = null
                _userMessage.value =
                    context.getString(com.pobvol.mychecks.R.string.msg_checklist_copied)
            }
        }
    }

    fun saveQuestion(
        title: String,
        description: String,
        type: String,
        options: String,
        required: Boolean,
        sortno: Int = 0,
        minValue: Double? = null,
        maxValue: Double? = null,
        pos: String? = null,
        displayInOverview: String = "NO",
        showInCharts: Boolean = true,
        sortInOverview: String = "NONE",
    ) {
        val checklist = _selectedChecklistForQuestions.value ?: return
        val currentEdit = _questionToEdit.value
        val effectiveRequired =
            !type.equals("header", ignoreCase = true) &&
                    !type.equals("formula", ignoreCase = true) &&
                    required
        val effectiveSortInOverview = if (type.equals("header", ignoreCase = true)) {
            "NONE"
        } else {
            SubmissionSortDirection.fromCode(sortInOverview)?.code ?: "NONE"
        }
        viewModelScope.launch(Dispatchers.IO) {
            val questionsList = questionRepository.getQuestionsListByChecklistId(checklist.id)
                .sortedWith(compareBy({ it.sortno }, { it.id }))
                .toMutableList()

            val targetQuestionId: String
            if (currentEdit == null) {
                val newQuestion = ChecklistQuestionEntity(
                    checklistid = checklist.id,
                    title = title,
                    description = description.ifBlank { null },
                    type = type,
                    options = options.ifBlank { null },
                    required = effectiveRequired,
                    sortno = 0,
                    minValue = minValue,
                    maxValue = maxValue,
                    pos = pos,
                    displayInOverview = displayInOverview,
                    showInCharts = showInCharts,
                    sortInOverview = effectiveSortInOverview,
                )
                targetQuestionId = newQuestion.id
                if (sortno > 0) {
                    val targetIndex = (sortno - 1).coerceIn(0, questionsList.size)
                    questionsList.add(targetIndex, newQuestion)
                } else {
                    questionsList.add(newQuestion)
                }
            } else {
                val updatedQuestion = currentEdit.copy(
                    title = title,
                    description = description.ifBlank { null },
                    type = type,
                    options = options.ifBlank { null },
                    required = effectiveRequired,
                    minValue = minValue,
                    maxValue = maxValue,
                    pos = pos,
                    displayInOverview = displayInOverview,
                    showInCharts = showInCharts,
                    sortInOverview = effectiveSortInOverview,
                    timestamp = System.currentTimeMillis(),
                )
                targetQuestionId = updatedQuestion.id
                val existingIndex = questionsList.indexOfFirst { it.id == currentEdit.id }
                if (existingIndex >= 0) {
                    questionsList.removeAt(existingIndex)
                }
                if (sortno > 0) {
                    val targetIndex = (sortno - 1).coerceIn(0, questionsList.size)
                    questionsList.add(targetIndex, updatedQuestion)
                } else {
                    val insertIndex = if (existingIndex >= 0) existingIndex.coerceIn(
                        0,
                        questionsList.size
                    ) else questionsList.size
                    questionsList.add(insertIndex, updatedQuestion)
                }
            }

            // Re-index all questions sequentially (1, 2, 3...) and ensure at most one default sort question per checklist
            val updatedQuestions = questionsList.mapIndexed { index, q ->
                val clearedSort =
                    if (effectiveSortInOverview != "NONE" && q.id != targetQuestionId && q.sortInOverview != "NONE") {
                        "NONE"
                    } else {
                        q.sortInOverview
                    }
                q.copy(sortno = index + 1, sortInOverview = clearedSort)
            }
            if (currentEdit == null) {
                val newQuestionToInsert = updatedQuestions.first { it.id == targetQuestionId }
                val existingQuestionsToUpdate =
                    updatedQuestions.filter { it.id != targetQuestionId }
                questionRepository.insertChecklistQuestion(newQuestionToInsert)
                if (existingQuestionsToUpdate.isNotEmpty()) {
                    questionRepository.updateChecklistQuestions(existingQuestionsToUpdate)
                }
            } else {
                questionRepository.updateChecklistQuestions(updatedQuestions)
            }

            withContext(Dispatchers.Main) {
                _isAddEditQuestionDialogVisible.value = false
                _questionToEdit.value = null
                _userMessage.value = if (currentEdit == null) {
                    context.getString(com.pobvol.mychecks.R.string.msg_question_added)
                } else {
                    context.getString(com.pobvol.mychecks.R.string.msg_question_updated)
                }
            }
        }
    }

    fun moveQuestionUp(question: ChecklistQuestionEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            val questionsList =
                questionRepository.getQuestionsListByChecklistId(question.checklistid)
                    .sortedWith(compareBy({ it.sortno }, { it.id }))
                    .toMutableList()
            val index = questionsList.indexOfFirst { it.id == question.id }
            if (index > 0) {
                val item = questionsList.removeAt(index)
                questionsList.add(index - 1, item)
                val updatedQuestions = questionsList.mapIndexed { i, q ->
                    q.copy(sortno = i + 1)
                }
                questionRepository.updateChecklistQuestions(updatedQuestions)
            }
        }
    }

    fun moveQuestionDown(question: ChecklistQuestionEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            val questionsList =
                questionRepository.getQuestionsListByChecklistId(question.checklistid)
                    .sortedWith(compareBy({ it.sortno }, { it.id }))
                    .toMutableList()
            val index = questionsList.indexOfFirst { it.id == question.id }
            if (index in 0 until questionsList.size - 1) {
                val item = questionsList.removeAt(index)
                questionsList.add(index + 1, item)
                val updatedQuestions = questionsList.mapIndexed { i, q ->
                    q.copy(sortno = i + 1)
                }
                questionRepository.updateChecklistQuestions(updatedQuestions)
            }
        }
    }

    fun reorderQuestions(orderedQuestions: List<ChecklistQuestionEntity>) {
        if (orderedQuestions.isEmpty()) return
        viewModelScope.launch(Dispatchers.IO) {
            val updatedQuestions = orderedQuestions.mapIndexed { index, question ->
                question.copy(sortno = index + 1)
            }
            questionRepository.updateChecklistQuestions(updatedQuestions)
        }
    }

    fun submitChecklistAnswers(
        checklistId: String,
        inspector: String?,
        location: String?,
        notes: String?,
        date: String = "",
        status: String = "IN_PROGRESS",
        answers: Map<String, AnswerInput>
    ) {
        if (!isSavingSubmission.compareAndSet(false, true)) return
        viewModelScope.launch(Dispatchers.IO) {
            try {
            val currentPreferredLang = settingsRepository.userSettings.first().preferredLanguage
            val isoDate = DateUtil.toIsoDate(date, currentPreferredLang)
            val formattedDate = isoDate.ifBlank {
                java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US)
                    .format(java.util.Date())
            }

            val questions =
                questionRepository.getChecklistQuestionsByChecklistId(checklistId).first()
            val allRequiredAnswered = questions.all { q ->
                q.type.lowercase() == "header" || !q.required || answers[q.id]?.value?.isNotBlank() == true
            }
            val finalStatus = if (allRequiredAnswered) "COMPLETED" else "IN_PROGRESS"

            val submission = ChecklistSubmissionEntity(
                checklistid = checklistId,
                status = finalStatus,
                inspector = inspector?.ifBlank { null },
                location = location?.ifBlank { null },
                notes = notes?.ifBlank { null },
                date = formattedDate,
                timestamp = System.currentTimeMillis(),
            )

            submissionRepository.insertChecklistSubmission(submission)

            val questionsMap = questions.associateBy { it.id }
            answers.forEach { (questionId, answerInput) ->
                if (answerInput.value.isNotBlank() || !answerInput.notes.isNullOrBlank() || !answerInput.imageUri.isNullOrBlank() || !answerInput.documentUri.isNullOrBlank()) {
                    val q = questionsMap[questionId]
                    val normalizedVal =
                        if (q?.type?.lowercase() == "number") answerInput.value.trim()
                            .replace(',', '.') else answerInput.value

                    val answer = ChecklistAnswerEntity(
                        submissionid = submission.id,
                        questionid = questionId,
                        value = normalizedVal,
                        notes = answerInput.notes?.ifBlank { null },
                        pictureSize = answerInput.pictureSize,
                        timestamp = System.currentTimeMillis(),
                    )
                    answerRepository.insertChecklistAnswer(answer)

                    var savedAnswer = answer
                    var needsUpdate = false
                    if (!answerInput.imageUri.isNullOrBlank()) {
                        val savedFileName = SqlExporter.savePictureToMyChecks(
                            context,
                            submission.id,
                            answer.id,
                            answerInput.imageUri.toUri()
                        )
                        if (savedFileName != null) {
                            savedAnswer = savedAnswer.copy(imagePath = savedFileName)
                            needsUpdate = true
                        }
                    }
                    if (!answerInput.documentUri.isNullOrBlank()) {
                        val savedDocName = SqlExporter.saveDocumentToMyChecks(
                            context,
                            submission.id,
                            answer.id,
                            answerInput.documentUri.toUri()
                        )
                        if (savedDocName != null) {
                            savedAnswer = savedAnswer.copy(documentPath = savedDocName)
                            needsUpdate = true
                        }
                    }
                    if (needsUpdate) {
                        answerRepository.updateChecklistAnswer(savedAnswer)
                    }
                }
            }

            if (submission.status.equals("COMPLETED", ignoreCase = true)) {
                val checklist =
                    repository.getAllChecklists().first().find { it.id == submission.checklistid }
                val allAnswers = answerRepository.getAllChecklistAnswers().first()
                val settings = settingsRepository.userSettings.first()
                try {
                    PdfExporter.savePdfToMyChecks(
                        context,
                        submission,
                        checklist,
                        questions,
                        allAnswers,
                        settings
                    )
                } catch (e: Exception) {
                    e.printStackTrace()
                }
                try {
                    SqlExporter.saveSqlToMyChecks(
                        context,
                        submission,
                        checklist,
                        questions,
                        allAnswers
                    )
                } catch (e: Exception) {
                    e.printStackTrace()
                }
                _userMessage.value =
                    context.getString(com.pobvol.mychecks.R.string.msg_submission_completed)
            } else {
                _userMessage.value =
                    context.getString(com.pobvol.mychecks.R.string.msg_submission_in_progress)
            }
            withContext(Dispatchers.Main) {
                closeFillChecklist()
            }
            } finally {
                isSavingSubmission.set(false)
            }
        }
    }

    fun updateSubmissionAndAnswers(
        updatedSubmission: ChecklistSubmissionEntity,
        updatedAnswersMap: Map<String, AnswerInput>,
    ) {
        if (!isSavingSubmission.compareAndSet(false, true)) return
        viewModelScope.launch(Dispatchers.IO) {
            try {
            val currentPreferredLang = settingsRepository.userSettings.first().preferredLanguage
            val isoDate = DateUtil.toIsoDate(updatedSubmission.date, currentPreferredLang)
            val normalizedSubmission = updatedSubmission.copy(date = isoDate)

            val questions =
                questionRepository.getChecklistQuestionsByChecklistId(normalizedSubmission.checklistid)
                    .first()
            val allRequiredAnswered = questions.all { q ->
                q.type.lowercase() == "header" || !q.required || updatedAnswersMap[q.id]?.value?.isNotBlank() == true
            }
            val finalStatus = if (allRequiredAnswered) "COMPLETED" else "IN_PROGRESS"

            val finalSubmission = normalizedSubmission.copy(status = finalStatus)
            submissionRepository.updateChecklistSubmission(finalSubmission)

            val existingAnswers =
                answerRepository.getChecklistAnswersListBySubmissionId(finalSubmission.id)
            val existingAnswerByQuestionMap = existingAnswers.associateBy { it.questionid }
            val questionsMap = questions.associateBy { it.id }

            updatedAnswersMap.forEach { (questionId, newAnswerInput) ->
                val existingAnswer = existingAnswerByQuestionMap[questionId]
                val q = questionsMap[questionId]
                val normalizedVal =
                    if (q?.type?.lowercase() == "number") newAnswerInput.value.trim()
                        .replace(',', '.') else newAnswerInput.value

                if (existingAnswer != null) {
                    var imagePathToUse = existingAnswer.imagePath
                    if (!newAnswerInput.imageUri.isNullOrBlank() && newAnswerInput.imageUri != existingAnswer.imagePath) {
                        if (newAnswerInput.imageUri.startsWith("content://") || newAnswerInput.imageUri.startsWith(
                                "file://"
                            )
                        ) {
                            val savedFileName = SqlExporter.savePictureToMyChecks(
                                context,
                                finalSubmission.id,
                                existingAnswer.id,
                                newAnswerInput.imageUri.toUri()
                            )
                            if (savedFileName != null) {
                                imagePathToUse = savedFileName
                            }
                        } else {
                            imagePathToUse = newAnswerInput.imageUri
                        }
                    } else if (newAnswerInput.imageUri.isNullOrBlank() && newAnswerInput.imagePath.isNullOrBlank() && existingAnswer.imagePath != null) {
                        imagePathToUse = null
                    }

                    var documentPathToUse = existingAnswer.documentPath
                    if (!newAnswerInput.documentUri.isNullOrBlank() && newAnswerInput.documentUri != existingAnswer.documentPath) {
                        if (newAnswerInput.documentUri.startsWith("content://") || newAnswerInput.documentUri.startsWith(
                                "file://"
                            )
                        ) {
                            val savedDocName = SqlExporter.saveDocumentToMyChecks(
                                context,
                                finalSubmission.id,
                                existingAnswer.id,
                                newAnswerInput.documentUri.toUri()
                            )
                            if (savedDocName != null) {
                                documentPathToUse = savedDocName
                            }
                        } else {
                            documentPathToUse = newAnswerInput.documentUri
                        }
                    } else if (newAnswerInput.documentUri.isNullOrBlank() && newAnswerInput.documentPath.isNullOrBlank() && existingAnswer.documentPath != null) {
                        documentPathToUse = null
                    }

                    if (normalizedVal != existingAnswer.value || newAnswerInput.notes != existingAnswer.notes || imagePathToUse != existingAnswer.imagePath || newAnswerInput.pictureSize != existingAnswer.pictureSize || documentPathToUse != existingAnswer.documentPath) {
                        val modifiedAnswer = existingAnswer.copy(
                            value = normalizedVal,
                            notes = newAnswerInput.notes?.ifBlank { null },
                            imagePath = imagePathToUse,
                            pictureSize = newAnswerInput.pictureSize,
                            documentPath = documentPathToUse,
                            timestamp = System.currentTimeMillis(),
                        )
                        answerRepository.updateChecklistAnswer(modifiedAnswer)
                    }
                } else if (normalizedVal.isNotBlank() || !newAnswerInput.notes.isNullOrBlank() || !newAnswerInput.imageUri.isNullOrBlank() || !newAnswerInput.documentUri.isNullOrBlank()) {
                    val newAnswer = ChecklistAnswerEntity(
                        submissionid = finalSubmission.id,
                        questionid = questionId,
                        value = normalizedVal,
                        notes = newAnswerInput.notes?.ifBlank { null },
                        pictureSize = newAnswerInput.pictureSize,
                        timestamp = System.currentTimeMillis(),
                    )
                    answerRepository.insertChecklistAnswer(newAnswer)
                    var savedNewAnswer = newAnswer
                    var needsUpdate = false
                    if (!newAnswerInput.imageUri.isNullOrBlank()) {
                        val savedFileName = SqlExporter.savePictureToMyChecks(
                            context,
                            finalSubmission.id,
                            newAnswer.id,
                            newAnswerInput.imageUri.toUri()
                        )
                        if (savedFileName != null) {
                            savedNewAnswer = savedNewAnswer.copy(imagePath = savedFileName)
                            needsUpdate = true
                        }
                    }
                    if (!newAnswerInput.documentUri.isNullOrBlank()) {
                        val savedDocName = SqlExporter.saveDocumentToMyChecks(
                            context,
                            finalSubmission.id,
                            newAnswer.id,
                            newAnswerInput.documentUri.toUri()
                        )
                        if (savedDocName != null) {
                            savedNewAnswer = savedNewAnswer.copy(documentPath = savedDocName)
                            needsUpdate = true
                        }
                    }
                    if (needsUpdate) {
                        answerRepository.updateChecklistAnswer(savedNewAnswer)
                    }
                }
            }

            if (finalSubmission.status.equals("COMPLETED", ignoreCase = true)) {
                val checklist = repository.getAllChecklists().first()
                    .find { it.id == finalSubmission.checklistid }
                val allAnswers = answerRepository.getAllChecklistAnswers().first()
                val settings = settingsRepository.userSettings.first()
                try {
                    PdfExporter.savePdfToMyChecks(
                        context,
                        finalSubmission,
                        checklist,
                        questions,
                        allAnswers,
                        settings
                    )
                } catch (e: Exception) {
                    e.printStackTrace()
                }
                try {
                    SqlExporter.saveSqlToMyChecks(
                        context,
                        finalSubmission,
                        checklist,
                        questions,
                        allAnswers
                    )
                } catch (e: Exception) {
                    e.printStackTrace()
                }
                _userMessage.value =
                    context.getString(com.pobvol.mychecks.R.string.msg_submission_completed)
            } else {
                _userMessage.value =
                    context.getString(com.pobvol.mychecks.R.string.msg_submission_updated_in_progress)
            }
            withContext(Dispatchers.Main) {
                closeEditSubmission()
            }
            } finally {
                isSavingSubmission.set(false)
            }
        }
    }

    fun signSubmissionPdf(context: Context, submission: ChecklistSubmissionEntity) {
        if (!submission.status.equals("COMPLETED", ignoreCase = true)) return
        viewModelScope.launch(Dispatchers.IO) {
            val settings = settingsRepository.userSettings.first()
            if (settings.signaturePath.isBlank() || !java.io.File(settings.signaturePath)
                    .exists()
            ) {
                _userMessage.value =
                    context.getString(com.pobvol.mychecks.R.string.msg_no_signature_saved)
                return@launch
            }

            val updatedSubmission = submission.copy(
                status = "SIGNED",
                timestamp = System.currentTimeMillis()
            )

            val checklist =
                repository.getAllChecklists().first().find { it.id == submission.checklistid }
            val questions =
                questionRepository.getChecklistQuestionsByChecklistId(submission.checklistid)
                    .first()
            val answers = answerRepository.getChecklistAnswersListBySubmissionId(submission.id)

            try {
                PdfExporter.savePdfToMyChecks(
                    context,
                    updatedSubmission,
                    checklist,
                    questions,
                    answers,
                    settings
                )
                submissionRepository.updateChecklistSubmission(updatedSubmission)
                _userMessage.value =
                    context.getString(com.pobvol.mychecks.R.string.msg_pdf_signed_success)
                withContext(Dispatchers.Main) {
                    PdfExporter.openExistingSubmissionPdf(context, updatedSubmission.id)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun exportSubmissionPdf(context: Context, submission: ChecklistSubmissionEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            val opened = PdfExporter.openExistingSubmissionPdf(context, submission.id)
            if (!opened) {
                _userMessage.value = "PDF file not found"
            }
        }
    }

    fun exportSubmissionSql(context: Context, submission: ChecklistSubmissionEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            val checklist =
                repository.getAllChecklists().first().find { it.id == submission.checklistid }
            val questions =
                questionRepository.getChecklistQuestionsByChecklistId(submission.checklistid)
                    .first()
            val answers = answerRepository.getChecklistAnswersListBySubmissionId(submission.id)
            SqlExporter.exportSubmissionAsSql(context, submission, checklist, questions, answers)
        }
    }

    fun openAddTextBlockDialog() {
        _textBlockToEdit.value = null; _isAddEditTextBlockDialogVisible.value = true
    }

    fun openEditTextBlockDialog(tb: TextBlockEntity) {
        _textBlockToEdit.value = tb; _isAddEditTextBlockDialogVisible.value = true
    }

    fun dismissAddEditTextBlockDialog() {
        _isAddEditTextBlockDialogVisible.value = false; _textBlockToEdit.value = null
    }

    fun requestDeleteTextBlockConfirmation(tb: TextBlockEntity) {
        _textBlockToDelete.value = tb
    }

    fun dismissDeleteTextBlockConfirmation() {
        _textBlockToDelete.value = null
    }

    fun confirmDeleteTextBlock() {
        val target = _textBlockToDelete.value ?: return
        viewModelScope.launch(Dispatchers.IO) {
            textBlockRepository.deleteTextBlock(target)
            withContext(Dispatchers.Main) {
                _textBlockToDelete.value = null
                _userMessage.value =
                    context.getString(com.pobvol.mychecks.R.string.msg_text_block_deleted)
            }
        }
    }

    fun saveTextBlock(text: String, sortno: Int = 0) {
        val currentEdit = _textBlockToEdit.value
        viewModelScope.launch(Dispatchers.IO) {
            val currentPreferredLang = settingsRepository.userSettings.first().preferredLanguage
            if (currentEdit == null) {
                val currentBlocks = textBlockRepository.getAllTextBlocks().first()
                val nextSortNo =
                    if (sortno > 0) sortno else (currentBlocks.maxOfOrNull { it.sortno } ?: 0) + 1
                val newBlock = TextBlockEntity(
                    text = text,
                    sortno = nextSortNo,
                    language = currentPreferredLang,
                )
                textBlockRepository.insertTextBlock(newBlock)
            } else {
                val updated = currentEdit.copy(
                    text = text,
                    sortno = if (sortno > 0) sortno else currentEdit.sortno,
                    language = currentPreferredLang,
                )
                textBlockRepository.updateTextBlock(updated)
            }
            withContext(Dispatchers.Main) {
                _isAddEditTextBlockDialogVisible.value = false
                _textBlockToEdit.value = null
                _userMessage.value = if (currentEdit == null) {
                    context.getString(com.pobvol.mychecks.R.string.msg_text_block_added)
                } else {
                    context.getString(com.pobvol.mychecks.R.string.msg_text_block_updated)
                }
            }
        }
    }

    fun moveTextBlockUp(tb: TextBlockEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            val targetLang = normalizeLanguage(tb.language)
            val list = textBlockRepository.getAllTextBlocks().first()
                .filter { normalizeLanguage(it.language) == targetLang }
                .sortedWith(compareBy({ it.sortno }, { it.id }))
                .toMutableList()
            val index = list.indexOfFirst { it.id == tb.id }
            if (index > 0) {
                val item = list.removeAt(index)
                list.add(index - 1, item)
                val updated = list.mapIndexed { i, block -> block.copy(sortno = i + 1) }
                textBlockRepository.updateTextBlocks(updated)
            }
        }
    }

    fun moveTextBlockDown(tb: TextBlockEntity) {
        viewModelScope.launch(Dispatchers.IO) {
            val targetLang = normalizeLanguage(tb.language)
            val list = textBlockRepository.getAllTextBlocks().first()
                .filter { normalizeLanguage(it.language) == targetLang }
                .sortedWith(compareBy({ it.sortno }, { it.id }))
                .toMutableList()
            val index = list.indexOfFirst { it.id == tb.id }
            if (index in 0 until list.size - 1) {
                val item = list.removeAt(index)
                list.add(index + 1, item)
                val updated = list.mapIndexed { i, block -> block.copy(sortno = i + 1) }
                textBlockRepository.updateTextBlocks(updated)
            }
        }
    }

    fun reorderTextBlocks(orderedTextBlocks: List<TextBlockEntity>) {
        if (orderedTextBlocks.isEmpty()) return
        viewModelScope.launch(Dispatchers.IO) {
            val updated = orderedTextBlocks.mapIndexed { index, block ->
                block.copy(sortno = index + 1)
            }
            textBlockRepository.updateTextBlocks(updated)
        }
    }

    suspend fun loadDemoDatabase(c: Context): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                AppDatabase.resetDatabaseInstance()

                val dbFile = c.getDatabasePath("mychecksdb.sqlite3")
                val walFile = c.getDatabasePath("mychecksdb.sqlite3-wal")
                val shmFile = c.getDatabasePath("mychecksdb.sqlite3-shm")

                if (dbFile.exists()) dbFile.delete()
                if (walFile.exists()) walFile.delete()
                if (shmFile.exists()) shmFile.delete()

                val assetManager = c.assets
                assetManager.open("demo_db.sqlite3").use { inputStream ->
                    java.io.FileOutputStream(dbFile).use { outputStream ->
                        inputStream.copyTo(outputStream)
                    }
                }

                SqlExporter.patchImportedDatabase(dbFile)

                true
            } catch (e: Exception) {
                e.printStackTrace()
                false
            }
        }
    }

    suspend fun resetDatabase(c: Context): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                val dbFile = c.getDatabasePath("mychecksdb.sqlite3")
                AppDatabase.resetDatabaseInstance()
                if (dbFile.exists()) dbFile.delete()
                val walFile = c.getDatabasePath("mychecksdb.sqlite3-wal")
                if (walFile.exists()) walFile.delete()
                val shmFile = c.getDatabasePath("mychecksdb.sqlite3-shm")
                if (shmFile.exists()) shmFile.delete()
                true
            } catch (e: Exception) {
                e.printStackTrace()
                false
            }
        }
    }

    fun clearAppCache(c: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                com.pobvol.mychecks.util.AppStorageManager.clearSubfolderFiles(
                    c,
                    com.pobvol.mychecks.util.AppStorageManager.SUBFOLDER_PDF,
                )
                com.pobvol.mychecks.util.AppStorageManager.clearSubfolderFiles(
                    c,
                    com.pobvol.mychecks.util.AppStorageManager.SUBFOLDER_SQL,
                )

                val downloadDir = SqlExporter.getPdfRootDir(c)
                if (downloadDir.exists() && downloadDir.isDirectory) {
                    val pdfDir = SqlExporter.getPdfDir(c)
                    val sqlDir = SqlExporter.getSqlDir(c)

                    if (pdfDir.exists() && pdfDir.isDirectory) {
                        pdfDir.listFiles()?.forEach { file -> if (file.isFile) file.delete() }
                    }
                    if (sqlDir.exists() && sqlDir.isDirectory) {
                        sqlDir.listFiles()?.forEach { file -> if (file.isFile) file.delete() }
                    }
                }
                _userMessage.value = c.getString(com.pobvol.mychecks.R.string.msg_cache_cleared)
            } catch (e: Exception) {
                e.printStackTrace()
                _userMessage.value = "Failed to clear cache"
            }
        }
    }

    fun handleDeepLinkUri(uri: Uri?) {
        val data = com.pobvol.mychecks.util.DeepLinkUtil.parseUri(uri) ?: return
        viewModelScope.launch(Dispatchers.IO) {
            val allChecklistsList = repository.getAllChecklists().first()
            if (allChecklistsList.isEmpty()) return@launch

            val targetChecklist = if (!data.checklistIdOrTitle.isNullOrBlank()) {
                allChecklistsList.find {
                    it.id.equals(data.checklistIdOrTitle, ignoreCase = true) ||
                            it.title.contains(data.checklistIdOrTitle, ignoreCase = true)
                } ?: allChecklistsList.first()
            } else {
                allChecklistsList.first()
            }

            val questionsList =
                questionRepository.getQuestionsListByChecklistId(targetChecklist.id)

            val prefilledMap = mutableMapOf<String, AnswerInput>()

            questionsList.forEach { q ->
                val qTitleLower = q.title.lowercase().trim()
                var valueToSet: String? = null

                val directMatch = data.extraParams.entries.find { (key, _) ->
                    val keyLower = key.lowercase().trim()
                    qTitleLower == keyLower || qTitleLower.contains(keyLower) || keyLower.contains(
                        qTitleLower
                    )
                }

                if (directMatch != null) {
                    valueToSet = directMatch.value
                } else if (!data.deviceId.isNullOrBlank() && (qTitleLower.contains("device") || qTitleLower.contains(
                        "geraet"
                    ) || qTitleLower.contains("gerät") || qTitleLower.contains("snr") || qTitleLower.contains(
                        "serial"
                    ) || qTitleLower.contains("seriennummer"))
                ) {
                    valueToSet = data.deviceId
                } else if (!data.location.isNullOrBlank() && (qTitleLower.contains("location") || qTitleLower.contains(
                        "standort"
                    ) || qTitleLower.contains("halle") || qTitleLower.contains("bereich"))
                ) {
                    valueToSet = data.location
                }

                if (valueToSet != null) {
                    prefilledMap[q.id] = AnswerInput(value = valueToSet)
                }
            }

            if (!data.deviceId.isNullOrBlank() && prefilledMap.isEmpty()) {
                val firstField = questionsList.firstOrNull { it.type.lowercase() != "header" }
                if (firstField != null) {
                    prefilledMap[firstField.id] = AnswerInput(value = data.deviceId)
                }
            }

            withContext(Dispatchers.Main) {
                _deepLinkPrefilledAnswers.value = prefilledMap
                _deepLinkPrefilledInspector.value = data.inspector ?: ""
                _deepLinkPrefilledLocation.value = data.location ?: ""
                _deepLinkPrefilledNotes.value = data.notes ?: ""
                _deepLinkPrefilledDate.value = data.date ?: ""
                _selectedChecklistToAnswer.value = targetChecklist
            }
        }
    }

    fun dismissCsvImportDialog() {
        if (_csvImportDialogState.value?.isRunning != true) {
            _csvImportDialogState.value = null
        }
    }

    fun openCsvImportDialog(callerContext: Context) {
        if (isImportingCsv.get() || _csvImportDialogState.value?.isRunning == true) return
        val folderPath = com.pobvol.mychecks.util.AppStorageManager.getDisplayImportFolderPath(
            callerContext,
        )
        _csvImportDialogState.value = CsvImportDialogState(
            isScanning = true,
            importFolderPath = folderPath,
        )
        refreshPendingCsvFiles(callerContext)
    }

    fun refreshPendingCsvFiles(callerContext: Context) {
        if (isImportingCsv.get() || _csvImportDialogState.value?.isRunning == true) return
        val currentFolder = com.pobvol.mychecks.util.AppStorageManager.getDisplayImportFolderPath(
            callerContext,
        )
        _csvImportDialogState.value = CsvImportDialogState(
            isScanning = true,
            importFolderPath = currentFolder,
            pendingFileNames = _csvImportDialogState.value?.pendingFileNames ?: emptyList(),
        )
        viewModelScope.launch {
            val (folderPath, pendingFiles) = withContext(Dispatchers.IO) {
                val path = com.pobvol.mychecks.util.AppStorageManager.getDisplayImportFolderPath(
                    callerContext,
                )
                val files = com.pobvol.mychecks.util.AppStorageManager.listPendingImportCsvFileNames(
                    callerContext,
                )
                path to files
            }
            val current = _csvImportDialogState.value
            if (current != null && !current.isRunning && !isImportingCsv.get()) {
                _csvImportDialogState.value = CsvImportDialogState(
                    isScanning = false,
                    importFolderPath = folderPath,
                    pendingFileNames = pendingFiles,
                )
            }
        }
    }

    fun runPendingCsvImports(callerContext: Context) {
        if (!isImportingCsv.compareAndSet(false, true)) return
        val folderPath = com.pobvol.mychecks.util.AppStorageManager.getDisplayImportFolderPath(
            callerContext,
        )
        _csvImportDialogState.value = CsvImportDialogState(
            importFolderPath = folderPath,
            isRunning = true,
        )
        viewModelScope.launch {
            try {
                val summary = withContext(Dispatchers.IO) {
                    CsvSubmissionImporter.importPendingFiles(
                        context = callerContext,
                        checklistRepository = repository,
                        questionRepository = questionRepository,
                        submissionRepository = submissionRepository,
                        answerRepository = answerRepository,
                        settingsRepository = settingsRepository,
                        onProgress = { progress ->
                            _csvImportDialogState.value = CsvImportDialogState(
                                importFolderPath = folderPath,
                                isRunning = true,
                                progress = progress,
                            )
                        },
                    )
                }
                if (summary.filesProcessed > 0) {
                    _csvImportDialogState.value = CsvImportDialogState(
                        importFolderPath = folderPath,
                        isRunning = false,
                        summary = summary,
                    )
                } else {
                    _csvImportDialogState.value = CsvImportDialogState(
                        isScanning = false,
                        importFolderPath = folderPath,
                        pendingFileNames = emptyList(),
                        isRunning = false,
                    )
                }
            } catch (e: Exception) {
                AppLogManager.error(callerContext, "CSV import aborted with unexpected error", e)
                _csvImportDialogState.value = CsvImportDialogState(
                    importFolderPath = folderPath,
                    isRunning = false,
                    fatalError = e.message?.takeIf { it.isNotBlank() } ?: e.javaClass.simpleName,
                )
            } finally {
                isImportingCsv.set(false)
            }
        }
    }

    suspend fun importDatabaseFromUri(c: Context, uri: Uri): Boolean {
        return withContext(Dispatchers.IO) {
            try {
                c.contentResolver.openInputStream(uri)?.use { inputStream ->
                    SqlExporter.importDatabaseFromStream(c, inputStream)
                } ?: false
            } catch (e: Exception) {
                e.printStackTrace()
                false
            }
        }
    }

    class Factory(
        private val repository: ChecklistRepository,
        private val questionRepository: ChecklistQuestionRepository,
        private val deviceRepository: DeviceRepository,
        private val languageRepository: LanguageRepository,
        private val settingsRepository: SettingsRepository,
        private val categoryRepository: CategoryRepository,
        private val submissionRepository: ChecklistSubmissionRepository,
        private val answerRepository: ChecklistAnswerRepository,
        private val textBlockRepository: TextBlockRepository,
        private val application: Application,
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return MainViewModel(
                repository,
                questionRepository,
                deviceRepository,
                languageRepository,
                settingsRepository,
                categoryRepository,
                submissionRepository,
                answerRepository,
                textBlockRepository,
                application,
            ) as T
        }
    }
}
