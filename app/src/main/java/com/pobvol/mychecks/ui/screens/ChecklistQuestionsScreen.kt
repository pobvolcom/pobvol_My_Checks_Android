/*
 *  Copyright © Volker Pobloth, pobvol Software Services. Developed with Google Android Studio and Gemini
 */

package com.pobvol.mychecks.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.HelpCenter
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.DragIndicator
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.ui.ChecklistUiState
import com.pobvol.mychecks.ui.components.AddEditQuestionDialog
import com.pobvol.mychecks.ui.components.DeleteQuestionConfirmationDialog
import com.pobvol.mychecks.ui.components.dragDropReorderContainer
import com.pobvol.mychecks.ui.components.rememberReorderableLazyListState
import com.pobvol.mychecks.ui.theme.MyChecksTheme
import com.pobvol.mychecks.util.OverviewSummaryUtil

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChecklistQuestionsScreen(
    checklist: ChecklistEntity,
    uiState: ChecklistUiState,
    onBackClick: () -> Unit,
    onAddQuestionClick: () -> Unit,
    onEditQuestionClick: (ChecklistQuestionEntity) -> Unit,
    onDeleteQuestionClick: (ChecklistQuestionEntity) -> Unit,
    onDismissAddEditQuestionDialog: () -> Unit,
    onSaveQuestion: (title: String, description: String, type: String, options: String, required: Boolean, sortno: Int, minValue: Double?, maxValue: Double?, pos: String?, displayInOverview: String, showInCharts: Boolean, sortInOverview: String) -> Unit,
    onDismissDeleteQuestionDialog: () -> Unit,
    onConfirmDeleteQuestion: () -> Unit,
    onUserMessageShown: () -> Unit,
    modifier: Modifier = Modifier,
    onOpenHelpClick: () -> Unit = {},
    onMoveQuestionUp: (ChecklistQuestionEntity) -> Unit = {},
    onMoveQuestionDown: (ChecklistQuestionEntity) -> Unit = {},
    onReorderQuestions: (List<ChecklistQuestionEntity>) -> Unit = {},
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val listState = rememberLazyListState()
    val reorderState = rememberReorderableLazyListState(
        items = uiState.questionsForSelectedChecklist,
        lazyListState = listState,
        itemKey = { it.id },
        onReorder = onReorderQuestions,
    )

    BackHandler(onBack = onBackClick)

    LaunchedEffect(uiState.userMessage) {
        uiState.userMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            onUserMessageShown()
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.Start) {
                        Text(
                            text = stringResource(R.string.checklist_questions_title),
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = checklist.title,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.back_to_checklists),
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

                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                ),
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddQuestionClick,
                shape = CircleShape,
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = stringResource(R.string.add_question),
                )
            }
        },
        snackbarHost = { com.pobvol.mychecks.ui.components.CustomSnackbarHost(hostState = snackbarHostState) },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            if (uiState.questionsForSelectedChecklist.isEmpty()) {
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
                            imageVector = Icons.AutoMirrored.Rounded.HelpCenter,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f),
                            modifier = Modifier.size(80.dp),
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = stringResource(R.string.no_questions_added),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.no_questions_hint),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                    }
                }
            } else {
                LazyColumn(
                    state = listState,
                    modifier = Modifier
                        .fillMaxSize()
                        .dragDropReorderContainer(reorderState),
                    contentPadding = PaddingValues(
                        start = 16.dp,
                        top = 16.dp,
                        end = 16.dp,
                        bottom = 88.dp,
                    ),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    itemsIndexed(
                        items = reorderState.displayItems,
                        key = { _, question -> question.id },
                        contentType = { _, question -> question.type.lowercase() },
                    ) { index, question ->
                        val isDragged = reorderState.isItemDragged(question.id)
                        val dragScale by animateFloatAsState(
                            targetValue = if (isDragged) 1.02f else 1f,
                            label = "questionDragScale",
                        )
                        val dragElevation by animateDpAsState(
                            targetValue = if (isDragged) 10.dp else 2.dp,
                            label = "questionDragElevation",
                        )
                        val itemModifier = Modifier
                            .then(if (isDragged) Modifier else Modifier.animateItem())
                            .zIndex(if (isDragged) 1f else 0f)
                            .graphicsLayer {
                                translationY = if (isDragged) reorderState.draggedDistance else 0f
                                scaleX = dragScale
                                scaleY = dragScale
                            }
                        QuestionItem(
                            question = question,
                            allQuestions = reorderState.displayItems,
                            allDatabaseQuestions = uiState.allQuestions,
                            allChecklists = uiState.allChecklists,
                            isFirst = index == 0,
                            isLast = index == reorderState.displayItems.lastIndex,
                            displaySortNo = if (reorderState.isDragging) index + 1 else question.sortno,
                            isDragged = isDragged,
                            elevation = dragElevation,
                            onMoveUpClick = { onMoveQuestionUp(question) },
                            onMoveDownClick = { onMoveQuestionDown(question) },
                            onEditClick = { onEditQuestionClick(question) },
                            onDeleteClick = { onDeleteQuestionClick(question) },
                            modifier = itemModifier,
                        )
                    }
                }
            }
        }

        if (uiState.isAddEditQuestionDialogVisible) {
            val checklistLangPrefix = checklist.language.trim().take(2)
            val referencedChecklistId = uiState.questionToEdit?.options?.trim()
            val selectableChecklists = remember(
                uiState.allChecklists,
                checklist.id,
                checklistLangPrefix,
                referencedChecklistId,
            ) {
                uiState.allChecklists.filter { cl ->
                    cl.id != checklist.id && (
                            cl.language.trim().take(2)
                                .equals(checklistLangPrefix, ignoreCase = true) ||
                                    cl.id == referencedChecklistId
                            )
                }
            }
            AddEditQuestionDialog(
                questionToEdit = uiState.questionToEdit,
                existingQuestions = uiState.questionsForSelectedChecklist,
                allQuestions = uiState.allQuestions,
                availableChecklists = selectableChecklists,
                currentChecklistId = checklist.id,
                onDismiss = onDismissAddEditQuestionDialog,
                onSave = onSaveQuestion,
            )
        }

        if (uiState.questionToDelete != null) {
            DeleteQuestionConfirmationDialog(
                question = uiState.questionToDelete,
                onDismiss = onDismissDeleteQuestionDialog,
                onConfirmDelete = onConfirmDeleteQuestion,
            )
        }
    }
}

@Composable
fun QuestionItem(
    question: ChecklistQuestionEntity,
    allQuestions: List<ChecklistQuestionEntity>,
    isFirst: Boolean,
    isLast: Boolean,
    onMoveUpClick: () -> Unit,
    onMoveDownClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier,
    allDatabaseQuestions: List<ChecklistQuestionEntity> = emptyList(),
    allChecklists: List<ChecklistEntity> = emptyList(),
    displaySortNo: Int = question.sortno,
    isDragged: Boolean = false,
    elevation: Dp = 2.dp,
) {
    val otherStyle = com.pobvol.mychecks.ui.theme.LocalAppAppearance.current.otherCardStyle
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isDragged) {
                MaterialTheme.colorScheme.surfaceContainerHigh
            } else {
                MaterialTheme.colorScheme.surfaceContainerLow
            },
            contentColor = otherStyle.textColor,
        ),
        border = if (isDragged) {
            BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
        } else {
            null
        },
        elevation = CardDefaults.cardElevation(defaultElevation = elevation),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                val titleDisplay = question.title
                Text(
                    text = titleDisplay,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = otherStyle.titleFontWeight,
                    color = otherStyle.resolvedTitleColor(otherStyle.textColor),
                    modifier = Modifier.weight(1f),
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
            ) {
                AssistChip(
                    onClick = {},
                    label = { Text(getAnswerTypeLabel(question.type)) },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        labelColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    ),
                    shape = RoundedCornerShape(12.dp),
                )
                if (question.type.lowercase() != "header" && question.type.lowercase() != "formula") {
                    AssistChip(
                        onClick = {},
                        label = {
                            Text(
                                if (question.required) stringResource(R.string.required) else stringResource(
                                    R.string.optional
                                )
                            )
                        },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = if (question.required) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.tertiaryContainer,
                            labelColor = if (question.required) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onTertiaryContainer,
                        ),
                        shape = RoundedCornerShape(12.dp),
                    )
                }
                val isSortAsc = question.sortInOverview.equals("ASC", ignoreCase = true)
                val isSortDesc = question.sortInOverview.equals("DESC", ignoreCase = true)
                if ((isSortAsc || isSortDesc) && question.type.lowercase() != "header") {
                    AssistChip(
                        onClick = onEditClick,
                        leadingIcon = {
                            Icon(
                                imageVector = if (isSortAsc) Icons.Rounded.ArrowUpward else Icons.Rounded.ArrowDownward,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                            )
                        },
                        label = {
                            Text(
                                stringResource(
                                    if (isSortAsc) R.string.sort_badge_asc else R.string.sort_badge_desc
                                )
                            )
                        },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            labelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            leadingIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        ),
                        shape = RoundedCornerShape(12.dp),
                    )
                }
            }

            if (!question.description.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = question.description,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = otherStyle.textFontWeight,
                    color = otherStyle.textColor,
                )
            }

            if (question.type.lowercase() == "formula") {
                val cfg = com.pobvol.mychecks.util.FormulaUtil.parse(question.options)
                if (cfg != null) {
                    val nameA = allQuestions.find { it.id == cfg.fieldAId }?.title ?: "?"
                    val nameB = if (cfg.operation.isLookupOperation) {
                        allDatabaseQuestions.find { it.id == cfg.fieldBId }?.title
                            ?: allQuestions.find { it.id == cfg.fieldBId }?.title
                            ?: "?"
                    } else {
                        allQuestions.find { it.id == cfg.fieldBId }?.title ?: "?"
                    }
                    val formulaText = if (cfg.operation.isLookupOperation) {
                        "$nameA → $nameB"
                    } else {
                        val opSymbol = when (cfg.operation) {
                            com.pobvol.mychecks.util.FormulaOperation.ADD -> "+"
                            com.pobvol.mychecks.util.FormulaOperation.MUL -> "×"
                            com.pobvol.mychecks.util.FormulaOperation.DIV -> "÷"
                            com.pobvol.mychecks.util.FormulaOperation.SUB,
                            com.pobvol.mychecks.util.FormulaOperation.TIME_DIFF,
                            com.pobvol.mychecks.util.FormulaOperation.LOOKUP -> "−"
                        }
                        val unitSuffix =
                            if (!cfg.operation.isTimeOperation && cfg.unit.isNotBlank()) " (${cfg.unit})" else ""
                        "$nameA $opSymbol $nameB$unitSuffix"
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = formulaText,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            } else if (question.type.lowercase() == "number" && !question.options.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "${stringResource(R.string.default_value_label)}: ${question.options}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                )
            } else if ((question.type.lowercase() == "combobox" || question.type.lowercase() == "multiselect") && !question.options.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "${stringResource(R.string.options)}: ${question.options}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                )
            } else if (question.type.equals(
                    OverviewSummaryUtil.OTHER_CHECKLIST_TYPE,
                    ignoreCase = true
                ) && !question.options.isNullOrBlank()
            ) {
                val sourceTitle = allChecklists
                    .find { it.id == question.options.trim() }
                    ?.title
                    ?: stringResource(R.string.other_checklist_deleted)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "${stringResource(R.string.answer_type_other_checklist)}: $sourceTitle",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    IconButton(
                        onClick = onMoveUpClick,
                        enabled = !isFirst,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ArrowUpward,
                            contentDescription = stringResource(R.string.move_question_up),
                            tint = if (!isFirst) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.38f),
                            modifier = Modifier.size(28.dp),
                        )
                    }
                    IconButton(
                        onClick = onMoveDownClick,
                        enabled = !isLast,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.ArrowDownward,
                            contentDescription = stringResource(R.string.move_question_down),
                            tint = if (!isLast) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.38f),
                            modifier = Modifier.size(28.dp),
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    ) {
                        Text(
                            text = "#$displaySortNo",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        )
                    }
                    IconButton(onClick = onEditClick) {
                        Icon(
                            imageVector = Icons.Rounded.Edit,
                            contentDescription = stringResource(R.string.edit_question),
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(28.dp),
                        )
                    }
                    IconButton(onClick = onDeleteClick) {
                        Icon(
                            imageVector = Icons.Rounded.Delete,
                            contentDescription = stringResource(R.string.delete),
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(28.dp),
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DragIndicator,
                        contentDescription = stringResource(R.string.drag_to_reorder),
                        tint = if (isDragged) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                        },
                        modifier = Modifier.size(24.dp),
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChecklistQuestionsScreenPreview() {
    MyChecksTheme {
        ChecklistQuestionsScreen(
            checklist = ChecklistEntity(
                id = "1",
                title = "UVV Safety Inspection",
                language = "en",
                icon = "Null"
            ),
            uiState = ChecklistUiState(
                questionsForSelectedChecklist = listOf(
                    ChecklistQuestionEntity(
                        id = "1",
                        checklistid = "1",
                        sortno = 1,
                        title = "Are all guards in place?",
                        description = "Check machine covers.",
                        type = "checkbox",
                        options = null,
                        required = true,
                    ),
                    ChecklistQuestionEntity(
                        id = "2",
                        checklistid = "1",
                        sortno = 2,
                        title = "Select shift",
                        description = null,
                        type = "combobox",
                        options = "Morning, Evening, Night",
                        required = false,
                    ),
                ),
            ),
            onBackClick = {},
            onAddQuestionClick = {},
            onEditQuestionClick = {},
            onDeleteQuestionClick = {},
            onMoveQuestionUp = {},
            onMoveQuestionDown = {},
            onDismissAddEditQuestionDialog = {},
            onSaveQuestion = { _, _, _, _, _, _, _, _, _, _, _, _ -> },
            onDismissDeleteQuestionDialog = {},
            onConfirmDeleteQuestion = {},
            onUserMessageShown = {},
            onOpenHelpClick = {},
        )
    }
}

@Composable
fun getAnswerTypeLabel(type: String): String {
    return when (type.lowercase()) {
        "header" -> stringResource(R.string.answer_type_header)
        "text" -> stringResource(R.string.answer_type_text)
        "number" -> stringResource(R.string.answer_type_number)
        "date" -> stringResource(R.string.answer_type_date)
        "date_time", "datetime" -> stringResource(R.string.answer_type_date_time)
        "checkbox" -> stringResource(R.string.answer_type_checkbox)
        "combobox" -> stringResource(R.string.answer_type_combobox)
        "multiselect" -> stringResource(R.string.answer_type_multiselect)
        "nfc" -> stringResource(R.string.answer_type_nfc)
        "qr-code", "qrcode" -> stringResource(R.string.answer_type_qr_code)
        "gps" -> stringResource(R.string.answer_type_gps)
        "formula" -> stringResource(R.string.answer_type_formula)
        OverviewSummaryUtil.OTHER_CHECKLIST_TYPE -> stringResource(R.string.answer_type_other_checklist)
        else -> type
    }
}
