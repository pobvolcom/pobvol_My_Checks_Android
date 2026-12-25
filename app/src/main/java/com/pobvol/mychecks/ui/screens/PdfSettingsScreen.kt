/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.screens

import android.graphics.BitmapFactory
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Help
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.pobvol.mychecks.R
import com.pobvol.mychecks.ui.ChecklistUiState
import com.pobvol.mychecks.ui.components.SignatureCaptureDialog
import com.pobvol.mychecks.ui.theme.DarkCardBorderGold
import com.pobvol.mychecks.util.PdfExporter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PdfSettingsScreen(
    uiState: ChecklistUiState,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    onOpenHelpClick: () -> Unit = {},
    onPdfHeaderTitleChanged: (String) -> Unit = {},
    onPdfDefaultLocationChanged: (String) -> Unit = {},
    onPdfIncludeChecklistTitleChanged: (Boolean) -> Unit = {},
    onPdfIncludeChecklistDescriptionChanged: (Boolean) -> Unit = {},
    onPdfIncludeDateChanged: (Boolean) -> Unit = {},
    onPdfIncludeInspectorChanged: (Boolean) -> Unit = {},
    onPdfIncludeStatusChanged: (Boolean) -> Unit = {},
    onPdfIncludeNotesChanged: (Boolean) -> Unit = {},
    onPdfNotesBoldChanged: (Boolean) -> Unit = {},
    onPdfTableHeaderPosChanged: (String) -> Unit = {},
    onPdfTableHeaderCheckpointChanged: (String) -> Unit = {},
    onPdfTableHeaderResultChanged: (String) -> Unit = {},
    onPdfIncludeTimestampChanged: (Boolean) -> Unit = {},
    onPdfIncludePageNumberChanged: (Boolean) -> Unit = {},
    onPdfIncludeUnansweredQuestionsChanged: (Boolean) -> Unit = {},
    onPdfIncludeQuestionTitleChanged: (Boolean) -> Unit = {},
    onPdfIncludeQuestionDescriptionChanged: (Boolean) -> Unit = {},
    onPdfIncludeAnswerValueChanged: (Boolean) -> Unit = {},
    onPdfIncludeAnswerNotesChanged: (Boolean) -> Unit = {},
    onPdfIncludeAnswerPictureChanged: (Boolean) -> Unit = {},
    onPdfFooterTextChanged: (String) -> Unit = {},
    onPdfPictureSizeSmallChanged: (Int) -> Unit = {},
    onPdfPictureSizeMediumChanged: (Int) -> Unit = {},
    onPdfPictureSizeLargeChanged: (Int) -> Unit = {},
    onSignatureCaptured: (String) -> Unit = {},
) {
    val context = LocalContext.current
    val userSettings = uiState.userSettings
    BackHandler(onBack = onBackClick)

    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val cardBorder = if (isDark) {
        BorderStroke(1.dp, DarkCardBorderGold)
    } else {
        BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
    }
    val cardElevation = CardDefaults.cardElevation(defaultElevation = 4.dp)

    Box(modifier = modifier.fillMaxSize()) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = stringResource(R.string.pdf_report_designer),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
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
                        IconButton(onClick = onOpenHelpClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Help,
                                contentDescription = stringResource(R.string.help),
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
                    ),
                )
            },
            containerColor = Color.Transparent,
            modifier = Modifier.fillMaxSize(),
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                // 1. Header Design Card
                item(key = "pdf_header_section") {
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
                                text = stringResource(R.string.pdf_header_section),
                            )
                            var headerTitleText by remember(userSettings.pdfHeaderTitle) {
                                mutableStateOf(userSettings.pdfHeaderTitle)
                            }
                            Column(modifier = Modifier.fillMaxWidth()) {
                                EditableFieldHeaderLabel(
                                    text = stringResource(R.string.pdf_header_title_label),
                                )
                                EditableOutlinedTextField(
                                    value = headerTitleText,
                                    onValueChange = { newText ->
                                        headerTitleText = newText
                                        onPdfHeaderTitleChanged(newText)
                                    },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth(),
                                )
                            }
                            var defaultLocationText by remember(userSettings.pdfDefaultLocation) {
                                mutableStateOf(userSettings.pdfDefaultLocation)
                            }
                            Column(modifier = Modifier.fillMaxWidth()) {
                                EditableFieldHeaderLabel(
                                    text = stringResource(R.string.pdf_default_location_label),
                                )
                                EditableOutlinedTextField(
                                    value = defaultLocationText,
                                    onValueChange = { newText ->
                                        defaultLocationText = newText
                                        onPdfDefaultLocationChanged(newText)
                                    },
                                    singleLine = true,
                                    modifier = Modifier.fillMaxWidth(),
                                )
                            }
                        PdfSwitchRow(
                            stringResource(R.string.pdf_include_checklist_title),
                            userSettings.pdfIncludeChecklistTitle,
                            onPdfIncludeChecklistTitleChanged,
                        )
                        PdfSwitchRow(
                            stringResource(R.string.pdf_include_checklist_description),
                            userSettings.pdfIncludeChecklistDescription,
                            onPdfIncludeChecklistDescriptionChanged,
                        )
                        PdfSwitchRow(
                            stringResource(R.string.pdf_include_status),
                            userSettings.pdfIncludeStatus,
                            onPdfIncludeStatusChanged,
                        )
                        PdfSwitchRow(
                            stringResource(R.string.pdf_include_notes),
                            userSettings.pdfIncludeNotes,
                            onPdfIncludeNotesChanged,
                        )
                        PdfSwitchRow(
                            stringResource(R.string.pdf_notes_bold_label),
                            userSettings.pdfNotesBold,
                            onPdfNotesBoldChanged,
                        )
                    }
                }
            }

            // 1b. Table Header Design Card
            item(key = "pdf_table_header_section") {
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
                            text = stringResource(R.string.pdf_table_header_section),
                        )

                        val defaultPosHeader = stringResource(R.string.pdf_pos)
                        val defaultCheckpointHeader = stringResource(R.string.pdf_checkpoint)
                        val defaultResultHeader = stringResource(R.string.pdf_status)

                        var tableHeaderPosText by remember(userSettings.pdfTableHeaderPos) {
                            mutableStateOf(userSettings.pdfTableHeaderPos)
                        }
                        var tableHeaderCheckpointText by remember(userSettings.pdfTableHeaderCheckpoint) {
                            mutableStateOf(userSettings.pdfTableHeaderCheckpoint)
                        }
                        var tableHeaderResultText by remember(userSettings.pdfTableHeaderResult) {
                            mutableStateOf(userSettings.pdfTableHeaderResult)
                        }

                        // Live preview of the blue PDF table header bar
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color(0xFF82CFFD))
                                .padding(horizontal = 10.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = tableHeaderPosText.ifBlank { defaultPosHeader },
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = tableHeaderCheckpointText.ifBlank { defaultCheckpointHeader },
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f),
                            )
                            Text(
                                text = tableHeaderResultText.ifBlank { defaultResultHeader },
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }

                        Column(modifier = Modifier.fillMaxWidth()) {
                            EditableFieldHeaderLabel(
                                text = stringResource(R.string.pdf_table_header_pos_label),
                            )
                            EditableOutlinedTextField(
                                value = tableHeaderPosText,
                                onValueChange = { newText ->
                                    tableHeaderPosText = newText
                                    onPdfTableHeaderPosChanged(newText)
                                },
                                placeholder = { Text(defaultPosHeader) },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }

                        Column(modifier = Modifier.fillMaxWidth()) {
                            EditableFieldHeaderLabel(
                                text = stringResource(R.string.pdf_table_header_checkpoint_label),
                            )
                            EditableOutlinedTextField(
                                value = tableHeaderCheckpointText,
                                onValueChange = { newText ->
                                    tableHeaderCheckpointText = newText
                                    onPdfTableHeaderCheckpointChanged(newText)
                                },
                                placeholder = { Text(defaultCheckpointHeader) },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }

                        Column(modifier = Modifier.fillMaxWidth()) {
                            EditableFieldHeaderLabel(
                                text = stringResource(R.string.pdf_table_header_result_label),
                            )
                            EditableOutlinedTextField(
                                value = tableHeaderResultText,
                                onValueChange = { newText ->
                                    tableHeaderResultText = newText
                                    onPdfTableHeaderResultChanged(newText)
                                },
                                placeholder = { Text(defaultResultHeader) },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                }
            }

            // 2. Answer Design Card
            item(key = "pdf_answer_section") {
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
                            text = stringResource(R.string.pdf_answer_section),
                        )
                        PdfSwitchRow(
                            stringResource(R.string.include_unanswered_questions),
                            userSettings.includeUnansweredQuestions,
                            onPdfIncludeUnansweredQuestionsChanged,
                        )
                        PdfSwitchRow(
                            stringResource(R.string.pdf_include_question_title),
                            userSettings.pdfIncludeQuestionTitle,
                            onPdfIncludeQuestionTitleChanged,
                        )
                        PdfSwitchRow(
                            stringResource(R.string.pdf_include_question_description),
                            userSettings.pdfIncludeQuestionDescription,
                            onPdfIncludeQuestionDescriptionChanged,
                        )
                        PdfSwitchRow(
                            stringResource(R.string.pdf_include_answer_value),
                            userSettings.pdfIncludeAnswerValue,
                            onPdfIncludeAnswerValueChanged,
                        )
                        PdfSwitchRow(
                            stringResource(R.string.include_answer_notes),
                            userSettings.pdfIncludeAnswerNotes,
                            onPdfIncludeAnswerNotesChanged,
                        )
                        PdfSwitchRow(
                            stringResource(R.string.pdf_include_answer_picture),
                            userSettings.pdfIncludeAnswerPicture,
                            onPdfIncludeAnswerPictureChanged,
                        )
                    }
                }
            }

            // 3. Picture Size Selector Card
            item(key = "pdf_picture_sizes") {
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
                            text = stringResource(R.string.pdf_picture_size_label),
                        )
                        var smallText by remember(userSettings.pdfPictureSizeSmall) {
                            mutableStateOf(userSettings.pdfPictureSizeSmall.toString())
                        }
                        var mediumText by remember(userSettings.pdfPictureSizeMedium) {
                            mutableStateOf(userSettings.pdfPictureSizeMedium.toString())
                        }
                        var largeText by remember(userSettings.pdfPictureSizeLarge) {
                            mutableStateOf(userSettings.pdfPictureSizeLarge.toString())
                        }

                        Column(modifier = Modifier.fillMaxWidth()) {
                            EditableFieldHeaderLabel(
                                text = stringResource(R.string.pdf_picture_size_s_label),
                            )
                            EditableOutlinedTextField(
                                value = smallText,
                                onValueChange = { newVal ->
                                    smallText = newVal
                                    newVal.toIntOrNull()
                                        ?.let { onPdfPictureSizeSmallChanged(it) }
                                },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                        Column(modifier = Modifier.fillMaxWidth()) {
                            EditableFieldHeaderLabel(
                                text = stringResource(R.string.pdf_picture_size_m_label),
                            )
                            EditableOutlinedTextField(
                                value = mediumText,
                                onValueChange = { newVal ->
                                    mediumText = newVal
                                    newVal.toIntOrNull()
                                        ?.let { onPdfPictureSizeMediumChanged(it) }
                                },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                        Column(modifier = Modifier.fillMaxWidth()) {
                            EditableFieldHeaderLabel(
                                text = stringResource(R.string.pdf_picture_size_l_label),
                            )
                            EditableOutlinedTextField(
                                value = largeText,
                                onValueChange = { newVal ->
                                    largeText = newVal
                                    newVal.toIntOrNull()
                                        ?.let { onPdfPictureSizeLargeChanged(it) }
                                },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                }
            }

                // 4. Footer Design Card
            item(key = "pdf_footer_section") {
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
                            text = stringResource(R.string.pdf_footer_section),
                        )
                        var footerText by remember(userSettings.pdfFooterText) {
                            mutableStateOf(userSettings.pdfFooterText)
                        }

                        Column(modifier = Modifier.fillMaxWidth()) {
                            EditableFieldHeaderLabel(
                                text = stringResource(R.string.pdf_footer_text_label),
                            )
                            EditableOutlinedTextField(
                                value = footerText,
                                onValueChange = { newText ->
                                    footerText = newText
                                    onPdfFooterTextChanged(newText)
                                },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }

                        PdfSwitchRow(
                            stringResource(R.string.include_timestamp),
                            userSettings.includeTimestamp,
                            onPdfIncludeTimestampChanged,
                        )

                        PdfSwitchRow(
                            stringResource(R.string.pdf_include_page_number),
                            userSettings.pdfIncludePageNumber,
                            onPdfIncludePageNumberChanged,
                        )

                        PdfSwitchRow(
                            stringResource(R.string.pdf_include_date),
                            userSettings.pdfIncludeDate,
                            onPdfIncludeDateChanged,
                        )

                        PdfSwitchRow(
                            stringResource(R.string.include_inspector),
                            userSettings.pdfIncludeInspector,
                            onPdfIncludeInspectorChanged,
                        )
                    }
                }
            }

                // 5. Signature Card
                item(key = "pdf_signature_section") {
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
                                text = stringResource(R.string.pdf_signature_section),
                            )

                            var showSignatureDialog by remember { mutableStateOf(false) }

                            Button(
                                onClick = { showSignatureDialog = true },
                                colors = appPrimaryButtonColors(),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Text(stringResource(R.string.capture_signature))
                            }

                            var signatureVersion by remember { mutableIntStateOf(0) }
                            if (userSettings.signaturePath.isNotBlank()) {
                                val signatureBitmap by produceState<ImageBitmap?>(
                                    initialValue = null,
                                    key1 = userSettings.signaturePath,
                                    key2 = signatureVersion,
                                ) {
                                    value = withContext(Dispatchers.IO) {
                                        val sigFile = PdfExporter.getPictureFile(
                                            context,
                                            File(userSettings.signaturePath).name
                                        ) ?: File(userSettings.signaturePath)
                                        if (sigFile.exists()) {
                                            BitmapFactory.decodeFile(sigFile.absolutePath)
                                                ?.asImageBitmap()
                                        } else {
                                            null
                                        }
                                    }
                                }
                                val bitmap = signatureBitmap
                                if (bitmap != null) {
                                    Text(
                                        text = stringResource(R.string.saved_signature_preview),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                    Image(
                                        bitmap = bitmap,
                                        contentDescription = null,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(80.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(Color.White)
                                            .border(
                                                width = 1.dp,
                                                color = if (isDark) {
                                                    Color.White.copy(alpha = 0.35f)
                                                } else {
                                                    MaterialTheme.colorScheme.outlineVariant
                                                },
                                                shape = RoundedCornerShape(8.dp),
                                            ),
                                        contentScale = ContentScale.Fit,
                                    )
                                }
                            }

                            if (showSignatureDialog) {
                                SignatureCaptureDialog(
                                    onDismiss = { showSignatureDialog = false },
                                    onSaveSignature = { path ->
                                        onSignatureCaptured(path)
                                        signatureVersion++
                                        showSignatureDialog = false
                                    },
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PdfSwitchRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier
                .weight(1f)
                .padding(end = 12.dp),
        )
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
        )
    }
}
