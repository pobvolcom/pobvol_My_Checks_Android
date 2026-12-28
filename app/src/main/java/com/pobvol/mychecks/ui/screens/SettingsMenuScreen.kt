/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.screens

import android.content.Context
import android.graphics.BitmapFactory
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Help
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.ReceiptLong
import androidx.compose.material.icons.automirrored.rounded.TextSnippet
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Brightness6
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.FolderOpen
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material.icons.rounded.Upload
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material.icons.rounded.ZoomOut
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.isSpecified
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.core.content.edit
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.local.CategoryEntity
import com.pobvol.mychecks.data.local.LanguageEntity
import com.pobvol.mychecks.data.repository.ThemeMode
import com.pobvol.mychecks.ui.ChecklistUiState
import com.pobvol.mychecks.ui.components.CustomSnackbarHost
import com.pobvol.mychecks.ui.components.LanguageSelector
import com.pobvol.mychecks.ui.components.SignatureCaptureDialog
import com.pobvol.mychecks.ui.theme.AppInactiveButton
import com.pobvol.mychecks.ui.theme.DarkCardBorderGold
import com.pobvol.mychecks.ui.theme.LocalAppAppearance
import com.pobvol.mychecks.ui.theme.MyChecksTheme
import com.pobvol.mychecks.ui.theme.appFilterChipColors
import com.pobvol.mychecks.ui.theme.darkGoldDialogBorder
import com.pobvol.mychecks.ui.theme.darkGoldDialogBorderStroke
import com.pobvol.mychecks.util.AppLogManager
import com.pobvol.mychecks.util.AppStorageManager
import com.pobvol.mychecks.util.PdfExporter
import com.pobvol.mychecks.util.SettingsExporter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.text.Collator
import java.util.Locale

private data class SettingsMenuEntry(
    val key: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val onClick: () -> Unit,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsMenuScreen(
    uiState: ChecklistUiState,
    onBackClick: () -> Unit,
    onOpenManageDatabaseClick: () -> Unit,
    onOpenDisplaySettingsClick: () -> Unit,
    onOpenPdfSettingsClick: () -> Unit,
    onOpenTextBlocksClick: () -> Unit,
    onThemeModeSelected: (ThemeMode) -> Unit = {},
    onLanguageSelected: (String) -> Unit = {},
    onUserNameChanged: (String) -> Unit = {},
    onSignatureCaptured: (String) -> Unit = {},
    onAudioFeedbackChanged: (Boolean) -> Unit = {},
    onChooseExportFolderClick: () -> Unit = {},
    onExportSettingsClick: () -> Unit = {},
    onImportSettingsClick: () -> Unit = {},
    onAddCategory: (String) -> Unit = {},
    onDeleteCategory: (CategoryEntity) -> Unit = {},
    modifier: Modifier = Modifier,
    onOpenHelpClick: () -> Unit = {},
    onUserMessageShown: () -> Unit = {},
) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    var showDisplayModeDialog by remember { mutableStateOf(false) }
    var showLanguageDialog by remember { mutableStateOf(false) }
    var showInspectorDialog by remember { mutableStateOf(false) }
    var showAudioFeedbackDialog by remember { mutableStateOf(false) }
    var showExportFolderDialog by remember { mutableStateOf(false) }
    var showExportSettingsDialog by remember { mutableStateOf(false) }
    var showImportSettingsDialog by remember { mutableStateOf(false) }
    var showManageCategoriesDialog by remember { mutableStateOf(false) }
    var showAppLogDialog by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()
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

    Box(modifier = modifier.fillMaxSize()) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = stringResource(R.string.settings_menu),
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
            snackbarHost = { CustomSnackbarHost(hostState = snackbarHostState) },
            containerColor = Color.Transparent,
            modifier = Modifier.fillMaxSize(),
        ) { innerPadding ->
            val activeThemeLabel = when (uiState.userSettings.themeMode) {
                ThemeMode.SYSTEM -> stringResource(R.string.system)
                ThemeMode.LIGHT -> stringResource(R.string.light)
                ThemeMode.DARK -> stringResource(R.string.dark)
                ThemeMode.CUSTOM -> stringResource(R.string.custom_theme)
            }
            val activeLangCode = uiState.userSettings.preferredLanguage
            val activeLanguageLabel = uiState.availableLanguages
                .firstOrNull { it.language.equals(activeLangCode, ignoreCase = true) }
                ?.title
                ?: when (activeLangCode.lowercase()) {
                    "de" -> "Deutsch"
                    "en" -> "English"
                    "es" -> "Español"
                    "fr" -> "Français"
                    else -> activeLangCode.uppercase()
                }
            val inspectorSubtitle = if (uiState.userSettings.userName.isNotBlank()) {
                "${stringResource(R.string.user_name)}: ${uiState.userSettings.userName}"
            } else {
                stringResource(R.string.settings_menu_inspector_subtitle_empty)
            }
            val audioStatus = stringResource(
                if (uiState.userSettings.audioFeedback) {
                    R.string.settings_menu_status_on
                } else {
                    R.string.settings_menu_status_off
                }
            )
            val displayFolder = remember(uiState.userSettings.exportFolderUri) {
                AppStorageManager.getDisplayFolderPath(
                    context,
                    uiState.userSettings.exportFolderUri,
                )
            }
            val categorySummary = uiState.categories
                .joinToString(", ") { it.title.ifBlank { it.category } }

            val menuEntries = listOf(
                SettingsMenuEntry(
                    key = "menu_manage_database",
                    title = stringResource(R.string.menu_manage_database),
                    subtitle = stringResource(R.string.manage_db_subtitle),
                    icon = Icons.Rounded.Storage,
                    onClick = onOpenManageDatabaseClick,
                ),
                SettingsMenuEntry(
                    key = "menu_display_mode",
                    title = stringResource(R.string.settings_menu_display_mode),
                    subtitle = "${stringResource(R.string.preferred_screen_mode)}: $activeThemeLabel",
                    icon = Icons.Rounded.Brightness6,
                    onClick = { showDisplayModeDialog = true },
                ),
                SettingsMenuEntry(
                    key = "menu_language",
                    title = stringResource(R.string.settings_menu_language),
                    subtitle = "${stringResource(R.string.preferred_language)}: $activeLanguageLabel",
                    icon = Icons.Rounded.Language,
                    onClick = { showLanguageDialog = true },
                ),
                SettingsMenuEntry(
                    key = "menu_inspector_signature",
                    title = stringResource(R.string.settings_menu_inspector),
                    subtitle = inspectorSubtitle,
                    icon = Icons.Rounded.Badge,
                    onClick = { showInspectorDialog = true },
                ),
                SettingsMenuEntry(
                    key = "menu_audio_feedback",
                    title = stringResource(R.string.audio_feedback_label),
                    subtitle = audioStatus,
                    icon = Icons.AutoMirrored.Rounded.VolumeUp,
                    onClick = { showAudioFeedbackDialog = true },
                ),
                SettingsMenuEntry(
                    key = "menu_export_folder",
                    title = stringResource(R.string.export_folder_title),
                    subtitle = displayFolder,
                    icon = Icons.Rounded.FolderOpen,
                    onClick = { showExportFolderDialog = true },
                ),
                SettingsMenuEntry(
                    key = "menu_export_settings",
                    title = stringResource(R.string.settings_export_title),
                    subtitle = "$displayFolder/${SettingsExporter.SETTINGS_FILE_NAME}",
                    icon = Icons.Rounded.Upload,
                    onClick = { showExportSettingsDialog = true },
                ),
                SettingsMenuEntry(
                    key = "menu_import_settings",
                    title = stringResource(R.string.settings_import_confirm_title),
                    subtitle = "$displayFolder/${SettingsExporter.SETTINGS_FILE_NAME}",
                    icon = Icons.Rounded.Download,
                    onClick = { showImportSettingsDialog = true },
                ),
                SettingsMenuEntry(
                    key = "menu_manage_categories",
                    title = stringResource(R.string.manage_categories),
                    subtitle = categorySummary,
                    icon = Icons.Rounded.Category,
                    onClick = { showManageCategoriesDialog = true },
                ),
                SettingsMenuEntry(
                    key = "menu_display_settings",
                    title = stringResource(R.string.display_settings_title),
                    subtitle = stringResource(R.string.settings_menu_display_subtitle),
                    icon = Icons.Rounded.Palette,
                    onClick = onOpenDisplaySettingsClick,
                ),
                SettingsMenuEntry(
                    key = "menu_pdf_designer",
                    title = stringResource(R.string.pdf_designer),
                    subtitle = stringResource(R.string.settings_menu_pdf_subtitle),
                    icon = Icons.Rounded.PictureAsPdf,
                    onClick = onOpenPdfSettingsClick,
                ),
                SettingsMenuEntry(
                    key = "menu_text_blocks",
                    title = stringResource(R.string.text_blocks),
                    subtitle = stringResource(R.string.settings_menu_text_blocks_subtitle),
                    icon = Icons.AutoMirrored.Rounded.TextSnippet,
                    onClick = onOpenTextBlocksClick,
                ),
                SettingsMenuEntry(
                    key = "menu_app_log",
                    title = stringResource(R.string.settings_menu_app_log),
                    subtitle = stringResource(R.string.settings_menu_app_log_subtitle),
                    icon = Icons.AutoMirrored.Rounded.ReceiptLong,
                    onClick = { showAppLogDialog = true },
                ),
            )
            val sortedMenuEntries = remember(menuEntries, activeLangCode) {
                val collator = Collator.getInstance(
                    Locale.forLanguageTag(activeLangCode.ifBlank { Locale.getDefault().language })
                ).apply {
                    strength = Collator.PRIMARY
                }
                menuEntries.sortedWith { a, b ->
                    collator.compare(a.title, b.title)
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(
                    items = sortedMenuEntries,
                    key = { it.key },
                ) { entry ->
                    SettingsMenuItemCard(
                        title = entry.title,
                        subtitle = entry.subtitle,
                        icon = entry.icon,
                        border = cardBorder,
                        onClick = entry.onClick,
                    )
                }
            }
        }

        if (showDisplayModeDialog) {
            PreferredDisplayModeDialog(
                selectedThemeMode = uiState.userSettings.themeMode,
                onThemeModeSelected = onThemeModeSelected,
                onCustomizeClick = {
                    showDisplayModeDialog = false
                    onOpenDisplaySettingsClick()
                },
                onDismissRequest = { showDisplayModeDialog = false },
            )
        }

        if (showLanguageDialog) {
            PreferredLanguageDialog(
                availableLanguages = uiState.availableLanguages,
                selectedLanguage = uiState.userSettings.preferredLanguage,
                onLanguageSelected = onLanguageSelected,
                onDismissRequest = { showLanguageDialog = false },
            )
        }

        if (showInspectorDialog) {
            InspectorAndSignatureDialog(
                userName = uiState.userSettings.userName,
                signaturePath = uiState.userSettings.signaturePath,
                onUserNameChanged = onUserNameChanged,
                onSignatureCaptured = onSignatureCaptured,
                onDismissRequest = { showInspectorDialog = false },
            )
        }

        if (showAudioFeedbackDialog) {
            AudioFeedbackDialog(
                audioFeedback = uiState.userSettings.audioFeedback,
                onAudioFeedbackChanged = onAudioFeedbackChanged,
                onDismissRequest = { showAudioFeedbackDialog = false },
            )
        }

        if (showExportFolderDialog) {
            ExportFolderSettingsDialog(
                exportFolderUri = uiState.userSettings.exportFolderUri,
                onChooseExportFolderClick = onChooseExportFolderClick,
                onDismissRequest = { showExportFolderDialog = false },
            )
        }

        if (showExportSettingsDialog) {
            ExportSettingsDialog(
                exportFolderUri = uiState.userSettings.exportFolderUri,
                onExportSettingsClick = onExportSettingsClick,
                onDismissRequest = { showExportSettingsDialog = false },
            )
        }

        if (showImportSettingsDialog) {
            ImportSettingsConfirmDialog(
                exportFolderUri = uiState.userSettings.exportFolderUri,
                onImportSettingsClick = onImportSettingsClick,
                onDismissRequest = { showImportSettingsDialog = false },
            )
        }

        if (showManageCategoriesDialog) {
            ManageCategoriesDialog(
                categories = uiState.categories,
                onAddCategory = onAddCategory,
                onDeleteCategory = onDeleteCategory,
                onDismissRequest = { showManageCategoriesDialog = false },
            )
        }

        if (showAppLogDialog) {
            val clearedMsg = stringResource(R.string.app_log_cleared_msg)
            AppLogDialog(
                onDismissRequest = { showAppLogDialog = false },
                onLogCleared = {
                    coroutineScope.launch {
                        snackbarHostState.showSnackbar(clearedMsg)
                    }
                },
            )
        }
    }
}

@Composable
internal fun AppLogDialog(
    onDismissRequest: () -> Unit,
    onLogCleared: () -> Unit,
) {
    val context = LocalContext.current
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val prefs = remember(context) {
        context.getSharedPreferences("my_checks_prefs", Context.MODE_PRIVATE)
    }
    var reloadCounter by remember { mutableIntStateOf(0) }
    var logText by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(true) }
    var wordWrap by rememberSaveable {
        mutableStateOf(prefs.getBoolean("csv_import_log_word_wrap", true))
    }
    var textZoomPercent by rememberSaveable {
        mutableIntStateOf(prefs.getInt("csv_import_log_zoom_percent", 100).coerceIn(55, 205))
    }
    val updateWordWrap: (Boolean) -> Unit = { enabled ->
        wordWrap = enabled
        prefs.edit { putBoolean("csv_import_log_word_wrap", enabled) }
    }
    val updateZoomPercent: (Int) -> Unit = { next ->
        val clamped = next.coerceIn(55, 205)
        textZoomPercent = clamped
        prefs.edit { putInt("csv_import_log_zoom_percent", clamped) }
    }
    val scope = rememberCoroutineScope()

    LaunchedEffect(reloadCounter) {
        isLoading = true
        logText = withContext(Dispatchers.IO) {
            AppLogManager.readLog(context)
        }
        isLoading = false
    }

    val verticalScrollState = rememberScrollState()
    val horizontalScrollState = rememberScrollState()

    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .padding(vertical = 16.dp),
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
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    CardSectionTitle(
                        text = stringResource(R.string.app_log_dialog_title),
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp),
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { updateZoomPercent(textZoomPercent - 15) },
                            enabled = textZoomPercent > 55,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ZoomOut,
                                contentDescription = stringResource(R.string.app_log_zoom_out),
                            )
                        }
                        Text(
                            text = "$textZoomPercent%",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { updateZoomPercent(100) }
                                .padding(horizontal = 4.dp, vertical = 4.dp),
                        )
                        IconButton(
                            onClick = { updateZoomPercent(textZoomPercent + 15) },
                            enabled = textZoomPercent < 205,
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ZoomIn,
                                contentDescription = stringResource(R.string.app_log_zoom_in),
                            )
                        }
                    }
                }

                Text(
                    text = remember(context) { AppLogManager.getDisplayLogPath(context) },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { updateWordWrap(!wordWrap) },
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.app_log_word_wrap),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 12.dp),
                    )
                    Switch(
                        checked = wordWrap,
                        onCheckedChange = updateWordWrap,
                    )
                }

                val boxBg = if (isDark) Color(0xFF121418) else Color(0xFFF4F6FA)
                val boxBorder = if (isDark) {
                    DarkCardBorderGold.copy(alpha = 0.5f)
                } else {
                    MaterialTheme.colorScheme.outlineVariant
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 180.dp, max = 460.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(boxBg)
                        .border(1.dp, boxBorder, RoundedCornerShape(12.dp))
                        .padding(12.dp),
                ) {
                    when {
                        isLoading -> {
                            Text(
                                text = "...",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }

                        logText.isBlank() -> {
                            Text(
                                text = stringResource(R.string.app_log_empty),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }

                        else -> {
                            val zoomFactor = textZoomPercent / 100f
                            val baseLogStyle = MaterialTheme.typography.bodyLarge
                            val scaledLogStyle = baseLogStyle.copy(
                                fontFamily = FontFamily.Monospace,
                                fontSize = if (baseLogStyle.fontSize.isSpecified) {
                                    baseLogStyle.fontSize * zoomFactor
                                } else {
                                    baseLogStyle.fontSize
                                },
                                lineHeight = if (baseLogStyle.lineHeight.isSpecified) {
                                    baseLogStyle.lineHeight * zoomFactor
                                } else {
                                    baseLogStyle.lineHeight
                                },
                            )
                            val textScrollModifier = if (wordWrap) {
                                Modifier
                                    .fillMaxWidth()
                                    .verticalScroll(verticalScrollState)
                            } else {
                                Modifier
                                    .fillMaxWidth()
                                    .verticalScroll(verticalScrollState)
                                    .horizontalScroll(horizontalScrollState)
                            }
                            SelectionContainer {
                                Text(
                                    text = logText.trimEnd(),
                                    style = scaledLogStyle,
                                    softWrap = wordWrap,
                                    color = if (isDark) Color(0xFFE6EBF2) else Color(0xFF1B2430),
                                    modifier = textScrollModifier,
                                )
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    AppInactiveButton(
                        onClick = {
                            scope.launch {
                                withContext(Dispatchers.IO) {
                                    AppLogManager.clearLog(context)
                                }
                                reloadCounter++
                                onLogCleared()
                            }
                        },
                        enabled = logText.isNotBlank(),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Delete,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.size(6.dp))
                        Text(stringResource(R.string.app_log_clear))
                    }

                    Button(onClick = onDismissRequest) {
                        Text(stringResource(R.string.close))
                    }
                }
            }
        }
    }
}

@Composable
private fun AudioFeedbackDialog(
    audioFeedback: Boolean,
    onAudioFeedbackChanged: (Boolean) -> Unit,
    onDismissRequest: () -> Unit,
) {
    Dialog(onDismissRequest = onDismissRequest) {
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
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    CardSectionTitle(
                        text = stringResource(R.string.audio_feedback_label),
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 12.dp),
                    )
                    Switch(
                        checked = audioFeedback,
                        onCheckedChange = onAudioFeedbackChanged,
                    )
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

@Composable
private fun ExportFolderSettingsDialog(
    exportFolderUri: String,
    onChooseExportFolderClick: () -> Unit,
    onDismissRequest: () -> Unit,
) {
    val context = LocalContext.current
    val appearance = LocalAppAppearance.current
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val isFolderConfirmed = remember(exportFolderUri) {
        AppStorageManager.hasValidConfirmedFolder(context, exportFolderUri)
    }
    val displayPath = remember(exportFolderUri) {
        AppStorageManager.getDisplayFolderPath(context, exportFolderUri)
    }
    val statusColor = if (isFolderConfirmed) {
        if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)
    } else {
        if (isDark) Color(0xFFFFB74D) else Color(0xFFE65100)
    }

    Dialog(onDismissRequest = onDismissRequest) {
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
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                CardSectionTitle(
                    text = stringResource(R.string.export_folder_title),
                )

                Text(
                    text = displayPath,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = appearance.titleFontWeight,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(
                        imageVector = if (isFolderConfirmed) {
                            Icons.Rounded.CheckCircle
                        } else {
                            Icons.Rounded.Warning
                        },
                        contentDescription = null,
                        tint = statusColor,
                        modifier = Modifier.size(18.dp),
                    )
                    Text(
                        text = stringResource(
                            if (isFolderConfirmed) {
                                R.string.export_folder_status_confirmed
                            } else {
                                R.string.export_folder_status_not_confirmed
                            }
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = appearance.textFontWeight,
                        color = statusColor,
                    )
                }

                Text(
                    text = stringResource(R.string.export_folder_subfolders_hint),
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = appearance.textFontWeight,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                val folderButtonContent: @Composable androidx.compose.foundation.layout.RowScope.() -> Unit =
                    {
                        Icon(
                            imageVector = Icons.Rounded.FolderOpen,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(
                            text = stringResource(
                                if (isFolderConfirmed) {
                                    R.string.export_folder_change_button
                                } else {
                                    R.string.export_folder_confirm_button
                                }
                            ),
                        )
                    }

                if (isFolderConfirmed) {
                    AppInactiveButton(
                        onClick = onChooseExportFolderClick,
                        modifier = Modifier.fillMaxWidth(),
                        content = folderButtonContent,
                    )
                } else {
                    Button(
                        onClick = onChooseExportFolderClick,
                        colors = appPrimaryButtonColors(),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth(),
                        content = folderButtonContent,
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                ) {
                    if (isFolderConfirmed) {
                        Button(
                            onClick = onDismissRequest,
                            colors = appPrimaryButtonColors(),
                        ) {
                            Text(stringResource(R.string.close))
                        }
                    } else {
                        AppInactiveButton(onClick = onDismissRequest) {
                            Text(stringResource(R.string.close))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ExportSettingsDialog(
    exportFolderUri: String,
    onExportSettingsClick: () -> Unit,
    onDismissRequest: () -> Unit,
) {
    val context = LocalContext.current
    val appearance = LocalAppAppearance.current
    val displayFolder = remember(exportFolderUri) {
        AppStorageManager.getDisplayFolderPath(context, exportFolderUri)
    }

    Dialog(onDismissRequest = onDismissRequest) {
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
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                CardSectionTitle(
                    text = stringResource(R.string.settings_export_title),
                )

                Text(
                    text = stringResource(
                        R.string.settings_backup_hint,
                        "$displayFolder/${SettingsExporter.SETTINGS_FILE_NAME}",
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = appearance.textFontWeight,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                Button(
                    onClick = {
                        onDismissRequest()
                        onExportSettingsClick()
                    },
                    colors = appPrimaryButtonColors(),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Upload,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.size(8.dp))
                    Text(text = stringResource(R.string.settings_export_button))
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

@Composable
private fun ImportSettingsConfirmDialog(
    exportFolderUri: String,
    onImportSettingsClick: () -> Unit,
    onDismissRequest: () -> Unit,
) {
    val context = LocalContext.current
    val displayFolder = remember(exportFolderUri) {
        AppStorageManager.getDisplayFolderPath(context, exportFolderUri)
    }

    AlertDialog(
        onDismissRequest = onDismissRequest,
        modifier = Modifier.darkGoldDialogBorder(RoundedCornerShape(20.dp)),
        shape = RoundedCornerShape(20.dp),
        title = {
            Text(
                text = stringResource(R.string.settings_import_confirm_title),
                fontWeight = FontWeight.Bold,
            )
        },
        text = {
            Text(
                text = stringResource(
                    R.string.settings_import_confirm_message,
                    "$displayFolder/${SettingsExporter.SETTINGS_FILE_NAME}",
                ),
            )
        },
        confirmButton = {
            Button(
                onClick = {
                    onDismissRequest()
                    onImportSettingsClick()
                },
                colors = appPrimaryButtonColors(),
                shape = RoundedCornerShape(12.dp),
            ) {
                Text(stringResource(R.string.settings_import_button))
            }
        },
        dismissButton = {
            AppInactiveButton(onClick = onDismissRequest) {
                Text(stringResource(R.string.cancel))
            }
        },
    )
}

@Composable
private fun ManageCategoriesDialog(
    categories: List<CategoryEntity>,
    onAddCategory: (String) -> Unit,
    onDeleteCategory: (CategoryEntity) -> Unit,
    onDismissRequest: () -> Unit,
) {
    var newCatText by rememberSaveable { mutableStateOf("") }
    val submitNewCategory = {
        val trimmed = newCatText.trim()
        if (trimmed.isNotEmpty()) {
            onAddCategory(trimmed)
            newCatText = ""
        }
    }

    Dialog(onDismissRequest = onDismissRequest) {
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
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                CardSectionTitle(
                    text = stringResource(R.string.manage_categories),
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    EditableOutlinedTextField(
                        value = newCatText,
                        onValueChange = { newCatText = it },
                        placeholder = { Text(stringResource(R.string.new_category)) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                        keyboardActions = KeyboardActions(onDone = { submitNewCategory() }),
                        modifier = Modifier.weight(1f),
                    )
                    Button(
                        onClick = submitNewCategory,
                        colors = appPrimaryButtonColors(),
                        shape = RoundedCornerShape(12.dp),
                    ) {
                        Text(stringResource(R.string.add))
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    categories.forEach { cat ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = cat.title.ifBlank { cat.category },
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(end = 8.dp),
                            )
                            EditableFieldActionIconButton(
                                imageVector = Icons.Rounded.Delete,
                                contentDescription = stringResource(R.string.delete_category_desc),
                                onClick = { onDeleteCategory(cat) },
                            )
                        }
                    }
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

@Composable
internal fun InspectorAndSignatureDialog(
    userName: String,
    signaturePath: String,
    onUserNameChanged: (String) -> Unit,
    onSignatureCaptured: (String) -> Unit,
    onDismissRequest: () -> Unit,
) {
    val context = LocalContext.current
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    var nameText by remember(userName) { mutableStateOf(userName) }
    var showSignatureCaptureDialog by remember { mutableStateOf(false) }
    var signatureVersion by remember { mutableIntStateOf(0) }

    Dialog(onDismissRequest = onDismissRequest) {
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
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                CardSectionTitle(
                    text = stringResource(R.string.user_name),
                )
                EditableOutlinedTextField(
                    value = nameText,
                    onValueChange = { newText ->
                        nameText = newText
                        onUserNameChanged(newText)
                    },
                    placeholder = { Text(stringResource(R.string.enter_user_name)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )

                Spacer(modifier = Modifier.height(4.dp))

                CardSectionTitle(
                    text = stringResource(R.string.pdf_signature_section),
                )
                Button(
                    onClick = { showSignatureCaptureDialog = true },
                    colors = appPrimaryButtonColors(),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(stringResource(R.string.capture_signature))
                }

                if (signaturePath.isNotBlank()) {
                    val signatureBitmap by produceState<ImageBitmap?>(
                        initialValue = null,
                        key1 = signaturePath,
                        key2 = signatureVersion,
                    ) {
                        value = withContext(Dispatchers.IO) {
                            val sigFile = PdfExporter.getPictureFile(
                                context,
                                File(signaturePath).name,
                            ) ?: File(signaturePath)
                            if (sigFile.exists()) {
                                BitmapFactory.decodeFile(sigFile.absolutePath)?.asImageBitmap()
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

    if (showSignatureCaptureDialog) {
        SignatureCaptureDialog(
            onDismiss = { showSignatureCaptureDialog = false },
            onSaveSignature = { path ->
                onSignatureCaptured(path)
                signatureVersion++
                showSignatureCaptureDialog = false
            },
        )
    }
}

@Composable
private fun PreferredLanguageDialog(
    availableLanguages: List<LanguageEntity>,
    selectedLanguage: String,
    onLanguageSelected: (String) -> Unit,
    onDismissRequest: () -> Unit,
) {
    Dialog(onDismissRequest = onDismissRequest) {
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
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                CardSectionTitle(
                    text = stringResource(R.string.preferred_language),
                )
                LanguageSelector(
                    languages = availableLanguages,
                    selectedLanguage = selectedLanguage,
                    onLanguageSelected = { onLanguageSelected(it.language) },
                )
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

@Composable
private fun PreferredDisplayModeDialog(
    selectedThemeMode: ThemeMode,
    onThemeModeSelected: (ThemeMode) -> Unit,
    onCustomizeClick: () -> Unit,
    onDismissRequest: () -> Unit,
) {
    Dialog(onDismissRequest = onDismissRequest) {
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
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                CardSectionTitle(
                    text = stringResource(R.string.preferred_screen_mode),
                )
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    ThemeMode.entries.forEach { mode ->
                        val selected = selectedThemeMode == mode
                        val label = when (mode) {
                            ThemeMode.SYSTEM -> stringResource(R.string.system)
                            ThemeMode.LIGHT -> stringResource(R.string.light)
                            ThemeMode.DARK -> stringResource(R.string.dark)
                            ThemeMode.CUSTOM -> stringResource(R.string.custom_theme)
                        }
                        FilterChip(
                            selected = selected,
                            onClick = { onThemeModeSelected(mode) },
                            label = { Text(label) },
                            colors = appFilterChipColors(),
                        )
                    }
                }
                AppInactiveButton(
                    onClick = onCustomizeClick,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Palette,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.size(8.dp))
                    Text(text = stringResource(R.string.display_customize_button))
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                ) {
                    Button(
                        onClick = onDismissRequest,
                        colors = appPrimaryButtonColors(),
                    ) {
                        Text(stringResource(R.string.close))
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsMenuItemCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    border: BorderStroke,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val appearance = LocalAppAppearance.current
    val otherStyle = appearance.otherCardStyle
    val contentColor = otherStyle.textColor
    val titleColor = otherStyle.resolvedTitleColor(contentColor)
    val subtitleColor = if (otherStyle.hasCustomTextColor) {
        otherStyle.textColor
    } else {
        contentColor.copy(alpha = 0.85f)
    }
    val iconContainerColor = appearance.activeButtonColor.copy(alpha = 0.16f)
    val iconTint = if (appearance.isDark) {
        MaterialTheme.colorScheme.primary
    } else {
        appearance.activeButtonColor
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            contentColor = contentColor,
        ),
        border = border,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconContainerColor),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(24.dp),
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = otherStyle.titleFontWeight,
                    color = titleColor,
                )
                if (subtitle.isNotBlank()) {
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = otherStyle.textFontWeight,
                        color = subtitleColor,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = null,
                tint = contentColor.copy(alpha = 0.65f),
                modifier = Modifier.size(24.dp),
            )
        }
    }
}

@Composable
internal fun CardSectionTitle(
    text: String,
    modifier: Modifier = Modifier,
) {
    val appearance = LocalAppAppearance.current
    val otherStyle = appearance.otherCardStyle
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val titleColor = otherStyle.resolvedTitleColor(if (isDark) Color.White else Color(0xFF5E35B1))
    Text(
        text = text,
        style = MaterialTheme.typography.titleLarge.copy(
            fontSize = 20.sp * otherStyle.titleSizeScale,
            lineHeight = 26.sp * otherStyle.titleSizeScale,
        ),
        fontWeight = otherStyle.titleFontWeight,
        color = titleColor,
        modifier = modifier,
    )
}

@Preview(showBackground = true)
@Composable
private fun SettingsMenuScreenPreview() {
    MyChecksTheme {
        SettingsMenuScreen(
            uiState = ChecklistUiState(),
            onBackClick = {},
            onOpenManageDatabaseClick = {},
            onOpenDisplaySettingsClick = {},
            onOpenPdfSettingsClick = {},
            onOpenTextBlocksClick = {},
        )
    }
}
