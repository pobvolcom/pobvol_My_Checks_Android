/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.theme

import android.os.Build
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SelectableChipColors
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.isSpecified
import com.pobvol.mychecks.data.repository.CardTextStyleSettings
import com.pobvol.mychecks.data.repository.CardType
import com.pobvol.mychecks.data.repository.DisplayStyleMode
import com.pobvol.mychecks.data.repository.ThemeMode
import com.pobvol.mychecks.data.repository.UserSettings

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80,
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onBackground = Color.White,
    onSurface = Color.White,
    onSurfaceVariant = Color.White,
    onPrimaryContainer = Color.White,
    onSecondaryContainer = Color.White,
    onTertiaryContainer = Color.White,
    onPrimary = Color.Black,
    onSecondary = Color.Black,
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40,
    background = Color(0xFFF8F9FA),
    surface = Color(0xFFFFFFFF),
    onBackground = Color.Black,
    onSurface = Color.Black,
    onSurfaceVariant = Color.Black,
    onPrimary = Color.White,
    onSecondary = Color.White,
)

val DefaultLightChecklistCardColor = Color(0xFFE3F2FDL) // Soft Sky
val DefaultLightLogCardColor = Color(0xFFF4F6F8L)       // Soft Cloud
val DefaultLightOtherCardColor = Color(0xFFFFFFFFL)     // Pure White
val DefaultDarkChecklistCardColor = Color(0xFF312438L)  // Dark Plum
val DefaultDarkLogCardColor = Color(0xFF263238L)        // Dark Slate
val DefaultDarkOtherCardColor = Color(0xFF1E1E1EL)      // Charcoal
val DefaultInputFieldColor = Color(0xFFFFFF99L)         // Classic Yellow Input Field
val DefaultInputFieldTextColor = Color.Black
const val DefaultTextSizeScale = 1.15f                  // Large

fun UserSettings.isCustomThemeDark(): Boolean =
    customOtherCardColor != 0L && Color(customOtherCardColor).luminance() < 0.45f

fun UserSettings.isEffectiveDarkTheme(systemDark: Boolean): Boolean = when (themeMode) {
    ThemeMode.LIGHT -> false
    ThemeMode.DARK -> true
    ThemeMode.SYSTEM -> systemDark
    ThemeMode.CUSTOM -> isCustomThemeDark()
}

fun UserSettings.effectiveDisplayStyleMode(systemDark: Boolean): DisplayStyleMode =
    when (themeMode) {
        ThemeMode.LIGHT -> DisplayStyleMode.LIGHT
        ThemeMode.DARK -> DisplayStyleMode.DARK
        ThemeMode.CUSTOM -> DisplayStyleMode.CUSTOM
        ThemeMode.SYSTEM -> if (systemDark) DisplayStyleMode.DARK else DisplayStyleMode.LIGHT
    }

@Immutable
data class ResolvedCardTextStyle(
    val titleColor: Color = Color.Black,
    val textColor: Color = Color.Black,
    val hasCustomTitleColor: Boolean = false,
    val hasCustomTextColor: Boolean = false,
    val titleSizeScale: Float = DefaultTextSizeScale,
    val textSizeScale: Float = DefaultTextSizeScale,
    val titlesBold: Boolean = true,
    val textsBold: Boolean = false,
    val typography: Typography = Typography,
) {
    val titleFontWeight: FontWeight
        get() = if (titlesBold) FontWeight.Bold else FontWeight.Normal

    val textFontWeight: FontWeight
        get() = if (textsBold) FontWeight.Bold else FontWeight.Normal

    fun resolvedTitleColor(fallback: Color = titleColor): Color = when {
        hasCustomTitleColor -> titleColor
        hasCustomTextColor -> textColor
        else -> fallback
    }
}

@Immutable
data class AppAppearance(
    val isDark: Boolean = false,
    val isCustomTheme: Boolean = false,
    val checklistCardColor: Color = DefaultLightChecklistCardColor,
    val checklistCardContentColor: Color = Color.Black,
    val logCardColor: Color = DefaultLightLogCardColor,
    val logCardContentColor: Color = Color.Black,
    val otherCardColor: Color = DefaultLightOtherCardColor,
    val otherCardContentColor: Color = Color.Black,
    val activeButtonColor: Color = SelectionBlue,
    val activeButtonContentColor: Color = Color.White,
    val inactiveButtonColor: Color = Color.White,
    val inactiveButtonContentColor: Color = Color.Black,
    val inputFieldColor: Color = DefaultInputFieldColor,
    val inputFieldContentColor: Color = DefaultInputFieldTextColor,
    val titleColor: Color = Color.Unspecified,
    val textColor: Color = Color.Unspecified,
    val titleSizeScale: Float = DefaultTextSizeScale,
    val textSizeScale: Float = DefaultTextSizeScale,
    val titlesBold: Boolean = true,
    val textsBold: Boolean = false,
    val checklistCardStyle: ResolvedCardTextStyle = ResolvedCardTextStyle(),
    val logCardStyle: ResolvedCardTextStyle = ResolvedCardTextStyle(),
    val otherCardStyle: ResolvedCardTextStyle = ResolvedCardTextStyle(),
) {
    val titleFontWeight: FontWeight
        get() = otherCardStyle.titleFontWeight

    val textFontWeight: FontWeight
        get() = otherCardStyle.textFontWeight

    fun resolvedTitleColor(fallback: Color): Color =
        otherCardStyle.resolvedTitleColor(fallback)

    fun cardStyle(cardType: CardType): ResolvedCardTextStyle = when (cardType) {
        CardType.CHECKLIST -> checklistCardStyle
        CardType.LOG -> logCardStyle
        CardType.OTHER -> otherCardStyle
    }
}

val LocalAppAppearance = staticCompositionLocalOf { AppAppearance() }

fun Color.contrastingContentColor(): Color =
    if (luminance() >= 0.45f) Color.Black else Color.White

private fun TextStyle.scaled(scale: Float, weight: FontWeight): TextStyle = copy(
    fontSize = if (fontSize.isSpecified) fontSize * scale else fontSize,
    lineHeight = if (lineHeight.isSpecified) lineHeight * scale else lineHeight,
    fontWeight = weight,
)

private fun buildAppTypography(
    base: Typography,
    titleScale: Float,
    textScale: Float,
    titlesBold: Boolean,
    textsBold: Boolean,
): Typography {
    val safeTitleScale = titleScale.coerceIn(0.80f, 1.40f)
    val safeTextScale = textScale.coerceIn(0.80f, 1.40f)
    val titleWeight = if (titlesBold) FontWeight.Bold else FontWeight.Normal
    val textWeight = if (textsBold) FontWeight.Bold else FontWeight.Normal
    return Typography(
        displayLarge = base.displayLarge.scaled(safeTitleScale, titleWeight),
        displayMedium = base.displayMedium.scaled(safeTitleScale, titleWeight),
        displaySmall = base.displaySmall.scaled(safeTitleScale, titleWeight),
        headlineLarge = base.headlineLarge.scaled(safeTitleScale, titleWeight),
        headlineMedium = base.headlineMedium.scaled(safeTitleScale, titleWeight),
        headlineSmall = base.headlineSmall.scaled(safeTitleScale, titleWeight),
        titleLarge = base.titleLarge.scaled(safeTitleScale, titleWeight),
        titleMedium = base.titleMedium.scaled(safeTitleScale, titleWeight),
        titleSmall = base.titleSmall.scaled(safeTitleScale, titleWeight),
        bodyLarge = base.bodyLarge.scaled(safeTextScale, textWeight),
        bodyMedium = base.bodyMedium.scaled(safeTextScale, textWeight),
        bodySmall = base.bodySmall.scaled(safeTextScale, textWeight),
        labelLarge = base.labelLarge.scaled(safeTextScale, textWeight),
        labelMedium = base.labelMedium.scaled(safeTextScale, textWeight),
        labelSmall = base.labelSmall.scaled(safeTextScale, textWeight),
    )
}

internal fun resolveCardTextStyle(
    cardBgColor: Color,
    styleSettings: CardTextStyleSettings,
    isCustomTheme: Boolean = false,
    legacyCustomTitleColor: Long = 0L,
    legacyCustomCardTextColor: Long = 0L,
    legacyCustomTextColor: Long = 0L,
): ResolvedCardTextStyle {
    val effectiveTextColorArgb = when {
        styleSettings.textColor != 0L -> styleSettings.textColor
        isCustomTheme && legacyCustomCardTextColor != 0L -> legacyCustomCardTextColor
        isCustomTheme && legacyCustomTextColor != 0L -> legacyCustomTextColor
        else -> 0L
    }
    val effectiveTitleColorArgb = when {
        styleSettings.titleColor != 0L -> styleSettings.titleColor
        isCustomTheme && legacyCustomTitleColor != 0L -> legacyCustomTitleColor
        else -> 0L
    }
    val defaultContentColor = cardBgColor.contrastingContentColor()
    val resolvedTextColor =
        if (effectiveTextColorArgb != 0L) Color(effectiveTextColorArgb) else defaultContentColor
    val resolvedTitleColor =
        if (effectiveTitleColorArgb != 0L) Color(effectiveTitleColorArgb) else resolvedTextColor
    val safeTitleScale = styleSettings.titleSizeScale.coerceIn(0.80f, 1.40f)
    val safeTextScale = styleSettings.textSizeScale.coerceIn(0.80f, 1.40f)
    val typography = buildAppTypography(
        base = Typography,
        titleScale = safeTitleScale,
        textScale = safeTextScale,
        titlesBold = styleSettings.titlesBold,
        textsBold = styleSettings.textsBold,
    )
    return ResolvedCardTextStyle(
        titleColor = resolvedTitleColor,
        textColor = resolvedTextColor,
        hasCustomTitleColor = effectiveTitleColorArgb != 0L,
        hasCustomTextColor = effectiveTextColorArgb != 0L,
        titleSizeScale = safeTitleScale,
        textSizeScale = safeTextScale,
        titlesBold = styleSettings.titlesBold,
        textsBold = styleSettings.textsBold,
        typography = typography,
    )
}

fun resolveAppAppearance(
    userSettings: UserSettings,
    darkTheme: Boolean,
    defaultSurfaceColor: Color = if (darkTheme) DarkColorScheme.surface else LightColorScheme.surface,
    defaultOnSurfaceColor: Color = if (darkTheme) DarkColorScheme.onSurface else LightColorScheme.onSurface,
): AppAppearance {
    val isCustomTheme = userSettings.themeMode == ThemeMode.CUSTOM
    val effectiveDarkTheme = if (isCustomTheme) userSettings.isCustomThemeDark() else darkTheme
    val activeStyleMode = userSettings.effectiveDisplayStyleMode(effectiveDarkTheme)

    val checklistCardArgb = when {
        isCustomTheme -> userSettings.customChecklistCardColor
        effectiveDarkTheme -> userSettings.darkChecklistCardColor
        else -> userSettings.lightChecklistCardColor
    }
    val logCardArgb = when {
        isCustomTheme -> userSettings.customLogCardColor
        effectiveDarkTheme -> userSettings.darkLogCardColor
        else -> userSettings.lightLogCardColor
    }
    val otherCardArgb = when {
        isCustomTheme -> userSettings.customOtherCardColor
        effectiveDarkTheme -> userSettings.darkOtherCardColor
        else -> userSettings.lightOtherCardColor
    }
    val activeButtonArgb = when {
        isCustomTheme -> userSettings.customActiveButtonColor
        effectiveDarkTheme -> userSettings.darkActiveButtonColor
        else -> userSettings.lightActiveButtonColor
    }
    val inactiveButtonArgb = when {
        isCustomTheme -> userSettings.customInactiveButtonColor
        effectiveDarkTheme -> userSettings.darkInactiveButtonColor
        else -> userSettings.lightInactiveButtonColor
    }

    val checklistCardColor = when {
        checklistCardArgb != 0L -> Color(checklistCardArgb)
        effectiveDarkTheme -> DefaultDarkChecklistCardColor
        else -> DefaultLightChecklistCardColor
    }
    val logCardColor = when {
        logCardArgb != 0L -> Color(logCardArgb)
        effectiveDarkTheme -> DefaultDarkLogCardColor
        else -> DefaultLightLogCardColor
    }
    val otherCardColor = when {
        otherCardArgb != 0L -> Color(otherCardArgb)
        effectiveDarkTheme -> DefaultDarkOtherCardColor
        else -> DefaultLightOtherCardColor
    }

    val checklistCardStyle = resolveCardTextStyle(
        cardBgColor = checklistCardColor,
        styleSettings = userSettings.cardTextStyle(activeStyleMode, CardType.CHECKLIST),
        isCustomTheme = isCustomTheme,
        legacyCustomTitleColor = userSettings.customTitleColor,
        legacyCustomCardTextColor = userSettings.customChecklistCardTextColor,
        legacyCustomTextColor = userSettings.customTextColor,
    )
    val logCardStyle = resolveCardTextStyle(
        cardBgColor = logCardColor,
        styleSettings = userSettings.cardTextStyle(activeStyleMode, CardType.LOG),
        isCustomTheme = isCustomTheme,
        legacyCustomTitleColor = userSettings.customTitleColor,
        legacyCustomCardTextColor = userSettings.customLogCardTextColor,
        legacyCustomTextColor = userSettings.customTextColor,
    )
    val otherCardStyle = resolveCardTextStyle(
        cardBgColor = otherCardColor,
        styleSettings = userSettings.cardTextStyle(activeStyleMode, CardType.OTHER),
        isCustomTheme = isCustomTheme,
        legacyCustomTitleColor = userSettings.customTitleColor,
        legacyCustomCardTextColor = userSettings.customOtherCardTextColor,
        legacyCustomTextColor = userSettings.customTextColor,
    )

    val activeButtonColor = if (activeButtonArgb != 0L) {
        Color(activeButtonArgb)
    } else {
        SelectionBlue
    }
    val activeButtonContentColor = when {
        isCustomTheme && userSettings.customActiveButtonTextColor != 0L ->
            Color(userSettings.customActiveButtonTextColor)

        else -> activeButtonColor.contrastingContentColor()
    }

    val inactiveButtonColor = if (inactiveButtonArgb != 0L) {
        Color(inactiveButtonArgb)
    } else {
        defaultSurfaceColor
    }
    val inactiveButtonContentColor = when {
        isCustomTheme && userSettings.customInactiveButtonTextColor != 0L ->
            Color(userSettings.customInactiveButtonTextColor)

        inactiveButtonArgb != 0L -> inactiveButtonColor.contrastingContentColor()
        else -> defaultOnSurfaceColor
    }

    val inputFieldColor = if (isCustomTheme && userSettings.customInputFieldColor != 0L) {
        Color(userSettings.customInputFieldColor)
    } else {
        DefaultInputFieldColor
    }
    val inputFieldContentColor = when {
        isCustomTheme && userSettings.customInputFieldTextColor != 0L ->
            Color(userSettings.customInputFieldTextColor)

        isCustomTheme && userSettings.customInputFieldColor != 0L ->
            inputFieldColor.contrastingContentColor()

        else -> DefaultInputFieldTextColor
    }

    return AppAppearance(
        isDark = effectiveDarkTheme,
        isCustomTheme = isCustomTheme,
        checklistCardColor = checklistCardColor,
        checklistCardContentColor = checklistCardStyle.textColor,
        logCardColor = logCardColor,
        logCardContentColor = logCardStyle.textColor,
        otherCardColor = otherCardColor,
        otherCardContentColor = otherCardStyle.textColor,
        activeButtonColor = activeButtonColor,
        activeButtonContentColor = activeButtonContentColor,
        inactiveButtonColor = inactiveButtonColor,
        inactiveButtonContentColor = inactiveButtonContentColor,
        inputFieldColor = inputFieldColor,
        inputFieldContentColor = inputFieldContentColor,
        titleColor = if (otherCardStyle.hasCustomTitleColor) otherCardStyle.titleColor else Color.Unspecified,
        textColor = if (otherCardStyle.hasCustomTextColor) otherCardStyle.textColor else Color.Unspecified,
        titleSizeScale = otherCardStyle.titleSizeScale,
        textSizeScale = otherCardStyle.textSizeScale,
        titlesBold = otherCardStyle.titlesBold,
        textsBold = otherCardStyle.textsBold,
        checklistCardStyle = checklistCardStyle,
        logCardStyle = logCardStyle,
        otherCardStyle = otherCardStyle,
    )
}

@Composable
fun CardTypographyTheme(
    cardType: CardType,
    content: @Composable () -> Unit,
) {
    val cardStyle = LocalAppAppearance.current.cardStyle(cardType)
    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme,
        typography = cardStyle.typography,
        shapes = MaterialTheme.shapes,
        content = content,
    )
}

@Composable
fun MyChecksTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    userSettings: UserSettings = UserSettings(),
    content: @Composable () -> Unit
) {
    val isCustomTheme = userSettings.themeMode == ThemeMode.CUSTOM
    val effectiveDarkTheme = if (isCustomTheme) userSettings.isCustomThemeDark() else darkTheme

    val baseColorScheme = when {
        !isCustomTheme && dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (effectiveDarkTheme) {
                dynamicDarkColorScheme(context).copy(
                    onBackground = Color.White,
                    onSurface = Color.White,
                    onSurfaceVariant = Color.White,
                    onPrimaryContainer = Color.White,
                    onSecondaryContainer = Color.White,
                    onTertiaryContainer = Color.White,
                )
            } else {
                dynamicLightColorScheme(context).copy(
                    onBackground = Color.Black,
                    onSurface = Color.Black,
                    onSurfaceVariant = Color.Black,
                )
            }
        }

        effectiveDarkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val appearance = resolveAppAppearance(
        userSettings = userSettings,
        darkTheme = effectiveDarkTheme,
        defaultSurfaceColor = baseColorScheme.surface,
        defaultOnSurfaceColor = baseColorScheme.onSurface,
    )

    val colorScheme = baseColorScheme.copy(
        surfaceContainerLow = appearance.otherCardColor,
        onSurface = appearance.otherCardStyle.textColor,
        onSurfaceVariant = appearance.otherCardStyle.textColor,
        onBackground = if (appearance.otherCardStyle.hasCustomTextColor) {
            appearance.otherCardStyle.textColor
        } else {
            baseColorScheme.onBackground
        },
    )

    CompositionLocalProvider(LocalAppAppearance provides appearance) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = appearance.otherCardStyle.typography,
            content = content
        )
    }
}

@Composable
fun Modifier.darkGoldDialogBorder(shape: Shape = RoundedCornerShape(20.dp)): Modifier {
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    return if (isDark) this.border(1.dp, DarkCardBorderGold, shape) else this
}

@Composable
fun darkGoldDialogBorderStroke(): BorderStroke? {
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    return if (isDark) BorderStroke(1.dp, DarkCardBorderGold) else null
}

val AppHeaderChipContentPadding = PaddingValues(horizontal = 10.dp, vertical = 5.dp)

@Composable
fun appFilterChipColors(
    containerColor: Color = Color.Unspecified,
    labelColor: Color = Color.Unspecified,
    iconColor: Color = Color.Unspecified,
): SelectableChipColors {
    val appearance = LocalAppAppearance.current
    return FilterChipDefaults.filterChipColors(
        containerColor = if (containerColor == Color.Unspecified) appearance.inactiveButtonColor else containerColor,
        labelColor = if (labelColor == Color.Unspecified) appearance.inactiveButtonContentColor else labelColor,
        iconColor = if (iconColor == Color.Unspecified) appearance.inactiveButtonContentColor else iconColor,
        selectedContainerColor = appearance.activeButtonColor,
        selectedLabelColor = appearance.activeButtonContentColor,
        selectedLeadingIconColor = appearance.activeButtonContentColor,
        selectedTrailingIconColor = appearance.activeButtonContentColor,
    )
}

@Composable
fun appActiveButtonColors(): ButtonColors {
    val appearance = LocalAppAppearance.current
    return ButtonDefaults.buttonColors(
        containerColor = appearance.activeButtonColor,
        contentColor = appearance.activeButtonContentColor,
    )
}

@Composable
fun appInactiveButtonColors(): ButtonColors {
    val appearance = LocalAppAppearance.current
    return ButtonDefaults.buttonColors(
        containerColor = appearance.inactiveButtonColor,
        contentColor = appearance.inactiveButtonContentColor,
    )
}

@Composable
fun appInactiveButtonBorder(): BorderStroke {
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    return BorderStroke(
        width = 1.dp,
        color = if (isDark) {
            Color.White.copy(alpha = 0.45f)
        } else {
            MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
        },
    )
}

@Composable
fun AppInactiveButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit,
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        shape = RoundedCornerShape(12.dp),
        colors = appInactiveButtonColors(),
        border = appInactiveButtonBorder(),
        content = content,
    )
}

@Composable
fun appDeleteButtonColors(): ButtonColors = ButtonDefaults.buttonColors(
    containerColor = DeleteRed,
    contentColor = Color.White,
)
