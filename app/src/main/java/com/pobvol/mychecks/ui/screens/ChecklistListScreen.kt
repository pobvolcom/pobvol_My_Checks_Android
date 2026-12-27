/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.NoteAdd
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.local.CategoryEntity
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.data.repository.ThemeMode
import com.pobvol.mychecks.ui.ChecklistUiState
import com.pobvol.mychecks.ui.components.AddEditChecklistDialog
import com.pobvol.mychecks.ui.components.ChecklistItem
import com.pobvol.mychecks.ui.components.CopyChecklistDialog
import com.pobvol.mychecks.ui.components.DeleteChecklistConfirmationDialog
import com.pobvol.mychecks.ui.theme.AppHeaderChipContentPadding
import com.pobvol.mychecks.ui.theme.AppInactiveButton
import com.pobvol.mychecks.ui.theme.DarkCardBorderGold
import com.pobvol.mychecks.ui.theme.MyChecksTheme
import com.pobvol.mychecks.ui.theme.appFilterChipColors
import com.pobvol.mychecks.ui.theme.darkGoldDialogBorder

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChecklistListScreen(
    uiState: ChecklistUiState,
    onSearchQueryChange: (String) -> Unit,
    onCategoryFilterChange: (String?) -> Unit,
    onAddClick: () -> Unit,
    onQuestionsClick: (ChecklistEntity) -> Unit,
    onEditClick: (ChecklistEntity) -> Unit,
    onDeleteClick: (ChecklistEntity) -> Unit,
    onDismissAddEditDialog: () -> Unit,
    onSaveChecklist: (title: String, language: String, description: String, category: String, icon: String, templateChecklistId: String?) -> Unit,
    onDismissDeleteDialog: () -> Unit,
    onConfirmDelete: () -> Unit,
    onUserMessageShown: () -> Unit,
    modifier: Modifier = Modifier,
    onSelectChecklist: (ChecklistEntity) -> Unit = {},
    onCopyClick: (ChecklistEntity) -> Unit = {},
    onChartClick: (ChecklistEntity) -> Unit = {},
    onDismissCopyDialog: () -> Unit = {},
    onConfirmCopyChecklist: (sourceChecklist: ChecklistEntity, newTitle: String) -> Unit = { _, _ -> },
    onBackClick: () -> Unit = {},
    onOpenHelpClick: () -> Unit = {},
    onOpenSettingsClick: () -> Unit = {},
    onDismissSettingsDialog: () -> Unit = {},
    onOpenPdfSettingsClick: () -> Unit = {},
    onDismissPdfSettingsDialog: () -> Unit = {},
    onThemeModeSelected: (ThemeMode) -> Unit = {},
    onLanguageSelected: (String) -> Unit = {},
    onUserNameChanged: (String) -> Unit = {},
    onAudioFeedbackChanged: (Boolean) -> Unit = {},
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
    onAddCategory: (String) -> Unit = {},
    onDeleteCategory: (CategoryEntity) -> Unit = {},
    onSignatureCaptured: (String) -> Unit = {},
) {
    val snackbarHostState = remember { SnackbarHostState() }
    var isSearchActive by remember { mutableStateOf(false) }
    var isAddCategoryDialogVisible by remember { mutableStateOf(false) }

    val categories = remember(uiState.categories) {
        val dbCategoryTitles = uiState.categories.map { it.title.ifBlank { it.category } }
        if (dbCategoryTitles.isEmpty()) {
            listOf("All", "UVV", "Health")
        } else {
            listOf("All") + dbCategoryTitles
        }
    }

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

    Box(modifier = modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.checklists),
                                fontWeight = FontWeight.Bold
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

                        IconButton(onClick = onOpenSettingsClick) {
                            Icon(
                                imageVector = Icons.Rounded.Settings,
                                contentDescription = stringResource(R.string.settings_menu),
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
                                contentDescription = stringResource(R.string.search)
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
                    )
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = onAddClick,
                    shape = CircleShape,
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = stringResource(R.string.add_new_checklist)
                    )
                }
            },
            snackbarHost = { com.pobvol.mychecks.ui.components.CustomSnackbarHost(hostState = snackbarHostState) }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                AnimatedVisibility(
                    visible = isSearchActive || uiState.checklistSearchQuery.isNotEmpty(),
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    EditableOutlinedTextField(
                        value = uiState.checklistSearchQuery,
                        onValueChange = onSearchQueryChange,
                        placeholder = { Text(stringResource(R.string.search_checklists_placeholder)) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = null,
                                tint = Color(0xFF1C1B1F),
                            )
                        },
                        trailingIcon = if (uiState.checklistSearchQuery.isNotEmpty()) {
                            {
                                EditableFieldTrailingIconButton(
                                    imageVector = Icons.Rounded.Clear,
                                    contentDescription = stringResource(R.string.clear_search),
                                    onClick = { onSearchQueryChange("") },
                                )
                            }
                        } else null,
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            start = 16.dp,
                            top = if (isSearchActive || uiState.checklistSearchQuery.isNotEmpty()) 4.dp else 12.dp,
                            end = 16.dp,
                        ),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    ),
                    border = cardBorder,
                    elevation = cardElevation,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {

                        categories.forEach { category ->
                            val isSelected = if (category == "All") {
                                uiState.selectedCategory == null || uiState.selectedCategory == "All"
                            } else {
                                uiState.selectedCategory.equals(category, ignoreCase = true)
                            }
                            val displayLabel = if (category == "All") {
                                stringResource(R.string.status_all)
                            } else {
                                category
                            }

                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    if (category == "All") {
                                        onCategoryFilterChange(null)
                                    } else {
                                        onCategoryFilterChange(category)
                                    }
                                },
                                label = { Text(displayLabel) },
                                colors = appFilterChipColors(),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = isSelected,
                                    borderColor = if (isDark) {
                                        Color.White.copy(alpha = 0.45f)
                                    } else {
                                        MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                                    },
                                    selectedBorderColor = Color.White.copy(alpha = 0.6f),
                                ),
                                shape = RoundedCornerShape(14.dp),
                                contentPadding = AppHeaderChipContentPadding,
                            )
                        }

                        /* Button to add new categories has been disabled by author. Creates errors!
                        AssistChip(
                            onClick = { isAddCategoryDialogVisible = true },
                            label = { Text(stringResource(R.string.add_category)) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Add,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                )
                            },
                            shape = RoundedCornerShape(12.dp),
                        )
                         */

                    }
                }

            if (isAddCategoryDialogVisible) {
                var newCategoryName by remember { mutableStateOf("") }
                var isError by remember { mutableStateOf(false) }

                AlertDialog(
                    onDismissRequest = { isAddCategoryDialogVisible = false },
                    modifier = Modifier.darkGoldDialogBorder(RoundedCornerShape(20.dp)),
                    title = { Text(stringResource(R.string.add_new_category), fontWeight = FontWeight.Bold) },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            EditableFieldHeaderLabel(
                                text = stringResource(R.string.category_name),
                            )
                            EditableOutlinedTextField(
                                value = newCategoryName,
                                onValueChange = {
                                    newCategoryName = it
                                    if (it.isNotBlank()) isError = false
                                },
                                isError = isError,
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                            )
                            if (isError) {
                                Text(stringResource(R.string.category_name_empty), color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    },
                    confirmButton = {
                        Button(
                            onClick = {
                                if (newCategoryName.isBlank()) {
                                    isError = true
                                } else {
                                    onAddCategory(newCategoryName.trim())
                                    isAddCategoryDialogVisible = false
                                }
                            },
                            shape = RoundedCornerShape(12.dp),
                        ) {
                            Text(stringResource(R.string.add))
                        }
                    },
                    dismissButton = {
                        AppInactiveButton(onClick = { isAddCategoryDialogVisible = false }) {
                            Text(stringResource(R.string.cancel))
                        }
                    },
                    shape = RoundedCornerShape(20.dp),
                )
            }

            if (uiState.checklists.isEmpty()) {
                EmptyStateView(
                    isFiltering = uiState.searchQuery.isNotEmpty() || (uiState.selectedCategory != null && uiState.selectedCategory != "All"),
                    onAddClick = onAddClick,
                    onClearFilter = {
                        onSearchQueryChange("")
                        onCategoryFilterChange(null)
                    },
                    cardBorder = cardBorder,
                    cardElevation = cardElevation,
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f)
                )
            } else {
                val submissionCountByChecklist = remember(uiState.allSubmissions) {
                    uiState.allSubmissions.groupingBy { it.checklistid }.eachCount()
                }
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(
                        start = 16.dp,
                        top = 12.dp,
                        end = 16.dp,
                        bottom = 88.dp,
                    ),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = uiState.checklists,
                        key = { it.id },
                        contentType = { "checklist" },
                    ) { checklist ->
                        val subCount = submissionCountByChecklist[checklist.id] ?: 0
                        val categoryDisplayTitle = remember(checklist.category, uiState.categories) {
                            com.pobvol.mychecks.data.local.AppDatabase.resolveCategoryDisplayTitle(
                                checklist.category,
                                uiState.categories
                            )
                        }
                        ChecklistItem(
                            checklist = checklist,
                            categoryDisplayTitle = categoryDisplayTitle,
                            submissionCount = subCount,
                            onSelectChecklist = onSelectChecklist,
                            onQuestionsClick = onQuestionsClick,
                            onEditClick = onEditClick,
                            onDeleteClick = onDeleteClick,
                            onCopyClick = onCopyClick,
                            onChartClick = onChartClick,
                        )
                    }
                }
            }
        }

        if (uiState.isAddEditDialogVisible) {
            AddEditChecklistDialog(
                checklistToEdit = uiState.checklistToEdit,
                availableCategories = uiState.categories,
                availableChecklists = uiState.allChecklists,
                preferredLanguage = uiState.userSettings.preferredLanguage,
                onDismiss = onDismissAddEditDialog,
                onSave = onSaveChecklist
            )
        }

        if (uiState.checklistToDelete != null) {
            DeleteChecklistConfirmationDialog(
                checklist = uiState.checklistToDelete,
                onDismiss = onDismissDeleteDialog,
                onConfirmDelete = onConfirmDelete
            )
        }

        if (uiState.checklistToCopy != null) {
            CopyChecklistDialog(
                sourceChecklist = uiState.checklistToCopy,
                onDismiss = onDismissCopyDialog,
                onCopy = { newTitle ->
                    onConfirmCopyChecklist(uiState.checklistToCopy, newTitle)
                }
            )
        }


        }
    }
}

@Composable
private fun EmptyStateView(
    isFiltering: Boolean,
    onAddClick: () -> Unit,
    onClearFilter: () -> Unit,
    cardBorder: BorderStroke,
    cardElevation: androidx.compose.material3.CardElevation,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            ),
            border = cardBorder,
            elevation = cardElevation,
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = if (isFiltering) Icons.Rounded.SearchOff else Icons.AutoMirrored.Rounded.NoteAdd,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.75f),
                    modifier = Modifier.size(72.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = if (isFiltering) stringResource(R.string.no_matching_checklists) else stringResource(
                        R.string.no_checklists_found
                    ),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (isFiltering) {
                        "Try searching for something else or clear active filters."
                    } else {
                        stringResource(R.string.empty_checklists_hint)
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))

                if (isFiltering) {
                    Button(
                        onClick = onClearFilter,
                        colors = appPrimaryButtonColors(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(stringResource(R.string.clear_filters))
                    }
                } else {
                    Button(
                        onClick = onAddClick,
                        colors = appPrimaryButtonColors(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = null,
                            modifier = Modifier.padding(end = 4.dp)
                        )
                        Text(stringResource(R.string.add_checklist))
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChecklistListScreenPreview() {
    MyChecksTheme {
        ChecklistListScreen(
            uiState = ChecklistUiState(
                checklists = listOf(
                    ChecklistEntity(
                        id = "1",
                        title = "UVV Safety Inspection",
                        language = "en",
                        description = "Monthly safety check for equipment.",
                        category = "UVV",
                        icon = null
                    ),
                    ChecklistEntity(
                        id = "2",
                        title = "Health & Hygiene Check",
                        language = "en",
                        description = "Daily hygiene protocol.",
                        category = "Health",
                        icon = null
                    )
                ),
                categories = listOf(
                    CategoryEntity(id = 1, category = "UVV", title = "UVV"),
                    CategoryEntity(id = 2, category = "Health", title = "Health")
                )
            ),
            onSearchQueryChange = {},
            onCategoryFilterChange = {},
            onAddClick = {},
            onQuestionsClick = {},
            onEditClick = {},
            onDeleteClick = {},
            onDismissAddEditDialog = {},
            onSaveChecklist = { _, _, _, _, _, _ -> },
            onDismissDeleteDialog = {},
            onConfirmDelete = {},
            onUserMessageShown = {},
            onOpenHelpClick = {},
        )
    }
}
