/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Help
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.FolderOpen
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Upload
import androidx.compose.material.icons.rounded.Warning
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.local.CategoryEntity
import com.pobvol.mychecks.data.repository.ThemeMode
import com.pobvol.mychecks.ui.ChecklistUiState
import com.pobvol.mychecks.ui.components.LanguageSelector
import com.pobvol.mychecks.ui.theme.AppInactiveButton
import com.pobvol.mychecks.ui.theme.DarkCardBorderGold
import com.pobvol.mychecks.ui.theme.LocalAppAppearance
import com.pobvol.mychecks.ui.theme.appFilterChipColors
import com.pobvol.mychecks.ui.theme.darkGoldDialogBorder
import com.pobvol.mychecks.util.AppStorageManager
import com.pobvol.mychecks.util.SettingsExporter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    uiState: ChecklistUiState,
    onBackClick: () -> Unit,
    onThemeModeSelected: (ThemeMode) -> Unit,
    onLanguageSelected: (String) -> Unit,
    onUserNameChanged: (String) -> Unit,
    onAudioFeedbackChanged: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    onOpenHelpClick: () -> Unit = {},
    onOpenPdfSettingsClick: () -> Unit = {},
    onOpenDisplaySettingsClick: () -> Unit = {},
    onChooseExportFolderClick: () -> Unit = {},
    onExportSettingsClick: () -> Unit = {},
    onImportSettingsClick: () -> Unit = {},
    onAddCategory: (String) -> Unit = {},
    onDeleteCategory: (CategoryEntity) -> Unit = {},
    onUserMessageShown: () -> Unit = {},
) {
    val snackbarHostState = remember { SnackbarHostState() }
    var showImportSettingsConfirmDialog by remember { mutableStateOf(false) }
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
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = stringResource(R.string.general_settings),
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
            snackbarHost = { com.pobvol.mychecks.ui.components.CustomSnackbarHost(hostState = snackbarHostState) },
            containerColor = Color.Transparent,
            modifier = Modifier.fillMaxSize(),
        ) { innerPadding ->
            var newCatText by rememberSaveable { mutableStateOf("") }
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .consumeWindowInsets(innerPadding)
                    .imePadding(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                // 1. Preferred Screen Mode (Theme Mode)
                item(key = "theme_mode") {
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
                            text = stringResource(R.string.preferred_screen_mode),
                        )
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            ThemeMode.entries.forEach { mode ->
                                val selected = uiState.userSettings.themeMode == mode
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
                        Button(
                            onClick = onOpenDisplaySettingsClick,
                            colors = appPrimaryButtonColors(),
                            shape = RoundedCornerShape(12.dp),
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
                    }
                }
            }

            // 2. Preferred Language
            item(key = "language") {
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
                            text = stringResource(R.string.preferred_language),
                        )
                        LanguageSelector(
                            languages = uiState.availableLanguages,
                            selectedLanguage = uiState.userSettings.preferredLanguage,
                            onLanguageSelected = { onLanguageSelected(it.language) },
                        )
                    }
                }
            }

                // 3. User Name
            item(key = "user_info") {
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
                            text = stringResource(R.string.user_name),
                        )
                        var nameText by remember(uiState.userSettings.userName) {
                            mutableStateOf(
                                uiState.userSettings.userName
                            )
                        }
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
                    }
                }
            }

                // 4. Audio Feedback
                item(key = "audio_feedback") {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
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
                                .padding(16.dp),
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
                                checked = uiState.userSettings.audioFeedback,
                                onCheckedChange = onAudioFeedbackChanged,
                            )
                    }
                }
            }

                // 5. Export Folder (SAF)
                item(key = "export_folder") {
                    val context = LocalContext.current
                    val appearance = LocalAppAppearance.current
                    val isFolderConfirmed = remember(uiState.userSettings.exportFolderUri) {
                        AppStorageManager.hasValidConfirmedFolder(
                            context,
                            uiState.userSettings.exportFolderUri,
                        )
                    }
                    val displayPath = remember(uiState.userSettings.exportFolderUri) {
                        AppStorageManager.getDisplayFolderPath(
                            context,
                            uiState.userSettings.exportFolderUri,
                        )
                    }
                    val statusColor = if (isFolderConfirmed) {
                        if (isDark) Color(0xFF81C784) else Color(0xFF2E7D32)
                    } else {
                        if (isDark) Color(0xFFFFB74D) else Color(0xFFE65100)
                    }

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

                            Button(
                                onClick = onChooseExportFolderClick,
                                colors = appPrimaryButtonColors(),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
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
                        }
                    }
                }

                // 6. Export & Import Settings
                item(key = "settings_backup") {
                    val context = LocalContext.current
                    val appearance = LocalAppAppearance.current
                    val displayFolder = remember(uiState.userSettings.exportFolderUri) {
                        AppStorageManager.getDisplayFolderPath(
                            context,
                            uiState.userSettings.exportFolderUri,
                        )
                    }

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
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            CardSectionTitle(
                                text = stringResource(R.string.settings_backup_title),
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

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Button(
                                    onClick = onExportSettingsClick,
                                    colors = appPrimaryButtonColors(),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.weight(1f),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Upload,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(modifier = Modifier.size(6.dp))
                                    Text(text = stringResource(R.string.settings_export_button))
                                }

                                Button(
                                    onClick = { showImportSettingsConfirmDialog = true },
                                    colors = appPrimaryButtonColors(),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.weight(1f),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Download,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(modifier = Modifier.size(6.dp))
                                    Text(text = stringResource(R.string.settings_import_button))
                                }
                            }
                        }
                    }
                }


                // 7. Manage Categories
            item(key = "manage_categories") {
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
                            text = stringResource(R.string.manage_categories),
                        )
                        val submitNewCategory = {
                            val trimmed = newCatText.trim()
                            if (trimmed.isNotEmpty()) {
                                onAddCategory(trimmed)
                                newCatText = ""
                            }
                        }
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
                            uiState.categories.forEach { cat ->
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
                                    )
                                    EditableFieldActionIconButton(
                                        imageVector = Icons.Rounded.Delete,
                                        contentDescription = stringResource(R.string.delete_category_desc),
                                        onClick = { onDeleteCategory(cat) },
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

    if (showImportSettingsConfirmDialog) {
        val context = LocalContext.current
        val displayFolder = remember(uiState.userSettings.exportFolderUri) {
            AppStorageManager.getDisplayFolderPath(
                context,
                uiState.userSettings.exportFolderUri,
            )
        }
        AlertDialog(
            onDismissRequest = { showImportSettingsConfirmDialog = false },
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
                        showImportSettingsConfirmDialog = false
                        onImportSettingsClick()
                    },
                    colors = appPrimaryButtonColors(),
                    shape = RoundedCornerShape(12.dp),
                ) {
                    Text(stringResource(R.string.settings_import_button))
                }
            },
            dismissButton = {
                AppInactiveButton(onClick = { showImportSettingsConfirmDialog = false }) {
                    Text(stringResource(R.string.cancel))
                }
            },
        )
    }
}

@Composable
internal fun CardSectionTitle(
    text: String,
    modifier: Modifier = Modifier,
) {
    val appearance = LocalAppAppearance.current
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    val titleColor = appearance.resolvedTitleColor(if (isDark) Color.White else Color(0xFF5E35B1))
    Text(
        text = text,
        style = MaterialTheme.typography.titleLarge.copy(
            fontSize = 20.sp * appearance.titleSizeScale,
            lineHeight = 26.sp * appearance.titleSizeScale,
        ),
        fontWeight = appearance.titleFontWeight,
        color = titleColor,
        modifier = modifier,
    )
}
