/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.provider.OpenableColumns
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.HelpCenter
import androidx.compose.material.icons.automirrored.rounded.Note
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.AddPhotoAlternate
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Checklist
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Upload
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TimeInput
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerDialog
import androidx.compose.material3.TimePickerDialogDefaults
import androidx.compose.material3.TimePickerDisplayMode
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.takeOrElse
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.core.net.toUri
import coil.compose.AsyncImage
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.data.local.TextBlockEntity
import com.pobvol.mychecks.ui.AnswerInput
import com.pobvol.mychecks.ui.ChecklistUiState
import com.pobvol.mychecks.ui.components.QrCodeScannerDialog
import com.pobvol.mychecks.ui.theme.AppInactiveButton
import com.pobvol.mychecks.ui.theme.DarkCardBorderGold
import com.pobvol.mychecks.ui.theme.LocalAppAppearance
import com.pobvol.mychecks.ui.theme.MyChecksTheme
import com.pobvol.mychecks.ui.theme.SelectionBlue
import com.pobvol.mychecks.ui.theme.appFilterChipColors
import com.pobvol.mychecks.ui.theme.darkGoldDialogBorder
import com.pobvol.mychecks.ui.theme.darkGoldDialogBorderStroke
import com.pobvol.mychecks.util.DateUtil
import com.pobvol.mychecks.util.FormulaUtil
import com.pobvol.mychecks.util.LocationError
import com.pobvol.mychecks.util.LocationUtil
import com.pobvol.mychecks.util.OverviewSummaryUtil
import com.pobvol.mychecks.util.PdfExporter
import com.pobvol.mychecks.util.ProtocolSummaryItem
import com.pobvol.mychecks.util.UrlUtil
import java.io.File
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

private val EditableFieldText = Color.Black
private val EditableFieldSecondaryText = Color(0xFF4F4F4F)
private val EditableFieldBorder = Color(0xFF666666)
private val EditableFieldIconBackground = SelectionBlue
private val EditableFieldIconContent = Color.White
internal val EditableFieldShape = RoundedCornerShape(4.dp)
internal const val MAX_TEXT_INPUT_LENGTH = 500

internal data class RequiredQuestionsProgress(
    val answeredCount: Int,
    val totalCount: Int,
) {
    val fraction: Float
        get() = if (totalCount <= 0) 0f else (answeredCount.toFloat() / totalCount.toFloat()).coerceIn(
            0f,
            1f
        )

    val percent: Int
        get() = if (totalCount <= 0) 0 else ((answeredCount * 100f) / totalCount).toInt()
            .coerceIn(0, 100)

    val isComplete: Boolean
        get() = totalCount > 0 && answeredCount >= totalCount
}

internal fun calculateRequiredQuestionsProgress(
    questions: List<ChecklistQuestionEntity>,
    answers: Map<String, AnswerInput>,
): RequiredQuestionsProgress {
    var total = 0
    var answered = 0
    for (question in questions) {
        if (question.type.equals("header", ignoreCase = true) || !question.required) continue
        total++
        if (answers[question.id]?.value?.isNotBlank() == true) {
            answered++
        }
    }
    return RequiredQuestionsProgress(
        answeredCount = answered,
        totalCount = total,
    )
}

@Composable
internal fun RequiredQuestionsProgressSection(
    progress: RequiredQuestionsProgress,
    modifier: Modifier = Modifier,
) {
    if (progress.totalCount <= 0) return

    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val indicatorColor = when {
        progress.isComplete -> if (isDark) Color(0xFF66BB6A) else Color(0xFF2E7D32)
        else -> if (isDark) Color(0xFF42A5F5) else SelectionBlue
    }
    val trackColor = if (isDark) {
        Color.White.copy(alpha = 0.16f)
    } else {
        MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
    }
    val animatedProgress by animateFloatAsState(
        targetValue = progress.fraction,
        label = "required_questions_progress",
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(R.string.required_questions_progress_label),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Medium,
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                if (progress.isComplete) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = indicatorColor,
                        modifier = Modifier.size(16.dp),
                    )
                }
                Text(
                    text = stringResource(
                        R.string.required_questions_progress_count,
                        progress.answeredCount,
                        progress.totalCount,
                        progress.percent,
                    ),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = if (progress.isComplete) indicatorColor else MaterialTheme.colorScheme.onSurface,
                )
            }
        }
        LinearProgressIndicator(
            progress = { animatedProgress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = indicatorColor,
            trackColor = trackColor,
            strokeCap = StrokeCap.Round,
            gapSize = 0.dp,
            drawStopIndicator = {},
        )
    }
}

@Composable
internal fun appPrimaryButtonColors(): ButtonColors =
    com.pobvol.mychecks.ui.theme.appActiveButtonColors()

@Composable
internal fun checklistEditableFieldTextStyle(): TextStyle =
    MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)

@Composable
internal fun checklistEditableFieldColors(): TextFieldColors {
    val appearance = LocalAppAppearance.current
    val fieldBg = appearance.inputFieldColor
    val fieldText = appearance.inputFieldContentColor
    val fieldSecondaryText = fieldText.copy(alpha = 0.68f)
    val isLight = MaterialTheme.colorScheme.surface.luminance() >= 0.5f
    val focusedBorder = if (isLight) EditableFieldText else Color.White
    val unfocusedBorder = if (isLight) EditableFieldBorder else Color.White
    return OutlinedTextFieldDefaults.colors(
        focusedTextColor = fieldText,
        unfocusedTextColor = fieldText,
        disabledTextColor = fieldText,
        errorTextColor = fieldText,
        focusedContainerColor = fieldBg,
        unfocusedContainerColor = fieldBg,
        disabledContainerColor = fieldBg,
        errorContainerColor = fieldBg,
        focusedBorderColor = focusedBorder,
        unfocusedBorderColor = unfocusedBorder,
        disabledBorderColor = unfocusedBorder,
        cursorColor = fieldText,
        focusedPlaceholderColor = fieldSecondaryText,
        unfocusedPlaceholderColor = fieldSecondaryText,
        disabledPlaceholderColor = fieldSecondaryText,
        focusedTrailingIconColor = fieldText,
        unfocusedTrailingIconColor = fieldSecondaryText,
        disabledTrailingIconColor = fieldSecondaryText,
        focusedLeadingIconColor = fieldText,
        unfocusedLeadingIconColor = fieldSecondaryText,
        disabledLeadingIconColor = fieldSecondaryText,
    )
}

@Composable
internal fun checklistReadOnlyFieldColors(): TextFieldColors {
    val isLight = MaterialTheme.colorScheme.surface.luminance() >= 0.5f
    val containerColor =
        if (isLight) Color.White else MaterialTheme.colorScheme.surfaceContainerHigh
    val textColor = if (isLight) EditableFieldText else Color.White
    val secondaryColor = if (isLight) EditableFieldSecondaryText else Color(0xFFE0E0E0)
    val borderColor = if (isLight) Color.Transparent else Color.White
    return OutlinedTextFieldDefaults.colors(
        disabledTextColor = textColor,
        disabledContainerColor = containerColor,
        disabledBorderColor = borderColor,
        disabledSupportingTextColor = secondaryColor,
        disabledLeadingIconColor = secondaryColor,
    )
}

@Composable
internal fun EditableFieldHeaderLabel(
    text: String,
    modifier: Modifier = Modifier,
) {
    val otherStyle = LocalAppAppearance.current.otherCardStyle
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = otherStyle.textFontWeight,
        color = otherStyle.textColor,
        modifier = modifier.padding(bottom = 1.dp),
    )
}

private val EditableFieldMinHeight = 40.dp
private val EditableFieldContentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)

@Suppress("DEPRECATION")
@Composable
internal fun EditableOutlinedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    textStyle: TextStyle = checklistEditableFieldTextStyle(),
    placeholder: @Composable (() -> Unit)? = null,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    supportingText: @Composable (() -> Unit)? = null,
    isError: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    singleLine: Boolean = false,
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE,
    minLines: Int = 1,
    interactionSource: MutableInteractionSource? = null,
    shape: Shape = EditableFieldShape,
    colors: TextFieldColors = checklistEditableFieldColors(),
    contentPadding: PaddingValues = EditableFieldContentPadding,
) {
    val resolvedInteractionSource = interactionSource ?: remember { MutableInteractionSource() }
    val focused = resolvedInteractionSource.collectIsFocusedAsState().value
    val textColor = textStyle.color.takeOrElse {
        when {
            !enabled -> colors.disabledTextColor
            isError -> colors.errorTextColor
            focused -> colors.focusedTextColor
            else -> colors.unfocusedTextColor
        }
    }
    val mergedTextStyle = textStyle.merge(TextStyle(color = textColor))

    CompositionLocalProvider(LocalTextSelectionColors provides colors.textSelectionColors) {
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier.defaultMinSize(
                minWidth = OutlinedTextFieldDefaults.MinWidth,
                minHeight = EditableFieldMinHeight,
            ),
            enabled = enabled,
            readOnly = readOnly,
            textStyle = mergedTextStyle,
            cursorBrush = SolidColor(if (isError) colors.errorCursorColor else colors.cursorColor),
            visualTransformation = androidx.compose.ui.text.input.VisualTransformation.None,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            interactionSource = resolvedInteractionSource,
            singleLine = singleLine,
            maxLines = maxLines,
            minLines = minLines,
            decorationBox = { innerTextField ->
                CompositionLocalProvider(
                    LocalMinimumInteractiveComponentSize provides Dp.Unspecified,
                ) {
                    OutlinedTextFieldDefaults.DecorationBox(
                        value = value,
                        visualTransformation = androidx.compose.ui.text.input.VisualTransformation.None,
                        innerTextField = innerTextField,
                        placeholder = placeholder,
                        leadingIcon = leadingIcon,
                        trailingIcon = trailingIcon,
                        supportingText = supportingText,
                        singleLine = singleLine,
                        enabled = enabled,
                        isError = isError,
                        interactionSource = resolvedInteractionSource,
                        colors = colors,
                        contentPadding = contentPadding,
                        container = {
                            OutlinedTextFieldDefaults.Container(
                                enabled = enabled,
                                isError = isError,
                                interactionSource = resolvedInteractionSource,
                                colors = colors,
                                shape = shape,
                            )
                        },
                    )
                }
            },
        )
    }
}

@Composable
internal fun EditableFieldActionIconButton(
    imageVector: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .size(48.dp)
            .clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(EditableFieldIconBackground),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = imageVector,
                contentDescription = contentDescription,
                tint = EditableFieldIconContent,
            )
        }
    }
}

@Composable
internal fun EditableFieldTrailingIconButton(
    imageVector: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .padding(top = 1.dp, bottom = 1.dp, end = 1.dp)
            .size(width = 44.dp, height = 38.dp)
            .clip(RoundedCornerShape(topEnd = 3.dp, bottomEnd = 3.dp))
            .background(EditableFieldIconBackground)
            .clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = imageVector,
            contentDescription = contentDescription,
            tint = EditableFieldIconContent,
            modifier = Modifier.size(20.dp),
        )
    }
}

@Composable
internal fun EditableFieldDropdownTrailingIcon(
    expanded: Boolean,
) {
    Box(
        modifier = Modifier
            .padding(top = 1.dp, bottom = 1.dp, end = 1.dp)
            .size(width = 44.dp, height = 38.dp)
            .clip(RoundedCornerShape(topEnd = 3.dp, bottomEnd = 3.dp))
            .background(EditableFieldIconBackground),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = Icons.Rounded.KeyboardArrowDown,
            contentDescription = null,
            tint = EditableFieldIconContent,
            modifier = Modifier
                .size(20.dp)
                .rotate(if (expanded) 180f else 0f),
        )
    }
}

@Composable
internal fun EditableFieldCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val appearance = LocalAppAppearance.current
    val fieldBg = appearance.inputFieldColor
    val fieldText = appearance.inputFieldContentColor
    val isLight = MaterialTheme.colorScheme.surface.luminance() >= 0.5f
    val borderColor = if (isLight) {
        if (checked) fieldText else EditableFieldBorder
    } else {
        Color.White
    }
    Box(
        modifier = modifier
            .size(48.dp)
            .clip(RoundedCornerShape(8.dp))
            .toggleable(
                value = checked,
                role = Role.Checkbox,
                onValueChange = onCheckedChange,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(22.dp)
                .clip(EditableFieldShape)
                .background(fieldBg)
                .border(
                    width = 1.5.dp,
                    color = borderColor,
                    shape = EditableFieldShape,
                ),
            contentAlignment = Alignment.Center,
        ) {
            if (checked) {
                Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = null,
                    tint = fieldText,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}

@Composable
internal fun EditableFieldRadioButton(
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val appearance = LocalAppAppearance.current
    val fieldBg = appearance.inputFieldColor
    val fieldText = appearance.inputFieldContentColor
    val isLight = MaterialTheme.colorScheme.surface.luminance() >= 0.5f
    Box(
        modifier = modifier
            .size(48.dp)
            .clip(CircleShape)
            .selectable(
                selected = selected,
                role = Role.RadioButton,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        if (isLight || appearance.isCustomTheme) {
            val borderColor = when {
                !isLight -> Color.White
                selected -> fieldText
                else -> EditableFieldBorder
            }
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(CircleShape)
                    .background(fieldBg)
                    .border(
                        width = if (selected) 2.dp else 1.5.dp,
                        color = borderColor,
                        shape = CircleShape,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                if (selected) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(fieldText),
                    )
                }
            }
        } else {
            val ringColor = if (selected) fieldBg else Color.White
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .border(
                        width = 2.dp,
                        color = ringColor,
                        shape = CircleShape,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                if (selected) {
                    Box(
                        modifier = Modifier
                            .size(11.dp)
                            .clip(CircleShape)
                            .background(fieldBg),
                    )
                }
            }
        }
    }
}

@Composable
internal fun TextBlockPickerTrailingIcon(
    textBlocks: List<TextBlockEntity>,
    onTextBlockSelected: (String) -> Unit,
) {
    var dialogOpen by remember { mutableStateOf(false) }

    EditableFieldTrailingIconButton(
        imageVector = Icons.AutoMirrored.Rounded.Note,
        contentDescription = stringResource(R.string.text_blocks),
        onClick = { dialogOpen = true },
    )

    if (dialogOpen) {
        val items = remember(textBlocks) {
            textBlocks.mapIndexed { index, block -> "${block.id}_$index" to block.text }
        }
        SearchableSelectionDialog(
            title = stringResource(R.string.text_blocks),
            searchPlaceholder = stringResource(R.string.search_text_blocks_placeholder),
            emptyListText = stringResource(R.string.no_text_blocks_recorded),
            items = items,
            maxItemLines = 3,
            onDismiss = { dialogOpen = false },
            onItemSelected = { _, selectedText ->
                dialogOpen = false
                onTextBlockSelected(selectedText)
            },
        )
    }
}

@Composable
internal fun OtherChecklistPickerTrailingIcon(
    protocolSummaries: List<ProtocolSummaryItem>,
    onProtocolSelected: (ProtocolSummaryItem) -> Unit,
) {
    var dialogOpen by remember { mutableStateOf(false) }

    EditableFieldTrailingIconButton(
        imageVector = Icons.Rounded.Checklist,
        contentDescription = stringResource(R.string.other_checklist_pick_protocol),
        onClick = { dialogOpen = true },
    )

    if (dialogOpen) {
        val items = remember(protocolSummaries) {
            protocolSummaries.mapIndexed { index, item ->
                "${item.submissionId}_$index" to item.summaryText
            }
        }
        val itemByKey = remember(protocolSummaries) {
            protocolSummaries.mapIndexed { index, item ->
                "${item.submissionId}_$index" to item
            }.toMap()
        }
        SearchableSelectionDialog(
            title = stringResource(R.string.other_checklist_pick_protocol),
            searchPlaceholder = stringResource(R.string.search_other_checklist_placeholder),
            emptyListText = stringResource(R.string.other_checklist_no_protocols),
            items = items,
            maxItemLines = Int.MAX_VALUE,
            onDismiss = { dialogOpen = false },
            onItemSelected = { selectedKey, _ ->
                dialogOpen = false
                itemByKey[selectedKey]?.let(onProtocolSelected)
            },
        )
    }
}

@Composable
private fun SearchableSelectionDialog(
    title: String,
    searchPlaceholder: String,
    emptyListText: String,
    items: List<Pair<String, String>>,
    maxItemLines: Int,
    onDismiss: () -> Unit,
    onItemSelected: (String, String) -> Unit,
) {
    var filterQuery by remember { mutableStateOf("") }
    val filteredItems = remember(items, filterQuery) {
        val terms = filterQuery.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }
        if (terms.isEmpty()) {
            items
        } else {
            items.filter { (_, text) ->
                terms.all { term -> text.contains(term, ignoreCase = true) }
            }
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            ),
            border = darkGoldDialogBorderStroke(),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f),
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = stringResource(R.string.cancel),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }

                if (items.isNotEmpty()) {
                    EditableOutlinedTextField(
                        value = filterQuery,
                        onValueChange = { filterQuery = it },
                        placeholder = { Text(searchPlaceholder) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = stringResource(R.string.search),
                                tint = EditableFieldSecondaryText,
                            )
                        },
                        trailingIcon = if (filterQuery.isNotEmpty()) {
                            {
                                IconButton(onClick = { filterQuery = "" }) {
                                    Icon(
                                        imageVector = Icons.Rounded.Close,
                                        contentDescription = stringResource(R.string.clear_search),
                                        tint = EditableFieldSecondaryText,
                                    )
                                }
                            }
                        } else null,
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }

                when {
                    items.isEmpty() -> {
                        Text(
                            text = emptyListText,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 8.dp),
                        )
                    }

                    filteredItems.isEmpty() -> {
                        Text(
                            text = stringResource(R.string.no_matching_entries),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 8.dp),
                        )
                    }

                    else -> {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 360.dp),
                        ) {
                            itemsIndexed(
                                items = filteredItems,
                                key = { _, (key, _) -> key },
                            ) { index, (itemKey, text) ->
                                if (index > 0) {
                                    HorizontalDivider(
                                        color = MaterialTheme.colorScheme.outlineVariant,
                                    )
                                }
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(8.dp))
                                        .clickable { onItemSelected(itemKey, text) }
                                        .padding(horizontal = 8.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Text(
                                        text = text,
                                        maxLines = maxItemLines,
                                        overflow = TextOverflow.Ellipsis,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FillChecklistScreen(
    checklist: ChecklistEntity,
    uiState: ChecklistUiState,
    onBackClick: () -> Unit,
    onSubmit: (checklistId: String, inspector: String?, location: String?, notes: String?, date: String, status: String, answers: Map<String, AnswerInput>) -> Unit,
    onUserMessageShown: () -> Unit,
    modifier: Modifier = Modifier,
    onOpenHelpClick: () -> Unit = {},
    onNfcTagConsumed: () -> Unit = {},
) {
    val snackbarHostState = remember { SnackbarHostState() }
    var inspectorName by remember(
        checklist.id,
        uiState.deepLinkPrefilledInspector,
        uiState.userSettings.userName
    ) {
        mutableStateOf(uiState.deepLinkPrefilledInspector.ifBlank { uiState.userSettings.userName })
    }
    var inspectionLocation by remember(checklist.id, uiState.deepLinkPrefilledLocation) {
        mutableStateOf(uiState.deepLinkPrefilledLocation.ifBlank { uiState.userSettings.pdfDefaultLocation })
    }
    var notes by remember(checklist.id, uiState.deepLinkPrefilledNotes) {
        mutableStateOf(uiState.deepLinkPrefilledNotes)
    }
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
    var checkDate by remember(checklist.id, uiState.deepLinkPrefilledDate) {
        mutableStateOf(
            if (uiState.deepLinkPrefilledDate.isNotBlank()) {
                DateUtil.formatDateByLanguage(
                    uiState.deepLinkPrefilledDate,
                    uiState.userSettings.preferredLanguage
                )
            } else {
                DateUtil.getCurrentDateForLanguage(uiState.userSettings.preferredLanguage)
            }
        )
    }
    var status by remember { mutableStateOf("IN_PROGRESS") }

    val answersMap = remember(checklist.id) {
        mutableStateMapOf<String, AnswerInput>()
    }
    var defaultsInitialized by remember(checklist.id) { mutableStateOf(false) }

    LaunchedEffect(
        checklist.id,
        uiState.questionsForSelectedChecklist,
        uiState.deepLinkPrefilledAnswers,
    ) {
        val checklistQuestions =
            uiState.questionsForSelectedChecklist.filter { it.checklistid == checklist.id }
        if (!defaultsInitialized && checklistQuestions.isNotEmpty()) {
            if (uiState.deepLinkPrefilledAnswers.isNotEmpty()) {
                uiState.deepLinkPrefilledAnswers.forEach { (qId, input) ->
                    val current = answersMap[qId]
                    if (current == null || current.value.isBlank()) {
                        answersMap[qId] = input
                    }
                }
            }
            checklistQuestions.forEach { q ->
                when (q.type.lowercase()) {
                    "number" -> {
                        val defaultVal = q.options?.trim().orEmpty()
                        if (defaultVal.isNotBlank()) {
                            val current = answersMap[q.id] ?: AnswerInput()
                            if (current.value.isBlank()) {
                                answersMap[q.id] = current.copy(value = defaultVal)
                            }
                        }
                    }

                    "date" -> {
                        val current = answersMap[q.id] ?: AnswerInput()
                        if (current.value.isBlank()) {
                            answersMap[q.id] = current.copy(
                                value = DateUtil.toIsoDate("", uiState.userSettings.preferredLanguage),
                            )
                        }
                    }
                }
            }
            defaultsInitialized = true
        }
    }

    val selectedOtherChecklistProtocolIds = remember(checklist.id) {
        mutableStateMapOf<String, String>()
    }

    val otherChecklistSummariesBySourceId = remember(
        uiState.questionsForSelectedChecklist,
        uiState.allQuestions,
        uiState.allSubmissions,
        uiState.answers,
        uiState.userSettings.preferredLanguage,
    ) {
        uiState.questionsForSelectedChecklist
            .asSequence()
            .filter {
                it.type.equals(OverviewSummaryUtil.OTHER_CHECKLIST_TYPE, ignoreCase = true)
            }
            .mapNotNull { it.options?.trim()?.takeIf { id -> id.isNotEmpty() } }
            .distinct()
            .associateWith { sourceChecklistId ->
                OverviewSummaryUtil.buildSelectableProtocolSummaries(
                    sourceChecklistId = sourceChecklistId,
                    allQuestions = uiState.allQuestions,
                    allSubmissions = uiState.allSubmissions,
                    allAnswers = uiState.answers,
                    preferredLang = uiState.userSettings.preferredLanguage,
                )
            }
    }

    val nonFormulaQuestionIds = remember(uiState.questionsForSelectedChecklist) {
        uiState.questionsForSelectedChecklist
            .filterNot { it.type.equals("formula", ignoreCase = true) }
            .map { it.id }
    }
    val formulaInputsSnapshot =
        nonFormulaQuestionIds.map { id -> id to (answersMap[id]?.value ?: "") }
    val selectedProtocolIdsSnapshot = selectedOtherChecklistProtocolIds.toMap()
    LaunchedEffect(
        uiState.questionsForSelectedChecklist,
        uiState.userSettings.preferredLanguage,
        formulaInputsSnapshot,
        otherChecklistSummariesBySourceId,
        selectedProtocolIdsSnapshot,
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
                otherChecklistSummariesBySourceId = otherChecklistSummariesBySourceId,
                selectedProtocolIdsByQuestionId = selectedProtocolIdsSnapshot,
            )
            evaluated.forEach { (qId, computedValue) ->
                val current = answersMap[qId] ?: AnswerInput()
                if (current.value != computedValue) {
                    answersMap[qId] = current.copy(value = computedValue)
                }
            }
        }
    }
    var validationError by remember { mutableStateOf<String?>(null) }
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

    val localizedStatus = when (status) {
        "COMPLETED" -> stringResource(R.string.status_completed)
        "IN_PROGRESS" -> stringResource(R.string.status_in_progress)
        "PENDING" -> stringResource(R.string.status_pending)
        else -> status
    }
    val titleWithStatus = "${checklist.title} ($localizedStatus)"
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val cardBorder = if (isDark) {
        BorderStroke(1.dp, DarkCardBorderGold)
    } else {
        BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
    }
    val cardElevation = CardDefaults.cardElevation(defaultElevation = 4.dp)

    var isSubmitting by remember(checklist.id) { mutableStateOf(false) }

    val handleSubmit: () -> Unit = {
        if (!isSubmitting) {
            var rangeError: String? = null
            for (question in uiState.questionsForSelectedChecklist) {
                val ans = answersMap[question.id]?.value ?: ""
                if (question.type.lowercase() == "number" && ans.isNotBlank()) {
                    val num = ans.replace(',', '.').toDoubleOrNull()
                    if (num == null) {
                        rangeError =
                            "Question \"${question.title}\" requires a valid number"
                        break
                    }
                    if (question.minValue != null && num < question.minValue) {
                        rangeError =
                            "Question \"${question.title}\" must be >= ${question.minValue}"
                        break
                    }
                    if (question.maxValue != null && num > question.maxValue) {
                        rangeError =
                            "Question \"${question.title}\" must be <= ${question.maxValue}"
                        break
                    }
                }
            }

            if (rangeError != null) {
                validationError = rangeError
            } else {
                validationError = null
                isSubmitting = true
                onSubmit(
                    checklist.id,
                    inspectorName,
                    inspectionLocation,
                    notes,
                    checkDate,
                    status,
                    answersMap.toMap(),
                )
            }
        }
    }

    val requiredProgress = calculateRequiredQuestionsProgress(
        questions = uiState.questionsForSelectedChecklist.filter { it.checklistid == checklist.id },
        answers = answersMap,
    )

    Box(modifier = modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = stringResource(R.string.fill_out_checklist),
                            //style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            maxLines = 2,
                            //overflow = TextOverflow.Ellipsis,
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.Rounded.Cancel,
                                contentDescription = stringResource(R.string.back),
                            )
                        }
                    },
                    actions = {
                        Button(
                            onClick = handleSubmit,
                            enabled = !isSubmitting,
                            colors = appPrimaryButtonColors(),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.padding(end = 8.dp),
                        ) {
                            if (isSubmitting) {
                                CircularProgressIndicator(
                                    modifier = Modifier
                                        .padding(end = 6.dp)
                                        .size(16.dp),
                                    strokeWidth = 2.dp,
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Rounded.Save,
                                    contentDescription = null,
                                    modifier = Modifier.padding(end = 4.dp),
                                )
                            }
                            Text(stringResource(R.string.save))
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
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
            item(key = "header_title", contentType = "header_card") {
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
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        CardSectionTitle(
                            //text = stringResource(R.string.fill_out_checklist),
                            text = titleWithStatus,
                        )
                        /*Text(
                            text = titleWithStatus,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Medium,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )*/
                        RequiredQuestionsProgressSection(progress = requiredProgress)
                        if (validationError != null) {
                            Text(
                                text = validationError!!,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall,
                            )
                        }
                    }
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
                    border = cardBorder,
                    elevation = cardElevation,
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {

                        CardSectionTitle(
                            text = stringResource(R.string.submission_details_header),
                        )

                        Column(modifier = Modifier.fillMaxWidth()) {
                            EditableFieldHeaderLabel(stringResource(R.string.inspector_user_name))
                            EditableOutlinedTextField(
                                value = inspectorName,
                                onValueChange = { inspectorName = it },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }

                        Column(modifier = Modifier.fillMaxWidth()) {
                            EditableFieldHeaderLabel(stringResource(R.string.inspection_location))
                            EditableOutlinedTextField(
                                value = inspectionLocation,
                                onValueChange = { inspectionLocation = it },
                                placeholder = { Text(stringResource(R.string.pdf_default_location_label)) },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }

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
                                modifier = Modifier.darkGoldDialogBorder(RoundedCornerShape(28.dp)),
                                shape = RoundedCornerShape(28.dp),
                                confirmButton = {
                                    Button(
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
                                        },
                                        colors = appPrimaryButtonColors(),
                                        shape = RoundedCornerShape(12.dp),
                                    ) {
                                        Text(stringResource(R.string.add))
                                    }
                                },
                                dismissButton = {
                                    AppInactiveButton(onClick = { showDatePicker = false }) {
                                        Text(stringResource(R.string.cancel))
                                    }
                                }
                            ) {
                                DatePicker(state = datePickerState)
                            }
                        }

                        Column(modifier = Modifier.fillMaxWidth()) {
                            EditableFieldHeaderLabel(stringResource(R.string.check_date))
                            EditableOutlinedTextField(
                                value = checkDate,
                                onValueChange = { },
                                readOnly = true,
                                trailingIcon = {
                                    EditableFieldTrailingIconButton(
                                        imageVector = Icons.Rounded.CalendarToday,
                                        contentDescription = stringResource(R.string.check_date),
                                        onClick = { showDatePicker = true },
                                    )
                                },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .focusProperties { canFocus = false }
                                    .clickable { showDatePicker = true },
                            )
                        }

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
                        }*/

                        Column(modifier = Modifier.fillMaxWidth()) {
                            EditableFieldHeaderLabel(stringResource(R.string.notes_optional))
                            EditableOutlinedTextField(
                                value = notes,
                                onValueChange = {
                                    if (it.length <= MAX_TEXT_INPUT_LENGTH || it.length < notes.length) {
                                        notes = it
                                    }
                                },
                                trailingIcon = {
                                    TextBlockPickerTrailingIcon(
                                        textBlocks = uiState.textBlocks,
                                        onTextBlockSelected = { blockText ->
                                            val updatedNotes =
                                                if (notes.isBlank()) blockText else "$notes\n$blockText"
                                            notes = updatedNotes.take(MAX_TEXT_INPUT_LENGTH)
                                        },
                                    )
                                },
                                minLines = 3,
                                maxLines = 4,
                                modifier = Modifier.fillMaxWidth(),
                            )
                            Text(
                                text = "${notes.length} / $MAX_TEXT_INPUT_LENGTH",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.End,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 4.dp, end = 4.dp),
                            )
                        }
                    }
                }
            }

            if (uiState.questionsForSelectedChecklist.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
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
                                imageVector = Icons.AutoMirrored.Rounded.HelpCenter,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.75f),
                                modifier = Modifier.size(64.dp),
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = stringResource(R.string.no_questions_in_checklist),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = stringResource(R.string.questions_need_to_be_added),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                }
            } else {
                items(
                    items = uiState.questionsForSelectedChecklist,
                    key = { it.id },
                    contentType = { it.type.lowercase() },
                ) { question ->
                    if (question.type.lowercase() == "header") {
                        val headerBannerContainerColor = if (isDark) {
                            Color(0xFF1E325C).copy(alpha = 0.94f)
                        } else {
                            Color(0xFFEAF1FB).copy(alpha = 0.94f)
                        }
                        val headerBannerBorderColor = if (isDark) {
                            Color(0xFF8FB3F0).copy(alpha = 0.55f)
                        } else {
                            Color(0xFF3B63B2).copy(alpha = 0.40f)
                        }
                        val headerBannerContentColor =
                            if (isDark) Color.White else Color(0xFF102A43)

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 12.dp, bottom = 4.dp),
                            color = headerBannerContainerColor,
                            border = BorderStroke(1.dp, headerBannerBorderColor),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                val headerTitleDisplay = question.title
                                Text(
                                    text = headerTitleDisplay,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = headerBannerContentColor
                                )
                                if (!question.description.isNullOrBlank()) {
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = question.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = headerBannerContentColor.copy(
                                            alpha = 0.85f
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
                        val onDocumentChangedForQ = remember(question.id) {
                            { uri: String? ->
                                val current = answersMap[question.id] ?: AnswerInput()
                                answersMap[question.id] = current.copy(
                                    documentUri = uri,
                                    documentPath = if (uri == null) null else current.documentPath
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

                        val otherSummariesForQ = if (question.type.equals(
                                OverviewSummaryUtil.OTHER_CHECKLIST_TYPE,
                                ignoreCase = true
                            )
                        ) {
                            otherChecklistSummariesBySourceId[question.options?.trim()].orEmpty()
                        } else {
                            emptyList()
                        }
                        val onOtherChecklistProtocolSelectedForQ = remember(
                            question.id,
                            otherSummariesForQ,
                            uiState.questionsForSelectedChecklist,
                        ) {
                            { selectedProtocol: ProtocolSummaryItem ->
                                selectedOtherChecklistProtocolIds[question.id] =
                                    selectedProtocol.submissionId
                                val siblingUpdates = OverviewSummaryUtil.resolveMatchingSiblingAnswers(
                                    triggerQuestionId = question.id,
                                    selectedProtocol = selectedProtocol,
                                    allSourceProtocols = otherSummariesForQ,
                                    targetQuestions = uiState.questionsForSelectedChecklist,
                                    currentAnswersByQuestionId = answersMap.mapValues { it.value.value },
                                    maxTextLength = MAX_TEXT_INPUT_LENGTH,
                                )
                                siblingUpdates.forEach { (targetQuestionId, newValue) ->
                                    val current = answersMap[targetQuestionId] ?: AnswerInput()
                                    answersMap[targetQuestionId] = current.copy(value = newValue)
                                }
                            }
                        }
                        val onResetQuestionForQ = remember(question.id) {
                            {
                                selectedOtherChecklistProtocolIds.remove(question.id)
                                if (question.type.equals("formula", ignoreCase = true)) {
                                    val current = answersMap[question.id] ?: AnswerInput()
                                    answersMap[question.id] = current.copy(
                                        notes = null,
                                        imageUri = null,
                                        imagePath = null,
                                        pictureSize = "medium",
                                        documentUri = null,
                                        documentPath = null,
                                    )
                                } else {
                                    answersMap[question.id] = AnswerInput()
                                }
                                if (activeNfcQuestionId == question.id) {
                                    activeNfcQuestionId = null
                                }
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
                            currentDocumentUri = answersMap[question.id]?.documentUri
                                ?: answersMap[question.id]?.documentPath,
                            onDocumentChanged = onDocumentChangedForQ,
                            onResetQuestion = onResetQuestionForQ,
                            isActiveNfcTarget = (activeNfcQuestionId == question.id),
                            onActivateNfcScan = onActivateNfcScanForQ,
                            textBlocks = uiState.textBlocks,
                            otherChecklistSummaries = otherSummariesForQ,
                            onOtherChecklistProtocolSelected = onOtherChecklistProtocolSelectedForQ,
                            currentPictureSize = answersMap[question.id]?.pictureSize ?: "medium",
                            onPictureSizeChanged = onPictureSizeChangedForQ,
                            preferredLang = uiState.userSettings.preferredLanguage,
                        )
                    }
                }
            }

            if (uiState.questionsForSelectedChecklist.isNotEmpty()) {
                item {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                        ) {
                            if (validationError != null) {
                                Surface(
                                    color = MaterialTheme.colorScheme.errorContainer,
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(bottom = 8.dp),
                                ) {
                                    Text(
                                        text = validationError!!,
                                        color = MaterialTheme.colorScheme.onErrorContainer,
                                        style = MaterialTheme.typography.bodySmall,
                                        modifier = Modifier.padding(
                                            horizontal = 12.dp,
                                            vertical = 8.dp
                                        ),
                                    )
                                }
                            }
                            Button(
                                onClick = handleSubmit,
                                enabled = !isSubmitting,
                                colors = appPrimaryButtonColors(),
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                            ) {
                                if (isSubmitting) {
                                    CircularProgressIndicator(
                                        modifier = Modifier
                                            .padding(end = 8.dp)
                                            .size(18.dp),
                                        strokeWidth = 2.dp,
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Rounded.Save,
                                        contentDescription = null,
                                        modifier = Modifier.padding(end = 8.dp),
                                    )
                                }
                                Text(stringResource(R.string.save))
                            }
                        }
                    }
                }
            }

        }
    }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnswerQuestionItem(
    question: ChecklistQuestionEntity,
    currentAnswer: String,
    onAnswerChanged: (String) -> Unit,
    currentNotes: String,
    onNotesChanged: (String) -> Unit,
    modifier: Modifier = Modifier,
    currentImageUri: String? = null,
    onImageChanged: (String?) -> Unit = {},
    currentDocumentUri: String? = null,
    onDocumentChanged: (String?) -> Unit = {},
    onResetQuestion: () -> Unit = {},
    isActiveNfcTarget: Boolean = false,
    onActivateNfcScan: () -> Unit = {},
    textBlocks: List<TextBlockEntity> = emptyList(),
    otherChecklistSummaries: List<ProtocolSummaryItem> = emptyList(),
    onOtherChecklistProtocolSelected: ((ProtocolSummaryItem) -> Unit)? = null,
    currentPictureSize: String = "medium",
    onPictureSizeChanged: (String) -> Unit = {},
    preferredLang: String = "en",
) {
    val context = LocalContext.current
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val cardBorder = if (isDark) {
        BorderStroke(1.dp, DarkCardBorderGold)
    } else {
        BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
    }
    val appearance = LocalAppAppearance.current
    val cardStyle = appearance.otherCardStyle
    val questionTitleColor = cardStyle.resolvedTitleColor(
        if (isDark) Color.White else Color(0xFF5E35B1)
    )
    var isNotesExpanded by rememberSaveable(question.id) { mutableStateOf(false) }
    val showNotesField = currentNotes.isNotBlank() || isNotesExpanded
    val hasPicture = !currentImageUri.isNullOrBlank()
    val hasDocument = !currentDocumentUri.isNullOrBlank()
    val isFormulaQuestion = question.type.equals("formula", ignoreCase = true)
    val canResetQuestion =
        (!isFormulaQuestion && currentAnswer.isNotBlank()) ||
                currentNotes.isNotBlank() ||
                hasPicture ||
                hasDocument
    val handleResetQuestion: () -> Unit = {
        isNotesExpanded = false
        onResetQuestion()
    }
    val showsInlineCharCounter = when (question.type.lowercase()) {
        "checkbox", "number", "date", "date_time", "datetime",
        "combobox", "multiselect", "nfc", "qr-code", "qrcode",
        "gps", "formula" -> false

        else -> true
    }

    var tempCameraUri by rememberSaveable(question.id) { mutableStateOf<String?>(null) }

    val cameraLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success && !tempCameraUri.isNullOrBlank()) {
                onImageChanged(tempCameraUri)
            }
        }

    val galleryLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                onImageChanged(uri.toString())
            }
        }

    val pdfPickerLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
            if (uri != null) {
                onDocumentChanged(uri.toString())
            }
        }

    val cameraPermissionLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            if (isGranted) {
                val photoFile =
                    File(context.cacheDir, "camera_pic_${System.currentTimeMillis()}.jpg")
                val uri = FileProvider.getUriForFile(
                    context,
                    "${context.packageName}.fileprovider",
                    photoFile
                )
                tempCameraUri = uri.toString()
                cameraLauncher.launch(uri)
            }
        }

    fun launchCamera() {
        if (ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            val photoFile = File(
                context.cacheDir,
                "camera_pic_${System.currentTimeMillis()}.jpg"
            )
            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                photoFile
            )
            tempCameraUri = uri.toString()
            cameraLauncher.launch(uri)
        } else {
            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    val onToggleNotes = {
        if (currentNotes.isBlank()) {
            isNotesExpanded = !isNotesExpanded
        }
    }
    val onUploadPicture = { galleryLauncher.launch("image/*") }
    val onUploadPdf = { pdfPickerLauncher.launch(arrayOf("application/pdf")) }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        ),
        border = cardBorder,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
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
                    fontWeight = cardStyle.titleFontWeight,
                    color = questionTitleColor,
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp),
                )
                if (question.type.equals("formula", ignoreCase = true)) {
                    AssistChip(
                        onClick = {},
                        label = { Text(stringResource(R.string.answer_type_formula)) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            labelColor = MaterialTheme.colorScheme.onSecondaryContainer,
                        ),
                        shape = RoundedCornerShape(12.dp),
                    )
                } else {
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
            }

            if (!question.description.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = question.description,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = cardStyle.textFontWeight,
                    color = cardStyle.textColor,
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            when (question.type.lowercase()) {
                "checkbox" -> {
                    val isChecked = currentAnswer.equals("true", ignoreCase = true) || currentAnswer.equals("yes", ignoreCase = true)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        EditableFieldCheckbox(
                            checked = isChecked,
                            onCheckedChange = { checked ->
                                onAnswerChanged(if (checked) "true" else "false")
                            },
                        )
                        Text(text = if (isChecked) stringResource(R.string.yes_checked) else stringResource(R.string.no_unchecked))
                    }
                }

                "combobox" -> {
                    val optionsList = question.options?.split(",")?.map { it.trim() }?.filter { it.isNotBlank() } ?: emptyList()
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        optionsList.forEach { option ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                EditableFieldRadioButton(
                                    selected = currentAnswer.equals(option, ignoreCase = true),
                                    onClick = { onAnswerChanged(option) },
                                )
                                Text(
                                    text = option,
                                    style = MaterialTheme.typography.bodyMedium,
                                )
                            }
                        }
                    }
                }

                "multiselect" -> {
                    val optionsList = question.options?.split(",")?.map { it.trim() }?.filter { it.isNotBlank() } ?: emptyList()
                    val selectedSet = currentAnswer.split(",").map { it.trim() }.filter { it.isNotBlank() }.toSet()

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        optionsList.forEach { option ->
                            val isSelected = selectedSet.contains(option)
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                EditableFieldCheckbox(
                                    checked = isSelected,
                                    onCheckedChange = { checked ->
                                        val newSet = if (checked) {
                                            selectedSet + option
                                        } else {
                                            selectedSet - option
                                        }
                                        val orderedResult =
                                            optionsList.filter { newSet.contains(it) } + newSet.filter {
                                                !optionsList.contains(it)
                                            }
                                        onAnswerChanged(orderedResult.joinToString(", "))
                                    },
                                )
                                Text(
                                    text = option,
                                    style = MaterialTheme.typography.bodyMedium,
                                )
                            }
                        }
                    }
                }

                "number" -> {
                    val labelText = buildString {
                        append(stringResource(R.string.enter_number))
                        if (question.minValue != null && question.maxValue != null) {
                            append(" (${question.minValue} - ${question.maxValue})")
                        } else if (question.minValue != null) {
                            append(" (Min: ${question.minValue})")
                        } else if (question.maxValue != null) {
                            append(" (Max: ${question.maxValue})")
                        }
                    }

                    val normalizedVal = currentAnswer.trim().replace(',', '.')
                    val numVal = normalizedVal.toDoubleOrNull()
                    val isInvalidFormat = currentAnswer.isNotBlank() && numVal == null
                    val isOutOfRange = numVal != null && (
                            (question.minValue != null && numVal < question.minValue) ||
                                    (question.maxValue != null && numVal > question.maxValue)
                            )
                    val hasError = isInvalidFormat || isOutOfRange

                    val errorMessage = when {
                        isInvalidFormat -> stringResource(R.string.invalid_number)
                        isOutOfRange -> {
                            if (question.minValue != null && question.maxValue != null) {
                                stringResource(
                                    R.string.number_out_of_range,
                                    question.minValue,
                                    question.maxValue
                                )
                            } else if (question.minValue != null) {
                                stringResource(R.string.number_min_value_error, question.minValue)
                            } else {
                                stringResource(R.string.number_max_value_error, question.maxValue!!)
                            }
                        }

                        else -> null
                    }

                    if (question.minValue != null || question.maxValue != null) {
                        EditableFieldHeaderLabel(labelText)
                    }
                    EditableOutlinedTextField(
                        value = currentAnswer,
                        onValueChange = onAnswerChanged,
                        placeholder = { Text(labelText) },
                        isError = hasError,
                        supportingText = errorMessage?.let { { Text(it) } },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }

                "date" -> {
                    val displayDate = remember(currentAnswer, preferredLang) {
                        DateUtil.formatDateForDisplay(currentAnswer, preferredLang)
                    }
                    var showDatePicker by remember { mutableStateOf(false) }

                    if (showDatePicker) {
                        val initialDateMillis = remember(currentAnswer, preferredLang) {
                            val localCal = Calendar.getInstance()
                            var year = localCal.get(Calendar.YEAR)
                            var month = localCal.get(Calendar.MONTH) + 1
                            var day = localCal.get(Calendar.DAY_OF_MONTH)
                            if (currentAnswer.isNotBlank()) {
                                val iso = DateUtil.toIsoDate(currentAnswer, preferredLang)
                                val parts = iso.split("-")
                                if (parts.size >= 3) {
                                    parts[0].toIntOrNull()?.let { year = it }
                                    parts[1].toIntOrNull()?.takeIf { it in 1..12 }
                                        ?.let { month = it }
                                    parts[2].toIntOrNull()?.takeIf { it in 1..31 }
                                        ?.let { day = it }
                                }
                            }
                            Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
                                clear()
                                set(year, month - 1, day)
                            }.timeInMillis
                        }
                        val datePickerState = rememberDatePickerState(
                            initialSelectedDateMillis = initialDateMillis,
                        )

                        DatePickerDialog(
                            onDismissRequest = { showDatePicker = false },
                            modifier = Modifier.darkGoldDialogBorder(RoundedCornerShape(28.dp)),
                            shape = RoundedCornerShape(28.dp),
                            confirmButton = {
                                Button(
                                    onClick = {
                                        val selectedMillis =
                                            datePickerState.selectedDateMillis ?: initialDateMillis
                                        val utcCal =
                                            Calendar.getInstance(TimeZone.getTimeZone("UTC"))
                                                .apply {
                                                    timeInMillis = selectedMillis
                                                }
                                        val isoDate = String.format(
                                            Locale.US,
                                            "%04d-%02d-%02d",
                                            utcCal.get(Calendar.YEAR),
                                            utcCal.get(Calendar.MONTH) + 1,
                                            utcCal.get(Calendar.DAY_OF_MONTH),
                                        )
                                        onAnswerChanged(isoDate)
                                        showDatePicker = false
                                    },
                                    colors = appPrimaryButtonColors(),
                                    shape = RoundedCornerShape(12.dp),
                                ) {
                                    Text(stringResource(android.R.string.ok))
                                }
                            },
                            dismissButton = {
                                AppInactiveButton(onClick = { showDatePicker = false }) {
                                    Text(stringResource(R.string.cancel))
                                }
                            },
                        ) {
                            DatePicker(state = datePickerState)
                        }
                    }

                    Box(modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showDatePicker = true }) {
                        EditableOutlinedTextField(
                            value = displayDate,
                            onValueChange = {},
                            readOnly = true,
                            enabled = false,
                            singleLine = true,
                            placeholder = { Text(stringResource(R.string.answer_type_date)) },
                            trailingIcon = {
                                EditableFieldTrailingIconButton(
                                    imageVector = Icons.Rounded.CalendarToday,
                                    contentDescription = stringResource(R.string.answer_type_date),
                                    onClick = { showDatePicker = true },
                                )
                            },
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }

                "date_time", "datetime" -> {
                    val displayDateTime = remember(currentAnswer, preferredLang) {
                        DateUtil.formatDateTimeForDisplay(currentAnswer, preferredLang)
                    }
                    var showDatePicker by remember { mutableStateOf(false) }
                    var showTimePicker by remember { mutableStateOf(false) }
                    var pendingYear by remember { mutableIntStateOf(0) }
                    var pendingMonth by remember { mutableIntStateOf(1) }
                    var pendingDay by remember { mutableIntStateOf(1) }

                    if (showDatePicker) {
                        val initialDateMillis = remember(currentAnswer) {
                            val localCal = Calendar.getInstance()
                            var year = localCal.get(Calendar.YEAR)
                            var month = localCal.get(Calendar.MONTH) + 1
                            var day = localCal.get(Calendar.DAY_OF_MONTH)
                            if (currentAnswer.isNotBlank()) {
                                val parts = currentAnswer.trim()
                                    .split(Regex("[-T: ]"))
                                    .filter { it.isNotBlank() }
                                if (parts.size >= 3) {
                                    parts[0].toIntOrNull()?.let { year = it }
                                    parts[1].toIntOrNull()?.takeIf { it in 1..12 }
                                        ?.let { month = it }
                                    parts[2].toIntOrNull()?.takeIf { it in 1..31 }
                                        ?.let { day = it }
                                }
                            }
                            Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
                                clear()
                                set(year, month - 1, day)
                            }.timeInMillis
                        }
                        val datePickerState = rememberDatePickerState(
                            initialSelectedDateMillis = initialDateMillis,
                        )

                        DatePickerDialog(
                            onDismissRequest = { showDatePicker = false },
                            modifier = Modifier.darkGoldDialogBorder(RoundedCornerShape(28.dp)),
                            shape = RoundedCornerShape(28.dp),
                            confirmButton = {
                                Button(
                                    onClick = {
                                        val selectedMillis =
                                            datePickerState.selectedDateMillis ?: initialDateMillis
                                        val utcCal =
                                            Calendar.getInstance(TimeZone.getTimeZone("UTC"))
                                                .apply {
                                                    timeInMillis = selectedMillis
                                                }
                                        pendingYear = utcCal.get(Calendar.YEAR)
                                        pendingMonth = utcCal.get(Calendar.MONTH) + 1
                                        pendingDay = utcCal.get(Calendar.DAY_OF_MONTH)
                                        showDatePicker = false
                                        showTimePicker = true
                                    },
                                    colors = appPrimaryButtonColors(),
                                    shape = RoundedCornerShape(12.dp),
                                ) {
                                    Text(stringResource(android.R.string.ok))
                                }
                            },
                            dismissButton = {
                                AppInactiveButton(onClick = { showDatePicker = false }) {
                                    Text(stringResource(R.string.cancel))
                                }
                            },
                        ) {
                            DatePicker(state = datePickerState)
                        }
                    }

                    if (showTimePicker) {
                        val (initHour, initMinute) = remember(currentAnswer) {
                            val localCal = Calendar.getInstance()
                            var hour = localCal.get(Calendar.HOUR_OF_DAY)
                            var minute = localCal.get(Calendar.MINUTE)
                            if (currentAnswer.isNotBlank()) {
                                val parts = currentAnswer.trim()
                                    .split(Regex("[-T: ]"))
                                    .filter { it.isNotBlank() }
                                if (parts.size >= 5) {
                                    parts[3].toIntOrNull()?.takeIf { it in 0..23 }
                                        ?.let { hour = it }
                                    parts[4].toIntOrNull()?.takeIf { it in 0..59 }
                                        ?.let { minute = it }
                                }
                            }
                            Pair(hour, minute)
                        }
                        val is24Hour = !preferredLang.startsWith("en", ignoreCase = true)
                        val timePickerState = rememberTimePickerState(
                            initialHour = initHour,
                            initialMinute = initMinute,
                            is24Hour = is24Hour,
                        )
                        var displayMode by remember {
                            mutableStateOf(TimePickerDisplayMode.Picker)
                        }

                        TimePickerDialog(
                            onDismissRequest = { showTimePicker = false },
                            modifier = Modifier.darkGoldDialogBorder(RoundedCornerShape(28.dp)),
                            shape = RoundedCornerShape(28.dp),
                            title = { TimePickerDialogDefaults.Title(displayMode = displayMode) },
                            modeToggleButton = {
                                TimePickerDialogDefaults.DisplayModeToggle(
                                    onDisplayModeChange = {
                                        displayMode =
                                            if (displayMode == TimePickerDisplayMode.Picker) {
                                                TimePickerDisplayMode.Input
                                            } else {
                                                TimePickerDisplayMode.Picker
                                            }
                                    },
                                    displayMode = displayMode,
                                )
                            },
                            confirmButton = {
                                Button(
                                    onClick = {
                                        val isoDateTime = String.format(
                                            Locale.US,
                                            "%04d-%02d-%02d-%02d-%02d",
                                            pendingYear,
                                            pendingMonth,
                                            pendingDay,
                                            timePickerState.hour,
                                            timePickerState.minute,
                                        )
                                        onAnswerChanged(isoDateTime)
                                        showTimePicker = false
                                    },
                                    colors = appPrimaryButtonColors(),
                                    shape = RoundedCornerShape(12.dp),
                                ) {
                                    Text(stringResource(android.R.string.ok))
                                }
                            },
                            dismissButton = {
                                AppInactiveButton(onClick = { showTimePicker = false }) {
                                    Text(stringResource(R.string.cancel))
                                }
                            },
                        ) {
                            if (displayMode == TimePickerDisplayMode.Picker) {
                                TimePicker(state = timePickerState)
                            } else {
                                TimeInput(state = timePickerState)
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { showDatePicker = true },
                        ) {
                            EditableOutlinedTextField(
                                value = displayDateTime,
                                onValueChange = {},
                                readOnly = true,
                                enabled = false,
                                singleLine = true,
                                placeholder = { Text(stringResource(R.string.answer_type_date_time)) },
                                trailingIcon = {
                                    EditableFieldTrailingIconButton(
                                        imageVector = Icons.Rounded.Schedule,
                                        contentDescription = stringResource(R.string.answer_type_date_time),
                                        onClick = { showDatePicker = true },
                                    )
                                },
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }

                        Button(
                            onClick = {
                                val now = Calendar.getInstance()
                                val isoDateTime = String.format(
                                    Locale.US,
                                    "%04d-%02d-%02d-%02d-%02d",
                                    now.get(Calendar.YEAR),
                                    now.get(Calendar.MONTH) + 1,
                                    now.get(Calendar.DAY_OF_MONTH),
                                    now.get(Calendar.HOUR_OF_DAY),
                                    now.get(Calendar.MINUTE),
                                )
                                onAnswerChanged(isoDateTime)
                            },
                            colors = appPrimaryButtonColors(),
                            shape = RoundedCornerShape(12.dp),
                        ) {
                            Text(stringResource(R.string.now))
                        }
                    }
                }

                "nfc" -> {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        EditableOutlinedTextField(
                            value = currentAnswer,
                            onValueChange = {
                                if (it.length <= MAX_TEXT_INPUT_LENGTH || it.length < currentAnswer.length) {
                                    onAnswerChanged(it)
                                }
                            },
                            placeholder = { Text(stringResource(R.string.scan_or_enter_nfc)) },
                            singleLine = false,
                            minLines = 3,
                            maxLines = 6,
                            modifier = Modifier.fillMaxWidth(),
                        )
                        Button(
                            onClick = onActivateNfcScan,
                            colors = appPrimaryButtonColors(),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(if (isActiveNfcTarget) stringResource(R.string.nfc_ready_tap) else stringResource(R.string.scan_nfc_button))
                        }
                    }
                }

                "qr-code", "qrcode" -> {
                    var isQrScannerOpen by remember { mutableStateOf(false) }
                    val urlToOpen = remember(currentAnswer) { UrlUtil.extractUrl(currentAnswer) }

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        EditableOutlinedTextField(
                            value = currentAnswer,
                            onValueChange = {
                                if (it.length <= MAX_TEXT_INPUT_LENGTH || it.length < currentAnswer.length) {
                                    onAnswerChanged(it)
                                }
                            },
                            placeholder = { Text(stringResource(R.string.scan_or_enter_qr)) },
                            singleLine = false,
                            minLines = 3,
                            maxLines = 6,
                            trailingIcon = if (urlToOpen != null) {
                                {
                                    EditableFieldTrailingIconButton(
                                        imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                        contentDescription = stringResource(R.string.open_in_browser),
                                        onClick = {
                                            UrlUtil.openInBrowser(
                                                context,
                                                urlToOpen,
                                            )
                                        },
                                    )
                                }
                            } else null,
                            modifier = Modifier.fillMaxWidth(),
                        )

                        if (urlToOpen != null) {
                            Button(
                                onClick = { UrlUtil.openInBrowser(context, urlToOpen) },
                                colors = appPrimaryButtonColors(),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                    contentDescription = null,
                                    modifier = Modifier.padding(end = 8.dp),
                                )
                                Text(stringResource(R.string.open_in_browser))
                            }
                        }

                        Button(
                            onClick = { isQrScannerOpen = true },
                            colors = appPrimaryButtonColors(),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.QrCodeScanner,
                                contentDescription = null,
                                modifier = Modifier.padding(end = 8.dp),
                            )
                            Text(stringResource(R.string.scan_qr_button))
                        }
                    }

                    if (isQrScannerOpen) {
                        QrCodeScannerDialog(
                            onDismiss = { isQrScannerOpen = false },
                            onQrCodeScanned = { qrResult ->
                                onAnswerChanged(qrResult.take(MAX_TEXT_INPUT_LENGTH))
                                isQrScannerOpen = false
                            },
                        )
                    }
                }

                "gps" -> {
                    var isLoadingGps by remember { mutableStateOf(false) }
                    var gpsError by remember { mutableStateOf<LocationError?>(null) }
                    var cancelGpsRequest by remember { mutableStateOf<(() -> Unit)?>(null) }
                    val coordinates = remember(currentAnswer) {
                        LocationUtil.extractCoordinates(currentAnswer)
                    }

                    DisposableEffect(Unit) {
                        onDispose {
                            cancelGpsRequest?.invoke()
                            cancelGpsRequest = null
                        }
                    }

                    fun startGpsLookup() {
                        gpsError = null
                        isLoadingGps = true
                        cancelGpsRequest?.invoke()
                        cancelGpsRequest = LocationUtil.requestCurrentLocation(
                            context = context,
                            onSuccess = { location ->
                                isLoadingGps = false
                                cancelGpsRequest = null
                                gpsError = null
                                onAnswerChanged(LocationUtil.formatCoordinates(location))
                            },
                            onError = { error ->
                                isLoadingGps = false
                                cancelGpsRequest = null
                                gpsError = error
                            },
                        )
                    }

                    val locationPermissionLauncher = rememberLauncherForActivityResult(
                        contract = ActivityResultContracts.RequestMultiplePermissions(),
                    ) { permissions ->
                        val granted =
                            permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                                    permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
                        if (granted) {
                            startGpsLookup()
                        } else {
                            gpsError = LocationError.PERMISSION_DENIED
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        EditableOutlinedTextField(
                            value = currentAnswer,
                            onValueChange = {
                                if (it.length <= MAX_TEXT_INPUT_LENGTH || it.length < currentAnswer.length) {
                                    gpsError = null
                                    onAnswerChanged(it)
                                }
                            },
                            placeholder = { Text(stringResource(R.string.gps_coordinates_placeholder)) },
                            singleLine = false,
                            minLines = 1,
                            maxLines = 3,
                            trailingIcon = if (coordinates != null) {
                                {
                                    EditableFieldTrailingIconButton(
                                        imageVector = Icons.Rounded.Map,
                                        contentDescription = stringResource(R.string.open_in_map),
                                        onClick = {
                                            LocationUtil.openInMaps(
                                                context,
                                                coordinates.first,
                                                coordinates.second,
                                            )
                                        },
                                    )
                                }
                            } else null,
                            modifier = Modifier.fillMaxWidth(),
                        )

                        gpsError?.let { error ->
                            val errorText = when (error) {
                                LocationError.PERMISSION_DENIED ->
                                    stringResource(R.string.gps_permission_denied)

                                LocationError.LOCATION_DISABLED ->
                                    stringResource(R.string.gps_location_disabled)

                                LocationError.UNAVAILABLE ->
                                    stringResource(R.string.gps_location_unavailable)
                            }
                            Text(
                                text = errorText,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error,
                            )
                        }

                        if (coordinates != null) {
                            Button(
                                onClick = {
                                    LocationUtil.openInMaps(
                                        context,
                                        coordinates.first,
                                        coordinates.second,
                                    )
                                },
                                colors = appPrimaryButtonColors(),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Map,
                                    contentDescription = null,
                                    modifier = Modifier.padding(end = 8.dp),
                                )
                                Text(stringResource(R.string.open_in_map))
                            }
                        }

                        Button(
                            onClick = {
                                if (isLoadingGps) {
                                    cancelGpsRequest?.invoke()
                                    cancelGpsRequest = null
                                    isLoadingGps = false
                                } else if (LocationUtil.hasLocationPermission(context)) {
                                    startGpsLookup()
                                } else {
                                    locationPermissionLauncher.launch(
                                        arrayOf(
                                            Manifest.permission.ACCESS_FINE_LOCATION,
                                            Manifest.permission.ACCESS_COARSE_LOCATION,
                                        )
                                    )
                                }
                            },
                            colors = appPrimaryButtonColors(),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            if (isLoadingGps) {
                                CircularProgressIndicator(
                                    modifier = Modifier
                                        .padding(end = 8.dp)
                                        .size(18.dp),
                                    strokeWidth = 2.dp,
                                    color = EditableFieldIconContent,
                                )
                                Text(stringResource(R.string.getting_gps_position))
                            } else {
                                Icon(
                                    imageVector = Icons.Rounded.MyLocation,
                                    contentDescription = null,
                                    modifier = Modifier.padding(end = 8.dp),
                                )
                                Text(stringResource(R.string.get_gps_button))
                            }
                        }
                    }
                }

                "formula" -> {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        EditableFieldHeaderLabel(stringResource(R.string.answer_type_formula))
                        OutlinedTextField(
                            value = currentAnswer.ifBlank { "—" },
                            onValueChange = {},
                            readOnly = true,
                            enabled = false,
                            supportingText = if (currentAnswer.isBlank()) {
                                { Text(stringResource(R.string.formula_auto_calculated)) }
                            } else null,
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Calculate,
                                    contentDescription = null,
                                )
                            },
                            textStyle = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                            ),
                            colors = checklistReadOnlyFieldColors(),
                            shape = EditableFieldShape,
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }

                OverviewSummaryUtil.OTHER_CHECKLIST_TYPE -> {
                    EditableOutlinedTextField(
                        value = currentAnswer,
                        onValueChange = {
                            if (it.length <= MAX_TEXT_INPUT_LENGTH || it.length < currentAnswer.length) {
                                onAnswerChanged(it)
                            }
                        },
                        placeholder = { Text(stringResource(R.string.other_checklist_pick_protocol)) },
                        trailingIcon = {
                            OtherChecklistPickerTrailingIcon(
                                protocolSummaries = otherChecklistSummaries,
                                onProtocolSelected = { selectedItem ->
                                    onAnswerChanged(selectedItem.summaryText.take(MAX_TEXT_INPUT_LENGTH))
                                    onOtherChecklistProtocolSelected?.invoke(selectedItem)
                                },
                            )
                        },
                        singleLine = false,
                        minLines = 2,
                        maxLines = 5,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        AnswerExtrasActionIconsRow(
                            isNotesActive = showNotesField,
                            hasPicture = hasPicture,
                            hasDocument = hasDocument,
                            canReset = canResetQuestion,
                            onToggleNotes = onToggleNotes,
                            onTakePicture = { launchCamera() },
                            onUploadPicture = onUploadPicture,
                            onUploadPdf = onUploadPdf,
                            onReset = handleResetQuestion,
                        )
                        Text(
                            text = "${currentAnswer.length} / $MAX_TEXT_INPUT_LENGTH",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(end = 4.dp),
                        )
                    }
                }

                else -> { // text
                    EditableOutlinedTextField(
                        value = currentAnswer,
                        onValueChange = {
                            if (it.length <= MAX_TEXT_INPUT_LENGTH || it.length < currentAnswer.length) {
                                onAnswerChanged(it)
                            }
                        },
                        placeholder = { Text(stringResource(R.string.enter_response)) },
                        trailingIcon = {
                            TextBlockPickerTrailingIcon(
                                textBlocks = textBlocks,
                                onTextBlockSelected = { blockText ->
                                    val updatedAnswer =
                                        if (currentAnswer.isBlank()) blockText else "$currentAnswer\n$blockText"
                                    onAnswerChanged(updatedAnswer.take(MAX_TEXT_INPUT_LENGTH))
                                },
                            )
                        },
                        singleLine = false,
                        minLines = 3,
                        maxLines = 8,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        AnswerExtrasActionIconsRow(
                            isNotesActive = showNotesField,
                            hasPicture = hasPicture,
                            hasDocument = hasDocument,
                            canReset = canResetQuestion,
                            onToggleNotes = onToggleNotes,
                            onTakePicture = { launchCamera() },
                            onUploadPicture = onUploadPicture,
                            onUploadPdf = onUploadPdf,
                            onReset = handleResetQuestion,
                        )
                        Text(
                            text = "${currentAnswer.length} / $MAX_TEXT_INPUT_LENGTH",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(end = 4.dp),
                        )
                    }

                    val textUrlToOpen =
                        remember(currentAnswer) { UrlUtil.extractUrl(currentAnswer) }
                    if (textUrlToOpen != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(
                            onClick = { UrlUtil.openInBrowser(context, textUrlToOpen) },
                            colors = appPrimaryButtonColors(),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                contentDescription = null,
                                modifier = Modifier.padding(end = 8.dp),
                            )
                            Text(stringResource(R.string.open_in_browser))
                        }
                    }
                }
            }

            if (!showsInlineCharCounter) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    AnswerExtrasActionIconsRow(
                        isNotesActive = showNotesField,
                        hasPicture = hasPicture,
                        hasDocument = hasDocument,
                        canReset = canResetQuestion,
                        onToggleNotes = onToggleNotes,
                        onTakePicture = { launchCamera() },
                        onUploadPicture = onUploadPicture,
                        onUploadPdf = onUploadPdf,
                        onReset = handleResetQuestion,
                    )
                }
            }

            AnimatedVisibility(visible = showNotesField) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    EditableFieldHeaderLabel(stringResource(R.string.answer_notes_optional))
                    EditableOutlinedTextField(
                        value = currentNotes,
                        onValueChange = {
                            if (it.length <= MAX_TEXT_INPUT_LENGTH || it.length < currentNotes.length) {
                                onNotesChanged(it)
                            }
                        },
                        singleLine = false,
                        minLines = 2,
                        maxLines = 6,
                        trailingIcon = {
                            TextBlockPickerTrailingIcon(
                                textBlocks = textBlocks,
                                onTextBlockSelected = { blockText ->
                                    val updatedNotes =
                                        if (currentNotes.isBlank()) blockText else "$currentNotes\n$blockText"
                                    onNotesChanged(updatedNotes.take(MAX_TEXT_INPUT_LENGTH))
                                },
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Text(
                        text = "${currentNotes.length} / $MAX_TEXT_INPUT_LENGTH",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.End,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp, end = 4.dp),
                    )
                }
            }

            AnimatedVisibility(visible = hasPicture) {
                AnswerPictureAttachmentSection(
                    imageUri = currentImageUri.orEmpty(),
                    currentPictureSize = currentPictureSize,
                    onPictureSizeChanged = onPictureSizeChanged,
                    onTakePicture = { launchCamera() },
                    onUploadPicture = onUploadPicture,
                    onRemovePicture = { onImageChanged(null) },
                )
            }

            AnimatedVisibility(visible = hasDocument) {
                AnswerPdfAttachmentSection(
                    documentUri = currentDocumentUri.orEmpty(),
                    onUploadPdf = onUploadPdf,
                    onRemoveDocument = { onDocumentChanged(null) },
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AnswerExtrasActionIconsRow(
    isNotesActive: Boolean,
    hasPicture: Boolean,
    hasDocument: Boolean,
    canReset: Boolean,
    onToggleNotes: () -> Unit,
    onTakePicture: () -> Unit,
    onUploadPicture: () -> Unit,
    onUploadPdf: () -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val defaultTint = MaterialTheme.colorScheme.onSurface
    val activeTint = MaterialTheme.colorScheme.primary
    val pdfActiveTint = Color(0xFFD32F2F)
    val activeContainerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)

    CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides 36.dp) {
        Row(
            modifier = modifier,
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AnswerExtraActionIconButton(
                imageVector = Icons.Rounded.EditNote,
                tooltipText = stringResource(R.string.answer_notes_action),
                tint = if (isNotesActive) activeTint else defaultTint,
                containerColor = if (isNotesActive) activeContainerColor else Color.Transparent,
                onClick = onToggleNotes,
            )
            AnswerExtraActionIconButton(
                imageVector = Icons.Rounded.CameraAlt,
                tooltipText = stringResource(R.string.take_picture_action),
                tint = if (hasPicture) activeTint else defaultTint,
                containerColor = Color.Transparent,
                onClick = onTakePicture,
            )
            AnswerExtraActionIconButton(
                imageVector = Icons.Rounded.AddPhotoAlternate,
                tooltipText = stringResource(R.string.upload_picture_action),
                tint = if (hasPicture) activeTint else defaultTint,
                containerColor = Color.Transparent,
                onClick = onUploadPicture,
            )
            AnswerExtraActionIconButton(
                imageVector = Icons.Rounded.PictureAsPdf,
                tooltipText = stringResource(R.string.upload_pdf_document),
                tint = if (hasDocument) pdfActiveTint else defaultTint,
                containerColor = Color.Transparent,
                onClick = onUploadPdf,
            )
            AnswerExtraActionIconButton(
                imageVector = Icons.Rounded.RestartAlt,
                tooltipText = stringResource(R.string.reset_question_answer_action),
                tint = if (canReset) {
                    MaterialTheme.colorScheme.error
                } else {
                    defaultTint.copy(alpha = 0.32f)
                },
                containerColor = Color.Transparent,
                enabled = canReset,
                onClick = onReset,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AnswerExtraActionIconButton(
    imageVector: ImageVector,
    tooltipText: String,
    tint: Color,
    containerColor: Color,
    onClick: () -> Unit,
    enabled: Boolean = true,
) {
    TooltipBox(
        positionProvider = TooltipDefaults.rememberTooltipPositionProvider(
            TooltipAnchorPosition.Above,
        ),
        tooltip = {
            PlainTooltip {
                Text(tooltipText)
            }
        },
        state = rememberTooltipState(),
    ) {
        IconButton(
            onClick = onClick,
            enabled = enabled,
            modifier = Modifier
                .size(width = 40.dp, height = 36.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(containerColor),
        ) {
            Icon(
                imageVector = imageVector,
                contentDescription = tooltipText,
                tint = tint,
                modifier = Modifier.size(28.dp),
            )
        }
    }
}

@Composable
private fun AnswerPictureAttachmentSection(
    imageUri: String,
    currentPictureSize: String,
    onPictureSizeChanged: (String) -> Unit,
    onTakePicture: () -> Unit,
    onUploadPicture: () -> Unit,
    onRemovePicture: () -> Unit,
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(R.string.picture_optional),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
            )
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                val imageModel: Any = remember(imageUri) {
                    if (imageUri.startsWith("content://") || imageUri.startsWith("file://")) {
                        imageUri
                    } else {
                        PdfExporter.getPictureFile(context, imageUri) ?: imageUri
                    }
                }

                AsyncImage(
                    model = imageModel,
                    contentDescription = null,
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop,
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = "PDF Size:",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        val sizes = listOf("small" to "S", "medium" to "M", "large" to "L")
                        sizes.forEach { (sizeCode, sizeLabel) ->
                            val isSelected =
                                currentPictureSize.equals(sizeCode, ignoreCase = true)
                            FilterChip(
                                selected = isSelected,
                                onClick = { onPictureSizeChanged(sizeCode) },
                                label = {
                                    Text(
                                        sizeLabel,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = appFilterChipColors(),
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                EditableFieldActionIconButton(
                    imageVector = Icons.Rounded.CameraAlt,
                    contentDescription = stringResource(R.string.take_picture_action),
                    onClick = onTakePicture,
                )

                EditableFieldActionIconButton(
                    imageVector = Icons.Rounded.AddPhotoAlternate,
                    contentDescription = stringResource(R.string.upload_picture_action),
                    onClick = onUploadPicture,
                )

                EditableFieldActionIconButton(
                    imageVector = Icons.Rounded.Delete,
                    contentDescription = stringResource(R.string.remove),
                    onClick = onRemovePicture,
                )
            }
        }
    }
}

@Composable
private fun AnswerPdfAttachmentSection(
    documentUri: String,
    onUploadPdf: () -> Unit,
    onRemoveDocument: () -> Unit,
) {
    val context = LocalContext.current
    val attachedFallback = stringResource(R.string.pdf_document_attached)
    val documentDisplayName = remember(documentUri, attachedFallback) {
        if (documentUri.startsWith("content://")) {
            var queriedName: String? = null
            try {
                context.contentResolver.query(
                    documentUri.toUri(),
                    arrayOf(OpenableColumns.DISPLAY_NAME),
                    null,
                    null,
                    null,
                )?.use { cursor ->
                    if (cursor.moveToFirst()) {
                        val nameIdx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                        if (nameIdx >= 0) {
                            queriedName = cursor.getString(nameIdx)
                        }
                    }
                }
            } catch (_: Exception) {
            }
            queriedName?.takeIf { it.isNotBlank() } ?: attachedFallback
        } else {
            File(documentUri).name.ifBlank { attachedFallback }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = stringResource(R.string.pdf_document_optional),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
        )

        Surface(
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    PdfExporter.openPdfDocument(context, documentUri)
                },
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.PictureAsPdf,
                    contentDescription = null,
                    tint = Color(0xFFD32F2F),
                    modifier = Modifier.size(22.dp),
                )
                Text(
                    text = documentDisplayName,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            EditableFieldActionIconButton(
                imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                contentDescription = stringResource(R.string.open_pdf_document),
                onClick = { PdfExporter.openPdfDocument(context, documentUri) },
            )

            EditableFieldActionIconButton(
                imageVector = Icons.Rounded.Upload,
                contentDescription = stringResource(R.string.upload_pdf_document),
                onClick = onUploadPdf,
            )

            EditableFieldActionIconButton(
                imageVector = Icons.Rounded.Delete,
                contentDescription = stringResource(R.string.remove_pdf_document),
                onClick = onRemoveDocument,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FillChecklistScreenPreview() {
    MyChecksTheme {
        FillChecklistScreen(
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
                        title = "Are all guards in place?",
                        description = "Check machine covers.",
                        type = "checkbox",
                        options = null,
                        required = true,
                    ),
                    ChecklistQuestionEntity(
                        id = "2",
                        checklistid = "1",
                        title = "Select shift",
                        description = null,
                        type = "combobox",
                        options = "Morning, Evening, Night",
                        required = false,
                    ),
                ),
            ),
            onBackClick = {},
            onOpenHelpClick = {},
            onSubmit = { _, _, _, _, _, _, _ -> },
            onUserMessageShown = {},
        )
    }
}
