/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Help
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.ui.screens.getAnswerTypeLabel
import com.pobvol.mychecks.ui.theme.MyChecksTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditQuestionDialog(
    questionToEdit: ChecklistQuestionEntity?,
    onDismiss: () -> Unit,
    onSave: (title: String, description: String, type: String, options: String, required: Boolean, sortno: Int, minValue: Double?, maxValue: Double?, pos: String?, displayInOverview: String) -> Unit,
    modifier: Modifier = Modifier,
    existingQuestions: List<ChecklistQuestionEntity> = emptyList(),
) {
    var title by remember { mutableStateOf(questionToEdit?.title ?: "") }
    var description by remember { mutableStateOf(questionToEdit?.description ?: "") }
    var type by remember { mutableStateOf(questionToEdit?.type ?: "text") }
    var options by remember { mutableStateOf(questionToEdit?.options ?: "") }
    var required by remember { mutableStateOf(questionToEdit?.required ?: true) }
    var displayInOverview by remember { mutableStateOf(questionToEdit?.displayInOverview ?: "NO") }
    var sortnoText by remember { mutableStateOf(questionToEdit?.sortno?.toString() ?: "") }
    var minValueText by remember { mutableStateOf(questionToEdit?.minValue?.toString() ?: "") }
    var maxValueText by remember { mutableStateOf(questionToEdit?.maxValue?.toString() ?: "") }

    var titleError by remember { mutableStateOf(false) }
    var titleDuplicate by remember { mutableStateOf(false) }
    var typeExpanded by remember { mutableStateOf(false) }

    val answerTypes =
        listOf(
            "header",
            "text",
            "number",
            "date",
            "date_time",
            "checkbox",
            "combobox",
            "multiselect",
            "nfc",
            "qr-code"
        )

    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        icon = {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.Help,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
            )
        },
        title = {
            Text(
                text = if (questionToEdit == null) stringResource(R.string.add_new_question) else stringResource(R.string.edit_question),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = {
                        title = it
                        if (it.isNotBlank()) titleError = false
                        titleDuplicate = false
                    },
                    label = { Text(stringResource(R.string.question_title_required)) },
                    isError = titleError || titleDuplicate,
                    supportingText = when {
                        titleError -> {
                            {
                                Text(
                                    stringResource(R.string.title_cannot_be_empty),
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }

                        titleDuplicate -> {
                            {
                                Text(
                                    stringResource(R.string.question_title_exists),
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }

                        else -> null
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                )

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text(stringResource(R.string.description_optional)) },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3,
                )

                OutlinedTextField(
                    value = sortnoText,
                    onValueChange = { input ->
                        if (input.length <= 5) sortnoText = input.filter { char -> char.isDigit() }
                    },
                    label = { Text(stringResource(R.string.sort_order_optional)) },
                    placeholder = { Text(stringResource(R.string.sort_order_placeholder)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                )

                ExposedDropdownMenuBox(
                    expanded = typeExpanded,
                    onExpandedChange = { typeExpanded = !typeExpanded },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    OutlinedTextField(
                        value = getAnswerTypeLabel(type),
                        onValueChange = {},
                        readOnly = true,
                        label = { Text(stringResource(R.string.answer_type)) },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = typeExpanded) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, true)
                            .fillMaxWidth(),
                    )

                    ExposedDropdownMenu(
                        expanded = typeExpanded,
                        onDismissRequest = { typeExpanded = false },
                    ) {
                        answerTypes.forEach { answerType ->
                            DropdownMenuItem(
                                text = { Text(getAnswerTypeLabel(answerType)) },
                                onClick = {
                                    type = answerType
                                    typeExpanded = false
                                },
                            )
                        }
                    }
                }

                if (type == "number") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        OutlinedTextField(
                            value = minValueText,
                            onValueChange = { minValueText = it.filter { c -> c.isDigit() || c == '-' || c == '.' } },
                            label = { Text("Min Value (Optional)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f),
                            singleLine = true,
                        )
                        OutlinedTextField(
                            value = maxValueText,
                            onValueChange = { maxValueText = it.filter { c -> c.isDigit() || c == '-' || c == '.' } },
                            label = { Text("Max Value (Optional)") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f),
                            singleLine = true,
                        )
                    }
                }

                if (type == "combobox" || type == "multiselect") {
                    OutlinedTextField(
                        value = options,
                        onValueChange = { options = it },
                        label = { Text(stringResource(R.string.options_comma_separated)) },
                        placeholder = { Text(stringResource(R.string.options_placeholder)) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = 3,
                    )
                }

                if (type != "header") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = stringResource(R.string.required_question),
                            style = MaterialTheme.typography.bodyLarge,
                        )
                        Switch(
                            checked = required,
                            onCheckedChange = { required = it },
                        )
                    }

                    var overviewDropdownExpanded by remember { mutableStateOf(false) }
                    val overviewOptions = listOf(
                        "NO" to stringResource(R.string.display_in_overview_no),
                        "VALUE" to stringResource(R.string.display_in_overview_value),
                        "TITLE_VALUE" to stringResource(R.string.display_in_overview_title_value)
                    )
                    val currentDisplayLabel = overviewOptions.find {
                        it.first.equals(
                            displayInOverview,
                            ignoreCase = true
                        )
                    }?.second
                        ?: stringResource(R.string.display_in_overview_no)

                    ExposedDropdownMenuBox(
                        expanded = overviewDropdownExpanded,
                        onExpandedChange = { overviewDropdownExpanded = !overviewDropdownExpanded },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        OutlinedTextField(
                            value = currentDisplayLabel,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text(stringResource(R.string.display_in_overview_label)) },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = overviewDropdownExpanded) },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, true)
                                .fillMaxWidth(),
                        )

                        ExposedDropdownMenu(
                            expanded = overviewDropdownExpanded,
                            onDismissRequest = { overviewDropdownExpanded = false },
                        ) {
                            overviewOptions.forEach { (code, label) ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = label,
                                            fontWeight = if (code.equals(
                                                    displayInOverview,
                                                    ignoreCase = true
                                                )
                                            ) FontWeight.Bold else FontWeight.Normal
                                        )
                                    },
                                    onClick = {
                                        displayInOverview = code
                                        overviewDropdownExpanded = false
                                    },
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val trimmedTitle = title.trim()
                    val duplicate = existingQuestions.any {
                        it.id != questionToEdit?.id && it.title.trim()
                            .equals(trimmedTitle, ignoreCase = true)
                    }
                    if (trimmedTitle.isBlank()) {
                        titleError = true
                    } else if (duplicate) {
                        titleDuplicate = true
                    } else {
                        val sortnoVal = sortnoText.toIntOrNull() ?: 0
                        val minVal = minValueText.toDoubleOrNull()
                        val maxVal = maxValueText.toDoubleOrNull()
                        onSave(
                            trimmedTitle,
                            description,
                            type,
                            options,
                            required,
                            sortnoVal,
                            minVal,
                            maxVal,
                            null,
                            displayInOverview
                        )
                    }
                },
                shape = RoundedCornerShape(12.dp),
            ) {
                Text(stringResource(R.string.save))
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                shape = RoundedCornerShape(12.dp),
            ) {
                Text(stringResource(R.string.cancel))
            }
        },
    )
}

@Preview(showBackground = true)
@Composable
fun AddEditQuestionDialogPreview() {
    MyChecksTheme {
        AddEditQuestionDialog(
            questionToEdit = null,
            onDismiss = {},
            onSave = { _, _, _, _, _, _, _, _, _, _ -> },
        )
    }
}
