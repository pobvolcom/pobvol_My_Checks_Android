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
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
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
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.ui.screens.EditableFieldDropdownTrailingIcon
import com.pobvol.mychecks.ui.screens.EditableFieldHeaderLabel
import com.pobvol.mychecks.ui.screens.EditableOutlinedTextField
import com.pobvol.mychecks.ui.screens.appPrimaryButtonColors
import com.pobvol.mychecks.ui.screens.getAnswerTypeLabel
import com.pobvol.mychecks.ui.theme.AppInactiveButton
import com.pobvol.mychecks.ui.theme.MyChecksTheme
import com.pobvol.mychecks.ui.theme.darkGoldDialogBorder
import com.pobvol.mychecks.util.FormulaConfig
import com.pobvol.mychecks.util.FormulaOperation
import com.pobvol.mychecks.util.FormulaTimeFormat
import com.pobvol.mychecks.util.FormulaUtil
import com.pobvol.mychecks.util.OverviewSummaryUtil

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditQuestionDialog(
    questionToEdit: ChecklistQuestionEntity?,
    onDismiss: () -> Unit,
    onSave: (title: String, description: String, type: String, options: String, required: Boolean, sortno: Int, minValue: Double?, maxValue: Double?, pos: String?, displayInOverview: String, showInCharts: Boolean, sortInOverview: String) -> Unit,
    modifier: Modifier = Modifier,
    existingQuestions: List<ChecklistQuestionEntity> = emptyList(),
    allQuestions: List<ChecklistQuestionEntity> = emptyList(),
    availableChecklists: List<ChecklistEntity> = emptyList(),
    currentChecklistId: String? = null,
) {
    val initialFormula = remember(questionToEdit?.id, questionToEdit?.options) {
        if (questionToEdit?.type.equals("formula", ignoreCase = true)) {
            FormulaUtil.parse(questionToEdit?.options) ?: FormulaConfig()
        } else {
            FormulaConfig()
        }
    }

    var title by remember { mutableStateOf(questionToEdit?.title ?: "") }
    var description by remember { mutableStateOf(questionToEdit?.description ?: "") }
    var type by remember { mutableStateOf(questionToEdit?.type ?: "text") }
    var options by remember {
        mutableStateOf(
            if (questionToEdit?.type.equals("combobox", ignoreCase = true) ||
                questionToEdit?.type.equals("multiselect", ignoreCase = true)
            ) {
                questionToEdit?.options ?: ""
            } else {
                ""
            }
        )
    }
    var defaultNumberText by remember {
        mutableStateOf(
            if (questionToEdit?.type.equals("number", ignoreCase = true)) {
                questionToEdit?.options?.trim() ?: ""
            } else {
                ""
            }
        )
    }
    var defaultNumberError by remember { mutableStateOf(false) }
    var required by remember { mutableStateOf(questionToEdit?.required ?: true) }
    var displayInOverview by remember { mutableStateOf(questionToEdit?.displayInOverview ?: "NO") }
    var showInCharts by remember { mutableStateOf(questionToEdit?.showInCharts ?: true) }
    var sortInOverview by remember { mutableStateOf(questionToEdit?.sortInOverview ?: "NONE") }
    var sortnoText by remember { mutableStateOf(questionToEdit?.sortno?.toString() ?: "") }
    var minValueText by remember { mutableStateOf(questionToEdit?.minValue?.toString() ?: "") }
    var maxValueText by remember { mutableStateOf(questionToEdit?.maxValue?.toString() ?: "") }

    var formulaOperation by remember { mutableStateOf(initialFormula.operation) }
    var formulaFieldAId by remember { mutableStateOf(initialFormula.fieldAId) }
    var formulaFieldBId by remember { mutableStateOf(initialFormula.fieldBId) }
    var formulaUnit by remember { mutableStateOf(initialFormula.unit) }
    var formulaDecimals by remember { mutableStateOf(initialFormula.decimals) }
    var formulaTimeFormat by remember { mutableStateOf(initialFormula.timeFormat) }

    var selectedOtherChecklistId by remember {
        mutableStateOf(
            if (questionToEdit?.type.equals(
                    OverviewSummaryUtil.OTHER_CHECKLIST_TYPE,
                    ignoreCase = true
                )
            ) {
                questionToEdit?.options?.trim() ?: ""
            } else {
                ""
            }
        )
    }
    var otherChecklistError by remember { mutableStateOf(false) }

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
            "qr-code",
            "gps",
            "formula",
            OverviewSummaryUtil.OTHER_CHECKLIST_TYPE,
        )

    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = modifier.darkGoldDialogBorder(RoundedCornerShape(20.dp)),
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
                Column(modifier = Modifier.fillMaxWidth()) {
                    EditableFieldHeaderLabel(
                        text = stringResource(R.string.question_title_required),
                    )
                    EditableOutlinedTextField(
                        value = title,
                        onValueChange = {
                            title = it
                            if (it.isNotBlank()) titleError = false
                            titleDuplicate = false
                        },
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
                        modifier = Modifier.fillMaxWidth(),
                    )
                }

                Column(modifier = Modifier.fillMaxWidth()) {
                    EditableFieldHeaderLabel(
                        text = stringResource(R.string.description_optional),
                    )
                    EditableOutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = 3,
                    )
                }

                Column(modifier = Modifier.fillMaxWidth()) {
                    EditableFieldHeaderLabel(
                        text = stringResource(R.string.sort_order_optional),
                    )
                    EditableOutlinedTextField(
                        value = sortnoText,
                        onValueChange = { input ->
                            if (input.length <= 5) sortnoText =
                                input.filter { char -> char.isDigit() }
                        },
                        placeholder = { Text(stringResource(R.string.sort_order_placeholder)) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                    )
                }

                Column(modifier = Modifier.fillMaxWidth()) {
                    EditableFieldHeaderLabel(
                        text = stringResource(R.string.answer_type),
                    )
                    ExposedDropdownMenuBox(
                        expanded = typeExpanded,
                        onExpandedChange = { typeExpanded = !typeExpanded },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        EditableOutlinedTextField(
                            value = getAnswerTypeLabel(type),
                            onValueChange = {},
                            readOnly = true,
                            singleLine = true,
                            trailingIcon = { EditableFieldDropdownTrailingIcon(expanded = typeExpanded) },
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
                                        otherChecklistError = false
                                        typeExpanded = false
                                    },
                                )
                            }
                        }
                    }
                }

                if (type.equals("number", ignoreCase = true)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Bottom,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            EditableFieldHeaderLabel(text = "Min Value (Optional)")
                            EditableOutlinedTextField(
                                value = minValueText,
                                onValueChange = {
                                    minValueText =
                                        it.filter { c -> c.isDigit() || c == '-' || c == '.' || c == ',' }
                                    defaultNumberError = false
                                },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true,
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            EditableFieldHeaderLabel(text = "Max Value (Optional)")
                            EditableOutlinedTextField(
                                value = maxValueText,
                                onValueChange = {
                                    maxValueText =
                                        it.filter { c -> c.isDigit() || c == '-' || c == '.' || c == ',' }
                                    defaultNumberError = false
                                },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true,
                            )
                        }
                    }

                    Column(modifier = Modifier.fillMaxWidth()) {
                        EditableFieldHeaderLabel(
                            text = stringResource(R.string.default_value_optional),
                        )
                        EditableOutlinedTextField(
                            value = defaultNumberText,
                            onValueChange = {
                                defaultNumberText =
                                    it.filter { c -> c.isDigit() || c == '-' || c == '.' || c == ',' }
                                defaultNumberError = false
                            },
                            isError = defaultNumberError,
                            supportingText = if (defaultNumberError) {
                                {
                                    Text(
                                        stringResource(R.string.default_value_invalid),
                                        color = MaterialTheme.colorScheme.error,
                                    )
                                }
                            } else null,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                        )
                    }
                }

                if (type == "combobox" || type == "multiselect") {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        EditableFieldHeaderLabel(
                            text = stringResource(R.string.options_comma_separated),
                        )
                        EditableOutlinedTextField(
                            value = options,
                            onValueChange = { options = it },
                            placeholder = { Text(stringResource(R.string.options_placeholder)) },
                            modifier = Modifier.fillMaxWidth(),
                            maxLines = 3,
                        )
                    }
                }

                if (type.equals(OverviewSummaryUtil.OTHER_CHECKLIST_TYPE, ignoreCase = true)) {
                    val selectableChecklists = remember(
                        availableChecklists,
                        currentChecklistId,
                    ) {
                        availableChecklists
                            .filter { it.id != currentChecklistId }
                            .sortedBy { it.title.lowercase() }
                    }
                    var sourceChecklistExpanded by remember { mutableStateOf(false) }
                    val selectedChecklistTitle = selectableChecklists
                        .find { it.id == selectedOtherChecklistId }
                        ?.title
                        ?: ""

                    Column(modifier = Modifier.fillMaxWidth()) {
                        EditableFieldHeaderLabel(
                            text = stringResource(R.string.other_checklist_source_label),
                        )
                        if (selectableChecklists.isEmpty()) {
                            Text(
                                text = stringResource(R.string.other_checklist_no_other_checklists),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error,
                            )
                        } else {
                            ExposedDropdownMenuBox(
                                expanded = sourceChecklistExpanded,
                                onExpandedChange = {
                                    sourceChecklistExpanded = !sourceChecklistExpanded
                                },
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                EditableOutlinedTextField(
                                    value = selectedChecklistTitle,
                                    onValueChange = {},
                                    readOnly = true,
                                    singleLine = true,
                                    placeholder = {
                                        Text(stringResource(R.string.other_checklist_select_source))
                                    },
                                    isError = otherChecklistError,
                                    supportingText = if (otherChecklistError) {
                                        {
                                            Text(
                                                stringResource(R.string.other_checklist_source_required),
                                                color = MaterialTheme.colorScheme.error,
                                            )
                                        }
                                    } else null,
                                    trailingIcon = {
                                        EditableFieldDropdownTrailingIcon(expanded = sourceChecklistExpanded)
                                    },
                                    modifier = Modifier
                                        .menuAnchor(
                                            ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                                            true
                                        )
                                        .fillMaxWidth(),
                                )

                                ExposedDropdownMenu(
                                    expanded = sourceChecklistExpanded,
                                    onDismissRequest = { sourceChecklistExpanded = false },
                                ) {
                                    selectableChecklists.forEach { cl ->
                                        DropdownMenuItem(
                                            text = {
                                                Text(
                                                    text = cl.title,
                                                    fontWeight = if (cl.id == selectedOtherChecklistId) {
                                                        FontWeight.Bold
                                                    } else {
                                                        FontWeight.Normal
                                                    },
                                                )
                                            },
                                            onClick = {
                                                selectedOtherChecklistId = cl.id
                                                otherChecklistError = false
                                                sourceChecklistExpanded = false
                                            },
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (type == "formula") {
                    val compatibleQuestions =
                        remember(existingQuestions, questionToEdit?.id, formulaOperation) {
                            existingQuestions
                                .filter { it.id != questionToEdit?.id }
                                .filter { q ->
                                    val t = q.type.lowercase()
                                    when {
                                        formulaOperation.isLookupOperation ->
                                            t == OverviewSummaryUtil.OTHER_CHECKLIST_TYPE
                                        formulaOperation.isTimeOperation ->
                                            t == "date_time" || t == "datetime" || t == "date"
                                        else ->
                                            t == "number" || t == "formula"
                                    }
                                }
                                .sortedBy { it.sortno }
                        }

                    // Operation dropdown
                    var opExpanded by remember { mutableStateOf(false) }
                    val opOptions = listOf(
                        FormulaOperation.SUB to stringResource(R.string.formula_op_sub),
                        FormulaOperation.ADD to stringResource(R.string.formula_op_add),
                        FormulaOperation.MUL to stringResource(R.string.formula_op_mul),
                        FormulaOperation.DIV to stringResource(R.string.formula_op_div),
                        FormulaOperation.TIME_DIFF to stringResource(R.string.formula_op_time_diff),
                        FormulaOperation.LOOKUP to stringResource(R.string.formula_op_lookup),
                    )
                    val currentOpLabel = opOptions.find { it.first == formulaOperation }?.second
                        ?: stringResource(R.string.formula_op_sub)

                    Column(modifier = Modifier.fillMaxWidth()) {
                        EditableFieldHeaderLabel(
                            text = stringResource(R.string.formula_operation_label),
                        )
                        ExposedDropdownMenuBox(
                            expanded = opExpanded,
                            onExpandedChange = { opExpanded = !opExpanded },
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            EditableOutlinedTextField(
                                value = currentOpLabel,
                                onValueChange = {},
                                readOnly = true,
                                singleLine = true,
                                trailingIcon = { EditableFieldDropdownTrailingIcon(expanded = opExpanded) },
                                modifier = Modifier
                                    .menuAnchor(
                                        ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                                        true
                                    )
                                    .fillMaxWidth(),
                            )
                            ExposedDropdownMenu(
                                expanded = opExpanded,
                                onDismissRequest = { opExpanded = false },
                            ) {
                                opOptions.forEach { (op, label) ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                text = label,
                                                fontWeight = if (op == formulaOperation) FontWeight.Bold else FontWeight.Normal,
                                            )
                                        },
                                        onClick = {
                                            val switchingKind =
                                                op.isTimeOperation != formulaOperation.isTimeOperation ||
                                                        op.isLookupOperation != formulaOperation.isLookupOperation
                                            formulaOperation = op
                                            if (switchingKind) {
                                                formulaFieldAId = ""
                                                formulaFieldBId = ""
                                            }
                                            opExpanded = false
                                        },
                                    )
                                }
                            }
                        }
                    }

                    if (compatibleQuestions.isEmpty()) {
                        Text(
                            text = stringResource(
                                if (formulaOperation.isLookupOperation) {
                                    R.string.formula_lookup_no_reference_fields
                                } else {
                                    R.string.formula_no_compatible_fields
                                }
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                        )
                    } else {
                        // Field A dropdown
                        var fieldAExpanded by remember { mutableStateOf(false) }
                        val selectedA = compatibleQuestions.find { it.id == formulaFieldAId }
                        Column(modifier = Modifier.fillMaxWidth()) {
                            EditableFieldHeaderLabel(
                                text = stringResource(
                                    if (formulaOperation.isLookupOperation) {
                                        R.string.formula_lookup_reference_field
                                    } else {
                                        R.string.formula_field_a
                                    }
                                ),
                            )
                            ExposedDropdownMenuBox(
                                expanded = fieldAExpanded,
                                onExpandedChange = { fieldAExpanded = !fieldAExpanded },
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                EditableOutlinedTextField(
                                    value = selectedA?.let { "#${it.sortno} ${it.title}" } ?: "",
                                    onValueChange = {},
                                    readOnly = true,
                                    singleLine = true,
                                    trailingIcon = {
                                        EditableFieldDropdownTrailingIcon(
                                            expanded = fieldAExpanded
                                        )
                                    },
                                    modifier = Modifier
                                        .menuAnchor(
                                            ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                                            true
                                        )
                                        .fillMaxWidth(),
                                )
                                ExposedDropdownMenu(
                                    expanded = fieldAExpanded,
                                    onDismissRequest = { fieldAExpanded = false },
                                ) {
                                    compatibleQuestions.forEach { q ->
                                        DropdownMenuItem(
                                            text = {
                                                Text(
                                                    text = "#${q.sortno} ${q.title}",
                                                    fontWeight = if (q.id == formulaFieldAId) FontWeight.Bold else FontWeight.Normal,
                                                )
                                            },
                                            onClick = {
                                                val previousLinkedId = selectedA?.options?.trim()
                                                val newLinkedId = q.options?.trim()
                                                formulaFieldAId = q.id
                                                if (formulaOperation.isLookupOperation &&
                                                    previousLinkedId != newLinkedId
                                                ) {
                                                    formulaFieldBId = ""
                                                }
                                                fieldAExpanded = false
                                            },
                                        )
                                    }
                                }
                            }
                        }

                        // Field B dropdown
                        val linkedChecklistId = if (formulaOperation.isLookupOperation) {
                            selectedA?.options?.trim().orEmpty()
                        } else {
                            ""
                        }
                        val fieldBOptions = remember(
                            formulaOperation,
                            compatibleQuestions,
                            allQuestions,
                            linkedChecklistId,
                        ) {
                            if (formulaOperation.isLookupOperation) {
                                if (linkedChecklistId.isEmpty()) {
                                    emptyList()
                                } else {
                                    allQuestions
                                        .filter { q ->
                                            q.checklistid == linkedChecklistId &&
                                                    !q.type.equals("header", ignoreCase = true)
                                        }
                                        .sortedWith(compareBy<ChecklistQuestionEntity> { it.sortno }.thenBy { it.id })
                                }
                            } else {
                                compatibleQuestions
                            }
                        }

                        if (formulaOperation.isLookupOperation && selectedA != null && fieldBOptions.isEmpty()) {
                            Text(
                                text = stringResource(R.string.formula_lookup_no_source_fields),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error,
                            )
                        } else if (!formulaOperation.isLookupOperation || selectedA != null) {
                            var fieldBExpanded by remember { mutableStateOf(false) }
                            val selectedB = fieldBOptions.find { it.id == formulaFieldBId }
                            Column(modifier = Modifier.fillMaxWidth()) {
                                EditableFieldHeaderLabel(
                                    text = stringResource(
                                        if (formulaOperation.isLookupOperation) {
                                            R.string.formula_lookup_source_field
                                        } else {
                                            R.string.formula_field_b
                                        }
                                    ),
                                )
                                ExposedDropdownMenuBox(
                                    expanded = fieldBExpanded,
                                    onExpandedChange = { fieldBExpanded = !fieldBExpanded },
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    EditableOutlinedTextField(
                                        value = selectedB?.let { "#${it.sortno} ${it.title}" } ?: "",
                                        onValueChange = {},
                                        readOnly = true,
                                        singleLine = true,
                                        trailingIcon = {
                                            EditableFieldDropdownTrailingIcon(
                                                expanded = fieldBExpanded
                                            )
                                        },
                                        modifier = Modifier
                                            .menuAnchor(
                                                ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                                                true
                                            )
                                            .fillMaxWidth(),
                                    )
                                    ExposedDropdownMenu(
                                        expanded = fieldBExpanded,
                                        onDismissRequest = { fieldBExpanded = false },
                                    ) {
                                        fieldBOptions.forEach { q ->
                                            DropdownMenuItem(
                                                text = {
                                                    Text(
                                                        text = "#${q.sortno} ${q.title}",
                                                        fontWeight = if (q.id == formulaFieldBId) FontWeight.Bold else FontWeight.Normal,
                                                    )
                                                },
                                                onClick = {
                                                    formulaFieldBId = q.id
                                                    fieldBExpanded = false
                                                },
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    if (formulaOperation.isTimeOperation) {
                        var timeFormatExpanded by remember { mutableStateOf(false) }
                        val timeFormatOptions = listOf(
                            FormulaTimeFormat.BOTH to stringResource(R.string.formula_time_both),
                            FormulaTimeFormat.HOURS_MINUTES to stringResource(R.string.formula_time_hm),
                            FormulaTimeFormat.DECIMAL_HOURS to stringResource(R.string.formula_time_decimal),
                            FormulaTimeFormat.MINUTES to stringResource(R.string.formula_time_minutes),
                            FormulaTimeFormat.DAYS to stringResource(R.string.formula_time_days),
                        )
                        val currentTimeFormatLabel =
                            timeFormatOptions.find { it.first == formulaTimeFormat }?.second
                                ?: stringResource(R.string.formula_time_both)

                        Column(modifier = Modifier.fillMaxWidth()) {
                            EditableFieldHeaderLabel(
                                text = stringResource(R.string.formula_time_format_label),
                            )
                            ExposedDropdownMenuBox(
                                expanded = timeFormatExpanded,
                                onExpandedChange = { timeFormatExpanded = !timeFormatExpanded },
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                EditableOutlinedTextField(
                                    value = currentTimeFormatLabel,
                                    onValueChange = {},
                                    readOnly = true,
                                    singleLine = true,
                                    trailingIcon = {
                                        EditableFieldDropdownTrailingIcon(
                                            expanded = timeFormatExpanded
                                        )
                                    },
                                    modifier = Modifier
                                        .menuAnchor(
                                            ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                                            true
                                        )
                                        .fillMaxWidth(),
                                )
                                ExposedDropdownMenu(
                                    expanded = timeFormatExpanded,
                                    onDismissRequest = { timeFormatExpanded = false },
                                ) {
                                    timeFormatOptions.forEach { (fmt, label) ->
                                        DropdownMenuItem(
                                            text = {
                                                Text(
                                                    text = label,
                                                    fontWeight = if (fmt == formulaTimeFormat) FontWeight.Bold else FontWeight.Normal,
                                                )
                                            },
                                            onClick = {
                                                formulaTimeFormat = fmt
                                                timeFormatExpanded = false
                                            },
                                        )
                                    }
                                }
                            }
                        }
                    } else if (!formulaOperation.isLookupOperation) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            EditableFieldHeaderLabel(
                                text = stringResource(R.string.formula_unit_optional),
                            )
                            EditableOutlinedTextField(
                                value = formulaUnit,
                                onValueChange = { if (it.length <= 20) formulaUnit = it },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }

                        var decimalsExpanded by remember { mutableStateOf(false) }
                        val decimalOptions = listOf(
                            -1 to stringResource(R.string.formula_decimals_auto),
                            0 to "0",
                            1 to "1",
                            2 to "2",
                        )
                        val currentDecimalsLabel =
                            decimalOptions.find { it.first == formulaDecimals }?.second
                                ?: stringResource(R.string.formula_decimals_auto)

                        Column(modifier = Modifier.fillMaxWidth()) {
                            EditableFieldHeaderLabel(
                                text = stringResource(R.string.formula_decimals_label),
                            )
                            ExposedDropdownMenuBox(
                                expanded = decimalsExpanded,
                                onExpandedChange = { decimalsExpanded = !decimalsExpanded },
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                EditableOutlinedTextField(
                                    value = currentDecimalsLabel,
                                    onValueChange = {},
                                    readOnly = true,
                                    singleLine = true,
                                    trailingIcon = {
                                        EditableFieldDropdownTrailingIcon(
                                            expanded = decimalsExpanded
                                        )
                                    },
                                    modifier = Modifier
                                        .menuAnchor(
                                            ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                                            true
                                        )
                                        .fillMaxWidth(),
                                )
                                ExposedDropdownMenu(
                                    expanded = decimalsExpanded,
                                    onDismissRequest = { decimalsExpanded = false },
                                ) {
                                    decimalOptions.forEach { (dec, label) ->
                                        DropdownMenuItem(
                                            text = {
                                                Text(
                                                    text = label,
                                                    fontWeight = if (dec == formulaDecimals) FontWeight.Bold else FontWeight.Normal,
                                                )
                                            },
                                            onClick = {
                                                formulaDecimals = dec
                                                decimalsExpanded = false
                                            },
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (type.equals("number", ignoreCase = true) || type.equals(
                        "formula",
                        ignoreCase = true
                    )
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = stringResource(R.string.show_in_charts_label),
                            style = MaterialTheme.typography.bodyLarge,
                        )
                        Switch(
                            checked = showInCharts,
                            onCheckedChange = { showInCharts = it },
                        )
                    }
                }

                if (type != "header") {
                    if (type != "formula") {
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
                    }

                    var overviewDropdownExpanded by remember { mutableStateOf(false) }
                    val overviewOptions = listOf(
                        OverviewSummaryUtil.OVERVIEW_NO to stringResource(R.string.display_in_overview_no),
                        OverviewSummaryUtil.OVERVIEW_VALUE to stringResource(R.string.display_in_overview_value),
                        OverviewSummaryUtil.OVERVIEW_TITLE_VALUE to stringResource(R.string.display_in_overview_title_value),
                        OverviewSummaryUtil.OVERVIEW_NEWLINE_VALUE to stringResource(R.string.display_in_overview_newline_value),
                        OverviewSummaryUtil.OVERVIEW_NEWLINE_TITLE_VALUE to stringResource(R.string.display_in_overview_newline_title_value),
                    )
                    val currentDisplayLabel = overviewOptions.find {
                        it.first.equals(
                            displayInOverview,
                            ignoreCase = true
                        )
                    }?.second
                        ?: stringResource(R.string.display_in_overview_no)

                    Column(modifier = Modifier.fillMaxWidth()) {
                        EditableFieldHeaderLabel(
                            text = stringResource(R.string.display_in_overview_label),
                        )
                        ExposedDropdownMenuBox(
                            expanded = overviewDropdownExpanded,
                            onExpandedChange = {
                                overviewDropdownExpanded = !overviewDropdownExpanded
                            },
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            EditableOutlinedTextField(
                                value = currentDisplayLabel,
                                onValueChange = {},
                                readOnly = true,
                                singleLine = true,
                                trailingIcon = { EditableFieldDropdownTrailingIcon(expanded = overviewDropdownExpanded) },
                                modifier = Modifier
                                    .menuAnchor(
                                        ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                                        true
                                    )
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

                    var sortDropdownExpanded by remember { mutableStateOf(false) }
                    val sortOptions = listOf(
                        "NONE" to stringResource(R.string.sort_in_overview_none),
                        "ASC" to stringResource(R.string.sort_in_overview_asc),
                        "DESC" to stringResource(R.string.sort_in_overview_desc),
                    )
                    val currentSortLabel = sortOptions.find {
                        it.first.equals(sortInOverview, ignoreCase = true)
                    }?.second ?: stringResource(R.string.sort_in_overview_none)

                    Column(modifier = Modifier.fillMaxWidth()) {
                        EditableFieldHeaderLabel(
                            text = stringResource(R.string.sort_in_overview_label),
                        )
                        ExposedDropdownMenuBox(
                            expanded = sortDropdownExpanded,
                            onExpandedChange = { sortDropdownExpanded = !sortDropdownExpanded },
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            EditableOutlinedTextField(
                                value = currentSortLabel,
                                onValueChange = {},
                                readOnly = true,
                                singleLine = true,
                                trailingIcon = { EditableFieldDropdownTrailingIcon(expanded = sortDropdownExpanded) },
                                modifier = Modifier
                                    .menuAnchor(
                                        ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                                        true
                                    )
                                    .fillMaxWidth(),
                            )

                            ExposedDropdownMenu(
                                expanded = sortDropdownExpanded,
                                onDismissRequest = { sortDropdownExpanded = false },
                            ) {
                                sortOptions.forEach { (code, label) ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                text = label,
                                                fontWeight = if (code.equals(
                                                        sortInOverview,
                                                        ignoreCase = true
                                                    )
                                                ) FontWeight.Bold else FontWeight.Normal
                                            )
                                        },
                                        onClick = {
                                            sortInOverview = code
                                            sortDropdownExpanded = false
                                        },
                                    )
                                }
                            }
                        }
                    }

                    val existingSortQuestion = remember(existingQuestions, questionToEdit?.id) {
                        existingQuestions.firstOrNull {
                            it.id != questionToEdit?.id &&
                                    (it.sortInOverview.equals("ASC", ignoreCase = true) ||
                                            it.sortInOverview.equals("DESC", ignoreCase = true))
                        }
                    }
                    if (!sortInOverview.equals(
                            "NONE",
                            ignoreCase = true
                        ) && existingSortQuestion != null
                    ) {
                        Text(
                            text = stringResource(
                                R.string.sort_in_overview_replaces_hint,
                                existingSortQuestion.title,
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                        )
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
                        val minVal = minValueText.replace(',', '.').toDoubleOrNull()
                        val maxVal = maxValueText.replace(',', '.').toDoubleOrNull()
                        val trimmedDefault = defaultNumberText.trim()
                        if (type.equals(
                                "number",
                                ignoreCase = true
                            ) && trimmedDefault.isNotBlank()
                        ) {
                            val parsedDefault = trimmedDefault.replace(',', '.').toDoubleOrNull()
                            val outOfRange = parsedDefault == null ||
                                    (minVal != null && parsedDefault < minVal) ||
                                    (maxVal != null && parsedDefault > maxVal)
                            if (outOfRange) {
                                defaultNumberError = true
                                return@Button
                            }
                        }
                        if (type.equals(
                                OverviewSummaryUtil.OTHER_CHECKLIST_TYPE,
                                ignoreCase = true
                            ) && selectedOtherChecklistId.isBlank()
                        ) {
                            otherChecklistError = true
                            return@Button
                        }
                        val effectiveOptions = when (type.lowercase()) {
                            "formula" -> FormulaUtil.serialize(
                                FormulaConfig(
                                    operation = formulaOperation,
                                    fieldAId = formulaFieldAId,
                                    fieldBId = formulaFieldBId,
                                    unit = formulaUnit,
                                    decimals = formulaDecimals,
                                    timeFormat = formulaTimeFormat,
                                )
                            )

                            "number" -> trimmedDefault
                            "combobox", "multiselect" -> options
                            OverviewSummaryUtil.OTHER_CHECKLIST_TYPE -> selectedOtherChecklistId
                            else -> ""
                        }
                        onSave(
                            trimmedTitle,
                            description,
                            type,
                            effectiveOptions,
                            type != "formula" && required,
                            sortnoVal,
                            minVal,
                            maxVal,
                            null,
                            displayInOverview,
                            showInCharts,
                            if (type == "header") "NONE" else sortInOverview,
                        )
                    }
                },
                colors = appPrimaryButtonColors(),
                shape = RoundedCornerShape(12.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Save,
                    contentDescription = null,
                    modifier = Modifier.padding(end = 4.dp),
                )
                Text(stringResource(R.string.save))
            }
        },
        dismissButton = {
            AppInactiveButton(onClick = onDismiss) {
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
            onSave = { _, _, _, _, _, _, _, _, _, _, _, _ -> },
        )
    }
}
