/*
 *  Copyright © Volker Pobloth, pobvol Software Services. Developed with Google Android Studio and Gemini
 */

package com.pobvol.mychecks.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ReceiptLong
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Error
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.UploadFile
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.pobvol.mychecks.R
import com.pobvol.mychecks.ui.CsvImportDialogState
import com.pobvol.mychecks.ui.screens.CardSectionTitle
import com.pobvol.mychecks.ui.screens.appPrimaryButtonColors
import com.pobvol.mychecks.ui.theme.AppInactiveButton
import com.pobvol.mychecks.ui.theme.DarkCardBorderGold
import com.pobvol.mychecks.ui.theme.darkGoldDialogBorderStroke
import com.pobvol.mychecks.util.CsvSubmissionImporter

@Composable
fun CsvImportProgressDialog(
    state: CsvImportDialogState,
    onStartImportClick: () -> Unit,
    onRefreshPendingClick: () -> Unit,
    onOpenAppLogClick: () -> Unit,
    onDismissRequest: () -> Unit,
) {
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val hasResult = state.summary != null || state.fatalError != null

    Dialog(
        onDismissRequest = {
            if (!state.isRunning) {
                onDismissRequest()
            }
        },
        properties = DialogProperties(
            dismissOnBackPress = !state.isRunning,
            dismissOnClickOutside = !state.isRunning,
        ),
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            ),
            border = darkGoldDialogBorderStroke(),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    CardSectionTitle(
                        text = stringResource(R.string.csv_import_dialog_title),
                        modifier = Modifier.weight(1f),
                    )
                    if (!state.isRunning && !hasResult) {
                        IconButton(
                            onClick = onRefreshPendingClick,
                            enabled = !state.isScanning,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = stringResource(R.string.csv_import_refresh),
                            )
                        }
                    }
                }

                if (state.isRunning) {
                    val progress = state.progress
                    if (progress != null) {
                        Text(
                            text = stringResource(
                                R.string.csv_import_progress_file,
                                progress.currentFileIndex,
                                progress.totalFiles,
                                progress.currentFileName,
                            ),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface,
                        )

                        val stageText = when (progress.stage) {
                            CsvSubmissionImporter.ImportStage.READING_FILE ->
                                stringResource(R.string.csv_import_stage_reading)

                            CsvSubmissionImporter.ImportStage.IMPORTING_ROWS ->
                                stringResource(
                                    R.string.csv_import_stage_importing_row,
                                    progress.currentRowIndex,
                                    progress.totalRowsInFile,
                                )

                            CsvSubmissionImporter.ImportStage.RENAMING_FILE ->
                                stringResource(
                                    R.string.csv_import_stage_renaming,
                                    progress.currentFileName,
                                )
                        }

                        Text(
                            text = stageText,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )

                        if (
                            progress.stage == CsvSubmissionImporter.ImportStage.IMPORTING_ROWS &&
                            progress.totalRowsInFile > 0
                        ) {
                            LinearProgressIndicator(
                                progress = {
                                    (progress.currentRowIndex.toFloat() / progress.totalRowsInFile.toFloat())
                                        .coerceIn(0f, 1f)
                                },
                                modifier = Modifier.fillMaxWidth(),
                            )
                        } else {
                            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                        }
                    } else {
                        Text(
                            text = stringResource(R.string.csv_import_stage_reading),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                    }
                } else if (hasResult) {
                    val summary = state.summary
                    val isError = state.fatalError != null ||
                            (summary != null && summary.errorsCount > 0 && summary.submissionsImported == 0)
                    val isWarning = !isError &&
                            summary != null &&
                            (summary.warningsCount > 0 || summary.errorsCount > 0 || summary.skippedRows > 0)

                    val statusIcon = when {
                        isError -> Icons.Rounded.Error
                        isWarning -> Icons.Rounded.Warning
                        else -> Icons.Rounded.CheckCircle
                    }
                    val statusColor = when {
                        isError -> if (isDark) Color(0xFFEF9A9A) else Color(0xFFC62828)
                        isWarning -> if (isDark) Color(0xFFFFB74D) else Color(0xFFE65100)
                        else -> if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)
                    }
                    val statusHeadline = when {
                        isError -> stringResource(R.string.csv_import_result_error)
                        isWarning -> stringResource(R.string.csv_import_result_warning)
                        else -> stringResource(R.string.csv_import_result_success)
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = statusIcon,
                            contentDescription = null,
                            tint = statusColor,
                            modifier = Modifier.size(26.dp),
                        )
                        Text(
                            text = statusHeadline,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = statusColor,
                        )
                    }

                    if (state.fatalError != null) {
                        Text(
                            text = state.fatalError,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }

                    if (summary != null) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = stringResource(
                                    R.string.csv_import_summary_files,
                                    summary.filesProcessed,
                                ),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = if (summary.submissionsUpdated > 0) {
                                    stringResource(
                                        R.string.csv_import_summary_submissions_detail,
                                        summary.submissionsImported,
                                        summary.submissionsCreated,
                                        summary.submissionsUpdated,
                                    )
                                } else {
                                    stringResource(
                                        R.string.csv_import_summary_submissions,
                                        summary.submissionsImported,
                                    )
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = stringResource(
                                    R.string.csv_import_summary_answers,
                                    summary.answersImported,
                                ),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            if (summary.skippedRows > 0) {
                                Text(
                                    text = stringResource(
                                        R.string.csv_import_summary_skipped,
                                        summary.skippedRows,
                                    ),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = statusColor,
                                )
                            }
                            if (summary.warningsCount > 0 || summary.errorsCount > 0) {
                                Text(
                                    text = stringResource(
                                        R.string.csv_import_summary_warnings_errors,
                                        summary.warningsCount,
                                        summary.errorsCount,
                                    ),
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium,
                                    color = statusColor,
                                )
                            }
                        }
                    }

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Button(
                            onClick = onOpenAppLogClick,
                            colors = appPrimaryButtonColors(),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ReceiptLong,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(stringResource(R.string.csv_import_open_log_button))
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End,
                        ) {
                            AppInactiveButton(onClick = onDismissRequest) {
                                Text(stringResource(R.string.close))
                            }
                        }
                    }
                } else {
                    if (state.importFolderPath.isNotBlank()) {
                        Text(
                            text = state.importFolderPath,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }

                    val boxBg = if (isDark) Color(0xFF121418) else Color(0xFFF4F6FA)
                    val boxBorder = if (isDark) {
                        DarkCardBorderGold.copy(alpha = 0.5f)
                    } else {
                        MaterialTheme.colorScheme.outlineVariant
                    }

                    when {
                        state.isScanning -> {
                            Text(
                                text = stringResource(R.string.csv_import_scanning),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                        }

                        state.pendingFileNames.isEmpty() -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(boxBg)
                                    .border(1.dp, boxBorder, RoundedCornerShape(12.dp))
                                    .padding(12.dp),
                            ) {
                                Text(
                                    text = stringResource(R.string.csv_import_no_pending_files),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }

                        else -> {
                            Text(
                                text = stringResource(
                                    R.string.csv_import_pending_files_count,
                                    state.pendingFileNames.size,
                                ),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(max = 180.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(boxBg)
                                    .border(1.dp, boxBorder, RoundedCornerShape(12.dp))
                                    .padding(12.dp),
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .verticalScroll(rememberScrollState()),
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    state.pendingFileNames.forEach { fileName ->
                                        Text(
                                            text = "• $fileName",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Button(
                            onClick = onStartImportClick,
                            enabled = !state.isScanning && state.pendingFileNames.isNotEmpty(),
                            colors = appPrimaryButtonColors(),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.UploadFile,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(stringResource(R.string.csv_import_start_button))
                        }

                        AppInactiveButton(
                            onClick = onOpenAppLogClick,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ReceiptLong,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(stringResource(R.string.csv_import_open_log_button))
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End,
                        ) {
                            AppInactiveButton(onClick = onDismissRequest) {
                                Text(stringResource(R.string.close))
                            }
                        }
                    }
                }
            }
        }
    }
}
