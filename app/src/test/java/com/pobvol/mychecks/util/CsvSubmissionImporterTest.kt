/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import com.pobvol.mychecks.data.local.ChecklistAnswerEntity
import com.pobvol.mychecks.data.local.ChecklistEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.data.local.ChecklistSubmissionEntity
import com.pobvol.mychecks.data.repository.ChecklistAnswerRepository
import com.pobvol.mychecks.data.repository.ChecklistQuestionRepository
import com.pobvol.mychecks.data.repository.ChecklistSubmissionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.nio.charset.Charset

class CsvSubmissionImporterTest {

    @Test
    fun parseSemicolonKundenCsv() {
        val csv = """
            header;checklist;Name / Firma;Adresse;Kontakt;Telefon;E-Mail;KDNR
            data;Kunden;A001 Import;Strasse 1, D-12345 Ort;A. Name;0123-456;a@example.com;A001
            data;Kunden;A002 Import;Strasse 2, D-12345 Ort;B. Name;;b@example.com;A002
        """.trimIndent()

        val result = CsvSubmissionImporter.parseCsvContent(csv)

        assertNull(result.error)
        assertEquals(';', result.delimiter)
        assertTrue(result.warnings.isEmpty())
        assertEquals(2, result.rows.size)

        val first = result.rows[0]
        assertEquals("Kunden", first.checklistTitle)
        assertEquals(
            listOf(
                "Name / Firma" to "A001 Import",
                "Adresse" to "Strasse 1, D-12345 Ort",
                "Kontakt" to "A. Name",
                "Telefon" to "0123-456",
                "E-Mail" to "a@example.com",
                "KDNR" to "A001",
            ),
            first.answersByQuestionTitle,
        )

        val second = result.rows[1]
        assertEquals("", second.answersByQuestionTitle.first { it.first == "Telefon" }.second)
    }

    @Test
    fun parseCommaDelimitedWithQuotesAndEscapedQuotes() {
        val csv = """
            header,checklist,"Name / Firma",Adresse
            data,Kunden,"Muster ""GmbH"", Nord","Hauptstr. 1, 12345 Berlin"
        """.trimIndent()

        val result = CsvSubmissionImporter.parseCsvContent(csv)

        assertNull(result.error)
        assertEquals(',', result.delimiter)
        assertEquals(1, result.rows.size)
        assertEquals(
            listOf(
                "Name / Firma" to "Muster \"GmbH\", Nord",
                "Adresse" to "Hauptstr. 1, 12345 Berlin",
            ),
            result.rows[0].answersByQuestionTitle,
        )
    }

    @Test
    fun decodeUtf8WithBomAndWindows1252Fallback() {
        val utf8WithBom = byteArrayOf(0xEF.toByte(), 0xBB.toByte(), 0xBF.toByte()) +
                "header;checklist;Straße\ndata;Kunden;Müller GmbH".toByteArray(Charsets.UTF_8)
        val decodedUtf8 = CsvSubmissionImporter.decodeCsvBytes(utf8WithBom)
        assertTrue(decodedUtf8.startsWith("header;checklist;Straße"))

        val win1252Bytes = "header;checklist;Straße\ndata;Kunden;Müller & Söhne"
            .toByteArray(Charset.forName("windows-1252"))
        val decodedWin1252 = CsvSubmissionImporter.decodeCsvBytes(win1252Bytes)
        assertTrue(decodedWin1252.contains("Straße"))
        assertTrue(decodedWin1252.contains("Müller & Söhne"))
    }

    @Test
    fun missingHeaderReturnsError() {
        val csv = "data;Kunden;A001 Import"
        val result = CsvSubmissionImporter.parseCsvContent(csv)

        assertNotNull(result.error)
        assertTrue(result.rows.isEmpty())
    }

    @Test
    fun missingChecklistColumnReturnsError() {
        val csv = """
            header;Name / Firma;Adresse
            data;A001 Import;Strasse 1
        """.trimIndent()

        val result = CsvSubmissionImporter.parseCsvContent(csv)

        assertNotNull(result.error)
        assertTrue(result.rows.isEmpty())
    }

    @Test
    fun unknownRowMarkersAndBlankChecklistProduceWarnings() {
        val csv = """
            comment;ignored line
            header;checklist;Name / Firma
            data;;Missing Checklist
            data;Kunden;Valid Entry
        """.trimIndent()

        val result = CsvSubmissionImporter.parseCsvContent(csv)

        assertNull(result.error)
        assertEquals(2, result.warnings.size)
        assertEquals(1, result.rows.size)
        assertEquals("Valid Entry", result.rows[0].answersByQuestionTitle.single().second)
    }

    @Test
    fun parseKeyColumnSeparatelyFromQuestionAnswers() {
        val csv = """
            header;checklist;Name / Firma;key;KDNR;**key**
            data;Kunden;A001 Import;Normaler Wert;A001;KDNR
            data;Kunden;A002 Import;Anderer Wert;A002;
        """.trimIndent()

        val result = CsvSubmissionImporter.parseCsvContent(csv)

        assertNull(result.error)
        assertEquals(2, result.rows.size)
        assertEquals("KDNR", result.rows[0].keyQuestionTitle)
        assertFalse(result.rows[0].answersByQuestionTitle.any {
            it.first.equals(
                "**key**",
                ignoreCase = true
            )
        })
        assertEquals(
            "Normaler Wert",
            result.rows[0].answersByQuestionTitle.first { it.first == "key" }.second
        )
        assertEquals(
            "A001",
            result.rows[0].answersByQuestionTitle.first { it.first == "KDNR" }.second
        )
        assertNull(result.rows[1].keyQuestionTitle)
    }

    @Test
    fun importWithKeyOverwritesMatchingSubmissionAndCreatesNewOnes() = runTest {
        val checklist = ChecklistEntity(
            id = "cl-kunden",
            title = "Kunden",
            language = "de",
            icon = null,
        )
        val qName = ChecklistQuestionEntity(
            id = "q-name",
            checklistid = checklist.id,
            title = "Name / Firma",
            description = null,
            type = "text",
            options = null,
            required = true,
        )
        val qPhone = ChecklistQuestionEntity(
            id = "q-phone",
            checklistid = checklist.id,
            title = "Telefon",
            description = null,
            type = "text",
            options = null,
            required = false,
        )
        val qKdnr = ChecklistQuestionEntity(
            id = "q-kdnr",
            checklistid = checklist.id,
            title = "KDNR",
            description = null,
            type = "text",
            options = null,
            required = true,
        )

        val storedSubmissions = LinkedHashMap<String, ChecklistSubmissionEntity>()
        val storedAnswers = LinkedHashMap<String, ChecklistAnswerEntity>()

        // Pre-existing submission for KDNR = A001
        val existingSub = ChecklistSubmissionEntity(
            id = "sub-existing-a001",
            checklistid = checklist.id,
            status = "COMPLETED",
            inspector = "Old Inspector",
            notes = null,
            date = "2026-01-01",
            timestamp = 1000L,
        )
        storedSubmissions[existingSub.id] = existingSub
        listOf(
            ChecklistAnswerEntity(
                id = "ans-1",
                submissionid = existingSub.id,
                questionid = qName.id,
                value = "Alt GmbH"
            ),
            ChecklistAnswerEntity(
                id = "ans-2",
                submissionid = existingSub.id,
                questionid = qPhone.id,
                value = "0111-222"
            ),
            ChecklistAnswerEntity(
                id = "ans-3",
                submissionid = existingSub.id,
                questionid = qKdnr.id,
                value = "A001"
            ),
        ).forEach { storedAnswers[it.id] = it }

        val questionRepo = object : ChecklistQuestionRepository {
            override fun getAllChecklistQuestions(): Flow<List<ChecklistQuestionEntity>> =
                flowOf(listOf(qName, qPhone, qKdnr))

            override suspend fun getChecklistQuestionById(id: String) = null
            override fun getChecklistQuestionsByChecklistId(checklistid: String) =
                flowOf(listOf(qName, qPhone, qKdnr))

            override suspend fun getQuestionsListByChecklistId(checklistid: String) =
                listOf(qName, qPhone, qKdnr)

            override suspend fun insertChecklistQuestion(question: ChecklistQuestionEntity) = 0L
            override suspend fun insertChecklistQuestions(questions: List<ChecklistQuestionEntity>) =
                Unit

            override suspend fun updateChecklistQuestion(question: ChecklistQuestionEntity) = Unit
            override suspend fun updateChecklistQuestions(questions: List<ChecklistQuestionEntity>) =
                Unit

            override suspend fun deleteChecklistQuestion(question: ChecklistQuestionEntity) = Unit
        }
        val submissionRepo = object : ChecklistSubmissionRepository {
            override fun getAllChecklistSubmissions() = flowOf(storedSubmissions.values.toList())
            override suspend fun getChecklistSubmissionById(id: String) = storedSubmissions[id]
            override suspend fun getChecklistSubmissionsByChecklistId(checklistid: String) = null
            override suspend fun insertChecklistSubmission(submission: ChecklistSubmissionEntity): Long {
                storedSubmissions[submission.id] = submission
                return 1L
            }

            override suspend fun updateChecklistSubmission(submission: ChecklistSubmissionEntity) {
                storedSubmissions[submission.id] = submission
            }

            override suspend fun deleteChecklistSubmission(submission: ChecklistSubmissionEntity) {
                storedSubmissions.remove(submission.id)
            }
        }
        val answerRepo = object : ChecklistAnswerRepository {
            override fun getAllChecklistAnswers() = flowOf(storedAnswers.values.toList())
            override suspend fun getChecklistAnswerById(id: String) = storedAnswers[id]
            override suspend fun getChecklistAnswerByQuestionId(questionid: String) = null
            override suspend fun getChecklistAnswersBySubmissionId(submissionid: String) = null
            override suspend fun getChecklistAnswersListBySubmissionId(submissionid: String) =
                storedAnswers.values.filter { it.submissionid == submissionid }

            override suspend fun insertChecklistAnswer(answer: ChecklistAnswerEntity): Long {
                storedAnswers[answer.id] = answer
                return 1L
            }

            override suspend fun updateChecklistAnswer(answer: ChecklistAnswerEntity) {
                storedAnswers[answer.id] = answer
            }

            override suspend fun deleteChecklistAnswer(answer: ChecklistAnswerEntity) {
                storedAnswers.remove(answer.id)
            }
        }

        // Row 1 updates existing A001 (and clears Telefon), Row 2 creates A002, Row 3 updates A002 within same file
        val csv = """
            header;checklist;Name / Firma;Telefon;KDNR;**key**
            data;Kunden;Neu GmbH;;A001;KDNR
            data;Kunden;Zweiter Kunde;0999-111;A002;KDNR
            data;Kunden;Zweiter Kunde Aktualisiert;0999-222;A002;KDNR
        """.trimIndent()
        val parsed = CsvSubmissionImporter.parseCsvContent(csv)
        assertNull(parsed.error)

        val submissionsById = storedSubmissions.toMutableMap()
        val answersBySubId = storedAnswers.values
            .groupBy { it.submissionid }
            .mapValues { it.value.toMutableList() }
            .toMutableMap()

        val stats = CsvSubmissionImporter.importParsedRows(
            fileName = "Kunden.csv",
            rows = parsed.rows,
            allChecklists = listOf(checklist),
            questionsCache = mutableMapOf(),
            submissionsById = submissionsById,
            answersBySubmissionId = answersBySubId,
            preferredLanguage = "de",
            inspector = "Volker",
            location = null,
            todayIso = "2026-12-27",
            questionRepository = questionRepo,
            submissionRepository = submissionRepo,
            answerRepository = answerRepo,
        )

        assertEquals(1, stats.submissionsCreated)
        assertEquals(2, stats.submissionsUpdated)
        assertEquals(2, storedSubmissions.size)

        // Verify A001 kept its original submission ID, updated Name, and removed cleared Telefon
        val updatedA001Answers = storedAnswers.values.filter { it.submissionid == existingSub.id }
        assertEquals("Neu GmbH", updatedA001Answers.first { it.questionid == qName.id }.value)
        assertEquals("A001", updatedA001Answers.first { it.questionid == qKdnr.id }.value)
        assertFalse(updatedA001Answers.any { it.questionid == qPhone.id })

        // Verify A002 exists once with the latest values from Row 3
        val subA002 = storedSubmissions.values.first { it.id != existingSub.id }
        val answersA002 = storedAnswers.values.filter { it.submissionid == subA002.id }
        assertEquals(
            "Zweiter Kunde Aktualisiert",
            answersA002.first { it.questionid == qName.id }.value
        )
        assertEquals("0999-222", answersA002.first { it.questionid == qPhone.id }.value)
    }

    @Test
    fun parseAndImportHeaderControlColumnsOverridesDefaultsAndWarnsOnInvalidValues() = runTest {
        val checklist = ChecklistEntity(
            id = "cl-uvv",
            title = "UVV Leitern",
            language = "de",
            description = "",
            category = "UVV",
            icon = null,
        )
        val qSnr = ChecklistQuestionEntity(
            id = "q-snr",
            checklistid = checklist.id,
            sortno = 1,
            title = "SNR",
            description = null,
            type = "text",
            options = null,
            required = true,
        )
        val qNote = ChecklistQuestionEntity(
            id = "q-note",
            checklistid = checklist.id,
            sortno = 2,
            title = "Notizen",
            description = null,
            type = "text",
            options = null,
            required = false,
        )

        val storedSubmissions = LinkedHashMap<String, ChecklistSubmissionEntity>()
        val storedAnswers = LinkedHashMap<String, ChecklistAnswerEntity>()

        val questionRepo = object : ChecklistQuestionRepository {
            override fun getAllChecklistQuestions() = flowOf(listOf(qSnr, qNote))
            override fun getChecklistQuestionsByChecklistId(checklistid: String) =
                flowOf(listOf(qSnr, qNote))
            override suspend fun getQuestionsListByChecklistId(checklistid: String) = listOf(qSnr, qNote)
            override suspend fun getChecklistQuestionById(id: String) = null
            override suspend fun insertChecklistQuestion(question: ChecklistQuestionEntity) = 1L
            override suspend fun updateChecklistQuestion(question: ChecklistQuestionEntity) {}
            override suspend fun deleteChecklistQuestion(question: ChecklistQuestionEntity) {}
            override suspend fun insertChecklistQuestions(questions: List<ChecklistQuestionEntity>) =
                Unit

            override suspend fun updateChecklistQuestions(questions: List<ChecklistQuestionEntity>) =
                Unit
        }
        val submissionRepo = object : ChecklistSubmissionRepository {
            override fun getAllChecklistSubmissions() = flowOf(storedSubmissions.values.toList())
            override suspend fun getChecklistSubmissionsByChecklistId(checklistid: String) = null
            override suspend fun getChecklistSubmissionById(id: String) = storedSubmissions[id]
            override suspend fun insertChecklistSubmission(submission: ChecklistSubmissionEntity): Long {
                storedSubmissions[submission.id] = submission
                return 1L
            }

            override suspend fun updateChecklistSubmission(submission: ChecklistSubmissionEntity) {
                storedSubmissions[submission.id] = submission
            }

            override suspend fun deleteChecklistSubmission(submission: ChecklistSubmissionEntity) {
                storedSubmissions.remove(submission.id)
            }
        }
        val answerRepo = object : ChecklistAnswerRepository {
            override fun getAllChecklistAnswers() = flowOf(storedAnswers.values.toList())
            override suspend fun getChecklistAnswerById(id: String) = storedAnswers[id]
            override suspend fun getChecklistAnswerByQuestionId(questionid: String) = null
            override suspend fun getChecklistAnswersBySubmissionId(submissionid: String) = null
            override suspend fun getChecklistAnswersListBySubmissionId(submissionid: String) =
                storedAnswers.values.filter { it.submissionid == submissionid }

            override suspend fun insertChecklistAnswer(answer: ChecklistAnswerEntity): Long {
                storedAnswers[answer.id] = answer
                return 1L
            }

            override suspend fun updateChecklistAnswer(answer: ChecklistAnswerEntity) {
                storedAnswers[answer.id] = answer
            }

            override suspend fun deleteChecklistAnswer(answer: ChecklistAnswerEntity) {
                storedAnswers.remove(answer.id)
            }
        }

        val csv = """
            header;checklist;**inspector**;**location**;**date**;**notes**;**status**;SNR;Notizen
            data;UVV Leitern;Max Mustermann;Halle 3;15.06.2026;Jahresprüfung;in Bearbeitung;L-100;Frage-Notiz
            data;UVV Leitern;;;ungültig;;UNBEKANNT;L-200;
        """.trimIndent()

        val parsed = CsvSubmissionImporter.parseCsvContent(csv)
        assertNull(parsed.error)
        assertEquals(2, parsed.rows.size)
        // Control columns must not leak into question answers
        assertEquals(listOf("SNR" to "L-100", "Notizen" to "Frage-Notiz"), parsed.rows[0].answersByQuestionTitle)
        assertEquals("Max Mustermann", parsed.rows[0].inspector)
        assertEquals("Halle 3", parsed.rows[0].location)
        assertEquals("15.06.2026", parsed.rows[0].date)
        assertEquals("Jahresprüfung", parsed.rows[0].notes)
        assertEquals("in Bearbeitung", parsed.rows[0].status)

        val warnings = mutableListOf<String>()
        val stats = CsvSubmissionImporter.importParsedRows(
            fileName = "uvv.csv",
            rows = parsed.rows,
            allChecklists = listOf(checklist),
            questionsCache = mutableMapOf(),
            submissionsById = mutableMapOf(),
            answersBySubmissionId = mutableMapOf(),
            preferredLanguage = "de",
            inspector = "Default Prüfer",
            location = "Essen",
            todayIso = "2026-12-27",
            questionRepository = questionRepo,
            submissionRepository = submissionRepo,
            answerRepository = answerRepo,
            onWarn = { warnings.add(it) },
        )

        assertEquals(2, stats.submissionsCreated)
        assertEquals(2, warnings.size) // invalid date + invalid status on row 2

        val subs = storedSubmissions.values.toList()
        // Row 1 uses explicit header overrides (and does not collide with question "Notizen")
        assertEquals("Max Mustermann", subs[0].inspector)
        assertEquals("Halle 3", subs[0].location)
        assertEquals("2026-06-15", subs[0].date)
        assertEquals("Jahresprüfung", subs[0].notes)
        assertEquals("IN_PROGRESS", subs[0].status)
        val row1Answers = storedAnswers.values.filter { it.submissionid == subs[0].id }
        assertEquals("Frage-Notiz", row1Answers.first { it.questionid == qNote.id }.value)

        // Row 2 falls back cleanly to defaults when cells are blank or invalid
        assertEquals("Default Prüfer", subs[1].inspector)
        assertEquals("Essen", subs[1].location)
        assertEquals("2026-12-27", subs[1].date)
        assertNull(subs[1].notes)
        assertEquals("COMPLETED", subs[1].status)
    }
}
