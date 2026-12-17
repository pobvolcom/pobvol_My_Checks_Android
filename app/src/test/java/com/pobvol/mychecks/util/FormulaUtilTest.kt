/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class FormulaUtilTest {

    @Test
    fun serializeAndParseRoundTrip() {
        val original = FormulaConfig(
            operation = FormulaOperation.SUB,
            fieldAId = "q-end",
            fieldBId = "q-start",
            unit = "km",
            decimals = 1,
            timeFormat = FormulaTimeFormat.BOTH,
        )
        val json = FormulaUtil.serialize(original)
        val parsed = FormulaUtil.parse(json)
        assertNotNull(parsed)
        assertEquals(original, parsed)
    }

    @Test
    fun evaluateDistanceAndDriveTimeInGerman() {
        val qStartTime = ChecklistQuestionEntity(
            id = "q1",
            checklistid = "c1",
            title = "Abfahrt",
            description = null,
            type = "date_time",
            options = null,
        )
        val qStartKm = ChecklistQuestionEntity(
            id = "q2",
            checklistid = "c1",
            title = "Km Start",
            description = null,
            type = "number",
            options = null,
        )
        val qEndTime = ChecklistQuestionEntity(
            id = "q3",
            checklistid = "c1",
            title = "Ankunft",
            description = null,
            type = "date_time",
            options = null,
        )
        val qEndKm = ChecklistQuestionEntity(
            id = "q4",
            checklistid = "c1",
            title = "Km Ziel",
            description = null,
            type = "number",
            options = null,
        )
        val qDistance = ChecklistQuestionEntity(
            id = "q5",
            checklistid = "c1",
            title = "Strecke",
            description = null,
            type = "formula",
            options = FormulaUtil.serialize(
                FormulaConfig(
                    operation = FormulaOperation.SUB,
                    fieldAId = "q4",
                    fieldBId = "q2",
                    unit = "km",
                    decimals = -1,
                )
            ),
        )
        val qDuration = ChecklistQuestionEntity(
            id = "q6",
            checklistid = "c1",
            title = "Fahrzeit",
            description = null,
            type = "formula",
            options = FormulaUtil.serialize(
                FormulaConfig(
                    operation = FormulaOperation.TIME_DIFF,
                    fieldAId = "q3",
                    fieldBId = "q1",
                    timeFormat = FormulaTimeFormat.BOTH,
                )
            ),
        )
        val qAvgSpeed = ChecklistQuestionEntity(
            id = "q7",
            checklistid = "c1",
            title = "Durchschnittsgeschwindigkeit",
            description = null,
            type = "formula",
            options = FormulaUtil.serialize(
                FormulaConfig(
                    operation = FormulaOperation.DIV,
                    fieldAId = "q5",
                    fieldBId = "q6",
                    unit = "km/h",
                    decimals = 1,
                )
            ),
        )

        val results = FormulaUtil.evaluateAllFormulas(
            questions = listOf(
                qStartTime,
                qStartKm,
                qEndTime,
                qEndKm,
                qDistance,
                qDuration,
                qAvgSpeed
            ),
            answerValues = mapOf(
                "q1" to "2026-12-17-08-15",
                "q2" to "45120",
                "q3" to "2026-12-17-09-30",
                "q4" to "45180",
            ),
            preferredLang = "de",
        )

        assertEquals("60 km", results["q5"])
        assertEquals("1,25 Std (1 Std 15 Min)", results["q6"])
        assertEquals("48,0 km/h", results["q7"])
    }

    @Test
    fun extractNumericValueHandlesUnitsAndTimeFormats() {
        assertEquals(48.5, FormulaUtil.extractNumericValue("48,5 km")!!, 0.0001)
        assertEquals(1234.5, FormulaUtil.extractNumericValue("1.234,50 €")!!, 0.0001)
        assertEquals(1.25, FormulaUtil.extractNumericValue("1,25 Std (1 Std 15 Min)")!!, 0.0001)
        assertEquals(1.25, FormulaUtil.extractNumericValue("1 Std 15 Min")!!, 0.0001)
        assertEquals(-1.5, FormulaUtil.extractNumericValue("-1 h 30 min")!!, 0.0001)
        assertNull(FormulaUtil.extractNumericValue(""))
    }

    @Test
    fun remapQuestionIdsUpdatesReferences() {
        val raw = FormulaUtil.serialize(
            FormulaConfig(
                operation = FormulaOperation.SUB,
                fieldAId = "oldA",
                fieldBId = "oldB",
                unit = "km"
            )
        )
        val remapped = FormulaUtil.remapQuestionIds(raw, mapOf("oldA" to "newA", "oldB" to "newB"))
        val parsed = FormulaUtil.parse(remapped)
        assertEquals("newA", parsed?.fieldAId)
        assertEquals("newB", parsed?.fieldBId)
    }
}
