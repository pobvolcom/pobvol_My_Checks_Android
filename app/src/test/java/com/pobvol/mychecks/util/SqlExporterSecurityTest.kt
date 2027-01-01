/*
 *  Copyright © Volker Pobloth, pobvol Software Services. Developed with Google Android Studio and Gemini
 */

package com.pobvol.mychecks.util

import com.pobvol.mychecks.data.local.ChecklistAnswerEntity
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.data.local.ChecklistSubmissionEntity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.nio.file.Files
import java.util.Date

class SqlExporterSecurityTest {

    @Test
    fun escapeSql_doublesSingleQuotes_andStripsNulBytes() {
        assertEquals("O''Brien", SqlExporter.escapeSql("O'Brien"))
        assertEquals("abc''def", SqlExporter.escapeSql("abc\u0000'def"))
        assertEquals("Prüfung äöüß", SqlExporter.escapeSql("Prüfung äöüß"))
    }

    @Test
    fun sanitizeSqlComment_flattensNewlines_andStripsNulBytes() {
        val raw = "id-123\nSECOND LINE\r\nTHIRD\u0000"
        val sanitized = SqlExporter.sanitizeSqlComment(raw)
        assertFalse(sanitized.contains('\n'))
        assertFalse(sanitized.contains('\r'))
        assertFalse(sanitized.contains('\u0000'))
        assertEquals("id-123 SECOND LINE  THIRD", sanitized)
    }

    @Test
    fun formatSqlReal_handlesNonFiniteDoublesSafely() {
        assertEquals("NULL", SqlExporter.formatSqlReal(null))
        assertEquals("NULL", SqlExporter.formatSqlReal(Double.NaN))
        assertEquals("NULL", SqlExporter.formatSqlReal(Double.POSITIVE_INFINITY))
        assertEquals("NULL", SqlExporter.formatSqlReal(Double.NEGATIVE_INFINITY))
        assertEquals("42.5", SqlExporter.formatSqlReal(42.5))
    }

    @Test
    fun sanitizeFileNameSegment_preservesUuid_andNeutralizesPathTraversal() {
        val uuid = "550e8400-e29b-41d4-a716-446655440000"
        assertEquals(uuid, SqlExporter.sanitizeFileNameSegment(uuid))

        val traversal = SqlExporter.sanitizeFileNameSegment("../../other/dir\\file.sql")
        assertFalse(traversal.contains('/'))
        assertFalse(traversal.contains('\\'))
        assertFalse(traversal.contains(".."))

        assertEquals("unknown", SqlExporter.sanitizeFileNameSegment("...///..."))
        assertEquals("unknown", SqlExporter.sanitizeFileNameSegment(""))
    }

    @Test
    fun buildSqlContent_escapesIdsCommentsValuesAndNonFiniteNumbers() {
        val craftedId = "id'1\n--comment-break"
        val checklist = ChecklistEntity(
            id = "cl'1",
            title = "O'Neill's List",
            language = "de",
            description = "Desc\u0000'end",
            category = "Cat'1",
            icon = "icon'1",
            timestamp = 1000L,
        )
        val question = ChecklistQuestionEntity(
            id = "q'1",
            checklistid = "cl'1",
            sortno = 1,
            pos = "1'a",
            title = "Q'Title",
            description = "Q'Desc",
            type = "number",
            options = null,
            required = true,
            minValue = Double.NaN,
            maxValue = Double.POSITIVE_INFINITY,
            displayInOverview = "NO",
            showInCharts = true,
            sortInOverview = "NONE",
            timestamp = 1001L,
        )
        val submission = ChecklistSubmissionEntity(
            id = craftedId,
            checklistid = "cl'1",
            status = "COMPLETED",
            inspector = "Max'O",
            location = "Hall'1",
            notes = "Note'with'quotes\u0000",
            date = "2027-01-02",
            timestamp = 1002L,
        )
        val answer = ChecklistAnswerEntity(
            id = "a'1",
            submissionid = craftedId,
            questionid = "q'1",
            value = "val'1",
            notes = "ans'note",
            imagePath = "img'1.jpg",
            pictureSize = "medium",
            documentPath = "doc'1.pdf",
            timestamp = 1003L,
        )

        val sql = SqlExporter.buildSqlContent(
            submission = submission,
            checklist = checklist,
            questions = listOf(question),
            submissionAnswers = listOf(answer),
            generatedAt = Date(1_700_000_000_000L),
        ).toString()

        val headerLine = sql.lineSequence().first { it.startsWith("-- Submission ID:") }
        assertFalse("Header comment must stay on a single line", headerLine.contains('\n'))
        assertTrue(headerLine.contains("id'1 --comment-break"))

        assertFalse("Exported SQL must not contain NUL bytes", sql.contains('\u0000'))
        assertTrue(sql.contains("'cl''1'"))
        assertTrue(sql.contains("'q''1'"))
        assertTrue(sql.contains("'a''1'"))
        assertTrue(sql.contains("'id''1\n--comment-break'"))
        assertTrue(sql.contains("'O''Neill''s List'"))
        assertTrue(sql.contains("'Desc''end'"))
        assertTrue(sql.contains("NULL, NULL,"))
        assertFalse(sql.contains("NaN"))
        assertFalse(sql.contains("Infinity"))
    }

    @Test
    fun hasValidSqliteHeader_validatesMagicBytesAndMinimumSize() {
        val tempDir = Files.createTempDirectory("mychecks-sql-test").toFile()
        try {
            val validFile = File(tempDir, "valid.sqlite3")
            val validBytes = ByteArray(128)
            val magic = "SQLite format 3\u0000".toByteArray(Charsets.US_ASCII)
            System.arraycopy(magic, 0, validBytes, 0, magic.size)
            validFile.writeBytes(validBytes)
            assertTrue(SqlExporter.hasValidSqliteHeader(validFile))

            val tooSmall = File(tempDir, "small.sqlite3")
            tooSmall.writeBytes(magic)
            assertFalse(SqlExporter.hasValidSqliteHeader(tooSmall))

            val wrongHeader = File(tempDir, "text.sqlite3")
            wrongHeader.writeText("Not a SQLite file at all".repeat(10))
            assertFalse(SqlExporter.hasValidSqliteHeader(wrongHeader))

            val missing = File(tempDir, "does-not-exist.sqlite3")
            assertFalse(SqlExporter.hasValidSqliteHeader(missing))
        } finally {
            tempDir.deleteRecursively()
        }
    }

    @Test
    fun validateSchemaEntries_acceptsValidTables_andRejectsTriggersViewsOrMissingTables() {
        val validEntries = listOf(
            "table" to "checklists",
            "table" to "checklist_questions",
            "table" to "checklist_submissions",
            "table" to "checklist_answers",
            "table" to "sqlite_sequence",
            "index" to "index_checklist_questions_checklistid",
        )
        assertTrue(SqlExporter.validateSchemaEntries(validEntries).isValid)

        val withTrigger = validEntries + ("trigger" to "unexpected_trigger")
        val triggerResult = SqlExporter.validateSchemaEntries(withTrigger)
        assertFalse(triggerResult.isValid)
        assertTrue(triggerResult.reason?.contains("trigger", ignoreCase = true) == true)

        val withView = validEntries + ("VIEW" to "unexpected_view")
        val viewResult = SqlExporter.validateSchemaEntries(withView)
        assertFalse(viewResult.isValid)
        assertTrue(viewResult.reason?.contains("view", ignoreCase = true) == true)

        val missingCoreTable = listOf(
            "table" to "checklists",
            "table" to "checklist_questions",
        )
        val missingResult = SqlExporter.validateSchemaEntries(missingCoreTable)
        assertFalse(missingResult.isValid)
        assertTrue(missingResult.reason?.contains("checklist_answers") == true)
    }
}
