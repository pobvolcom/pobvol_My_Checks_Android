/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.PopupProperties
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.local.CategoryEntity
import com.pobvol.mychecks.data.local.ChecklistSubmissionEntity
import com.pobvol.mychecks.data.repository.ThemeMode
import com.pobvol.mychecks.ui.ChecklistUiState
import com.pobvol.mychecks.ui.components.ManageDatabaseDialog
import com.pobvol.mychecks.ui.theme.DarkCardBorderGold
import com.pobvol.mychecks.ui.theme.MyChecksTheme
import com.pobvol.mychecks.ui.theme.darkGoldDialogBorder
import com.pobvol.mychecks.util.DateUtil
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StartScreen(
    uiState: ChecklistUiState,
    onOpenChecklistsClick: () -> Unit,
    onOpenSubmissionsClick: () -> Unit,
    onOpenSettingsClick: () -> Unit,
    onOpenHelpClick: () -> Unit,
    onDismissSettingsDialog: () -> Unit,
    onThemeModeSelected: (ThemeMode) -> Unit,
    onLanguageSelected: (String) -> Unit,
    onUserNameChanged: (String) -> Unit,
    onUserMessageShown: () -> Unit,
    modifier: Modifier = Modifier,
    onOpenSubmissionsWithStatusClick: (String?) -> Unit = { onOpenSubmissionsClick() },
    onOpenSubmissionsForMonthClick: (String) -> Unit = { onOpenSubmissionsClick() },
    onOpenPdfSettingsClick: () -> Unit = {},
    onDismissPdfSettingsDialog: () -> Unit = {},
    onOpenTextBlocksClick: () -> Unit = {},
    onOpenLicenseClick: () -> Unit = {},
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
    onExportDbClick: () -> Unit = {},
    onImportDbClick: () -> Unit = {},
    onLoadDemoClick: () -> Unit = {},
    onResetDbClick: () -> Unit = {},
    onClearCacheClick: () -> Unit = {},
    onOpenManageDatabaseClick: () -> Unit = {},
    onDismissManageDatabaseDialog: () -> Unit = {},
    onCloseAppClick: () -> Unit = {},
) {
    val snackbarHostState = remember { SnackbarHostState() }
    var showImportWarningDialog by remember { mutableStateOf(false) }

    BackHandler(enabled = true) {
        // Do nothing to prevent back key on start screen
    }

    LaunchedEffect(uiState.userMessage) {
        uiState.userMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            onUserMessageShown()
        }
    }

    if (showImportWarningDialog) {
        AlertDialog(
            onDismissRequest = { showImportWarningDialog = false },
            modifier = Modifier.darkGoldDialogBorder(RoundedCornerShape(20.dp)),
            title = {
                Text(
                    text = stringResource(R.string.import_db_dialog_title),
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(stringResource(R.string.import_db_dialog_message))
            },
            confirmButton = {
                Button(
                    onClick = {
                        showImportWarningDialog = false
                        onImportDbClick()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(stringResource(R.string.import_db_confirm_button))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showImportWarningDialog = false },
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(stringResource(R.string.cancel))
                }
            },
            shape = RoundedCornerShape(20.dp)
        )
    }

    val isLightTheme = MaterialTheme.colorScheme.surface.luminance() >= 0.5f

    Box(modifier = modifier.fillMaxSize()) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Transparent,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    var menuExpanded by remember { mutableStateOf(false) }

                    BackHandler(enabled = menuExpanded) {
                        menuExpanded = false
                    }

                    IconButton(onClick = { menuExpanded = true }) {
                        Icon(
                            imageVector = Icons.Rounded.Menu,
                            contentDescription = stringResource(R.string.menu),
                        )
                    }

                    DropdownMenu(
                        expanded = menuExpanded,
                        onDismissRequest = { menuExpanded = false },
                        properties = PopupProperties(focusable = false),
                    ) {
                        DropdownMenuItem(
                            text = { Text(stringResource(R.string.menu_license)) },
                            onClick = {
                                menuExpanded = false
                                onOpenLicenseClick()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text(stringResource(R.string.menu_manage_database)) },
                            onClick = {
                                menuExpanded = false
                                onOpenManageDatabaseClick()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text(stringResource(R.string.settings_menu)) },
                            onClick = {
                                menuExpanded = false
                                onOpenSettingsClick()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text(stringResource(R.string.pdf_designer)) },
                            onClick = {
                                menuExpanded = false
                                onOpenPdfSettingsClick()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text(stringResource(R.string.menu_text_blocks)) },
                            onClick = {
                                menuExpanded = false
                                onOpenTextBlocksClick()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text(stringResource(R.string.help)) },
                            onClick = {
                                menuExpanded = false
                                onOpenHelpClick()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text(stringResource(R.string.menu_close_app)) },
                            onClick = {
                                menuExpanded = false
                                onCloseAppClick()
                            }
                        )
                    }
                },
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        /*Icon(
                            imageVector = Icons.Rounded.Storage,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                        )*/
                        val appName = stringResource(R.string.app_name)
                        val versionStyle = SpanStyle(
                            fontSize = MaterialTheme.typography.bodyLarge.fontSize,
                            fontWeight = FontWeight.Normal,
                        )
                        Text(
                            text = buildAnnotatedString {
                                withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                                    append(appName)
                                }
                                withStyle(versionStyle) {
                                    append(" v${com.pobvol.mychecks.BuildConfig.VERSION_NAME}")
                                }
                            },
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

                    /*IconButton(onClick = onOpenSettingsClick) {
                        Icon(
                            imageVector = Icons.Rounded.Settings,
                            contentDescription = stringResource(R.string.settings_content_description),
                        )
                    }*/
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
                    titleContentColor = if (isLightTheme) Color.Black else Color.White,
                    navigationIconContentColor = if (isLightTheme) Color.Black else Color.White,
                ),
            )
        },
        snackbarHost = { com.pobvol.mychecks.ui.components.CustomSnackbarHost(hostState = snackbarHostState) },
    ) { innerPadding ->
        val textBannerContainerColor = if (isLightTheme) {
            Color.White.copy(alpha = 0.95f)
        } else {
            Color(0xFF1E325C).copy(alpha = 0.90f)
        }
        val textBannerBorderColor = if (isLightTheme) {
            Color(0xFF3B63B2).copy(alpha = 0.45f)
        } else {
            Color(0xFF8FB3F0).copy(alpha = 0.55f)
        }
        val textBannerContentColor = if (isLightTheme) Color.Black else Color.White
        val lightCardContainerColor = Color.White.copy(alpha = 0.96f)
        val lightCardBorder = BorderStroke(1.dp, Color(0xFFCBD5E1))

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Spacer(modifier = Modifier.height(0.1.dp))

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = textBannerContainerColor,
                border = BorderStroke(1.dp, textBannerBorderColor),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = stringResource(R.string.start_description),
                    fontWeight = FontWeight.Medium,
                    style = MaterialTheme.typography.bodyMedium,
                    color = textBannerContentColor,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                )
            }

            // Box 1: Checklists
            StartOptionBox(
                title = stringResource(R.string.checklists),
                subtitle = stringResource(R.string.checklists_subtitle),
                imageResId = R.drawable.checklist,
                badgeCount = uiState.checklists.size,
                badgeLabel = stringResource(R.string.records),
                containerColor = if (isLightTheme) {
                    lightCardContainerColor
                } else {
                    MaterialTheme.colorScheme.surfaceContainerHigh
                },
                contentColor = if (isLightTheme) {
                    Color.Black
                } else {
                    Color.White
                },
                border = if (isLightTheme) {
                    lightCardBorder
                } else {
                    BorderStroke(1.dp, DarkCardBorderGold)
                },
                onClick = onOpenChecklistsClick,
            )

            if (uiState.languageSubmissions.isNotEmpty()) {
                // Box 2: My Logs by Status bar chart
                LogsByStatusCard(
                    submissions = uiState.languageSubmissions,
                    onHeaderClick = onOpenSubmissionsClick,
                    onStatusClick = onOpenSubmissionsWithStatusClick,
                )

                // Box 3: My Logs by Month bar chart
                LogsByMonthCard(
                    submissions = uiState.languageSubmissions,
                    preferredLang = uiState.userSettings.preferredLanguage,
                    onHeaderClick = onOpenSubmissionsClick,
                    onMonthClick = onOpenSubmissionsForMonthClick,
                )
            }

            // Box 4: Data transfer
            /*
            StartOptionBox(
                title = stringResource(R.string.data_transfer),
                subtitle = stringResource(R.string.data_transfer_subtitle),
                icon = Icons.AutoMirrored.Rounded.Send,
                badgeCount = 0,
                badgeLabel = "",
                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                onClick = onOpenSendDataClick,
            )*/

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = textBannerContainerColor,
                border = BorderStroke(1.dp, textBannerBorderColor),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    text = stringResource(R.string.copyright_text),
                    fontWeight = FontWeight.Medium,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 13.sp),
                    color = textBannerContentColor,
                    textAlign = TextAlign.Center,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                )
            }

        }





        if (uiState.isManageDatabaseDialogVisible) {
            ManageDatabaseDialog(
                onExportDbClick = onExportDbClick,
                onImportDbClick = onImportDbClick,
                onLoadDemoClick = onLoadDemoClick,
                onResetDbClick = onResetDbClick,
                onClearCacheClick = onClearCacheClick,
                onDismissRequest = onDismissManageDatabaseDialog,
            )
        }


    }
    }
}

@Composable
fun StartOptionBox(
    title: String,
    subtitle: String,
    imageResId: Int,
    badgeCount: Int,
    badgeLabel: String,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    border: BorderStroke? = null,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = border,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Picture on the Left
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.White.copy(alpha = 0.95f),
                shadowElevation = 2.dp,
            ) {
                Box(
                    modifier = Modifier.padding(0.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Image(
                        painter = painterResource(id = imageResId),
                        contentDescription = null,
                        modifier = Modifier.size(80.dp),
                        contentScale = ContentScale.Fit,
                    )
                }
            }

            // Text on the Right
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = contentColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )

                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = contentColor,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (badgeLabel.isNotBlank()) {
                        val isLight = containerColor.luminance() >= 0.5f
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (isLight) {
                                Color(0xFFE2E8F0)
                            } else {
                                contentColor.copy(alpha = 0.2f)
                            },
                        ) {
                            Text(
                                text = "$badgeLabel: $badgeCount",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = contentColor,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            )
                        }
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }

                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = contentColor,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
        }
    }
}

private data class StatusBarItem(
    val statusFilter: String?,
    val label: String,
    val count: Int,
    val color: Color,
)

@Composable
fun LogsByStatusCard(
    submissions: List<ChecklistSubmissionEntity>,
    onStatusClick: (String?) -> Unit,
    modifier: Modifier = Modifier,
    onHeaderClick: () -> Unit = { onStatusClick(null) },
) {
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val allColor = MaterialTheme.colorScheme.primary
    val signedColor = if (isDark) Color(0xFF66BB6A) else Color(0xFF2E7D32)
    val completedColor = if (isDark) Color(0xFF42A5F5) else Color(0xFF1565C0)
    val inProgressColor = if (isDark) Color(0xFFFFA726) else Color(0xFFEF6C00)

    val allCount = submissions.size
    val signedCount = submissions.count { it.status.equals("SIGNED", ignoreCase = true) }
    val completedCount = submissions.count { it.status.equals("COMPLETED", ignoreCase = true) }
    val inProgressCount = submissions.count { it.status.equals("IN_PROGRESS", ignoreCase = true) }

    val items = listOf(
        StatusBarItem(
            statusFilter = null,
            label = stringResource(R.string.status_all),
            count = allCount,
            color = allColor,
        ),
        StatusBarItem(
            statusFilter = "SIGNED",
            label = stringResource(R.string.status_signed),
            count = signedCount,
            color = signedColor,
        ),
        StatusBarItem(
            statusFilter = "COMPLETED",
            label = stringResource(R.string.status_completed),
            count = completedCount,
            color = completedColor,
        ),
        StatusBarItem(
            statusFilter = "IN_PROGRESS",
            label = stringResource(R.string.status_in_progress),
            count = inProgressCount,
            color = inProgressColor,
        ),
    )

    val maxCount = items.maxOfOrNull { it.count }?.coerceAtLeast(1) ?: 1
    val maxBarHeight = 96.dp
    val containerColor = if (isDark) {
        MaterialTheme.colorScheme.secondaryContainer
    } else {
        Color.White.copy(alpha = 0.96f)
    }
    val contentColor = if (isDark) {
        MaterialTheme.colorScheme.onSecondaryContainer
    } else {
        Color.Black
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = containerColor,
            contentColor = contentColor,
        ),
        border = if (isDark) BorderStroke(1.dp, DarkCardBorderGold) else BorderStroke(
            1.dp,
            Color(0xFFCBD5E1)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .clickable(onClick = onHeaderClick),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White.copy(alpha = 0.95f),
                    shadowElevation = 2.dp,
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.logs_pdfs),
                        contentDescription = null,
                        modifier = Modifier.size(80.dp),
                        contentScale = ContentScale.Fit,
                    )
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = stringResource(R.string.logs_by_status),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = contentColor,
                            modifier = Modifier.weight(1f),
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = contentColor,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                    Text(
                        text = stringResource(R.string.submissions_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = contentColor,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Bottom,
            ) {
                items.forEach { item ->
                    val fraction = if (item.count == 0) {
                        0f
                    } else {
                        (item.count.toFloat() / maxCount.toFloat()).coerceIn(0f, 1f)
                    }
                    val barHeight = if (item.count == 0) {
                        6.dp
                    } else {
                        maxOf(14.dp, maxBarHeight * fraction)
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .semantics {
                                contentDescription = "${item.label}: ${item.count}"
                            }
                            .clickable {
                                onStatusClick(item.statusFilter)
                            }
                            .padding(vertical = 6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(maxBarHeight + 26.dp),
                            contentAlignment = Alignment.BottomCenter,
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                Text(
                                    text = item.count.toString(),
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (item.count > 0) {
                                        contentColor
                                    } else {
                                        contentColor.copy(alpha = 0.65f)
                                    },
                                    maxLines = 1,
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(0.55f)
                                        .widthIn(min = 24.dp, max = 48.dp)
                                        .height(barHeight)
                                        .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                        .background(
                                            if (item.count > 0) {
                                                item.color
                                            } else {
                                                item.color.copy(alpha = 0.25f)
                                            }
                                        ),
                                )
                            }
                        }

                        HorizontalDivider(
                            thickness = 1.dp,
                            color = contentColor.copy(alpha = 0.25f),
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        val isMultiWord = item.label.contains(' ')
                        val labelTextStyle = MaterialTheme.typography.labelMedium
                        Text(
                            text = item.label,
                            style = if (!isMultiWord && item.label.length >= 11) {
                                labelTextStyle.copy(fontSize = 10.sp)
                            } else {
                                labelTextStyle
                            },
                            fontWeight = FontWeight.SemiBold,
                            color = contentColor,
                            textAlign = TextAlign.Center,
                            maxLines = if (isMultiWord) 2 else 1,
                            minLines = if (isMultiWord) 2 else 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier
                                .heightIn(min = 32.dp)
                                .padding(horizontal = 2.dp),
                        )
                    }
                }
            }
        }
    }
}

private data class MonthBarItem(
    val year: Int,
    val month: Int,
    val yearMonth: String,
    val label: String,
    val count: Int,
)

private fun buildMonthlySubmissionItems(
    submissions: List<ChecklistSubmissionEntity>,
    preferredLang: String,
): List<MonthBarItem> {
    val locale = when {
        preferredLang.startsWith("de", ignoreCase = true) -> Locale.GERMAN
        preferredLang.startsWith("es", ignoreCase = true) -> Locale.forLanguageTag("es")
        preferredLang.startsWith("fr", ignoreCase = true) -> Locale.FRENCH
        else -> Locale.ENGLISH
    }
    val monthFormat = SimpleDateFormat("MMM", locale)
    val countsByYearMonth = sortedMapOf<Int, Int>()

    submissions.forEach { submission ->
        val iso = DateUtil.toIsoDate(submission.date, preferredLang)
        val parts = iso.split("-")
        if (parts.size >= 2) {
            val year = parts[0].toIntOrNull()
            val month = parts[1].toIntOrNull()
            if (year != null && month != null && month in 1..12) {
                val key = year * 100 + month
                countsByYearMonth[key] = (countsByYearMonth[key] ?: 0) + 1
            }
        }
    }

    val calendar = Calendar.getInstance()
    return countsByYearMonth.map { (key, count) ->
        val year = key / 100
        val month = key % 100
        calendar.clear()
        calendar.set(year, month - 1, 1)
        val shortMonth = monthFormat.format(calendar.time).trimEnd('.')
        MonthBarItem(
            year = year,
            month = month,
            yearMonth = String.format(Locale.US, "%04d-%02d", year, month),
            label = "$shortMonth\n$year",
            count = count,
        )
    }
}

@Composable
fun LogsByMonthCard(
    submissions: List<ChecklistSubmissionEntity>,
    preferredLang: String,
    onHeaderClick: () -> Unit,
    modifier: Modifier = Modifier,
    onMonthClick: (String) -> Unit = {},
) {
    val visibleMonthCount = 6
    val monthlyItems = remember(submissions, preferredLang) {
        buildMonthlySubmissionItems(submissions, preferredLang)
    }
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val maxCount = monthlyItems.maxOfOrNull { it.count }?.coerceAtLeast(1) ?: 1
    val maxBarHeight = 96.dp
    val containerColor = if (isDark) {
        MaterialTheme.colorScheme.secondaryContainer
    } else {
        Color.White.copy(alpha = 0.96f)
    }
    val contentColor = if (isDark) {
        MaterialTheme.colorScheme.onSecondaryContainer
    } else {
        Color.Black
    }
    val barColor = MaterialTheme.colorScheme.primary

    val scrollState = rememberScrollState()
    val coroutineScope = rememberCoroutineScope()
    val density = LocalDensity.current

    LaunchedEffect(monthlyItems) {
        if (monthlyItems.size > visibleMonthCount) {
            snapshotFlow { scrollState.maxValue }
                .first { it > 0 }
                .let { maxScroll ->
                    scrollState.scrollTo(maxScroll)
                }
        }
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = containerColor,
            contentColor = contentColor,
        ),
        border = if (isDark) BorderStroke(1.dp, DarkCardBorderGold) else BorderStroke(
            1.dp,
            Color(0xFFCBD5E1)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .clickable(onClick = onHeaderClick),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White.copy(alpha = 0.95f),
                    shadowElevation = 2.dp,
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.logs_pdfs),
                        contentDescription = null,
                        modifier = Modifier.size(80.dp),
                        contentScale = ContentScale.Fit,
                    )
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = stringResource(R.string.logs_by_month),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = contentColor,
                            modifier = Modifier.weight(1f),
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = contentColor,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                    Text(
                        text = stringResource(R.string.submissions_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = contentColor,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            if (monthlyItems.isEmpty()) {
                Text(
                    text = stringResource(R.string.chart_no_submissions),
                    style = MaterialTheme.typography.bodyMedium,
                    color = contentColor,
                    modifier = Modifier.padding(vertical = 12.dp),
                )
            } else {
                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    val slotWidth = maxWidth / visibleMonthCount
                    val slotWidthPx = with(density) { slotWidth.roundToPx() }
                    val canScrollLeft by remember(scrollState) {
                        derivedStateOf { scrollState.value > 0 }
                    }
                    val canScrollRight by remember(scrollState) {
                        derivedStateOf { scrollState.value < scrollState.maxValue }
                    }

                    Column(modifier = Modifier.fillMaxWidth()) {
                        if (monthlyItems.size > visibleMonthCount) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                IconButton(
                                    onClick = {
                                        coroutineScope.launch {
                                            scrollState.animateScrollTo(
                                                (scrollState.value - slotWidthPx).coerceAtLeast(0)
                                            )
                                        }
                                    },
                                    enabled = canScrollLeft,
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
                                        contentDescription = stringResource(R.string.scroll_left),
                                        tint = if (canScrollLeft) {
                                            contentColor
                                        } else {
                                            contentColor.copy(alpha = 0.3f)
                                        },
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        coroutineScope.launch {
                                            scrollState.animateScrollTo(
                                                (scrollState.value + slotWidthPx)
                                                    .coerceAtMost(scrollState.maxValue)
                                            )
                                        }
                                    },
                                    enabled = canScrollRight,
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                                        contentDescription = stringResource(R.string.scroll_right),
                                        tint = if (canScrollRight) {
                                            contentColor
                                        } else {
                                            contentColor.copy(alpha = 0.3f)
                                        },
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(scrollState),
                            verticalAlignment = Alignment.Bottom,
                        ) {
                            monthlyItems.forEach { item ->
                                val fraction =
                                    (item.count.toFloat() / maxCount.toFloat()).coerceIn(0f, 1f)
                                val barHeight = maxOf(14.dp, maxBarHeight * fraction)

                                Column(
                                    modifier = Modifier
                                        .width(slotWidth)
                                        .clip(RoundedCornerShape(12.dp))
                                        .semantics {
                                            contentDescription =
                                                "${item.label.replace('\n', ' ')}: ${item.count}"
                                        }
                                        .clickable {
                                            onMonthClick(item.yearMonth)
                                        }
                                        .padding(vertical = 6.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(maxBarHeight + 26.dp),
                                        contentAlignment = Alignment.BottomCenter,
                                    ) {
                                        Column(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                        ) {
                                            Text(
                                                text = item.count.toString(),
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = contentColor,
                                                maxLines = 1,
                                            )

                                            Spacer(modifier = Modifier.height(4.dp))

                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth(0.55f)
                                                    .widthIn(min = 18.dp, max = 44.dp)
                                                    .height(barHeight)
                                                    .clip(
                                                        RoundedCornerShape(
                                                            topStart = 8.dp,
                                                            topEnd = 8.dp,
                                                        )
                                                    )
                                                    .background(barColor),
                                            )
                                        }
                                    }

                                    HorizontalDivider(
                                        thickness = 1.dp,
                                        color = contentColor.copy(alpha = 0.25f),
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Text(
                                        text = item.label,
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = contentColor,
                                        textAlign = TextAlign.Center,
                                        maxLines = 2,
                                        minLines = 2,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.padding(horizontal = 2.dp),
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

@Preview(showBackground = true)
@Composable
fun StartScreenPreview() {
    val sampleSubmissions = listOf(
        ChecklistSubmissionEntity(
            id = "1",
            checklistid = "c1",
            status = "SIGNED",
            inspector = null,
            notes = null,
            date = "2026-05-10"
        ),
        ChecklistSubmissionEntity(
            id = "2",
            checklistid = "c1",
            status = "SIGNED",
            inspector = null,
            notes = null,
            date = "2026-06-11"
        ),
        ChecklistSubmissionEntity(
            id = "3",
            checklistid = "c1",
            status = "COMPLETED",
            inspector = null,
            notes = null,
            date = "2026-07-12"
        ),
        ChecklistSubmissionEntity(
            id = "4",
            checklistid = "c1",
            status = "COMPLETED",
            inspector = null,
            notes = null,
            date = "2026-08-13"
        ),
        ChecklistSubmissionEntity(
            id = "5",
            checklistid = "c1",
            status = "COMPLETED",
            inspector = null,
            notes = null,
            date = "2026-09-14"
        ),
        ChecklistSubmissionEntity(
            id = "6",
            checklistid = "c1",
            status = "IN_PROGRESS",
            inspector = null,
            notes = null,
            date = "2026-10-15"
        ),
        ChecklistSubmissionEntity(
            id = "7",
            checklistid = "c1",
            status = "SIGNED",
            inspector = null,
            notes = null,
            date = "2026-11-04"
        ),
        ChecklistSubmissionEntity(
            id = "8",
            checklistid = "c1",
            status = "COMPLETED",
            inspector = null,
            notes = null,
            date = "2026-11-18"
        ),
        ChecklistSubmissionEntity(
            id = "9",
            checklistid = "c1",
            status = "SIGNED",
            inspector = null,
            notes = null,
            date = "2026-12-03"
        ),
        ChecklistSubmissionEntity(
            id = "10",
            checklistid = "c1",
            status = "COMPLETED",
            inspector = null,
            notes = null,
            date = "2026-12-10"
        ),
        ChecklistSubmissionEntity(
            id = "11",
            checklistid = "c1",
            status = "IN_PROGRESS",
            inspector = null,
            notes = null,
            date = "2026-12-15"
        ),
    )
    MyChecksTheme {
        StartScreen(
            uiState = ChecklistUiState(languageSubmissions = sampleSubmissions),
            onOpenChecklistsClick = {},
            onOpenSubmissionsClick = {},
            onOpenSettingsClick = {},
            onOpenHelpClick = {},
            onDismissSettingsDialog = {},
            onThemeModeSelected = {},
            onLanguageSelected = {},
            onUserNameChanged = {},
            onUserMessageShown = {},
        )
    }
}
