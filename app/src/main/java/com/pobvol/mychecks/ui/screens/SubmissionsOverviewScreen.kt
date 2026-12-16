/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.FactCheck
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Draw
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.local.CategoryEntity
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.data.local.ChecklistSubmissionEntity
import com.pobvol.mychecks.data.repository.ThemeMode
import com.pobvol.mychecks.ui.ChecklistUiState
import com.pobvol.mychecks.ui.theme.MyChecksTheme
import com.pobvol.mychecks.util.DateUtil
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
    val checklistMap = remember(uiState.checklists) {
        uiState.checklists.associateBy { it.id }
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

    BackHandler(onBack = onBackClick)

    LaunchedEffect(uiState.userMessage) {
        uiState.userMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            onUserMessageShown()
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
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
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = stringResource(R.string.submissions),
                            fontWeight = FontWeight.Bold,
                        )
                    }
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
                            contentDescription = if (isSearchActive) stringResource(R.string.clear_search) else stringResource(R.string.search)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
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
                OutlinedTextField(
                    value = uiState.submissionSearchQuery,
                    onValueChange = onSearchQueryChange,
                    placeholder = { Text(stringResource(R.string.search_submissions)) },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    trailingIcon = {
                        if (uiState.submissionSearchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchQueryChange("") }) {
                                Icon(Icons.Rounded.Close, contentDescription = stringResource(R.string.clear_search))
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                )
            }

            if (uiState.selectedChecklistForSubmissions != null || uiState.selectedSubmissionMonth != null) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 2.dp),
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
                            shape = RoundedCornerShape(12.dp),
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
                            shape = RoundedCornerShape(12.dp),
                        )
                    }
                }
            }

            val statuses = listOf("All", "SIGNED", "COMPLETED", "IN_PROGRESS")

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                statuses.forEach { status ->
                    val isSelected = if (status == "All") {
                        uiState.selectedSubmissionStatus == null || uiState.selectedSubmissionStatus.equals("All", ignoreCase = true)
                    } else {
                        uiState.selectedSubmissionStatus.equals(status, ignoreCase = true)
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
                        shape = RoundedCornerShape(12.dp),
                    )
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
                        Column(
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
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(
                            items = uiState.submissions,
                            key = { it.id },
                        ) { submission ->
                            val checklistTitle = checklistMap[submission.checklistid]?.title ?: "Checklist #${submission.checklistid}"

                            val overviewQuestions =
                                remember(submission.checklistid, uiState.allQuestions) {
                                    uiState.allQuestions.filter {
                                        it.checklistid == submission.checklistid &&
                                                !it.displayInOverview.equals(
                                                    "NO",
                                                    ignoreCase = true
                                                ) &&
                                                !it.displayInOverview.equals(
                                                    "false",
                                                    ignoreCase = true
                                                ) &&
                                                !it.displayInOverview.equals("0", ignoreCase = true)
                                    }
                                }

                            val overviewItemsText = remember(
                                submission.id,
                                overviewQuestions,
                                uiState.answers,
                                uiState.userSettings.preferredLanguage
                            ) {
                                val itemStrings = overviewQuestions.mapNotNull { q ->
                                    val answer =
                                        uiState.answers.find { it.submissionid == submission.id && it.questionid == q.id }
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
                                        if (q.displayInOverview.equals(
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
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onEditClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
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
                            tint = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f),
                            modifier = Modifier.size(18.dp),
                        )
                        Text(
                            text = DateUtil.formatDateByLanguage(submission.date, preferredLang),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            maxLines = 1,
                        )
                        Text(
                            text = "/",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.5f),
                        )
                        Text(
                            text = checklistTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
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
                                tint = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f),
                                modifier = Modifier.size(16.dp),
                            )
                            Text(
                                text = " " + DateUtil.formatDateByLanguage(
                                    submission.date,
                                    preferredLang
                                ),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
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
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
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
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        fontWeight = FontWeight.Normal,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(top = 0.dp),
                        lineHeight = MaterialTheme.typography.bodyMedium.lineHeight * 0.9f
                    )
                }

                if (overviewText.isNotBlank()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Surface(
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = overviewText,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                            lineHeight = MaterialTheme.typography.bodySmall.lineHeight * 0.95f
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
                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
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
                                tint = MaterialTheme.colorScheme.onSecondaryContainer,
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
            TextButton(
                onClick = onConfirmDelete,
                colors = ButtonDefaults.textButtonColors(
                    contentColor = MaterialTheme.colorScheme.error,
                ),
            ) {
                Text(stringResource(R.string.delete))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancel))
            }
        },
        shape = RoundedCornerShape(20.dp),
    )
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
