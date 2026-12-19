/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.local.CategoryEntity
import com.pobvol.mychecks.data.local.LanguageEntity
import com.pobvol.mychecks.data.repository.ThemeMode
import com.pobvol.mychecks.data.repository.UserSettings
import com.pobvol.mychecks.ui.screens.EditableFieldShape
import com.pobvol.mychecks.ui.screens.checklistEditableFieldColors
import com.pobvol.mychecks.ui.screens.checklistEditableFieldTextStyle
import com.pobvol.mychecks.ui.theme.MyChecksTheme
import com.pobvol.mychecks.ui.theme.darkGoldDialogBorderStroke

@Composable
fun SettingsDialog(
    userSettings: UserSettings,
    languages: List<LanguageEntity>,
    onThemeModeSelected: (ThemeMode) -> Unit,
    onLanguageSelected: (String) -> Unit,
    onUserNameChanged: (String) -> Unit,
    onAudioFeedbackChanged: (Boolean) -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    categories: List<CategoryEntity> = emptyList(),
    onOpenPdfSettingsClick: () -> Unit = {},
    onAddCategory: (String) -> Unit = {},
    onDeleteCategory: (CategoryEntity) -> Unit = {},
    isCheckingForUpdate: Boolean = false,
    downloadProgress: Int? = null,
    onCheckForUpdatesClick: () -> Unit = {},
) {
    val context = LocalContext.current

    Dialog(onDismissRequest = onDismissRequest) {
        Card(
            modifier = modifier.fillMaxWidth(),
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
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Text(
                    text = stringResource(R.string.general_settings),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )

                // 1. Screen Mode (Theme Mode)
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = stringResource(R.string.preferred_screen_mode),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        ThemeMode.entries.forEach { mode ->
                            val selected = userSettings.themeMode == mode
                            val label = when (mode) {
                                ThemeMode.SYSTEM -> stringResource(R.string.system)
                                ThemeMode.LIGHT -> stringResource(R.string.light)
                                ThemeMode.DARK -> stringResource(R.string.dark)
                            }
                            FilterChip(
                                selected = selected,
                                onClick = { onThemeModeSelected(mode) },
                                label = { Text(label) },
                            )
                        }
                    }
                }

                // 2. Preferred Language
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = stringResource(R.string.preferred_language),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    LanguageSelector(
                        languages = languages,
                        selectedLanguage = userSettings.preferredLanguage,
                        onLanguageSelected = { onLanguageSelected(it.language) },
                    )
                }

                // 3. User Name
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = stringResource(R.string.user_name),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    var nameText by remember(userSettings.userName) { mutableStateOf(userSettings.userName) }
                    OutlinedTextField(
                        value = nameText,
                        onValueChange = { newText ->
                            nameText = newText
                            onUserNameChanged(newText)
                        },
                        placeholder = { Text(stringResource(R.string.enter_user_name)) },
                        singleLine = true,
                        textStyle = checklistEditableFieldTextStyle(),
                        colors = checklistEditableFieldColors(),
                        shape = EditableFieldShape,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }

                // 3b. Audio Feedback Toggle (TTS)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.audio_feedback_label),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Switch(
                        checked = userSettings.audioFeedback,
                        onCheckedChange = onAudioFeedbackChanged,
                    )
                }

                // 5. Database Backup Button (SQLite)
                /*
                Button(
                    onClick = {
                        val success = SqlExporter.exportDatabaseCopy(context)
                        val msg = if (success) {
                            backupSavedMsg
                        } else {
                            "Failed to save database backup"
                        }
                        Toast.makeText(context, msg, Toast.LENGTH_LONG).show()
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(stringResource(R.string.db_backup_button))
                }*/

                // 6. Manage Categories
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = stringResource(R.string.manage_categories),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    var newCatText by remember { mutableStateOf("") }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        OutlinedTextField(
                            value = newCatText,
                            onValueChange = { newCatText = it },
                            placeholder = { Text(stringResource(R.string.new_category)) },
                            singleLine = true,
                            textStyle = checklistEditableFieldTextStyle(),
                            colors = checklistEditableFieldColors(),
                            shape = EditableFieldShape,
                            modifier = Modifier.weight(1f),
                        )
                        Button(
                            onClick = {
                                if (newCatText.isNotBlank()) {
                                    onAddCategory(newCatText.trim())
                                    newCatText = ""
                                }
                            },
                            shape = RoundedCornerShape(12.dp),
                        ) {
                            Text(stringResource(R.string.add))
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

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
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                IconButton(onClick = { onDeleteCategory(cat) }) {
                                    Icon(
                                        imageVector = Icons.Rounded.Delete,
                                        contentDescription = stringResource(R.string.delete_category_desc),
                                        tint = MaterialTheme.colorScheme.error,
                                    )
                                }
                            }
                        }
                    }
                }

                // 7. Check for Updates
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = stringResource(R.string.check_for_updates),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )

                    if (isCheckingForUpdate) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp
                            )
                            Text(
                                text = stringResource(R.string.checking_for_updates),
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    } else if (downloadProgress != null) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            LinearProgressIndicator(
                                progress = { downloadProgress / 100f },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp))
                            )
                            Text(
                                text = stringResource(
                                    R.string.downloading_update,
                                    downloadProgress
                                ),
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    } else {
                        Button(
                            onClick = onCheckForUpdatesClick,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.SystemUpdate,
                                contentDescription = null,
                                modifier = Modifier.padding(end = 8.dp)
                            )
                            Text(stringResource(R.string.check_for_updates))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                ) {
                    TextButton(onClick = onDismissRequest) {
                        Text(stringResource(R.string.close))
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SettingsDialogPreview() {
    MyChecksTheme(darkTheme = true) {
        SettingsDialog(
            userSettings = UserSettings(
                themeMode = ThemeMode.DARK,
                preferredLanguage = "en",
                userName = "John Doe",
                audioFeedback = true,
            ),
            languages = listOf(
                LanguageEntity("en", "English"),
                LanguageEntity("de", "Deutsch"),
            ),
            categories = listOf(
                CategoryEntity(1, "UVV", "UVV"),
                CategoryEntity(2, "Health", "Health"),
            ),
            onThemeModeSelected = {},
            onLanguageSelected = {},
            onUserNameChanged = {},
            onAudioFeedbackChanged = {},
            onOpenPdfSettingsClick = {},
            onDismissRequest = {},
        )
    }
}
