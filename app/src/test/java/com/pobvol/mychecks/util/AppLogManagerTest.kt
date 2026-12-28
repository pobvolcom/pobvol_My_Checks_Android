/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AppLogManagerTest {

    @Test
    fun logFileName_isCsvImportLog_andNotPickedUpAsCsv() {
        assertEquals("CSV-Import-Log.log", AppLogManager.LOG_FILE_NAME)
        assertFalse(AppLogManager.LOG_FILE_NAME.endsWith(".csv", ignoreCase = true))
    }

    @Test
    fun trimContent_keepsSmallLogUnchanged() {
        val sample = "2026-12-28 19:00:00 [INFO] CSV-Import gestartet\n"
        assertEquals(sample, AppLogManager.trimContent(sample))
    }

    @Test
    fun trimContent_trimsOversizedLogToLast1500Lines() {
        val lines = (1..2500).map { index ->
            "2026-12-28 19:00:00 [INFO] Zeile $index " + "x".repeat(90)
        }
        val oversized = lines.joinToString("\n", postfix = "\n")
        val trimmed = AppLogManager.trimContent(oversized)
        val trimmedLines = trimmed.split('\n').filter { it.isNotEmpty() }

        assertEquals(1500, trimmedLines.size)
        assertTrue(trimmedLines.first().contains("Zeile 1001 "))
        assertTrue(trimmedLines.last().contains("Zeile 2500 "))
    }
}
