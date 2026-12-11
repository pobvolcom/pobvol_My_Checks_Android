/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.screens

import android.graphics.BitmapFactory
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.pobvol.mychecks.R
import com.pobvol.mychecks.ui.ChecklistUiState
import com.pobvol.mychecks.ui.components.SignatureCaptureDialog
import com.pobvol.mychecks.util.PdfExporter
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PdfSettingsScreen(
    uiState: ChecklistUiState,
    onBackClick: () -> Unit,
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
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val userSettings = uiState.userSettings
    BackHandler(onBack = onBackClick)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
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
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                ),
            )
        },
        modifier = modifier,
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
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.pdf_header_section),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        var headerTitleText by remember(userSettings.pdfHeaderTitle) {
                            mutableStateOf(userSettings.pdfHeaderTitle)
                        }
                        OutlinedTextField(
                            value = headerTitleText,
                            onValueChange = { newText ->
                                headerTitleText = newText
                                onPdfHeaderTitleChanged(newText)
                            },
                            label = { Text(stringResource(R.string.pdf_header_title_label)) },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                        )
                        var defaultLocationText by remember(userSettings.pdfDefaultLocation) {
                            mutableStateOf(userSettings.pdfDefaultLocation)
                        }
                        OutlinedTextField(
                            value = defaultLocationText,
                            onValueChange = { newText ->
                                defaultLocationText = newText
                                onPdfDefaultLocationChanged(newText)
                            },
                            label = { Text(stringResource(R.string.pdf_default_location_label)) },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                        )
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

            // 2. Answer Design Card
            item(key = "pdf_answer_section") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    ),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.pdf_answer_section),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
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
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.pdf_picture_size_label),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            var smallText by remember(userSettings.pdfPictureSizeSmall) {
                                mutableStateOf(userSettings.pdfPictureSizeSmall.toString())
                            }
                            var mediumText by remember(userSettings.pdfPictureSizeMedium) {
                                mutableStateOf(userSettings.pdfPictureSizeMedium.toString())
                            }
                            var largeText by remember(userSettings.pdfPictureSizeLarge) {
                                mutableStateOf(userSettings.pdfPictureSizeLarge.toString())
                            }

                            OutlinedTextField(
                                value = smallText,
                                onValueChange = { newVal ->
                                    smallText = newVal
                                    newVal.toIntOrNull()?.let { onPdfPictureSizeSmallChanged(it) }
                                },
                                label = { Text(stringResource(R.string.pdf_picture_size_s_label)) },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f),
                            )
                            OutlinedTextField(
                                value = mediumText,
                                onValueChange = { newVal ->
                                    mediumText = newVal
                                    newVal.toIntOrNull()?.let { onPdfPictureSizeMediumChanged(it) }
                                },
                                label = { Text(stringResource(R.string.pdf_picture_size_m_label)) },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f),
                            )
                            OutlinedTextField(
                                value = largeText,
                                onValueChange = { newVal ->
                                    largeText = newVal
                                    newVal.toIntOrNull()?.let { onPdfPictureSizeLargeChanged(it) }
                                },
                                label = { Text(stringResource(R.string.pdf_picture_size_l_label)) },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
            }

            // 4. Footer Design & Signature Card
            item(key = "pdf_footer_section") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    ),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.pdf_footer_section),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                        )
                        var footerText by remember(userSettings.pdfFooterText) {
                            mutableStateOf(userSettings.pdfFooterText)
                        }

                        OutlinedTextField(
                            value = footerText,
                            onValueChange = { newText ->
                                footerText = newText
                                onPdfFooterTextChanged(newText)
                            },
                            label = { Text(stringResource(R.string.pdf_footer_text_label)) },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                        )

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

                        Spacer(modifier = Modifier.height(4.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            var showSignatureDialog by remember { mutableStateOf(false) }

                            Button(
                                onClick = { showSignatureDialog = true },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Text(stringResource(R.string.capture_signature))
                            }

                            if (userSettings.signaturePath.isNotBlank()) {
                                val sigFile = PdfExporter.getPictureFile(
                                    context,
                                    File(userSettings.signaturePath).name
                                ) ?: File(userSettings.signaturePath)
                                if (sigFile.exists()) {
                                    val sigLastModified =
                                        remember(
                                            userSettings.signaturePath,
                                            sigFile.lastModified()
                                        ) {
                                            if (sigFile.exists()) sigFile.lastModified() else System.currentTimeMillis()
                                        }
                                    val bitmap =
                                        remember(userSettings.signaturePath, sigLastModified) {
                                            BitmapFactory.decodeFile(sigFile.absolutePath)
                                        }
                                    if (bitmap != null) {
                                        Text(
                                            text = "Saved Signature Preview:",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                        Image(
                                            bitmap = bitmap.asImageBitmap(),
                                            contentDescription = null,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(80.dp)
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(Color.White),
                                            contentScale = ContentScale.Fit,
                                        )
                                    }
                                }
                            }

                            if (showSignatureDialog) {
                                SignatureCaptureDialog(
                                    onDismiss = { showSignatureDialog = false },
                                    onSaveSignature = { path ->
                                        onSignatureCaptured(path)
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
        )
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
        )
    }
}
