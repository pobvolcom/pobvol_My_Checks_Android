/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.pobvol.mychecks.data.repository.CardTextStyleSettings
import com.pobvol.mychecks.data.repository.CardType
import com.pobvol.mychecks.data.repository.DisplayStyleMode
import com.pobvol.mychecks.data.repository.ThemeMode
import com.pobvol.mychecks.data.repository.UserSettings
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CardTypographySettingsTest {

    @Test
    fun lightModeDefaultsHaveHighContrastBlackTextAndTitles() {
        val settings = UserSettings(themeMode = ThemeMode.LIGHT)
        val appearance = resolveAppAppearance(settings, darkTheme = false)

        CardType.entries.forEach { cardType ->
            val style = appearance.cardStyle(cardType)
            assertEquals(Color.Black, style.textColor)
            assertEquals(Color.Black, style.titleColor)
            assertEquals(FontWeight.Bold, style.titleFontWeight)
            assertEquals(FontWeight.Normal, style.textFontWeight)
            assertFalse(style.hasCustomTitleColor)
            assertFalse(style.hasCustomTextColor)
        }
    }

    @Test
    fun lightModeResolvesDistinctTypographyPerCardType() {
        val checklistStyle = CardTextStyleSettings(
            titleColor = 0xFF0D47A1L,
            textColor = 0xFF000000L,
            titleSizeScale = 1.30f,
            textSizeScale = 1.15f,
            titlesBold = true,
            textsBold = true,
        )
        val logStyle = CardTextStyleSettings(
            titleColor = 0xFF1B5E20L,
            textColor = 0xFF263238L,
            titleSizeScale = 1.00f,
            textSizeScale = 0.85f,
            titlesBold = false,
            textsBold = false,
        )
        val otherStyle = CardTextStyleSettings(
            titleColor = 0xFF4A148CL,
            textColor = 0xFF1E1E1EL,
            titleSizeScale = 1.15f,
            textSizeScale = 1.30f,
            titlesBold = true,
            textsBold = true,
        )

        val settings = UserSettings(themeMode = ThemeMode.LIGHT)
            .withCardTextStyle(DisplayStyleMode.LIGHT, CardType.CHECKLIST, checklistStyle)
            .withCardTextStyle(DisplayStyleMode.LIGHT, CardType.LOG, logStyle)
            .withCardTextStyle(DisplayStyleMode.LIGHT, CardType.OTHER, otherStyle)

        val appearance = resolveAppAppearance(settings, darkTheme = false)

        assertEquals(Color(0xFF0D47A1L), appearance.checklistCardStyle.titleColor)
        assertEquals(Color(0xFF000000L), appearance.checklistCardStyle.textColor)
        assertEquals(1.30f, appearance.checklistCardStyle.titleSizeScale, 0.001f)
        assertEquals(1.15f, appearance.checklistCardStyle.textSizeScale, 0.001f)
        assertEquals(FontWeight.Bold, appearance.checklistCardStyle.titleFontWeight)
        assertEquals(FontWeight.Bold, appearance.checklistCardStyle.textFontWeight)
        assertEquals(
            Typography.titleMedium.fontSize * 1.30f,
            appearance.checklistCardStyle.typography.titleMedium.fontSize,
        )
        assertEquals(
            Typography.bodyMedium.fontSize * 1.15f,
            appearance.checklistCardStyle.typography.bodyMedium.fontSize,
        )

        assertEquals(Color(0xFF1B5E20L), appearance.logCardStyle.titleColor)
        assertEquals(Color(0xFF263238L), appearance.logCardStyle.textColor)
        assertEquals(1.00f, appearance.logCardStyle.titleSizeScale, 0.001f)
        assertEquals(0.85f, appearance.logCardStyle.textSizeScale, 0.001f)
        assertEquals(FontWeight.Normal, appearance.logCardStyle.titleFontWeight)
        assertEquals(FontWeight.Normal, appearance.logCardStyle.textFontWeight)

        assertEquals(Color(0xFF4A148CL), appearance.otherCardStyle.titleColor)
        assertEquals(Color(0xFF1E1E1EL), appearance.otherCardStyle.textColor)
        assertEquals(1.15f, appearance.otherCardStyle.titleSizeScale, 0.001f)
        assertEquals(1.30f, appearance.otherCardStyle.textSizeScale, 0.001f)
        assertEquals(FontWeight.Bold, appearance.otherCardStyle.titleFontWeight)
        assertEquals(FontWeight.Bold, appearance.otherCardStyle.textFontWeight)
    }

    @Test
    fun displayModesAreIndependentAndSystemDelegatesByDarkFlag() {
        val lightChecklist = CardTextStyleSettings(
            titleColor = 0xFF000000L,
            textColor = 0xFF1A237EL,
            titleSizeScale = 1.30f,
            textSizeScale = 1.15f,
            titlesBold = true,
            textsBold = true,
        )
        val darkChecklist = CardTextStyleSettings(
            titleColor = 0xFFFFF59DL,
            textColor = 0xFFFFFFFFL,
            titleSizeScale = 1.00f,
            textSizeScale = 0.85f,
            titlesBold = false,
            textsBold = false,
        )
        val customChecklist = CardTextStyleSettings(
            titleColor = 0xFFD4AF37L,
            textColor = 0xFFE3F2FDL,
            titleSizeScale = 1.15f,
            textSizeScale = 1.00f,
            titlesBold = true,
            textsBold = false,
        )

        val base = UserSettings(themeMode = ThemeMode.SYSTEM)
            .withCardTextStyle(DisplayStyleMode.LIGHT, CardType.CHECKLIST, lightChecklist)
            .withCardTextStyle(DisplayStyleMode.DARK, CardType.CHECKLIST, darkChecklist)
            .withCardTextStyle(DisplayStyleMode.CUSTOM, CardType.CHECKLIST, customChecklist)

        val systemLight = resolveAppAppearance(base, darkTheme = false)
        assertEquals(Color(0xFF000000L), systemLight.checklistCardStyle.titleColor)
        assertEquals(Color(0xFF1A237EL), systemLight.checklistCardStyle.textColor)
        assertTrue(systemLight.checklistCardStyle.textsBold)

        val systemDark = resolveAppAppearance(base, darkTheme = true)
        assertEquals(Color(0xFFFFF59DL), systemDark.checklistCardStyle.titleColor)
        assertEquals(Color(0xFFFFFFFFL), systemDark.checklistCardStyle.textColor)
        assertFalse(systemDark.checklistCardStyle.titlesBold)

        val custom =
            resolveAppAppearance(base.copy(themeMode = ThemeMode.CUSTOM), darkTheme = false)
        assertEquals(Color(0xFFD4AF37L), custom.checklistCardStyle.titleColor)
        assertEquals(Color(0xFFE3F2FDL), custom.checklistCardStyle.textColor)
        assertEquals(1.15f, custom.checklistCardStyle.titleSizeScale, 0.001f)
    }

    @Test
    fun customModeFallsBackToLegacyColorFieldsWhenPerCardColorsAreZero() {
        val settings = UserSettings(
            themeMode = ThemeMode.CUSTOM,
            customTitleColor = 0xFFD4AF37L,
            customChecklistCardTextColor = 0xFFE3F2FDL,
            customTextColor = 0xFFF4F6F8L,
        )

        val appearance = resolveAppAppearance(settings, darkTheme = false)

        assertEquals(Color(0xFFD4AF37L), appearance.checklistCardStyle.titleColor)
        assertEquals(Color(0xFFE3F2FDL), appearance.checklistCardStyle.textColor)
        assertEquals(Color(0xFFD4AF37L), appearance.logCardStyle.titleColor)
        assertEquals(Color(0xFFF4F6F8L), appearance.logCardStyle.textColor)
    }
}
