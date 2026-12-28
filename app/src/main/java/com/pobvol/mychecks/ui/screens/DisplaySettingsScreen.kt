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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Colorize
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Palette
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pobvol.mychecks.R
import com.pobvol.mychecks.data.repository.CardTextStyleSettings
import com.pobvol.mychecks.data.repository.CardType
import com.pobvol.mychecks.data.repository.CustomColorSlot
import com.pobvol.mychecks.data.repository.DisplayStyleMode
import com.pobvol.mychecks.data.repository.ThemeMode
import com.pobvol.mychecks.data.repository.UserSettings
import com.pobvol.mychecks.ui.theme.AppInactiveButton
import com.pobvol.mychecks.ui.theme.CardTypographyTheme
import com.pobvol.mychecks.ui.theme.DarkCardBorderGold
import com.pobvol.mychecks.ui.theme.DefaultDarkChecklistCardColor
import com.pobvol.mychecks.ui.theme.DefaultDarkLogCardColor
import com.pobvol.mychecks.ui.theme.DefaultDarkOtherCardColor
import com.pobvol.mychecks.ui.theme.DefaultInputFieldColor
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
import com.pobvol.mychecks.ui.theme.isEffectiveDarkTheme
import java.util.Locale
import kotlin.math.abs
import android.graphics.Color as AndroidColor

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

private val AllColorPresets = listOf(
    // Neutrals
    0xFFFFFFFFL, // Pure White
    0xFFF4F6F8L, // Soft Cloud
    0xFFD9E1E8L, // Cool Silver
    0xFF9E9E9EL, // Medium Grey
    0xFF546E7AL, // Blue Grey
    0xFF2B2930L, // Dark Surface
    0xFF1E1E1EL, // Charcoal
    0xFF000000L, // Pure Black
    // Reds & Pinks
    0xFFFCE4ECL, // Soft Rose
    0xFFE57373L, // Soft Coral
    0xFFC62828L, // Crimson
    0xFF7F1D1DL, // Deep Maroon
    0xFFD81B60L, // Magenta Pink
    0xFF880E4FL, // Deep Berry
    // Oranges, Yellows & Browns
    0xFFFFF8E1L, // Warm Cream
    0xFFFFFF99L, // Classic Input Yellow
    0xFFFFF59DL, // Soft Lemon
    0xFFFFB300L, // Warm Amber
    0xFFD4AF37L, // Gold
    0xFFEF6C00L, // Vivid Orange
    0xFF8D3B00L, // Deep Rust
    0xFF5D4037L, // Warm Brown
    0xFF332920L, // Dark Espresso
    // Greens & Teals
    0xFFE8F5E9L, // Soft Mint
    0xFF9E9D24L, // Olive Lime
    0xFF43A047L, // Emerald Green
    0xFF2E7D32L, // Forest Green
    0xFF1B3328L, // Dark Forest
    0xFFE0F7FAL, // Ice Cyan
    0xFF00838FL, // Cyan Teal
    0xFF00695CL, // Deep Teal
    0xFF1C313AL, // Dark Teal
    // Blues
    0xFFE3F2FDL, // Soft Sky
    0xFF42A5F5L, // Sky Blue
    0xFF3B63B2L, // Selection Blue
    0xFF1565C0L, // Ocean Blue
    0xFF0D47A1L, // Dark Royal Blue
    0xFF162C46L, // Dark Ocean Blue
    0xFF0D1B2AL, // Midnight Navy
    // Indigos & Purples
    0xFFF3E5F5L, // Soft Lavender
    0xFF8E24AAL, // Medium Purple
    0xFF6A1B9AL, // Royal Purple
    0xFF5E35B1L, // Deep Violet
    0xFF1A237EL, // Deep Indigo
    0xFF312438L, // Dark Plum
)

private val RainbowRingColors = listOf(
    Color(0xFFE53935),
    Color(0xFFFB8C00),
    Color(0xFFFDD835),
    Color(0xFF43A047),
    Color(0xFF1E88E5),
    Color(0xFF8E24AA),
    Color(0xFFE53935),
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
    onCustomColorSelected: (CustomColorSlot, Long) -> Unit,
    onCardTextStyleChanged: (DisplayStyleMode, CardType, CardTextStyleSettings) -> Unit,
    onResetDisplaySettings: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBackClick)

    val appearance = LocalAppAppearance.current
    val isCurrentScreenDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    var editingMode by rememberSaveable {
        mutableStateOf(
            when (userSettings.themeMode) {
                ThemeMode.CUSTOM -> DisplayStyleMode.CUSTOM
                ThemeMode.DARK -> DisplayStyleMode.DARK
                ThemeMode.LIGHT -> DisplayStyleMode.LIGHT
                ThemeMode.SYSTEM -> if (isCurrentScreenDark) DisplayStyleMode.DARK else DisplayStyleMode.LIGHT
            }
        )
    }
    var selectedTypographyCardType by rememberSaveable { mutableStateOf(CardType.CHECKLIST) }
    var showResetConfirmDialog by remember { mutableStateOf(false) }

    val cardBorder = if (isCurrentScreenDark) {
        BorderStroke(1.dp, DarkCardBorderGold)
    } else {
        BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
    }
    val cardElevation = CardDefaults.cardElevation(defaultElevation = 4.dp)

    val editingDarkMode = editingMode == DisplayStyleMode.DARK
    val editingCustomMode = editingMode == DisplayStyleMode.CUSTOM

    val cardPresets = when (editingMode) {
        DisplayStyleMode.LIGHT -> LightCardColorPresets
        DisplayStyleMode.DARK -> DarkCardColorPresets
        DisplayStyleMode.CUSTOM -> AllColorPresets
    }
    val inactivePresets = when (editingMode) {
        DisplayStyleMode.LIGHT -> LightInactiveButtonColorPresets
        DisplayStyleMode.DARK -> DarkInactiveButtonColorPresets
        DisplayStyleMode.CUSTOM -> AllColorPresets
    }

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

    // Resolved default preview colors for Custom Theme background & text slots
    val customIsDark = userSettings.copy(themeMode = ThemeMode.CUSTOM).isEffectiveDarkTheme(false)
    val customChecklistBgDefault =
        if (customIsDark) DefaultDarkChecklistCardColor else DefaultLightChecklistCardColor
    val customLogBgDefault =
        if (customIsDark) DefaultDarkLogCardColor else DefaultLightLogCardColor
    val customOtherBgDefault =
        if (customIsDark) DefaultDarkOtherCardColor else DefaultLightOtherCardColor
    val customActiveBtnBgResolved =
        if (userSettings.customActiveButtonColor != 0L) Color(userSettings.customActiveButtonColor)
        else SelectionBlue
    val customInactiveBtnBgDefault = if (customIsDark) Color(0xFF1E1E1E) else Color.White
    val customInactiveBtnBgResolved =
        if (userSettings.customInactiveButtonColor != 0L) Color(userSettings.customInactiveButtonColor)
        else customInactiveBtnBgDefault
    val customInputFieldBgResolved =
        if (userSettings.customInputFieldColor != 0L) Color(userSettings.customInputFieldColor)
        else DefaultInputFieldColor

    val resolvedEditingCardBg = when (editingMode) {
        DisplayStyleMode.LIGHT -> when (selectedTypographyCardType) {
            CardType.CHECKLIST -> if (userSettings.lightChecklistCardColor != 0L) Color(userSettings.lightChecklistCardColor) else DefaultLightChecklistCardColor
            CardType.LOG -> if (userSettings.lightLogCardColor != 0L) Color(userSettings.lightLogCardColor) else DefaultLightLogCardColor
            CardType.OTHER -> if (userSettings.lightOtherCardColor != 0L) Color(userSettings.lightOtherCardColor) else DefaultLightOtherCardColor
        }

        DisplayStyleMode.DARK -> when (selectedTypographyCardType) {
            CardType.CHECKLIST -> if (userSettings.darkChecklistCardColor != 0L) Color(userSettings.darkChecklistCardColor) else DefaultDarkChecklistCardColor
            CardType.LOG -> if (userSettings.darkLogCardColor != 0L) Color(userSettings.darkLogCardColor) else DefaultDarkLogCardColor
            CardType.OTHER -> if (userSettings.darkOtherCardColor != 0L) Color(userSettings.darkOtherCardColor) else DefaultDarkOtherCardColor
        }

        DisplayStyleMode.CUSTOM -> when (selectedTypographyCardType) {
            CardType.CHECKLIST -> if (userSettings.customChecklistCardColor != 0L) Color(
                userSettings.customChecklistCardColor
            ) else customChecklistBgDefault

            CardType.LOG -> if (userSettings.customLogCardColor != 0L) Color(userSettings.customLogCardColor) else customLogBgDefault
            CardType.OTHER -> if (userSettings.customOtherCardColor != 0L) Color(userSettings.customOtherCardColor) else customOtherBgDefault
        }
    }
    val selectedCardTextStyle = userSettings.cardTextStyle(editingMode, selectedTypographyCardType)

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
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                ThemeMode.entries.forEach { mode ->
                                    val label = when (mode) {
                                        ThemeMode.SYSTEM -> stringResource(R.string.system)
                                        ThemeMode.LIGHT -> stringResource(R.string.light)
                                        ThemeMode.DARK -> stringResource(R.string.dark)
                                        ThemeMode.CUSTOM -> stringResource(R.string.custom_theme)
                                    }
                                    FilterChip(
                                        selected = userSettings.themeMode == mode,
                                        onClick = {
                                            onThemeModeSelected(mode)
                                            when (mode) {
                                                ThemeMode.LIGHT -> editingMode =
                                                    DisplayStyleMode.LIGHT

                                                ThemeMode.DARK -> editingMode =
                                                    DisplayStyleMode.DARK

                                                ThemeMode.CUSTOM -> editingMode =
                                                    DisplayStyleMode.CUSTOM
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
                                    )
                                }
                            }
                        }
                    }
                }

                // 2. Mode Editor Selector + Live Preview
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
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                FilterChip(
                                    selected = editingMode == DisplayStyleMode.LIGHT,
                                    onClick = { editingMode = DisplayStyleMode.LIGHT },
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
                                )
                                FilterChip(
                                    selected = editingMode == DisplayStyleMode.DARK,
                                    onClick = { editingMode = DisplayStyleMode.DARK },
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
                                )
                                FilterChip(
                                    selected = editingMode == DisplayStyleMode.CUSTOM,
                                    onClick = { editingMode = DisplayStyleMode.CUSTOM },
                                    colors = appFilterChipColors(),
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Rounded.Palette,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp),
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(R.string.display_mode_custom),
                                            maxLines = 1,
                                            fontWeight = appearance.textFontWeight,
                                        )
                                    },
                                )
                            }

                            Text(
                                text = stringResource(R.string.display_live_preview),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = appearance.titleFontWeight,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )

                            DisplayLivePreviewPanel(
                                previewMode = editingMode,
                                userSettings = userSettings,
                            )
                        }
                    }
                }

                // 3. Typography (Per Display Mode & Per Card Type: Title/Text Color, Size, Normal/Bold)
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

                            Text(
                                text = stringResource(R.string.display_card_type_label),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = appearance.titleFontWeight,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                val cardTypeOptions = listOf(
                                    CardType.CHECKLIST to stringResource(R.string.display_card_type_checklist),
                                    CardType.LOG to stringResource(R.string.display_card_type_log),
                                    CardType.OTHER to stringResource(R.string.display_card_type_other),
                                )
                                cardTypeOptions.forEach { (cardType, label) ->
                                    FilterChip(
                                        selected = selectedTypographyCardType == cardType,
                                        onClick = { selectedTypographyCardType = cardType },
                                        colors = appFilterChipColors(),
                                        label = {
                                            Text(
                                                text = label,
                                                maxLines = 1,
                                                fontWeight = appearance.textFontWeight,
                                            )
                                        },
                                    )
                                }
                            }

                            val sizeOptions = listOf(
                                0.85f to stringResource(R.string.display_text_size_small),
                                1.00f to stringResource(R.string.display_text_size_normal),
                                1.15f to stringResource(R.string.display_text_size_large),
                                1.30f to stringResource(R.string.display_text_size_extra_large),
                            )
                            val defaultTextPreviewColor =
                                resolvedEditingCardBg.contrastingContentColor()
                            val defaultTitlePreviewColor =
                                if (selectedCardTextStyle.textColor != 0L) {
                                    Color(selectedCardTextStyle.textColor)
                                } else {
                                    defaultTextPreviewColor
                                }

                            HorizontalDivider()

                            // --- Titles ---
                            DisplaySubgroupTitle(stringResource(R.string.display_titles_style))

                            ColorPalettePickerRow(
                                label = stringResource(R.string.display_title_color),
                                selectedColorArgb = selectedCardTextStyle.titleColor,
                                defaultPreviewColor = defaultTitlePreviewColor,
                                presets = AllColorPresets,
                                allowCustomPicker = true,
                                onColorSelected = { colorArgb ->
                                    onCardTextStyleChanged(
                                        editingMode,
                                        selectedTypographyCardType,
                                        selectedCardTextStyle.copy(titleColor = colorArgb),
                                    )
                                },
                            )

                            Text(
                                text = stringResource(R.string.display_title_size),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = appearance.titleFontWeight,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                sizeOptions.forEach { (scale, label) ->
                                    val isSelected =
                                        abs(selectedCardTextStyle.titleSizeScale - scale) < 0.03f
                                    FilterChip(
                                        selected = isSelected,
                                        onClick = {
                                            onCardTextStyleChanged(
                                                editingMode,
                                                selectedTypographyCardType,
                                                selectedCardTextStyle.copy(titleSizeScale = scale),
                                            )
                                        },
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

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                FilterChip(
                                    selected = !selectedCardTextStyle.titlesBold,
                                    onClick = {
                                        onCardTextStyleChanged(
                                            editingMode,
                                            selectedTypographyCardType,
                                            selectedCardTextStyle.copy(titlesBold = false),
                                        )
                                    },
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
                                    selected = selectedCardTextStyle.titlesBold,
                                    onClick = {
                                        onCardTextStyleChanged(
                                            editingMode,
                                            selectedTypographyCardType,
                                            selectedCardTextStyle.copy(titlesBold = true),
                                        )
                                    },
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

                            // --- Texts ---
                            DisplaySubgroupTitle(stringResource(R.string.display_texts_style))

                            ColorPalettePickerRow(
                                label = stringResource(R.string.display_text_color),
                                selectedColorArgb = selectedCardTextStyle.textColor,
                                defaultPreviewColor = defaultTextPreviewColor,
                                presets = AllColorPresets,
                                allowCustomPicker = true,
                                onColorSelected = { colorArgb ->
                                    onCardTextStyleChanged(
                                        editingMode,
                                        selectedTypographyCardType,
                                        selectedCardTextStyle.copy(textColor = colorArgb),
                                    )
                                },
                            )

                            Text(
                                text = stringResource(R.string.display_text_size),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = appearance.titleFontWeight,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                sizeOptions.forEach { (scale, label) ->
                                    val isSelected =
                                        abs(selectedCardTextStyle.textSizeScale - scale) < 0.03f
                                    FilterChip(
                                        selected = isSelected,
                                        onClick = {
                                            onCardTextStyleChanged(
                                                editingMode,
                                                selectedTypographyCardType,
                                                selectedCardTextStyle.copy(textSizeScale = scale),
                                            )
                                        },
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

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                FilterChip(
                                    selected = !selectedCardTextStyle.textsBold,
                                    onClick = {
                                        onCardTextStyleChanged(
                                            editingMode,
                                            selectedTypographyCardType,
                                            selectedCardTextStyle.copy(textsBold = false),
                                        )
                                    },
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
                                    selected = selectedCardTextStyle.textsBold,
                                    onClick = {
                                        onCardTextStyleChanged(
                                            editingMode,
                                            selectedTypographyCardType,
                                            selectedCardTextStyle.copy(textsBold = true),
                                        )
                                    },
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

                // 4. Card Background Colors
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

                            if (editingCustomMode) {
                                ColorPalettePickerRow(
                                    label = stringResource(R.string.display_checklist_cards_color),
                                    selectedColorArgb = userSettings.customChecklistCardColor,
                                    defaultPreviewColor = customChecklistBgDefault,
                                    presets = AllColorPresets,
                                    allowCustomPicker = true,
                                    onColorSelected = {
                                        onCustomColorSelected(CustomColorSlot.CHECKLIST_CARD_BG, it)
                                    },
                                )

                                HorizontalDivider()

                                ColorPalettePickerRow(
                                    label = stringResource(R.string.display_log_cards_color),
                                    selectedColorArgb = userSettings.customLogCardColor,
                                    defaultPreviewColor = customLogBgDefault,
                                    presets = AllColorPresets,
                                    allowCustomPicker = true,
                                    onColorSelected = {
                                        onCustomColorSelected(CustomColorSlot.LOG_CARD_BG, it)
                                    },
                                )

                                HorizontalDivider()

                                ColorPalettePickerRow(
                                    label = stringResource(R.string.display_other_cards_color),
                                    selectedColorArgb = userSettings.customOtherCardColor,
                                    defaultPreviewColor = customOtherBgDefault,
                                    presets = AllColorPresets,
                                    allowCustomPicker = true,
                                    onColorSelected = {
                                        onCustomColorSelected(CustomColorSlot.OTHER_CARD_BG, it)
                                    },
                                )
                            } else {
                                ColorPalettePickerRow(
                                    label = stringResource(R.string.display_checklist_cards_color),
                                    selectedColorArgb = selectedChecklistCardColor,
                                    defaultPreviewColor = if (editingDarkMode) DefaultDarkChecklistCardColor else DefaultLightChecklistCardColor,
                                    presets = cardPresets,
                                    onColorSelected = {
                                        onChecklistCardColorSelected(editingDarkMode, it)
                                    },
                                )

                                HorizontalDivider()

                                ColorPalettePickerRow(
                                    label = stringResource(R.string.display_log_cards_color),
                                    selectedColorArgb = selectedLogCardColor,
                                    defaultPreviewColor = if (editingDarkMode) DefaultDarkLogCardColor else DefaultLightLogCardColor,
                                    presets = cardPresets,
                                    onColorSelected = {
                                        onLogCardColorSelected(
                                            editingDarkMode,
                                            it
                                        )
                                    },
                                )

                                HorizontalDivider()

                                ColorPalettePickerRow(
                                    label = stringResource(R.string.display_other_cards_color),
                                    selectedColorArgb = selectedOtherCardColor,
                                    defaultPreviewColor = if (editingDarkMode) DefaultDarkOtherCardColor else DefaultLightOtherCardColor,
                                    presets = cardPresets,
                                    onColorSelected = {
                                        onOtherCardColorSelected(
                                            editingDarkMode,
                                            it
                                        )
                                    },
                                )
                            }
                        }
                    }
                }

                // 5. Button & Option Colors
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

                            if (editingCustomMode) {
                                // Active Buttons (Background + Text)
                                DisplaySubgroupTitle(stringResource(R.string.display_active_buttons_color))
                                ColorPalettePickerRow(
                                    label = stringResource(R.string.display_background_color),
                                    selectedColorArgb = userSettings.customActiveButtonColor,
                                    defaultPreviewColor = SelectionBlue,
                                    presets = AllColorPresets,
                                    allowCustomPicker = true,
                                    onColorSelected = {
                                        onCustomColorSelected(CustomColorSlot.ACTIVE_BUTTON_BG, it)
                                    },
                                )
                                ColorPalettePickerRow(
                                    label = stringResource(R.string.display_text_color),
                                    selectedColorArgb = userSettings.customActiveButtonTextColor,
                                    defaultPreviewColor = customActiveBtnBgResolved.contrastingContentColor(),
                                    presets = AllColorPresets,
                                    allowCustomPicker = true,
                                    onColorSelected = {
                                        onCustomColorSelected(
                                            CustomColorSlot.ACTIVE_BUTTON_TEXT,
                                            it
                                        )
                                    },
                                )

                                HorizontalDivider()

                                // Inactive Buttons (Background + Text)
                                DisplaySubgroupTitle(stringResource(R.string.display_inactive_buttons_color))
                                ColorPalettePickerRow(
                                    label = stringResource(R.string.display_background_color),
                                    selectedColorArgb = userSettings.customInactiveButtonColor,
                                    defaultPreviewColor = customInactiveBtnBgDefault,
                                    presets = AllColorPresets,
                                    allowCustomPicker = true,
                                    onColorSelected = {
                                        onCustomColorSelected(
                                            CustomColorSlot.INACTIVE_BUTTON_BG,
                                            it
                                        )
                                    },
                                )
                                ColorPalettePickerRow(
                                    label = stringResource(R.string.display_text_color),
                                    selectedColorArgb = userSettings.customInactiveButtonTextColor,
                                    defaultPreviewColor = customInactiveBtnBgResolved.contrastingContentColor(),
                                    presets = AllColorPresets,
                                    allowCustomPicker = true,
                                    onColorSelected = {
                                        onCustomColorSelected(
                                            CustomColorSlot.INACTIVE_BUTTON_TEXT,
                                            it
                                        )
                                    },
                                )
                            } else {
                                ColorPalettePickerRow(
                                    label = stringResource(R.string.display_active_buttons_color),
                                    selectedColorArgb = selectedActiveButtonColor,
                                    defaultPreviewColor = SelectionBlue,
                                    presets = ActiveButtonColorPresets,
                                    onColorSelected = {
                                        onActiveButtonColorSelected(editingDarkMode, it)
                                    },
                                )

                                HorizontalDivider()

                                ColorPalettePickerRow(
                                    label = stringResource(R.string.display_inactive_buttons_color),
                                    selectedColorArgb = selectedInactiveButtonColor,
                                    defaultPreviewColor = if (editingDarkMode) Color(0xFF1E1E1E) else Color.White,
                                    presets = inactivePresets,
                                    onColorSelected = {
                                        onInactiveButtonColorSelected(editingDarkMode, it)
                                    },
                                )
                            }
                        }
                    }
                }

                // 5b. Input Fields Colors (Custom Theme)
                if (editingCustomMode) {
                    item(key = "input_field_colors") {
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
                                DisplaySectionTitle(stringResource(R.string.display_input_fields_section))

                                ColorPalettePickerRow(
                                    label = stringResource(R.string.display_background_color),
                                    selectedColorArgb = userSettings.customInputFieldColor,
                                    defaultPreviewColor = DefaultInputFieldColor,
                                    presets = AllColorPresets,
                                    allowCustomPicker = true,
                                    onColorSelected = {
                                        onCustomColorSelected(CustomColorSlot.INPUT_FIELD_BG, it)
                                    },
                                )
                                ColorPalettePickerRow(
                                    label = stringResource(R.string.display_text_color),
                                    selectedColorArgb = userSettings.customInputFieldTextColor,
                                    defaultPreviewColor = customInputFieldBgResolved.contrastingContentColor(),
                                    presets = AllColorPresets,
                                    allowCustomPicker = true,
                                    onColorSelected = {
                                        onCustomColorSelected(CustomColorSlot.INPUT_FIELD_TEXT, it)
                                    },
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
        color = appearance.resolvedTitleColor(MaterialTheme.colorScheme.onSurface),
    )
}

@Composable
private fun DisplaySubgroupTitle(text: String) {
    val appearance = LocalAppAppearance.current
    Text(
        text = text,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = appearance.titleFontWeight,
        color = appearance.resolvedTitleColor(MaterialTheme.colorScheme.onSurface),
    )
}

@Composable
private fun ColorPalettePickerRow(
    label: String,
    selectedColorArgb: Long,
    defaultPreviewColor: Color,
    presets: List<Long>,
    allowCustomPicker: Boolean = false,
    onColorSelected: (Long) -> Unit,
) {
    val appearance = LocalAppAppearance.current
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    var showCustomPickerDialog by remember { mutableStateOf(false) }

    val isCustomArbitraryColorSelected =
        allowCustomPicker && selectedColorArgb != 0L && selectedColorArgb !in presets

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = appearance.titleFontWeight,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f),
            )
            if (selectedColorArgb == 0L) {
                Text(
                    text = stringResource(R.string.display_color_default),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    softWrap = false,
                )
            } else if (allowCustomPicker) {
                Text(
                    text = String.format(Locale.US, "#%06X", selectedColorArgb and 0xFFFFFFL),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    softWrap = false,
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
            // Full spectrum interactive color picker trigger (when enabled)
            if (allowCustomPicker) {
                item(key = "custom_picker") {
                    CustomColorPickerSwatch(
                        selectedCustomColor = if (isCustomArbitraryColorSelected) Color(
                            selectedColorArgb
                        ) else null,
                        isDarkUi = isDark,
                        onClick = { showCustomPickerDialog = true },
                    )
                }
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

    if (showCustomPickerDialog) {
        CustomColorPickerDialog(
            title = label,
            initialColorArgb = selectedColorArgb,
            fallbackColor = defaultPreviewColor,
            onDismiss = { showCustomPickerDialog = false },
            onConfirm = { pickedArgb ->
                onColorSelected(pickedArgb)
                showCustomPickerDialog = false
            },
        )
    }
}

@Composable
private fun CustomColorPickerSwatch(
    selectedCustomColor: Color?,
    isDarkUi: Boolean,
    onClick: () -> Unit,
) {
    val fill = selectedCustomColor ?: if (isDarkUi) Color(0xFF2B2930) else Color(0xFFF4F6F8)
    val iconTint = fill.contrastingContentColor()
    val ringWidth = if (selectedCustomColor != null) 3.dp else 2.5.dp

    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(fill)
            .border(
                width = ringWidth,
                brush = Brush.sweepGradient(RainbowRingColors),
                shape = CircleShape,
            )
            .clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = if (selectedCustomColor != null) Icons.Rounded.Check else Icons.Rounded.Colorize,
            contentDescription = stringResource(R.string.display_custom_color_action),
            tint = iconTint,
            modifier = Modifier.size(20.dp),
        )
    }
}

@Composable
private fun CustomColorPickerDialog(
    title: String,
    initialColorArgb: Long,
    fallbackColor: Color,
    onDismiss: () -> Unit,
    onConfirm: (Long) -> Unit,
) {
    val appearance = LocalAppAppearance.current
    val initialColor = if (initialColorArgb != 0L) Color(initialColorArgb) else fallbackColor
    val initialHsv = remember(initialColor) {
        FloatArray(3).also { AndroidColor.colorToHSV(initialColor.toArgb(), it) }
    }

    var hue by remember(initialColor) { mutableFloatStateOf(initialHsv[0]) }
    var saturation by remember(initialColor) { mutableFloatStateOf(initialHsv[1]) }
    var brightness by remember(initialColor) { mutableFloatStateOf(initialHsv[2]) }

    val currentColorInt = AndroidColor.HSVToColor(floatArrayOf(hue, saturation, brightness))
    val currentColorArgb = (currentColorInt.toLong() and 0xFFFFFFFFL) or 0xFF000000L
    val currentColor = Color(currentColorArgb)
    val formattedHex = String.format(Locale.US, "#%06X", currentColorArgb and 0xFFFFFFL)

    var hexText by remember(initialColor) { mutableStateOf(formattedHex) }

    fun syncHexFromHsv(h: Float, s: Float, v: Float) {
        val rgb = AndroidColor.HSVToColor(floatArrayOf(h, s, v)) and 0xFFFFFF
        hexText = String.format(Locale.US, "#%06X", rgb)
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        modifier = Modifier.darkGoldDialogBorder(),
        title = {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = stringResource(R.string.display_color_picker_title),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = appearance.titleFontWeight,
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                // Live Swatch Preview
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(currentColor)
                        .border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                            shape = RoundedCornerShape(12.dp),
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = formattedHex,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = currentColor.contrastingContentColor(),
                    )
                }

                // Hue Slider
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "${stringResource(R.string.display_color_picker_hue)} (${hue.toInt()}°)",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = appearance.titleFontWeight,
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp))
                            .background(Brush.horizontalGradient(RainbowRingColors)),
                    )
                    @Suppress("DEPRECATION")
                    Slider(
                        value = hue,
                        onValueChange = {
                            hue = it
                            syncHexFromHsv(it, saturation, brightness)
                        },
                        valueRange = 0f..360f,
                    )
                }

                // Saturation Slider
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "${stringResource(R.string.display_color_picker_saturation)} (${(saturation * 100).toInt()}%)",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = appearance.titleFontWeight,
                    )
                    val satStart = Color(AndroidColor.HSVToColor(floatArrayOf(hue, 0f, brightness)))
                    val satEnd = Color(AndroidColor.HSVToColor(floatArrayOf(hue, 1f, brightness)))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp))
                            .background(Brush.horizontalGradient(listOf(satStart, satEnd))),
                    )
                    @Suppress("DEPRECATION")
                    Slider(
                        value = saturation,
                        onValueChange = {
                            saturation = it
                            syncHexFromHsv(hue, it, brightness)
                        },
                        valueRange = 0f..1f,
                    )
                }

                // Brightness Slider
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "${stringResource(R.string.display_color_picker_brightness)} (${(brightness * 100).toInt()}%)",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = appearance.titleFontWeight,
                    )
                    val valEnd = Color(AndroidColor.HSVToColor(floatArrayOf(hue, saturation, 1f)))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp))
                            .background(Brush.horizontalGradient(listOf(Color.Black, valEnd))),
                    )
                    @Suppress("DEPRECATION")
                    Slider(
                        value = brightness,
                        onValueChange = {
                            brightness = it
                            syncHexFromHsv(hue, saturation, it)
                        },
                        valueRange = 0f..1f,
                    )
                }

                // Hex Input
                OutlinedTextField(
                    value = hexText,
                    onValueChange = { raw ->
                        val cleaned = raw.uppercase(Locale.US)
                            .filter { it == '#' || it in '0'..'9' || it in 'A'..'F' }
                        if (cleaned.length <= 7) {
                            hexText = cleaned
                            val digits = cleaned.removePrefix("#")
                            if (digits.length == 6) {
                                digits.toLongOrNull(16)?.let { rgb ->
                                    val parsedInt = (0xFF000000L or rgb).toInt()
                                    val hsv = FloatArray(3)
                                    AndroidColor.colorToHSV(parsedInt, hsv)
                                    hue = hsv[0]
                                    saturation = hsv[1]
                                    brightness = hsv[2]
                                }
                            }
                        }
                    },
                    label = { Text(stringResource(R.string.display_color_picker_hex)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(currentColorArgb) },
                colors = appActiveButtonColors(),
                shape = RoundedCornerShape(12.dp),
            ) {
                Text(stringResource(R.string.display_color_picker_apply))
            }
        },
        dismissButton = {
            AppInactiveButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancel))
            }
        },
    )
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
    previewMode: DisplayStyleMode,
    userSettings: UserSettings,
) {
    val previewThemeMode = when (previewMode) {
        DisplayStyleMode.LIGHT -> ThemeMode.LIGHT
        DisplayStyleMode.DARK -> ThemeMode.DARK
        DisplayStyleMode.CUSTOM -> ThemeMode.CUSTOM
    }
    val previewSettings = userSettings.copy(themeMode = previewThemeMode)
    val previewDarkMode = previewSettings.isEffectiveDarkTheme(false)

    MyChecksTheme(
        darkTheme = previewDarkMode,
        dynamicColor = false,
        userSettings = previewSettings,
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
            CardTypographyTheme(CardType.CHECKLIST) {
                val checklistStyle = previewAppearance.checklistCardStyle
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = previewAppearance.checklistCardColor,
                        contentColor = checklistStyle.textColor,
                    ),
                    border = previewBorder,
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(
                            text = stringResource(R.string.display_preview_checklist_title),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = checklistStyle.titleFontWeight,
                            color = checklistStyle.resolvedTitleColor(checklistStyle.textColor),
                        )
                        Text(
                            text = stringResource(R.string.display_preview_sample_text),
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = checklistStyle.textFontWeight,
                            color = checklistStyle.textColor,
                        )
                    }
                }
            }

            // Log / Submission Card preview
            CardTypographyTheme(CardType.LOG) {
                val logStyle = previewAppearance.logCardStyle
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = previewAppearance.logCardColor,
                        contentColor = logStyle.textColor,
                    ),
                    border = previewBorder,
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(
                            text = stringResource(R.string.display_preview_log_title),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = logStyle.titleFontWeight,
                            color = logStyle.resolvedTitleColor(logStyle.textColor),
                        )
                        Text(
                            text = stringResource(R.string.display_preview_sample_text),
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = logStyle.textFontWeight,
                            color = logStyle.textColor,
                        )
                    }
                }
            }

            // Other Card preview
            CardTypographyTheme(CardType.OTHER) {
                val otherStyle = previewAppearance.otherCardStyle
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = previewAppearance.otherCardColor,
                        contentColor = otherStyle.textColor,
                    ),
                    border = previewBorder,
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(
                            text = stringResource(R.string.display_preview_other_title),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = otherStyle.titleFontWeight,
                            color = otherStyle.resolvedTitleColor(otherStyle.textColor),
                        )
                        Text(
                            text = stringResource(R.string.display_preview_sample_text),
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = otherStyle.textFontWeight,
                            color = otherStyle.textColor,
                        )
                    }
                }
            }

            // Input Field preview
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(EditableFieldShape)
                    .background(previewAppearance.inputFieldColor)
                    .border(
                        width = 1.dp,
                        color = if (previewDarkMode) Color.White else Color(0xFF666666),
                        shape = EditableFieldShape,
                    )
                    .padding(horizontal = 10.dp, vertical = 8.dp),
            ) {
                Text(
                    text = stringResource(R.string.display_preview_input_field),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = previewAppearance.inputFieldContentColor,
                )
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
            onCustomColorSelected = { _, _ -> },
            onCardTextStyleChanged = { _, _, _ -> },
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
            onCustomColorSelected = { _, _ -> },
            onCardTextStyleChanged = { _, _, _ -> },
            onResetDisplaySettings = {},
        )
    }
}

@Preview(name = "Display Settings Custom", showBackground = true)
@Composable
private fun DisplaySettingsScreenCustomPreview() {
    val customSettings = UserSettings(
        themeMode = ThemeMode.CUSTOM,
        customChecklistCardColor = 0xFF162C46L,
        customLogCardColor = 0xFF1B3328L,
        customOtherCardColor = 0xFF1E1E1EL,
        customActiveButtonColor = 0xFFD4AF37L,
        customActiveButtonTextColor = 0xFF000000L,
        customInactiveButtonColor = 0xFF2B2930L,
        customInactiveButtonTextColor = 0xFFD9E1E8L,
        customChecklistTextStyle = CardTextStyleSettings(
            titleColor = 0xFFD4AF37L,
            textColor = 0xFFE3F2FDL,
        ),
        customLogTextStyle = CardTextStyleSettings(
            titleColor = 0xFFD4AF37L,
            textColor = 0xFFE8F5E9L,
        ),
        customOtherTextStyle = CardTextStyleSettings(
            titleColor = 0xFFD4AF37L,
            textColor = 0xFFFFFFFFL,
        ),
    )
    MyChecksTheme(
        darkTheme = customSettings.isEffectiveDarkTheme(false),
        dynamicColor = false,
        userSettings = customSettings,
    ) {
        DisplaySettingsScreen(
            userSettings = customSettings,
            onBackClick = {},
            onThemeModeSelected = {},
            onChecklistCardColorSelected = { _, _ -> },
            onLogCardColorSelected = { _, _ -> },
            onOtherCardColorSelected = { _, _ -> },
            onActiveButtonColorSelected = { _, _ -> },
            onInactiveButtonColorSelected = { _, _ -> },
            onCustomColorSelected = { _, _ -> },
            onCardTextStyleChanged = { _, _, _ -> },
            onResetDisplaySettings = {},
        )
    }
}
