/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.FactCheck
import androidx.compose.material.icons.automirrored.rounded.Sort
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Draw
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.local.CategoryEntity
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.data.local.ChecklistSubmissionEntity
import com.pobvol.mychecks.data.repository.ThemeMode
import com.pobvol.mychecks.ui.ChecklistUiState
import com.pobvol.mychecks.ui.theme.AppHeaderChipContentPadding
import com.pobvol.mychecks.ui.theme.AppInactiveButton
import com.pobvol.mychecks.ui.theme.DarkCardBorderGold
import com.pobvol.mychecks.ui.theme.LocalAppAppearance
import com.pobvol.mychecks.ui.theme.MyChecksTheme
import com.pobvol.mychecks.ui.theme.appDeleteButtonColors
import com.pobvol.mychecks.ui.theme.appFilterChipColors
import com.pobvol.mychecks.ui.theme.darkGoldDialogBorder
import com.pobvol.mychecks.util.DateUtil
import com.pobvol.mychecks.util.SubmissionSortDirection
import com.pobvol.mychecks.util.SubmissionSortSpec
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubmissionsOverviewScreen(
    uiState: ChecklistUiState,
    onSearchQueryChange: (String) -> Unit,
    onBackClick: () -> Unit,
    onEditSubmissionClick: (ChecklistSubmissionEntity) -> Unit,
    onDeleteSubmissionClick: (ChecklistSubmissionEntity) -> Unit,
    onDismissDeleteSubmissionDialog: () -> Unit,
    onConfirmDeleteSubmission: () -> Unit,
    onUserMessageShown: () -> Unit,
    modifier: Modifier = Modifier,
    onStatusFilterChange: (String?) -> Unit = {},
    onClearChecklistFilter: () -> Unit = {},
    onClearMonthFilter: () -> Unit = {},
    onSortChange: (questionId: String?, direction: SubmissionSortDirection) -> Unit = { _, _ -> },
    onToggleSortDirection: () -> Unit = {},
    onResetSortToDefault: () -> Unit = {},
    onOpenHelpClick: () -> Unit = {},
    onOpenSettingsClick: () -> Unit = {},
    onDismissSettingsDialog: () -> Unit = {},
    onThemeModeSelected: (ThemeMode) -> Unit = {},
    onLanguageSelected: (String) -> Unit = {},
    onUserNameChanged: (String) -> Unit = {},
    onAudioFeedbackChanged: (Boolean) -> Unit = {},
    onAddCategory: (String) -> Unit = {},
    onDeleteCategory: (CategoryEntity) -> Unit = {},
    onOpenPdfSettingsClick: () -> Unit = {},
    onDismissPdfSettingsDialog: () -> Unit = {},
    onPdfHeaderTitleChanged: (String) -> Unit = {},
    onPdfIncludeChecklistTitleChanged: (Boolean) -> Unit = {},
    onPdfIncludeChecklistDescriptionChanged: (Boolean) -> Unit = {},
    onPdfIncludeDateChanged: (Boolean) -> Unit = {},
    onPdfIncludeInspectorChanged: (Boolean) -> Unit = {},
    onPdfIncludeStatusChanged: (Boolean) -> Unit = {},
    onPdfIncludeNotesChanged: (Boolean) -> Unit = {},
    onPdfIncludeTimestampChanged: (Boolean) -> Unit = {},
    onPdfIncludePageNumberChanged: (Boolean) -> Unit = {},
    onPdfIncludeUnansweredQuestionsChanged: (Boolean) -> Unit = {},
    onPdfIncludeQuestionTitleChanged: (Boolean) -> Unit = {},
    onPdfIncludeQuestionDescriptionChanged: (Boolean) -> Unit = {},
    onPdfIncludeAnswerValueChanged: (Boolean) -> Unit = {},
    onPdfIncludeAnswerNotesChanged: (Boolean) -> Unit = {},
    onPdfIncludeAnswerPictureChanged: (Boolean) -> Unit = {},
    onPdfFooterTextChanged: (String) -> Unit = {},
    onPdfTemplateVersionChanged: (String) -> Unit = {},
    onPdfPictureSizeSmallChanged: (Int) -> Unit = {},
    onPdfPictureSizeMediumChanged: (Int) -> Unit = {},
    onPdfPictureSizeLargeChanged: (Int) -> Unit = {},
    onSignatureCaptured: (String) -> Unit = {},
    onAddSubmissionClick: (ChecklistEntity) -> Unit = {},
    onLoadMoreClick: () -> Unit = {},
    onExportPdfClick: (ChecklistSubmissionEntity) -> Unit = {},
    onSignPdfClick: (ChecklistSubmissionEntity) -> Unit = {},
    onExportSqlClick: (ChecklistSubmissionEntity) -> Unit = {},
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val checklistMap = remember(uiState.allChecklists, uiState.checklists) {
        (uiState.allChecklists.ifEmpty { uiState.checklists }).associateBy { it.id }
    }

    val context = LocalContext.current
    var existingPdfIds by remember { mutableStateOf<Set<String>>(emptySet()) }
    var pdfCheckTrigger by remember { mutableIntStateOf(0) }

    LaunchedEffect(uiState.submissions, pdfCheckTrigger) {
        if (uiState.submissions.isNotEmpty()) {
            existingPdfIds = withContext(Dispatchers.IO) {
                com.pobvol.mychecks.util.PdfExporter.getExistingPdfSubmissionIds(
                    context,
                    uiState.submissions.map { it.id }
                )
            }
        }
    }

    var isSearchActive by remember { mutableStateOf(false) }
    var isSortDialogVisible by remember { mutableStateOf(false) }

    BackHandler(onBack = onBackClick)

    LaunchedEffect(uiState.userMessage) {
        uiState.userMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            onUserMessageShown()
        }
    }

    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val cardBorder = if (isDark) {
        BorderStroke(1.dp, DarkCardBorderGold)
    } else {
        BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
    }
    val cardElevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    val chipUnselectedBorderColor = if (isDark) {
        Color.White.copy(alpha = 0.45f)
    } else {
        MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
    }
    val appearance = LocalAppAppearance.current
    val chipColors = appFilterChipColors()
    val assistChipColors = AssistChipDefaults.assistChipColors(
        containerColor = appearance.inactiveButtonColor,
        labelColor = appearance.inactiveButtonContentColor,
        leadingIconContentColor = appearance.inactiveButtonContentColor,
        trailingIconContentColor = appearance.inactiveButtonContentColor,
    )

    Box(modifier = modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Color.Transparent,
            floatingActionButton = {
                if (uiState.selectedChecklistForSubmissions != null) {
                    FloatingActionButton(
                        onClick = { onAddSubmissionClick(uiState.selectedChecklistForSubmissions) },
                        shape = CircleShape,
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = stringResource(R.string.add_new_submission),
                        )
                    }
                }
            },
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = stringResource(R.string.submissions),
                            fontWeight = FontWeight.Bold,
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = stringResource(R.string.back_to_dashboard),
                            )
                        }
                    },
                    actions = {

                        /*IconButton(onClick = onOpenHelpClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Help,
                                contentDescription = stringResource(R.string.help),
                            )
                        }*/

                        IconButton(onClick = onOpenPdfSettingsClick) {
                            Icon(
                                imageVector = Icons.Rounded.Settings,
                                contentDescription = stringResource(R.string.configure_pdf_settings),
                            )
                        }

                        IconButton(
                            onClick = {
                                isSearchActive = !isSearchActive
                                if (!isSearchActive) {
                                    onSearchQueryChange("")
                                }
                            }
                        ) {
                            Icon(
                                imageVector = if (isSearchActive) Icons.Rounded.Close else Icons.Rounded.Search,
                                contentDescription = if (isSearchActive) stringResource(R.string.clear_search) else stringResource(
                                    R.string.search
                                )
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
                    ),
                )
            },
            snackbarHost = { com.pobvol.mychecks.ui.components.CustomSnackbarHost(hostState = snackbarHostState) },
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                if (isSearchActive || uiState.submissionSearchQuery.isNotEmpty()) {
                    EditableOutlinedTextField(
                        value = uiState.submissionSearchQuery,
                        onValueChange = onSearchQueryChange,
                        placeholder = { Text(stringResource(R.string.search_submissions)) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = null,
                                tint = Color(0xFF1C1B1F),
                            )
                        },
                        trailingIcon = if (uiState.submissionSearchQuery.isNotEmpty()) {
                            {
                                EditableFieldTrailingIconButton(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = stringResource(R.string.clear_search),
                                    onClick = { onSearchQueryChange("") },
                                )
                            }
                        } else null,
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                    )
                }

                val activeSort = uiState.activeSubmissionSort
                val activeSortQuestion = remember(activeSort.questionId, uiState.allQuestions) {
                    activeSort.questionId?.let { qId ->
                        uiState.allQuestions.find { it.id == qId }
                    }
                }
                val activeSortLabel =
                    activeSortQuestion?.title ?: stringResource(R.string.sort_by_date)
                val isAscSort = activeSort.direction == SubmissionSortDirection.ASC

                CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides Dp.Unspecified) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 12.dp, bottom = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        if (uiState.selectedChecklistForSubmissions != null || uiState.selectedSubmissionMonth != null) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState())
                                    .padding(horizontal = 16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                if (uiState.selectedChecklistForSubmissions != null) {
                                    AssistChip(
                                        onClick = onClearChecklistFilter,
                                        label = {
                                            Text(
                                                stringResource(
                                                    R.string.filter_prefix,
                                                    uiState.selectedChecklistForSubmissions.title,
                                                )
                                            )
                                        },
                                        trailingIcon = {
                                            Icon(
                                                imageVector = Icons.Rounded.Close,
                                                contentDescription = stringResource(R.string.clear_checklist_filter),
                                                modifier = Modifier.size(16.dp),
                                            )
                                        },
                                        colors = assistChipColors,
                                        border = AssistChipDefaults.assistChipBorder(
                                            enabled = true,
                                            borderColor = chipUnselectedBorderColor,
                                        ),
                                        shape = RoundedCornerShape(12.dp),
                                        contentPadding = AppHeaderChipContentPadding,
                                    )
                                }
                                if (uiState.selectedSubmissionMonth != null) {
                                    val formattedMonth = remember(
                                        uiState.selectedSubmissionMonth,
                                        uiState.userSettings.preferredLanguage,
                                    ) {
                                        formatYearMonthForDisplay(
                                            uiState.selectedSubmissionMonth,
                                            uiState.userSettings.preferredLanguage,
                                        )
                                    }
                                    AssistChip(
                                        onClick = onClearMonthFilter,
                                        label = {
                                            Text(
                                                stringResource(
                                                    R.string.filter_prefix,
                                                    formattedMonth,
                                                )
                                            )
                                        },
                                        trailingIcon = {
                                            Icon(
                                                imageVector = Icons.Rounded.Close,
                                                contentDescription = stringResource(R.string.clear_checklist_filter),
                                                modifier = Modifier.size(16.dp),
                                            )
                                        },
                                        colors = assistChipColors,
                                        border = AssistChipDefaults.assistChipBorder(
                                            enabled = true,
                                            borderColor = chipUnselectedBorderColor,
                                        ),
                                        shape = RoundedCornerShape(12.dp),
                                        contentPadding = AppHeaderChipContentPadding,
                                    )
                                }
                            }
                        }

                        val statuses = listOf("All", "SIGNED", "COMPLETED", "IN_PROGRESS")

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState())
                                .padding(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            statuses.forEach { status ->
                                val isSelected = if (status == "All") {
                                    uiState.selectedSubmissionStatus == null || uiState.selectedSubmissionStatus.equals(
                                        "All",
                                        ignoreCase = true
                                    )
                                } else {
                                    uiState.selectedSubmissionStatus.equals(
                                        status,
                                        ignoreCase = true
                                    )
                                }

                                val labelText = when (status) {
                                    "All" -> stringResource(R.string.status_all)
                                    "SIGNED" -> stringResource(R.string.status_signed)
                                    "COMPLETED" -> stringResource(R.string.status_completed)
                                    "IN_PROGRESS" -> stringResource(R.string.status_in_progress)
                                    "PENDING" -> stringResource(R.string.status_pending)
                                    else -> status
                                }

                                FilterChip(
                                    selected = isSelected,
                                    onClick = {
                                        onStatusFilterChange(if (status == "All") null else status)
                                    },
                                    label = { Text(labelText) },
                                    colors = chipColors,
                                    border = FilterChipDefaults.filterChipBorder(
                                        enabled = true,
                                        selected = isSelected,
                                        borderColor = chipUnselectedBorderColor,
                                        selectedBorderColor = Color.White.copy(alpha = 0.6f),
                                    ),
                                    shape = RoundedCornerShape(14.dp),
                                    contentPadding = AppHeaderChipContentPadding,
                                )
                            }
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState())
                                .padding(horizontal = 16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            val isQuestionSortSelected = activeSort.questionId != null
                            FilterChip(
                                selected = isQuestionSortSelected,
                                onClick = { isSortDialogVisible = true },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.Sort,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(
                                            R.string.sort_prefix,
                                            activeSortLabel
                                        ),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                },
                                colors = chipColors,
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = isQuestionSortSelected,
                                    borderColor = chipUnselectedBorderColor,
                                    selectedBorderColor = Color.White.copy(alpha = 0.6f),
                                ),
                                shape = RoundedCornerShape(14.dp),
                                contentPadding = AppHeaderChipContentPadding,
                            )

                            FilterChip(
                                selected = true,
                                onClick = onToggleSortDirection,
                                leadingIcon = {
                                    Icon(
                                        imageVector = if (isAscSort) Icons.Rounded.ArrowUpward else Icons.Rounded.ArrowDownward,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(
                                            if (isAscSort) R.string.sort_direction_asc_short
                                            else R.string.sort_direction_desc_short
                                        )
                                    )
                                },
                                colors = chipColors,
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = true,
                                    borderColor = chipUnselectedBorderColor,
                                    selectedBorderColor = Color.White.copy(alpha = 0.6f),
                                ),
                                shape = RoundedCornerShape(12.dp),
                                contentPadding = AppHeaderChipContentPadding,
                            )

                            if (uiState.isSubmissionSortOverridden) {
                                AssistChip(
                                    onClick = onResetSortToDefault,
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Rounded.Refresh,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp),
                                        )
                                    },
                                    label = { Text(stringResource(R.string.sort_reset_default)) },
                                    colors = assistChipColors,
                                    border = AssistChipDefaults.assistChipBorder(
                                        enabled = true,
                                        borderColor = chipUnselectedBorderColor,
                                    ),
                                    shape = RoundedCornerShape(12.dp),
                                    contentPadding = AppHeaderChipContentPadding,
                                )
                            }
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f),
                ) {
                    if (uiState.submissions.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                                ),
                                border = cardBorder,
                                elevation = cardElevation,
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(24.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center,
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.FactCheck,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f),
                                        modifier = Modifier.size(80.dp),
                                    )
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Text(
                                        text = stringResource(R.string.no_submissions_recorded),
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = stringResource(R.string.no_submissions_hint),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        textAlign = TextAlign.Center,
                                    )
                                }
                            }
                        }
                    } else {
                        val overviewQuestionsByChecklist = remember(
                            uiState.allQuestions,
                            activeSort.questionId
                        ) {
                            val grouped = uiState.allQuestions.groupBy { it.checklistid }
                            val sortQId = activeSort.questionId
                            grouped.mapValues { (_, questions) ->
                                val baseOverview = questions.filter {
                                    !it.displayInOverview.equals("NO", ignoreCase = true) &&
                                            !it.displayInOverview.equals(
                                                "false",
                                                ignoreCase = true
                                            ) &&
                                            !it.displayInOverview.equals("0", ignoreCase = true)
                                }
                                val sortQ = sortQId?.let { id -> questions.find { it.id == id } }
                                if (sortQ != null && baseOverview.none { it.id == sortQ.id }) {
                                    listOf(sortQ) + baseOverview
                                } else {
                                    baseOverview
                                }
                            }
                        }

                        val answersBySubmission = remember(uiState.answers) {
                            uiState.answers
                                .groupBy { it.submissionid }
                                .mapValues { (_, list) -> list.associateBy { it.questionid } }
                        }

                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(
                                start = 16.dp,
                                top = 8.dp,
                                end = 16.dp,
                                bottom = if (uiState.selectedChecklistForSubmissions != null) 88.dp else 16.dp,
                            ),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                        items(
                            items = uiState.submissions,
                            key = { it.id },
                            contentType = { "submission" },
                        ) { submission ->
                            val checklistTitle = checklistMap[submission.checklistid]?.title ?: "Checklist #${submission.checklistid}"
                            val overviewQuestions =
                                overviewQuestionsByChecklist[submission.checklistid].orEmpty()
                            val subAnswers = answersBySubmission[submission.id].orEmpty()

                            val overviewItemsText = remember(
                                submission.id,
                                overviewQuestions,
                                subAnswers,
                                uiState.userSettings.preferredLanguage,
                                activeSort.questionId
                            ) {
                                val itemStrings = overviewQuestions.mapNotNull { q ->
                                    val answer = subAnswers[q.id]
                                    val rawValue = answer?.value
                                    if (!rawValue.isNullOrBlank()) {
                                        val formattedValue = when (q.type.lowercase()) {
                                            "checkbox" -> if (rawValue.equals(
                                                    "true",
                                                    ignoreCase = true
                                                ) || rawValue.equals(
                                                    "yes",
                                                    ignoreCase = true
                                                ) || rawValue.equals("ja", ignoreCase = true)
                                            ) "✓" else rawValue

                                            "date" -> DateUtil.formatDateForDisplay(
                                                rawValue,
                                                uiState.userSettings.preferredLanguage
                                            )

                                            "date_time", "datetime" -> DateUtil.formatDateTimeForDisplay(
                                                rawValue,
                                                uiState.userSettings.preferredLanguage
                                            )

                                            "number" -> DateUtil.formatNumberForPdf(
                                                rawValue,
                                                uiState.userSettings.preferredLanguage
                                            )

                                            else -> rawValue
                                        }
                                        val forceTitleForActiveSort =
                                            q.id == activeSort.questionId &&
                                                    (q.displayInOverview.equals(
                                                        "NO",
                                                        ignoreCase = true
                                                    ) ||
                                                            q.displayInOverview.equals(
                                                                "false",
                                                                ignoreCase = true
                                                            ) ||
                                                            q.displayInOverview.equals(
                                                                "0",
                                                                ignoreCase = true
                                                            ))
                                        if (forceTitleForActiveSort ||
                                            q.displayInOverview.equals(
                                                "TITLE_VALUE",
                                                ignoreCase = true
                                            ) || q.displayInOverview.equals("1", ignoreCase = true)
                                        ) {
                                            "${q.title}: $formattedValue"
                                        } else {
                                            formattedValue
                                        }
                                    } else null
                                }
                                itemStrings.joinToString(" / ")
                            }

                            SubmissionItem(
                                submission = submission,
                                checklistTitle = checklistTitle,
                                overviewText = overviewItemsText,
                                preferredLang = uiState.userSettings.preferredLanguage,
                                hasPdfFile = submission.id in existingPdfIds,
                                onExportPdfClick = { onExportPdfClick(submission) },
                                onSignPdfClick = { onSignPdfClick(submission) },
                                onExportSqlClick = { onExportSqlClick(submission) },
                                onEditClick = { onEditSubmissionClick(submission) },
                                onDeleteClick = { onDeleteSubmissionClick(submission) },
                            )
                        }

                        if (uiState.totalMatchingSubmissionsCount > uiState.submissions.size) {
                            item {
                                Button(
                                    onClick = onLoadMoreClick,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp),
                                ) {
                                    Text(
                                        text = pluralStringResource(
                                            R.plurals.load_more_submissions,
                                            uiState.submissions.size,
                                            uiState.submissions.size,
                                            uiState.totalMatchingSubmissionsCount
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        if (uiState.submissionToDelete != null) {
            DeleteSubmissionConfirmationDialog(
                submission = uiState.submissionToDelete,
                onDismiss = onDismissDeleteSubmissionDialog,
                onConfirmDelete = onConfirmDeleteSubmission,
            )
        }

            if (isSortDialogVisible) {
                val groupedQuestions = remember(
                    uiState.selectedChecklistForSubmissions,
                    uiState.allQuestions,
                    uiState.allChecklists,
                    uiState.checklists,
                    uiState.languageSubmissions,
                ) {
                    val selectedChecklist = uiState.selectedChecklistForSubmissions
                    if (selectedChecklist != null) {
                        val qs = uiState.allQuestions
                            .filter {
                                it.checklistid == selectedChecklist.id &&
                                        !it.type.equals("header", ignoreCase = true)
                            }
                            .sortedWith(compareBy<ChecklistQuestionEntity> { it.sortno }.thenBy { it.id })
                        if (qs.isNotEmpty()) listOf(selectedChecklist to qs) else emptyList()
                    } else {
                        val checklistIdsWithSubmissions =
                            uiState.languageSubmissions.map { it.checklistid }.toSet()
                        val sortCandidateChecklists =
                            (uiState.allChecklists.filter { it.id in checklistIdsWithSubmissions } + uiState.checklists)
                                .distinctBy { it.id }
                        sortCandidateChecklists
                            .sortedWith(
                                compareByDescending<ChecklistEntity> { it.id in checklistIdsWithSubmissions }
                                    .thenBy { it.title.lowercase(Locale.getDefault()) }
                            )
                            .mapNotNull { checklist ->
                                val qs = uiState.allQuestions
                                    .filter {
                                        it.checklistid == checklist.id &&
                                                !it.type.equals("header", ignoreCase = true)
                                    }
                                    .sortedWith(compareBy<ChecklistQuestionEntity> { it.sortno }.thenBy { it.id })
                                if (qs.isNotEmpty()) checklist to qs else null
                            }
                    }
                }

                SubmissionSortDialog(
                    currentSort = uiState.activeSubmissionSort,
                    defaultSort = uiState.defaultSubmissionSort,
                    groupedQuestions = groupedQuestions,
                    showChecklistHeaders = uiState.selectedChecklistForSubmissions == null,
                    onDismiss = { isSortDialogVisible = false },
                    onApply = { questionId, direction ->
                        onSortChange(questionId, direction)
                        isSortDialogVisible = false
                    },
                )
            }
        }
    }
}

@Composable
fun SubmissionItem(
    submission: ChecklistSubmissionEntity,
    checklistTitle: String,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier,
    overviewText: String = "",
    preferredLang: String = "en",
    hasPdfFile: Boolean = false,
    onExportPdfClick: () -> Unit = {},
    onSignPdfClick: () -> Unit = {},
    onExportSqlClick: () -> Unit = {},
) {
    val appearance = LocalAppAppearance.current
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val cardContainerColor = appearance.logCardColor
    val cardContentColor = appearance.logCardContentColor
    val cardBorder = if (isDark) {
        BorderStroke(1.dp, DarkCardBorderGold)
    } else {
        BorderStroke(1.dp, Color(0xFFCBD5E1))
    }
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onEditClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = cardContainerColor,
            contentColor = cardContentColor,
        ),
        border = cardBorder,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    ) {
        BoxWithConstraints {
            val isTablet = maxWidth > 600.dp

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
            ) {
                val submissionStatusText = when (submission.status.uppercase()) {
                    "All" -> stringResource(R.string.status_all)
                    "SIGNED" -> stringResource(R.string.status_signed)
                    "COMPLETED" -> stringResource(R.string.status_completed)
                    "IN_PROGRESS" -> stringResource(R.string.status_in_progress)
                    "PENDING" -> stringResource(R.string.status_pending)
                    else -> submission.status
                }

                if (isTablet) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Schedule,
                            contentDescription = null,
                            tint = cardContentColor.copy(alpha = 0.7f),
                            modifier = Modifier.size(18.dp),
                        )
                        Text(
                            text = DateUtil.formatDateByLanguage(submission.date, preferredLang),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = appearance.titleFontWeight,
                            color = cardContentColor,
                            maxLines = 1,
                        )
                        Text(
                            text = "/",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = cardContentColor.copy(alpha = 0.5f),
                        )
                        Text(
                            text = checklistTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = cardContentColor,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f),
                        )
                        AssistChip(
                            onClick = {},
                            label = { Text(submissionStatusText, fontWeight = FontWeight.Bold) },
                            colors = AssistChipDefaults.assistChipColors(
                                containerColor = MaterialTheme.colorScheme.surface,
                                labelColor = MaterialTheme.colorScheme.onSurface
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.Schedule,
                                contentDescription = null,
                                tint = cardContentColor.copy(alpha = 0.7f),
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = " " + DateUtil.formatDateByLanguage(
                                    submission.date,
                                    preferredLang
                                ),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = cardContentColor,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }

                        AssistChip(
                            onClick = {},
                            label = { Text(submissionStatusText, fontWeight = FontWeight.Bold) },
                            colors = AssistChipDefaults.assistChipColors(
                                containerColor = MaterialTheme.colorScheme.surface,
                                labelColor = MaterialTheme.colorScheme.onSurface
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                    Text(
                        text = checklistTitle,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = cardContentColor,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 0.dp),
                        lineHeight = MaterialTheme.typography.titleMedium.lineHeight * 0.9f
                    )
                }

                if (!submission.notes.isNullOrBlank()) {
                    Text(
                        text = submission.notes,
                        style = MaterialTheme.typography.bodyMedium,
                        color = cardContentColor,
                        fontWeight = FontWeight.Normal,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(top = 0.dp),
                        lineHeight = MaterialTheme.typography.bodyMedium.lineHeight * 0.9f
                    )
                }

                if (overviewText.isNotBlank()) {
                    val isLightTheme = MaterialTheme.colorScheme.surface.luminance() >= 0.5f
                    Spacer(modifier = Modifier.height(6.dp))
                    Surface(
                        color = if (isLightTheme) Color.White else MaterialTheme.colorScheme.surface,
                        border = if (isLightTheme) null else BorderStroke(1.dp, Color.White),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = overviewText,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = if (isLightTheme) Color.Black else Color.White,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        )
                    }
                }

                // Status chip moved to the top row in both modes now

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 0.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                // Left group: Edit and Delete
                Row(
                    horizontalArrangement = Arrangement.spacedBy(0.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(onClick = onEditClick) {
                        Icon(
                            imageVector = Icons.Rounded.Edit,
                            contentDescription = stringResource(R.string.edit_submission),
                            tint = cardContentColor,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    if (submission.status.equals("COMPLETED", ignoreCase = true)) {
                        IconButton(onClick = onSignPdfClick) {
                            Icon(
                                imageVector = Icons.Rounded.Draw,
                                contentDescription = stringResource(R.string.sign_pdf),
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }

                    if (!submission.status.equals("SIGNED", ignoreCase = true)) {
                        IconButton(onClick = onDeleteClick) {
                            Icon(
                                imageVector = Icons.Rounded.Delete,
                                contentDescription = stringResource(R.string.delete),
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }

                    if (hasPdfFile) {
                        IconButton(onClick = onExportPdfClick) {
                            Icon(
                                imageVector = Icons.Rounded.PictureAsPdf,
                                contentDescription = stringResource(R.string.pdf_report),
                                tint = cardContentColor,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                }

                // Right group: PDF report
                Row(
                    horizontalArrangement = Arrangement.spacedBy(0.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                }
            }
            } // end Column
        } // end BoxWithConstraints
    }
}

@Composable
fun DeleteSubmissionConfirmationDialog(
    submission: ChecklistSubmissionEntity,
    onDismiss: () -> Unit,
    onConfirmDelete: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = Modifier.darkGoldDialogBorder(RoundedCornerShape(20.dp)),
        title = {
            Text(
                text = stringResource(R.string.delete_submission_title),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
        },
        text = {
            Text(
                text = stringResource(R.string.delete_submission_message),
                style = MaterialTheme.typography.bodyLarge,
            )
        },
        confirmButton = {
            Button(
                onClick = onConfirmDelete,
                colors = appDeleteButtonColors(),
                shape = RoundedCornerShape(12.dp),
            ) {
                Text(stringResource(R.string.delete))
            }
        },
        dismissButton = {
            AppInactiveButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancel))
            }
        },
        shape = RoundedCornerShape(20.dp),
    )
}

@Composable
private fun SubmissionSortDialog(
    currentSort: SubmissionSortSpec,
    defaultSort: SubmissionSortSpec,
    groupedQuestions: List<Pair<ChecklistEntity, List<ChecklistQuestionEntity>>>,
    showChecklistHeaders: Boolean,
    onDismiss: () -> Unit,
    onApply: (questionId: String?, direction: SubmissionSortDirection) -> Unit,
) {
    var selectedQuestionId by remember(currentSort) { mutableStateOf(currentSort.questionId) }
    var selectedDirection by remember(currentSort) { mutableStateOf(currentSort.direction) }

    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = Modifier.darkGoldDialogBorder(RoundedCornerShape(20.dp)),
        title = {
            Text(
                text = stringResource(R.string.sort_submissions_title),
                fontWeight = FontWeight.Bold,
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    FilterChip(
                        selected = selectedDirection == SubmissionSortDirection.ASC,
                        onClick = { selectedDirection = SubmissionSortDirection.ASC },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.ArrowUpward,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                            )
                        },
                        label = { Text(stringResource(R.string.sort_direction_asc_short)) },
                        colors = appFilterChipColors(),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f),
                    )
                    FilterChip(
                        selected = selectedDirection == SubmissionSortDirection.DESC,
                        onClick = { selectedDirection = SubmissionSortDirection.DESC },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.ArrowDownward,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                            )
                        },
                        label = { Text(stringResource(R.string.sort_direction_desc_short)) },
                        colors = appFilterChipColors(),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f),
                    )
                }

                HorizontalDivider()

                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 320.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    item(key = "sort_by_date", contentType = "sort_option") {
                        SortOptionRow(
                            title = stringResource(R.string.sort_by_date),
                            subtitle = if (defaultSort.questionId == null) {
                                stringResource(R.string.sort_default_tag)
                            } else {
                                null
                            },
                            selected = selectedQuestionId == null,
                            onClick = { selectedQuestionId = null },
                        )
                    }

                    groupedQuestions.forEach { group ->
                        val checklist = group.first
                        val questions = group.second
                        if (showChecklistHeaders) {
                            item(key = "header_${checklist.id}", contentType = "checklist_header") {
                                Text(
                                    text = checklist.title,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(top = 10.dp, bottom = 4.dp),
                                )
                            }
                        }

                        items(
                            items = questions,
                            key = { "q_${it.id}" },
                            contentType = { "sort_option" },
                        ) { question ->
                            val typeLabel = getAnswerTypeLabel(question.type)
                            val isDefault = defaultSort.questionId == question.id
                            val subtitle = if (isDefault) {
                                "$typeLabel • ${stringResource(R.string.sort_default_tag)}"
                            } else {
                                typeLabel
                            }
                            SortOptionRow(
                                title = question.title,
                                subtitle = subtitle,
                                selected = selectedQuestionId == question.id,
                                onClick = { selectedQuestionId = question.id },
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onApply(selectedQuestionId, selectedDirection) },
                shape = RoundedCornerShape(12.dp),
            ) {
                Text(stringResource(R.string.apply))
            }
        },
        dismissButton = {
            AppInactiveButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancel))
            }
        },
        shape = RoundedCornerShape(20.dp),
    )
}

@Composable
private fun SortOptionRow(
    title: String,
    subtitle: String?,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val appearance = LocalAppAppearance.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(if (selected) appearance.activeButtonColor else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 4.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        RadioButton(
            selected = selected,
            onClick = onClick,
            colors = if (selected) {
                RadioButtonDefaults.colors(
                    selectedColor = appearance.activeButtonContentColor,
                    unselectedColor = appearance.activeButtonContentColor,
                )
            } else {
                RadioButtonDefaults.colors()
            },
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (selected) FontWeight.SemiBold else appearance.textFontWeight,
                color = if (selected) appearance.activeButtonContentColor else Color.Unspecified,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (selected) {
                        appearance.activeButtonContentColor.copy(alpha = 0.85f)
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

private fun formatSubmissionTimestamp(timestamp: Long): String {
    val formatter = SimpleDateFormat("MMM dd, yyyy • HH:mm", Locale.getDefault())
    return formatter.format(Date(timestamp))
}

private fun formatYearMonthForDisplay(yearMonth: String, preferredLang: String): String {
    val parts = yearMonth.split("-")
    val year = parts.getOrNull(0)?.toIntOrNull() ?: return yearMonth
    val month = parts.getOrNull(1)?.toIntOrNull()?.takeIf { it in 1..12 } ?: return yearMonth
    val locale = when {
        preferredLang.startsWith("de", ignoreCase = true) -> Locale.GERMAN
        preferredLang.startsWith("es", ignoreCase = true) -> Locale.forLanguageTag("es")
        preferredLang.startsWith("fr", ignoreCase = true) -> Locale.FRENCH
        else -> Locale.ENGLISH
    }
    val calendar = java.util.Calendar.getInstance().apply {
        clear()
        set(year, month - 1, 1)
    }
    val shortMonth = SimpleDateFormat("MMM", locale).format(calendar.time).trimEnd('.')
    return "$shortMonth $year"
}

@Preview(showBackground = true)
@Composable
fun SubmissionsOverviewScreenPreview() {
    MyChecksTheme {
        SubmissionsOverviewScreen(
            uiState = ChecklistUiState(
                submissions = listOf(
                    ChecklistSubmissionEntity(
                        id = "1",
                        checklistid = "1",
                        status = "COMPLETED",
                        inspector = "John Doe",
                        notes = "All safety guards passed inspection.",
                        date = "Today()",
                        timestamp = System.currentTimeMillis(),
                    )
                ),
            ),
            onSearchQueryChange = {},
            onUserMessageShown = {},
            onBackClick = {},
            onEditSubmissionClick = {},
            onDeleteSubmissionClick = {},
            onDismissDeleteSubmissionDialog = {},
            onConfirmDeleteSubmission = {},
        )
    }
}
