/*
 *  Copyright © Volker Pobloth, pobvol Software Services. Developed with Google Android Studio and Gemini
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
