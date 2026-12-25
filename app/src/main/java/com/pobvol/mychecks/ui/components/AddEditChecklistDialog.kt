/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.PopupProperties
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.local.CategoryEntity
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.ui.screens.EditableFieldDropdownTrailingIcon
import com.pobvol.mychecks.ui.screens.EditableFieldHeaderLabel
import com.pobvol.mychecks.ui.screens.EditableOutlinedTextField
import com.pobvol.mychecks.ui.screens.appPrimaryButtonColors
import com.pobvol.mychecks.ui.theme.AppInactiveButton
import com.pobvol.mychecks.ui.theme.MyChecksTheme
import com.pobvol.mychecks.ui.theme.appFilterChipColors
import com.pobvol.mychecks.ui.theme.darkGoldDialogBorder

@Composable
fun AddEditChecklistDialog(
    checklistToEdit: ChecklistEntity?,
    availableCategories: List<CategoryEntity> = emptyList(),
    availableChecklists: List<ChecklistEntity> = emptyList(),
    preferredLanguage: String = "en",
    onDismiss: () -> Unit,
    onSave: (title: String, language: String, description: String, category: String, icon: String, templateChecklistId: String?) -> Unit
) {
    val resolvedInitialCategory = remember(availableCategories, checklistToEdit) {
        val current = checklistToEdit?.category?.trim().orEmpty()
        if (current.isBlank()) {
            null
        } else {
            com.pobvol.mychecks.data.local.AppDatabase.resolveCategoryDisplayTitle(
                current,
                availableCategories
            )
        }
    }

    val categoriesList = remember(availableCategories, resolvedInitialCategory) {
        val dbCategories = availableCategories.map { it.title.ifBlank { it.category } }
        val base = if (dbCategories.isEmpty()) listOf("UVV", "Health") else dbCategories
        val current = resolvedInitialCategory.orEmpty()
        if (current.isNotBlank() && base.none { it.equals(current, ignoreCase = true) }) {
            listOf(current) + base
        } else {
            base
        }
    }

    var title by remember(checklistToEdit) { mutableStateOf(checklistToEdit?.title ?: "") }
    var language by remember(
        checklistToEdit,
        preferredLanguage
    ) { mutableStateOf(checklistToEdit?.language ?: preferredLanguage) }
    var description by remember(checklistToEdit) { mutableStateOf(checklistToEdit?.description ?: "") }
    var category by remember(checklistToEdit, resolvedInitialCategory) {
        mutableStateOf(
            resolvedInitialCategory?.takeIf { it.isNotBlank() }
                ?: categoriesList.firstOrNull()
                ?: "UVV"
        )
    }
    var icon by remember(checklistToEdit) { mutableStateOf(checklistToEdit?.icon ?: "") }
    var selectedTemplateChecklist by remember { mutableStateOf<ChecklistEntity?>(null) }
    var isTitleError by remember { mutableStateOf(false) }
    var isTitleDuplicate by remember { mutableStateOf(false) }
    var templateDropdownExpanded by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = Modifier.darkGoldDialogBorder(RoundedCornerShape(20.dp)),
        title = {
            Text(
                text = if (checklistToEdit == null) stringResource(R.string.add_checklist) else stringResource(R.string.edit_checklist),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 8.dp)
            ) {
                EditableFieldHeaderLabel(
                    text = stringResource(R.string.title_required)
                )
                EditableOutlinedTextField(
                    value = title,
                    onValueChange = {
                        title = it
                        if (it.isNotBlank()) isTitleError = false
                        isTitleDuplicate = false
                    },
                    isError = isTitleError || isTitleDuplicate,
                    supportingText = when {
                        isTitleError -> {
                            {
                                Text(
                                    stringResource(R.string.title_is_required),
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }

                        isTitleDuplicate -> {
                            {
                                Text(
                                    stringResource(R.string.checklist_title_exists),
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }

                        else -> null
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                if (checklistToEdit == null && availableChecklists.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(16.dp))

                    EditableFieldHeaderLabel(
                        text = stringResource(R.string.copy_from_template),
                    )

                    Box(modifier = Modifier.fillMaxWidth()) {
                        EditableOutlinedTextField(
                            value = selectedTemplateChecklist?.title
                                ?: stringResource(R.string.template_none),
                            onValueChange = {},
                            readOnly = true,
                            enabled = false,
                            singleLine = true,
                            trailingIcon = {
                                EditableFieldDropdownTrailingIcon(
                                    expanded = templateDropdownExpanded
                                )
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { templateDropdownExpanded = !templateDropdownExpanded },
                        )

                        DropdownMenu(
                            expanded = templateDropdownExpanded,
                            onDismissRequest = { templateDropdownExpanded = false },
                            properties = PopupProperties(focusable = false),
                        ) {
                            DropdownMenuItem(
                                text = { Text(stringResource(R.string.template_none)) },
                                onClick = {
                                    selectedTemplateChecklist = null
                                    templateDropdownExpanded = false
                                }
                            )
                            availableChecklists.forEach { cl ->
                                DropdownMenuItem(
                                    text = { Text(cl.title) },
                                    onClick = {
                                        selectedTemplateChecklist = cl
                                        templateDropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = stringResource(R.string.category_label),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    categoriesList.forEach { cat ->
                        FilterChip(
                            selected = category.equals(cat, ignoreCase = true),
                            onClick = { category = cat },
                            label = { Text(cat, style = MaterialTheme.typography.labelMedium) },
                            colors = appFilterChipColors(),
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                EditableFieldHeaderLabel(
                    text = stringResource(R.string.description_label)
                )
                EditableOutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    minLines = 3,
                    maxLines = 5,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val trimmedTitle = title.trim()
                    val duplicate = availableChecklists.any {
                        it.id != checklistToEdit?.id && it.title.trim()
                            .equals(trimmedTitle, ignoreCase = true)
                    }
                    if (trimmedTitle.isBlank()) {
                        isTitleError = true
                    } else if (duplicate) {
                        isTitleDuplicate = true
                    } else {
                        onSave(
                            trimmedTitle,
                            language,
                            description,
                            category,
                            icon,
                            selectedTemplateChecklist?.id
                        )
                    }
                },
                colors = appPrimaryButtonColors(),
                shape = RoundedCornerShape(12.dp)
            ) {
                if (checklistToEdit != null) {
                    Icon(
                        imageVector = Icons.Rounded.Save,
                        contentDescription = null,
                        modifier = Modifier.padding(end = 4.dp),
                    )
                }
                Text(if (checklistToEdit == null) stringResource(R.string.add) else stringResource(R.string.save))
            }
        },
        dismissButton = {
            AppInactiveButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancel))
            }
        },
        shape = RoundedCornerShape(20.dp)
    )
}

@Preview
@Composable
fun AddChecklistDialogPreview() {
    MyChecksTheme {
        AddEditChecklistDialog(
            checklistToEdit = null,
            onDismiss = {},
            onSave = { _, _, _, _, _, _ -> }
        )
    }
}

@Preview
@Composable
fun EditChecklistDialogPreview() {
    MyChecksTheme {
        AddEditChecklistDialog(
            checklistToEdit = ChecklistEntity(
                id = "1",
                title = "Shopping List",
                language = "en",
                description = "Milk, Eggs, Bread",
                category = "Personal",
                icon = "Null"
            ),
            onDismiss = {},
            onSave = { _, _, _, _, _, _ -> }
        )
    }
}
