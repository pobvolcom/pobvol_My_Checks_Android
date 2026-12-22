/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.repository.ThemeMode
import com.pobvol.mychecks.data.repository.UserSettings
import com.pobvol.mychecks.ui.theme.AppInactiveButton
import com.pobvol.mychecks.ui.theme.DarkCardBorderGold
import com.pobvol.mychecks.ui.theme.DefaultDarkChecklistCardColor
import com.pobvol.mychecks.ui.theme.DefaultDarkLogCardColor
import com.pobvol.mychecks.ui.theme.DefaultDarkOtherCardColor
import com.pobvol.mychecks.ui.theme.DefaultLightChecklistCardColor
import com.pobvol.mychecks.ui.theme.DefaultLightLogCardColor
import com.pobvol.mychecks.ui.theme.DefaultLightOtherCardColor
import com.pobvol.mychecks.ui.theme.LocalAppAppearance
import com.pobvol.mychecks.ui.theme.MyChecksTheme
import com.pobvol.mychecks.ui.theme.SelectionBlue
import com.pobvol.mychecks.ui.theme.appActiveButtonColors
import com.pobvol.mychecks.ui.theme.appDeleteButtonColors
import com.pobvol.mychecks.ui.theme.appFilterChipColors
import com.pobvol.mychecks.ui.theme.contrastingContentColor
import com.pobvol.mychecks.ui.theme.darkGoldDialogBorder
import kotlin.math.abs

private val LightCardColorPresets = listOf(
    0xFFFFFFFFL, // Pure White
    0xFFF4F6F8L, // Soft Cloud
    0xFFE8ECEFL, // Light Grey
    0xFFD9E1E8L, // Cool Silver
    0xFFE3F2FDL, // Soft Sky
    0xFFE8F5E9L, // Soft Mint
    0xFFFFF8E1L, // Warm Cream
    0xFFF3E5F5L, // Soft Lavender
    0xFFFCE4ECL, // Soft Rose
)

private val DarkCardColorPresets = listOf(
    0xFF1E1E1EL, // Charcoal
    0xFF2B2930L, // Dark Surface
    0xFF263238L, // Dark Slate
    0xFF0D1B2AL, // Midnight Navy
    0xFF1A2736L, // Deep Navy
    0xFF102A43L, // Prussian Blue
    0xFF162C46L, // Dark Ocean Blue
    0xFF1B3A5CL, // Steel Dark Blue
    0xFF1E2D52L, // Dark Cobalt
    0xFF1B3328L, // Dark Forest
    0xFF312438L, // Dark Plum
    0xFF332920L, // Dark Espresso
    0xFF1C313AL, // Dark Teal
    0xFF3A3A3CL, // Medium Charcoal
)

private val ActiveButtonColorPresets = listOf(
    0xFF3B63B2L, // Selection Blue
    0xFF1565C0L, // Ocean Blue
    0xFF0D47A1L, // Dark Royal Blue
    0xFF1B3A6BL, // Dark Navy Blue
    0xFF1A237EL, // Deep Indigo Blue
    0xFF00695CL, // Deep Teal
    0xFF2E7D32L, // Forest Green
    0xFF6A1B9AL, // Royal Purple
    0xFFC62828L, // Crimson
    0xFFEF6C00L, // Warm Orange
    0xFF455A64L, // Blue Grey
    0xFF00838FL, // Cyan Teal
)

private val LightInactiveButtonColorPresets = listOf(
    0xFFFFFFFFL, // White
    0xFFF1F3F5L, // Light Grey
    0xFFE0E6EDL, // Cool Grey
    0xFFD7E3F4L, // Pale Blue
    0xFFDCECE2L, // Pale Green
    0xFFF4ECDDL, // Sand
    0xFFEAE2F3L, // Pale Lavender
)

private val DarkInactiveButtonColorPresets = listOf(
    0xFF1E1E1EL, // Charcoal
    0xFF2D2D34L, // Dark Neutral
    0xFF37474FL, // Slate Grey
    0xFF0F2238L, // Midnight Blue
    0xFF1B3352L, // Dark Steel Blue
    0xFF243447L, // Muted Navy
    0xFF253759L, // Dark Slate Blue
    0xFF253A30L, // Muted Forest
    0xFF3A2D42L, // Muted Plum
    0xFF424242L, // Mid Dark Grey
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DisplaySettingsScreen(
    userSettings: UserSettings,
    onBackClick: () -> Unit,
    onThemeModeSelected: (ThemeMode) -> Unit,
    onChecklistCardColorSelected: (Boolean, Long) -> Unit,
    onLogCardColorSelected: (Boolean, Long) -> Unit,
    onOtherCardColorSelected: (Boolean, Long) -> Unit,
    onActiveButtonColorSelected: (Boolean, Long) -> Unit,
    onInactiveButtonColorSelected: (Boolean, Long) -> Unit,
    onTextSizeScaleSelected: (Float) -> Unit,
    onTitlesBoldChanged: (Boolean) -> Unit,
    onTextsBoldChanged: (Boolean) -> Unit,
    onResetDisplaySettings: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBackClick)

    val appearance = LocalAppAppearance.current
    val isCurrentScreenDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    var editingDarkMode by rememberSaveable { mutableStateOf(isCurrentScreenDark) }
    var showResetConfirmDialog by remember { mutableStateOf(false) }

    val cardBorder = if (isCurrentScreenDark) {
        BorderStroke(1.dp, DarkCardBorderGold)
    } else {
        BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
    }
    val cardElevation = CardDefaults.cardElevation(defaultElevation = 4.dp)

    val cardPresets = if (editingDarkMode) DarkCardColorPresets else LightCardColorPresets
    val inactivePresets =
        if (editingDarkMode) DarkInactiveButtonColorPresets else LightInactiveButtonColorPresets

    val selectedChecklistCardColor =
        if (editingDarkMode) userSettings.darkChecklistCardColor else userSettings.lightChecklistCardColor
    val selectedLogCardColor =
        if (editingDarkMode) userSettings.darkLogCardColor else userSettings.lightLogCardColor
    val selectedOtherCardColor =
        if (editingDarkMode) userSettings.darkOtherCardColor else userSettings.lightOtherCardColor
    val selectedActiveButtonColor =
        if (editingDarkMode) userSettings.darkActiveButtonColor else userSettings.lightActiveButtonColor
    val selectedInactiveButtonColor =
        if (editingDarkMode) userSettings.darkInactiveButtonColor else userSettings.lightInactiveButtonColor

    Box(modifier = modifier.fillMaxSize()) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = stringResource(R.string.display_settings_title),
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = appearance.titleFontWeight,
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
                        IconButton(onClick = { showResetConfirmDialog = true }) {
                            Icon(
                                imageVector = Icons.Rounded.RestartAlt,
                                contentDescription = stringResource(R.string.display_reset_defaults),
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
                    .padding(innerPadding)
                    .consumeWindowInsets(innerPadding)
                    .imePadding(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                // 1. Active Screen Mode
                item(key = "active_theme_mode") {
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
                            DisplaySectionTitle(stringResource(R.string.preferred_screen_mode))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                ThemeMode.entries.forEach { mode ->
                                    val label = when (mode) {
                                        ThemeMode.SYSTEM -> stringResource(R.string.system)
                                        ThemeMode.LIGHT -> stringResource(R.string.light)
                                        ThemeMode.DARK -> stringResource(R.string.dark)
                                    }
                                    FilterChip(
                                        selected = userSettings.themeMode == mode,
                                        onClick = {
                                            onThemeModeSelected(mode)
                                            when (mode) {
                                                ThemeMode.LIGHT -> editingDarkMode = false
                                                ThemeMode.DARK -> editingDarkMode = true
                                                ThemeMode.SYSTEM -> Unit
                                            }
                                        },
                                        colors = appFilterChipColors(),
                                        label = {
                                            Text(
                                                text = label,
                                                maxLines = 1,
                                                fontWeight = appearance.textFontWeight,
                                            )
                                        },
                                        modifier = Modifier.weight(1f),
                                    )
                                }
                            }
                        }
                    }
                }

                // 2. Mode Color Editor Selector + Live Preview
                item(key = "mode_preview") {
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
                            DisplaySectionTitle(stringResource(R.string.display_editing_mode))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                FilterChip(
                                    selected = !editingDarkMode,
                                    onClick = { editingDarkMode = false },
                                    colors = appFilterChipColors(),
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Rounded.LightMode,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp),
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(R.string.display_mode_light),
                                            maxLines = 1,
                                            fontWeight = appearance.textFontWeight,
                                        )
                                    },
                                    modifier = Modifier.weight(1f),
                                )
                                FilterChip(
                                    selected = editingDarkMode,
                                    onClick = { editingDarkMode = true },
                                    colors = appFilterChipColors(),
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Rounded.DarkMode,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp),
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(R.string.display_mode_dark),
                                            maxLines = 1,
                                            fontWeight = appearance.textFontWeight,
                                        )
                                    },
                                    modifier = Modifier.weight(1f),
                                )
                            }

                            Text(
                                text = stringResource(R.string.display_live_preview),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = appearance.titleFontWeight,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )

                            DisplayLivePreviewPanel(
                                previewDarkMode = editingDarkMode,
                                userSettings = userSettings,
                            )
                        }
                    }
                }

                // 3. Card Colors
                item(key = "card_colors") {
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
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            DisplaySectionTitle(stringResource(R.string.display_card_colors))

                            ColorPalettePickerRow(
                                label = stringResource(R.string.display_checklist_cards_color),
                                selectedColorArgb = selectedChecklistCardColor,
                                defaultPreviewColor = if (editingDarkMode) DefaultDarkChecklistCardColor else DefaultLightChecklistCardColor,
                                presets = cardPresets,
                                onColorSelected = {
                                    onChecklistCardColorSelected(
                                        editingDarkMode,
                                        it
                                    )
                                },
                            )

                            HorizontalDivider()

                            ColorPalettePickerRow(
                                label = stringResource(R.string.display_log_cards_color),
                                selectedColorArgb = selectedLogCardColor,
                                defaultPreviewColor = if (editingDarkMode) DefaultDarkLogCardColor else DefaultLightLogCardColor,
                                presets = cardPresets,
                                onColorSelected = { onLogCardColorSelected(editingDarkMode, it) },
                            )

                            HorizontalDivider()

                            ColorPalettePickerRow(
                                label = stringResource(R.string.display_other_cards_color),
                                selectedColorArgb = selectedOtherCardColor,
                                defaultPreviewColor = if (editingDarkMode) DefaultDarkOtherCardColor else DefaultLightOtherCardColor,
                                presets = cardPresets,
                                onColorSelected = { onOtherCardColorSelected(editingDarkMode, it) },
                            )
                        }
                    }
                }

                // 4. Button & Option Colors
                item(key = "button_colors") {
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
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            DisplaySectionTitle(stringResource(R.string.display_button_colors))

                            ColorPalettePickerRow(
                                label = stringResource(R.string.display_active_buttons_color),
                                selectedColorArgb = selectedActiveButtonColor,
                                defaultPreviewColor = SelectionBlue,
                                presets = ActiveButtonColorPresets,
                                onColorSelected = {
                                    onActiveButtonColorSelected(
                                        editingDarkMode,
                                        it
                                    )
                                },
                            )

                            HorizontalDivider()

                            ColorPalettePickerRow(
                                label = stringResource(R.string.display_inactive_buttons_color),
                                selectedColorArgb = selectedInactiveButtonColor,
                                defaultPreviewColor = if (editingDarkMode) Color(0xFF1E1E1E) else Color.White,
                                presets = inactivePresets,
                                onColorSelected = {
                                    onInactiveButtonColorSelected(
                                        editingDarkMode,
                                        it
                                    )
                                },
                            )
                        }
                    }
                }

                // 5. Typography
                item(key = "typography") {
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
                            DisplaySectionTitle(stringResource(R.string.display_typography_section))

                            // Text Size
                            Text(
                                text = stringResource(R.string.display_text_size),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = appearance.titleFontWeight,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            val sizeOptions = listOf(
                                0.85f to stringResource(R.string.display_text_size_small),
                                1.00f to stringResource(R.string.display_text_size_normal),
                                1.15f to stringResource(R.string.display_text_size_large),
                                1.30f to stringResource(R.string.display_text_size_extra_large),
                            )
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                sizeOptions.forEach { (scale, label) ->
                                    val isSelected = abs(userSettings.textSizeScale - scale) < 0.03f
                                    FilterChip(
                                        selected = isSelected,
                                        onClick = { onTextSizeScaleSelected(scale) },
                                        colors = appFilterChipColors(),
                                        label = {
                                            Text(
                                                text = label,
                                                fontWeight = appearance.textFontWeight,
                                            )
                                        },
                                    )
                                }
                            }

                            HorizontalDivider()

                            // Titles Normal / Bold
                            Text(
                                text = stringResource(R.string.display_titles_style),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = appearance.titleFontWeight,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                FilterChip(
                                    selected = !userSettings.titlesBold,
                                    onClick = { onTitlesBoldChanged(false) },
                                    colors = appFilterChipColors(),
                                    label = {
                                        Text(
                                            text = stringResource(R.string.display_font_normal),
                                            fontWeight = FontWeight.Normal,
                                        )
                                    },
                                    modifier = Modifier.weight(1f),
                                )
                                FilterChip(
                                    selected = userSettings.titlesBold,
                                    onClick = { onTitlesBoldChanged(true) },
                                    colors = appFilterChipColors(),
                                    label = {
                                        Text(
                                            text = stringResource(R.string.display_font_bold),
                                            fontWeight = FontWeight.Bold,
                                        )
                                    },
                                    modifier = Modifier.weight(1f),
                                )
                            }

                            HorizontalDivider()

                            // Texts Normal / Bold
                            Text(
                                text = stringResource(R.string.display_texts_style),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = appearance.titleFontWeight,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                FilterChip(
                                    selected = !userSettings.textsBold,
                                    onClick = { onTextsBoldChanged(false) },
                                    colors = appFilterChipColors(),
                                    label = {
                                        Text(
                                            text = stringResource(R.string.display_font_normal),
                                            fontWeight = FontWeight.Normal,
                                        )
                                    },
                                    modifier = Modifier.weight(1f),
                                )
                                FilterChip(
                                    selected = userSettings.textsBold,
                                    onClick = { onTextsBoldChanged(true) },
                                    colors = appFilterChipColors(),
                                    label = {
                                        Text(
                                            text = stringResource(R.string.display_font_bold),
                                            fontWeight = FontWeight.Bold,
                                        )
                                    },
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }
                    }
                }

                // 6. Reset to Defaults
                item(key = "reset_defaults") {
                    Button(
                        onClick = { showResetConfirmDialog = true },
                        colors = appDeleteButtonColors(),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.RestartAlt,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(
                            text = stringResource(R.string.display_reset_defaults),
                            fontWeight = appearance.titleFontWeight,
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }

    if (showResetConfirmDialog) {
        AlertDialog(
            onDismissRequest = { showResetConfirmDialog = false },
            modifier = Modifier.darkGoldDialogBorder(),
            title = {
                Text(
                    text = stringResource(R.string.display_reset_defaults),
                    fontWeight = appearance.titleFontWeight,
                )
            },
            text = {
                Text(
                    text = stringResource(R.string.display_reset_confirm_message),
                    fontWeight = appearance.textFontWeight,
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onResetDisplaySettings()
                        showResetConfirmDialog = false
                    },
                    colors = appDeleteButtonColors(),
                    shape = RoundedCornerShape(12.dp),
                ) {
                    Text(stringResource(R.string.display_reset_confirm_button))
                }
            },
            dismissButton = {
                AppInactiveButton(onClick = { showResetConfirmDialog = false }) {
                    Text(stringResource(R.string.cancel))
                }
            },
        )
    }
}

@Composable
private fun DisplaySectionTitle(text: String) {
    val appearance = LocalAppAppearance.current
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = appearance.titleFontWeight,
        color = MaterialTheme.colorScheme.onSurface,
    )
}

@Composable
private fun ColorPalettePickerRow(
    label: String,
    selectedColorArgb: Long,
    defaultPreviewColor: Color,
    presets: List<Long>,
    onColorSelected: (Long) -> Unit,
) {
    val appearance = LocalAppAppearance.current
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = appearance.titleFontWeight,
                color = MaterialTheme.colorScheme.onSurface,
            )
            if (selectedColorArgb == 0L) {
                Text(
                    text = stringResource(R.string.display_color_default),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // Default swatch (0L)
            item(key = "default") {
                ColorSwatchCircle(
                    color = defaultPreviewColor,
                    isSelected = selectedColorArgb == 0L,
                    isDefaultSwatch = true,
                    isDarkUi = isDark,
                    onClick = { onColorSelected(0L) },
                )
            }
            items(items = presets, key = { it }) { argb ->
                ColorSwatchCircle(
                    color = Color(argb),
                    isSelected = selectedColorArgb == argb,
                    isDefaultSwatch = false,
                    isDarkUi = isDark,
                    onClick = { onColorSelected(argb) },
                )
            }
        }
    }
}

@Composable
private fun ColorSwatchCircle(
    color: Color,
    isSelected: Boolean,
    isDefaultSwatch: Boolean,
    isDarkUi: Boolean,
    onClick: () -> Unit,
) {
    val ringColor = when {
        isSelected && isDarkUi -> DarkCardBorderGold
        isSelected -> SelectionBlue
        isDarkUi -> Color.White.copy(alpha = 0.35f)
        else -> Color.Black.copy(alpha = 0.25f)
    }
    val ringWidth = if (isSelected) 3.dp else 1.dp
    val checkColor = color.contrastingContentColor()

    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(color)
            .border(ringWidth, ringColor, CircleShape)
            .clickable(role = Role.RadioButton, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        if (isSelected) {
            Icon(
                imageVector = Icons.Rounded.Check,
                contentDescription = null,
                tint = checkColor,
                modifier = Modifier.size(20.dp),
            )
        } else if (isDefaultSwatch) {
            Text(
                text = "A",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = checkColor.copy(alpha = 0.75f),
            )
        }
    }
}

@Composable
private fun DisplayLivePreviewPanel(
    previewDarkMode: Boolean,
    userSettings: UserSettings,
) {
    MyChecksTheme(
        darkTheme = previewDarkMode,
        dynamicColor = false,
        userSettings = userSettings,
    ) {
        val previewAppearance = LocalAppAppearance.current
        val containerBg = if (previewDarkMode) Color(0xFF14181F) else Color(0xFFD6E6F5)
        val previewBorder = if (previewDarkMode) {
            BorderStroke(1.dp, DarkCardBorderGold)
        } else {
            BorderStroke(1.dp, Color.Black.copy(alpha = 0.14f))
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(containerBg)
                .border(
                    width = 1.dp,
                    color = if (previewDarkMode) DarkCardBorderGold.copy(alpha = 0.6f) else Color.Black.copy(
                        alpha = 0.12f
                    ),
                    shape = RoundedCornerShape(14.dp),
                )
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            // Checklist Card preview
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = previewAppearance.checklistCardColor,
                    contentColor = previewAppearance.checklistCardContentColor,
                ),
                border = previewBorder,
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = stringResource(R.string.display_preview_checklist_title),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = previewAppearance.titleFontWeight,
                        color = previewAppearance.checklistCardContentColor,
                    )
                    Text(
                        text = stringResource(R.string.display_preview_sample_text),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = previewAppearance.textFontWeight,
                        color = previewAppearance.checklistCardContentColor,
                    )
                }
            }

            // Log / Submission Card preview
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = previewAppearance.logCardColor,
                    contentColor = previewAppearance.logCardContentColor,
                ),
                border = previewBorder,
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = stringResource(R.string.display_preview_log_title),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = previewAppearance.titleFontWeight,
                        color = previewAppearance.logCardContentColor,
                    )
                    Text(
                        text = stringResource(R.string.display_preview_sample_text),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = previewAppearance.textFontWeight,
                        color = previewAppearance.logCardContentColor,
                    )
                }
            }

            // Other Card preview
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = previewAppearance.otherCardColor,
                    contentColor = previewAppearance.otherCardContentColor,
                ),
                border = previewBorder,
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = stringResource(R.string.display_preview_other_title),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = previewAppearance.titleFontWeight,
                        color = previewAppearance.otherCardContentColor,
                    )
                    Text(
                        text = stringResource(R.string.display_preview_sample_text),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = previewAppearance.textFontWeight,
                        color = previewAppearance.otherCardContentColor,
                    )
                }
            }

            // Active Button + Active Option + Inactive Option preview
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Button(
                    onClick = {},
                    colors = appActiveButtonColors(),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                ) {
                    Text(
                        text = stringResource(R.string.display_preview_active),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = previewAppearance.textFontWeight,
                    )
                }
                FilterChip(
                    selected = true,
                    onClick = {},
                    colors = appFilterChipColors(),
                    label = {
                        Text(
                            text = stringResource(R.string.display_preview_selected),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = previewAppearance.textFontWeight,
                        )
                    },
                )
                FilterChip(
                    selected = false,
                    onClick = {},
                    colors = appFilterChipColors(),
                    label = {
                        Text(
                            text = stringResource(R.string.display_preview_inactive),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = previewAppearance.textFontWeight,
                        )
                    },
                )
            }
        }
    }
}

@Preview(name = "Display Settings Light", showBackground = true)
@Composable
private fun DisplaySettingsScreenLightPreview() {
    MyChecksTheme(darkTheme = false, dynamicColor = false) {
        DisplaySettingsScreen(
            userSettings = UserSettings(themeMode = ThemeMode.LIGHT),
            onBackClick = {},
            onThemeModeSelected = {},
            onChecklistCardColorSelected = { _, _ -> },
            onLogCardColorSelected = { _, _ -> },
            onOtherCardColorSelected = { _, _ -> },
            onActiveButtonColorSelected = { _, _ -> },
            onInactiveButtonColorSelected = { _, _ -> },
            onTextSizeScaleSelected = {},
            onTitlesBoldChanged = {},
            onTextsBoldChanged = {},
            onResetDisplaySettings = {},
        )
    }
}

@Preview(name = "Display Settings Dark", showBackground = true)
@Composable
private fun DisplaySettingsScreenDarkPreview() {
    MyChecksTheme(darkTheme = true, dynamicColor = false) {
        DisplaySettingsScreen(
            userSettings = UserSettings(themeMode = ThemeMode.DARK),
            onBackClick = {},
            onThemeModeSelected = {},
            onChecklistCardColorSelected = { _, _ -> },
            onLogCardColorSelected = { _, _ -> },
            onOtherCardColorSelected = { _, _ -> },
            onActiveButtonColorSelected = { _, _ -> },
            onInactiveButtonColorSelected = { _, _ -> },
            onTextSizeScaleSelected = {},
            onTitlesBoldChanged = {},
            onTextsBoldChanged = {},
            onResetDisplaySettings = {},
        )
    }
}
