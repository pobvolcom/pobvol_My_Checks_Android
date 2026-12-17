/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.HelpCenter
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.local.ChecklistAnswerEntity
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.data.local.ChecklistSubmissionEntity
import com.pobvol.mychecks.ui.AnswerInput
import com.pobvol.mychecks.ui.ChecklistUiState
import com.pobvol.mychecks.ui.theme.MyChecksTheme
import com.pobvol.mychecks.util.DateUtil
import com.pobvol.mychecks.util.FormulaUtil
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubmissionDetailScreen(
    submission: ChecklistSubmissionEntity,
    checklist: ChecklistEntity?,
    uiState: ChecklistUiState,
    onBackClick: () -> Unit,
    onSaveSubmission: (updatedSubmission: ChecklistSubmissionEntity, updatedAnswers: Map<String, AnswerInput>) -> Unit,
    onUserMessageShown: () -> Unit,
    modifier: Modifier = Modifier,
    onOpenHelpClick: () -> Unit = {},
    onNfcTagConsumed: () -> Unit = {},
) {
    val snackbarHostState = remember { SnackbarHostState() }

    var inspectorName by remember(submission) { mutableStateOf(submission.inspector ?: "") }
    var inspectionLocation by remember(submission) {
        mutableStateOf(
            submission.location ?: uiState.userSettings.pdfDefaultLocation
        )
    }
    var status by remember(submission) { mutableStateOf(submission.status) }
    var notes by remember(submission) { mutableStateOf(submission.notes ?: "") }
    val datePattern = when {
        uiState.userSettings.preferredLanguage.startsWith("de", ignoreCase = true) -> "dd.MM.yyyy"
        uiState.userSettings.preferredLanguage.startsWith(
            "es",
            ignoreCase = true
        ) || uiState.userSettings.preferredLanguage.startsWith(
            "fr",
            ignoreCase = true
        ) -> "dd/MM/yyyy"

        else -> "MM/dd/yyyy"
    }
    var checkDate by remember(submission) {
        mutableStateOf(
            DateUtil.formatDateByLanguage(
                submission.date,
                uiState.userSettings.preferredLanguage
            )
                .ifBlank { DateUtil.getCurrentDateForLanguage(uiState.userSettings.preferredLanguage) })
    }

    val answersMap = remember(submission.id) {
        mutableStateMapOf<String, AnswerInput>()
    }

    LaunchedEffect(submission.id, uiState.answers, uiState.questionsForSelectedChecklist) {
        if (answersMap.isEmpty()) {
            val existingMap =
                uiState.answers.filter { it.submissionid == submission.id }.associate {
                    it.questionid to AnswerInput(
                        value = it.value,
                        notes = it.notes ?: "",
                        imageUri = it.imagePath,
                        imagePath = it.imagePath,
                        pictureSize = it.pictureSize,
                    )
                }
            answersMap.putAll(existingMap)

            uiState.questionsForSelectedChecklist.forEach { q ->
                if (q.type.lowercase() == "combobox") {
                    val options = q.options?.split(",")?.map { it.trim() }?.filter { it.isNotBlank() } ?: emptyList()
                    if (options.isNotEmpty()) {
                        val current = answersMap[q.id] ?: AnswerInput()
                        if (current.value.isBlank()) {
                            answersMap[q.id] = current.copy(value = options.first())
                        }
                    }
                }
            }
        }
    }

    val nonFormulaQuestionIds = remember(uiState.questionsForSelectedChecklist) {
        uiState.questionsForSelectedChecklist
            .filterNot { it.type.equals("formula", ignoreCase = true) }
            .map { it.id }
    }
    val formulaInputsSnapshot =
        nonFormulaQuestionIds.map { id -> id to (answersMap[id]?.value ?: "") }
    LaunchedEffect(
        uiState.questionsForSelectedChecklist,
        uiState.userSettings.preferredLanguage,
        formulaInputsSnapshot,
    ) {
        if (uiState.questionsForSelectedChecklist.any {
                it.type.equals(
                    "formula",
                    ignoreCase = true
                )
            }) {
            val evaluated = FormulaUtil.evaluateAllFormulas(
                questions = uiState.questionsForSelectedChecklist,
                answerValues = answersMap.mapValues { it.value.value },
                preferredLang = uiState.userSettings.preferredLanguage,
            )
            evaluated.forEach { (qId, computedValue) ->
                val current = answersMap[qId] ?: AnswerInput()
                if (current.value != computedValue) {
                    answersMap[qId] = current.copy(value = computedValue)
                }
            }
        }
    }

    var activeNfcQuestionId by remember { mutableStateOf<String?>(null) }

    BackHandler(onBack = onBackClick)

    LaunchedEffect(uiState.userMessage) {
        uiState.userMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            onUserMessageShown()
        }
    }

    LaunchedEffect(uiState.scannedNfcTag) {
        uiState.scannedNfcTag?.let { tag ->
            if (tag.isNotBlank()) {
                val targetId = activeNfcQuestionId ?: uiState.questionsForSelectedChecklist
                    .find { it.type.lowercase() == "nfc" && (answersMap[it.id]?.value.isNullOrBlank()) }?.id
                ?: uiState.questionsForSelectedChecklist.find { it.type.lowercase() == "nfc" }?.id
                ?: uiState.questionsForSelectedChecklist.firstOrNull()?.id

                if (targetId != null) {
                    val current = answersMap[targetId] ?: AnswerInput()
                    answersMap[targetId] = current.copy(value = tag)
                }
                onNfcTagConsumed()
            }
        }
    }

    val localizedStatus = when (status.uppercase()) {
        "SIGNED" -> stringResource(R.string.status_signed)
        "COMPLETED" -> stringResource(R.string.status_completed)
        "IN_PROGRESS" -> stringResource(R.string.status_in_progress)
        "PENDING" -> stringResource(R.string.status_pending)
        else -> status
    }
    val baseTitle = checklist?.title ?: "Submission #${submission.id}"
    val titleWithStatus = "$baseTitle ($localizedStatus)"

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        //text = titleWithStatus,
                        text = "",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.back),
                        )
                    }
                },
                actions = {
                    /*
                    IconButton(onClick = onOpenHelpClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Help,
                            contentDescription = stringResource(R.string.help),
                        )
                    }
                    */

                    Button(
                        onClick = {
                            val currentLang = uiState.userSettings.preferredLanguage
                            val isoDate = DateUtil.toIsoDate(checkDate, currentLang)
                            val updatedSubmission = submission.copy(
                                inspector = inspectorName.ifBlank { null },
                                location = inspectionLocation.ifBlank { null },
                                date = isoDate.ifBlank {
                                    SimpleDateFormat(
                                        "yyyy-MM-dd",
                                        Locale.US
                                    ).format(Date())
                                },
                                status = status,
                                notes = notes.ifBlank { null },
                            )
                            onSaveSubmission(updatedSubmission, answersMap.toMap())
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.padding(end = 8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Save,
                            contentDescription = null,
                            modifier = Modifier.padding(end = 4.dp),
                        )
                        Text(stringResource(R.string.save_changes))
                    }

                    /*
                    IconButton(
                        onClick = {
                            PdfExporter.generateAndOpenSubmissionPdf(
                                context = context,
                                submission = submission,
                                checklist = checklist,
                                questions = uiState.questionsForSelectedChecklist,
                                answers = uiState.answers,
                            )
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PictureAsPdf,
                            contentDescription = stringResource(R.string.export_pdf_report),
                        )
                    }
                     */

                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                ),
            )
        },
        snackbarHost = { com.pobvol.mychecks.ui.components.CustomSnackbarHost(hostState = snackbarHostState) },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Header item: Title and subtitle in scroll area
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp, vertical = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = stringResource(R.string.submission_detail_title),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = titleWithStatus,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.Medium,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )

                    /*
                    if (validationError != null) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = validationError!!,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                     */

                }
            }

            // Header item: Inspector & Notes Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.submission_details_header),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )

                        OutlinedTextField(
                            value = inspectorName,
                            onValueChange = { inspectorName = it },
                            label = { Text(stringResource(R.string.inspector_user_name)) },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                        )

                        OutlinedTextField(
                            value = inspectionLocation,
                            onValueChange = { inspectionLocation = it },
                            label = { Text(stringResource(R.string.inspection_location)) },
                            placeholder = { Text(stringResource(R.string.pdf_default_location_label)) },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                        )

                        var showDatePicker by remember { mutableStateOf(false) }

                        if (showDatePicker) {
                            val datePickerState = rememberDatePickerState(
                                initialSelectedDateMillis = remember(checkDate) {
                                    try {
                                        val sanitizedDate =
                                            if (checkDate.length >= 8 && checkDate.count { it == '.' || it == '/' || it == '-' } == 2) {
                                                val parts = checkDate.split(Regex("[./-]"))
                                                if (parts.size >= 3 && parts[2].length == 2) {
                                                    checkDate.replace(parts[2], "20${parts[2]}")
                                                } else {
                                                    checkDate
                                                }
                                            } else {
                                                checkDate
                                            }
                                        val sdf =
                                            SimpleDateFormat(datePattern, Locale.getDefault())
                                        sdf.parse(sanitizedDate)?.time ?: System.currentTimeMillis()
                                    } catch (_: Exception) {
                                        System.currentTimeMillis()
                                    }
                                }
                            )

                            DatePickerDialog(
                                onDismissRequest = { showDatePicker = false },
                                confirmButton = {
                                    TextButton(
                                        onClick = {
                                            datePickerState.selectedDateMillis?.let { millis ->
                                                val calendar =
                                                    Calendar.getInstance(TimeZone.getTimeZone("UTC"))
                                                calendar.timeInMillis = millis
                                                val formattedDate = SimpleDateFormat(
                                                    datePattern,
                                                    Locale.getDefault()
                                                ).format(calendar.time)
                                                checkDate = formattedDate
                                            }
                                            showDatePicker = false
                                        }
                                    ) {
                                        Text(stringResource(R.string.add))
                                    }
                                },
                                dismissButton = {
                                    TextButton(onClick = { showDatePicker = false }) {
                                        Text(stringResource(R.string.cancel))
                                    }
                                }
                            ) {
                                DatePicker(state = datePickerState)
                            }
                        }

                        OutlinedTextField(
                            value = checkDate,
                            onValueChange = { },
                            readOnly = true,
                            label = { Text(stringResource(R.string.check_date)) },
                            trailingIcon = {
                                IconButton(onClick = { showDatePicker = true }) {
                                    Icon(
                                        imageVector = Icons.Rounded.CalendarToday,
                                        contentDescription = stringResource(R.string.check_date),
                                    )
                                }
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .focusProperties { canFocus = false }
                                .clickable { showDatePicker = true },
                        )

                        /*
                        ExposedDropdownMenuBox(
                            expanded = statusExpanded,
                            onExpandedChange = { statusExpanded = !statusExpanded },
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            OutlinedTextField(
                                value = status,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text(stringResource(R.string.status)) },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = statusExpanded) },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .menuAnchor(MenuAnchorType.PrimaryNotEditable, true)
                                    .fillMaxWidth(),
                            )

                            ExposedDropdownMenu(
                                expanded = statusExpanded,
                                onDismissRequest = { statusExpanded = false },
                            ) {
                                availableStatuses.forEach { itemStatus ->
                                    DropdownMenuItem(
                                        text = { Text(itemStatus) },
                                        onClick = {
                                            status = itemStatus
                                            statusExpanded = false
                                        },
                                    )
                                }
                            }
                        }
                        */

                        OutlinedTextField(
                            value = notes,
                            onValueChange = { notes = it },
                            label = { Text(stringResource(R.string.notes)) },
                            minLines = 2,
                            maxLines = 4,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            }

            if (uiState.questionsForSelectedChecklist.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.HelpCenter,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f),
                                modifier = Modifier.size(64.dp),
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = stringResource(R.string.no_questions_for_submission),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                }
            } else {
                items(
                    items = uiState.questionsForSelectedChecklist,
                    key = { it.id },
                ) { question ->
                    if (question.type.lowercase() == "header") {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 12.dp, bottom = 4.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                val headerTitleDisplay = question.title
                                Text(
                                    text = headerTitleDisplay,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                if (!question.description.isNullOrBlank()) {
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = question.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(
                                            alpha = 0.8f
                                        )
                                    )
                                }
                            }
                        }
                    } else {
                        val onAnswerChangedForQ = remember(question.id) {
                            { value: String ->
                                val current = answersMap[question.id] ?: AnswerInput()
                                answersMap[question.id] = current.copy(value = value)
                            }
                        }
                        val onNotesChangedForQ = remember(question.id) {
                            { notesVal: String ->
                                val current = answersMap[question.id] ?: AnswerInput()
                                answersMap[question.id] = current.copy(notes = notesVal)
                            }
                        }
                        val onImageChangedForQ = remember(question.id) {
                            { uri: String? ->
                                val current = answersMap[question.id] ?: AnswerInput()
                                answersMap[question.id] = current.copy(
                                    imageUri = uri,
                                    imagePath = if (uri == null) null else current.imagePath
                                )
                            }
                        }
                        val onActivateNfcScanForQ = remember(question.id) {
                            {
                                activeNfcQuestionId = question.id
                            }
                        }
                        val onPictureSizeChangedForQ = remember(question.id) {
                            { size: String ->
                                val current = answersMap[question.id] ?: AnswerInput()
                                answersMap[question.id] = current.copy(pictureSize = size)
                            }
                        }

                        AnswerQuestionItem(
                            question = question,
                            currentAnswer = answersMap[question.id]?.value ?: "",
                            onAnswerChanged = onAnswerChangedForQ,
                            currentNotes = answersMap[question.id]?.notes ?: "",
                            onNotesChanged = onNotesChangedForQ,
                            currentImageUri = answersMap[question.id]?.imageUri
                                ?: answersMap[question.id]?.imagePath,
                            onImageChanged = onImageChangedForQ,
                            isActiveNfcTarget = (activeNfcQuestionId == question.id),
                            onActivateNfcScan = onActivateNfcScanForQ,
                            textBlocks = uiState.textBlocks,
                            currentPictureSize = answersMap[question.id]?.pictureSize ?: "medium",
                            onPictureSizeChanged = onPictureSizeChangedForQ,
                            preferredLang = uiState.userSettings.preferredLanguage,
                        )
                    }
                }
            }

            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(0.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            val context = LocalContext.current
                            /*
                            OutlinedButton(
                                onClick = {
                                    PdfExporter.generateAndOpenSubmissionPdf(
                                        context = context,
                                        submission = submission,
                                        checklist = checklist,
                                        questions = uiState.questionsForSelectedChecklist,
                                        answers = uiState.answers,
                                    )

                                },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.PictureAsPdf,
                                    contentDescription = null,
                                    modifier = Modifier.padding(end = 4.dp),
                                )
                                Text(stringResource(R.string.pdf_report))
                            }
                            */


                            Button(
                                onClick = {
                                    val updatedSubmission = submission.copy(
                                        inspector = inspectorName.ifBlank { null },
                                        date = checkDate.ifBlank { SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date()) },
                                        status = status,
                                        notes = notes.ifBlank { null },
                                    )
                                    onSaveSubmission(updatedSubmission, answersMap.toMap())
                                },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Save,
                                    contentDescription = null,
                                    modifier = Modifier.padding(end = 4.dp),
                                )
                                Text(stringResource(R.string.save_changes))
                            }

                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SubmissionDetailScreenPreview() {
    MyChecksTheme {
        SubmissionDetailScreen(
            submission = ChecklistSubmissionEntity(
                id = "1",
                checklistid = "1",
                status = "COMPLETED",
                inspector = "John Doe",
                notes = "Sample notes",
                date = "Today()",
            ),
            checklist = ChecklistEntity(
                id = "1",
                title = "UVV Inspection",
                language = "en",
                icon = "Null"
            ),
            uiState = ChecklistUiState(
                questionsForSelectedChecklist = listOf(
                    ChecklistQuestionEntity(
                        id = "1",
                        checklistid = "1",
                        title = "Guards checked?",
                        description = null,
                        type = "checkbox",
                        options = null,
                    )
                ),
                answers = listOf(
                    ChecklistAnswerEntity(
                        id = "1",
                        submissionid = "1",
                        questionid = "1",
                        value = "true",
                        notes = "Checked ok"
                    )
                )
            ),
            onBackClick = {},
            onOpenHelpClick = {},
            onSaveSubmission = { _, _ -> },
            onUserMessageShown = {},
        )
    }
}
