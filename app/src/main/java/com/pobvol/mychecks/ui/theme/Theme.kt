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
const val DefaultTextSizeScale = 1.15f                  // Large

@Immutable
data class AppAppearance(
    val isDark: Boolean = false,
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
    val textSizeScale: Float = DefaultTextSizeScale,
    val titlesBold: Boolean = true,
    val textsBold: Boolean = false,
) {
    val titleFontWeight: FontWeight
        get() = if (titlesBold) FontWeight.Bold else FontWeight.Normal

    val textFontWeight: FontWeight
        get() = if (textsBold) FontWeight.Bold else FontWeight.Normal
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
    scale: Float,
    titlesBold: Boolean,
    textsBold: Boolean,
): Typography {
    val safeScale = scale.coerceIn(0.80f, 1.40f)
    val titleWeight = if (titlesBold) FontWeight.Bold else FontWeight.Normal
    val textWeight = if (textsBold) FontWeight.Bold else FontWeight.Normal
    return Typography(
        displayLarge = base.displayLarge.scaled(safeScale, titleWeight),
        displayMedium = base.displayMedium.scaled(safeScale, titleWeight),
        displaySmall = base.displaySmall.scaled(safeScale, titleWeight),
        headlineLarge = base.headlineLarge.scaled(safeScale, titleWeight),
        headlineMedium = base.headlineMedium.scaled(safeScale, titleWeight),
        headlineSmall = base.headlineSmall.scaled(safeScale, titleWeight),
        titleLarge = base.titleLarge.scaled(safeScale, titleWeight),
        titleMedium = base.titleMedium.scaled(safeScale, titleWeight),
        titleSmall = base.titleSmall.scaled(safeScale, titleWeight),
        bodyLarge = base.bodyLarge.scaled(safeScale, textWeight),
        bodyMedium = base.bodyMedium.scaled(safeScale, textWeight),
        bodySmall = base.bodySmall.scaled(safeScale, textWeight),
        labelLarge = base.labelLarge.scaled(safeScale, textWeight),
        labelMedium = base.labelMedium.scaled(safeScale, textWeight),
        labelSmall = base.labelSmall.scaled(safeScale, textWeight),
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
    val baseColorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) {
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

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val checklistCardArgb =
        if (darkTheme) userSettings.darkChecklistCardColor else userSettings.lightChecklistCardColor
    val logCardArgb =
        if (darkTheme) userSettings.darkLogCardColor else userSettings.lightLogCardColor
    val otherCardArgb =
        if (darkTheme) userSettings.darkOtherCardColor else userSettings.lightOtherCardColor
    val activeButtonArgb =
        if (darkTheme) userSettings.darkActiveButtonColor else userSettings.lightActiveButtonColor
    val inactiveButtonArgb =
        if (darkTheme) userSettings.darkInactiveButtonColor else userSettings.lightInactiveButtonColor

    val checklistCardColor = if (checklistCardArgb != 0L) {
        Color(checklistCardArgb)
    } else if (darkTheme) {
        DefaultDarkChecklistCardColor
    } else {
        DefaultLightChecklistCardColor
    }
    val checklistCardContentColor = checklistCardColor.contrastingContentColor()

    val logCardColor = if (logCardArgb != 0L) {
        Color(logCardArgb)
    } else if (darkTheme) {
        DefaultDarkLogCardColor
    } else {
        DefaultLightLogCardColor
    }
    val logCardContentColor = logCardColor.contrastingContentColor()

    val otherCardColor = if (otherCardArgb != 0L) {
        Color(otherCardArgb)
    } else if (darkTheme) {
        DefaultDarkOtherCardColor
    } else {
        DefaultLightOtherCardColor
    }
    val otherCardContentColor = otherCardColor.contrastingContentColor()

    val activeButtonColor = if (activeButtonArgb != 0L) {
        Color(activeButtonArgb)
    } else {
        SelectionBlue
    }
    val activeButtonContentColor = activeButtonColor.contrastingContentColor()

    val inactiveButtonColor = if (inactiveButtonArgb != 0L) {
        Color(inactiveButtonArgb)
    } else {
        baseColorScheme.surface
    }
    val inactiveButtonContentColor = if (inactiveButtonArgb != 0L) {
        inactiveButtonColor.contrastingContentColor()
    } else {
        baseColorScheme.onSurface
    }

    val appearance = AppAppearance(
        isDark = darkTheme,
        checklistCardColor = checklistCardColor,
        checklistCardContentColor = checklistCardContentColor,
        logCardColor = logCardColor,
        logCardContentColor = logCardContentColor,
        otherCardColor = otherCardColor,
        otherCardContentColor = otherCardContentColor,
        activeButtonColor = activeButtonColor,
        activeButtonContentColor = activeButtonContentColor,
        inactiveButtonColor = inactiveButtonColor,
        inactiveButtonContentColor = inactiveButtonContentColor,
        textSizeScale = userSettings.textSizeScale.coerceIn(0.80f, 1.40f),
        titlesBold = userSettings.titlesBold,
        textsBold = userSettings.textsBold,
    )

    val colorScheme = baseColorScheme.copy(
        surfaceContainerLow = appearance.otherCardColor,
    )

    val typography = buildAppTypography(
        base = Typography,
        scale = appearance.textSizeScale,
        titlesBold = appearance.titlesBold,
        textsBold = appearance.textsBold,
    )

    CompositionLocalProvider(LocalAppAppearance provides appearance) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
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
