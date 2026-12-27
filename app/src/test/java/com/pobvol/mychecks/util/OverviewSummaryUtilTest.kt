/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import com.pobvol.mychecks.data.local.ChecklistAnswerEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.data.local.ChecklistSubmissionEntity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class OverviewSummaryUtilTest {

    private fun submission(
        id: String,
        checklistId: String = "customers",
        date: String,
        timestamp: Long = 1000L,
    ) = ChecklistSubmissionEntity(
        id = id,
        checklistid = checklistId,
        status = "COMPLETED",
        inspector = "Volker",
        notes = null,
        date = date,
        timestamp = timestamp,
    )

    private fun question(
        id: String,
        checklistId: String = "customers",
        title: String,
        type: String = "text",
        options: String? = null,
        sortno: Int = 1,
        displayInOverview: String = "VALUE",
        sortInOverview: String = "NONE",
    ) = ChecklistQuestionEntity(
        id = id,
        checklistid = checklistId,
        sortno = sortno,
        title = title,
        description = null,
        type = type,
        options = options,
        displayInOverview = displayInOverview,
        sortInOverview = sortInOverview,
    )

    private fun answer(subId: String, qId: String, value: String) =
        ChecklistAnswerEntity(
            id = "$subId-$qId",
            submissionid = subId,
            questionid = qId,
            value = value,
        )

    @Test
    fun buildsExactOverviewStringAndDefaultsToDateDesc() {
        val qName = question("q1", title = "Firma", sortno = 1, displayInOverview = "VALUE")
        val qCity = question("q2", title = "Ort", sortno = 2, displayInOverview = "TITLE_VALUE")
        val qSecret = question("q3", title = "Notiz", sortno = 3, displayInOverview = "NO")
        val qOtherChecklist = question("qOther", checklistId = "other", title = "X", sortno = 1)

        val subs = listOf(
            submission("sOld", date = "01.03.2026", timestamp = 100L),
            submission("sNew", date = "15.04.2026", timestamp = 200L),
            submission("sEmpty", date = "20.04.2026", timestamp = 300L),
            submission("sOther", checklistId = "other", date = "25.04.2026", timestamp = 400L),
        )
        val answers = listOf(
            answer("sOld", "q1", "Alpha GmbH"),
            answer("sOld", "q2", "Berlin"),
            answer("sOld", "q3", "Hidden"),
            answer("sNew", "q1", "Zeta AG"),
            answer("sNew", "q2", "Hamburg"),
            answer("sEmpty", "q3", "Only hidden field"),
            answer("sOther", "qOther", "Other checklist entry"),
        )

        val items = OverviewSummaryUtil.buildSelectableProtocolSummaries(
            sourceChecklistId = "customers",
            allQuestions = listOf(qCity, qName, qSecret, qOtherChecklist),
            allSubmissions = subs,
            allAnswers = answers,
            preferredLang = "de",
        )

        assertEquals(
            listOf(
                "sNew" to "Zeta AG / Ort: Hamburg",
                "sOld" to "Alpha GmbH / Ort: Berlin",
            ),
            items.map { it.submissionId to it.summaryText },
        )
        assertEquals(
            mapOf("firma" to "Alpha GmbH", "ort" to "Berlin", "notiz" to "Hidden"),
            items[1].answersByNormalizedTitle,
        )
    }

    @Test
    fun respectsConfiguredSortQuestionOfSourceChecklist() {
        val qName = question(
            id = "q1",
            title = "Firma",
            sortno = 1,
            displayInOverview = "VALUE",
            sortInOverview = "ASC",
        )
        val qZip = question(
            id = "q2",
            title = "PLZ",
            sortno = 2,
            displayInOverview = "VALUE",
        )

        val subs = listOf(
            submission("s1", date = "20.04.2026", timestamp = 300L),
            submission("s2", date = "01.01.2026", timestamp = 100L),
            submission("s3", date = "10.03.2026", timestamp = 200L),
        )
        val answers = listOf(
            answer("s1", "q1", "Zeta AG"),
            answer("s1", "q2", "20095"),
            answer("s2", "q1", "Alpha GmbH"),
            answer("s2", "q2", "10115"),
            answer("s3", "q1", "Muster KG"),
            answer("s3", "q2", "80331"),
        )

        val items = OverviewSummaryUtil.buildSelectableProtocolSummaries(
            sourceChecklistId = "customers",
            allQuestions = listOf(qName, qZip),
            allSubmissions = subs,
            allAnswers = answers,
            preferredLang = "de",
        )

        assertEquals(
            listOf(
                "s2" to "Alpha GmbH / 10115",
                "s3" to "Muster KG / 80331",
                "s1" to "Zeta AG / 20095",
            ),
            items.map { it.submissionId to it.summaryText },
        )
    }

    @Test
    fun returnsEmptyWhenNoOverviewQuestionsConfigured() {
        val qHidden = question("q1", title = "Firma", displayInOverview = "NO")
        val subs = listOf(submission("s1", date = "10.04.2026"))
        val answers = listOf(answer("s1", "q1", "Alpha GmbH"))

        val items = OverviewSummaryUtil.buildSelectableProtocolSummaries(
            sourceChecklistId = "customers",
            allQuestions = listOf(qHidden),
            allSubmissions = subs,
            allAnswers = answers,
            preferredLang = "de",
        )

        assertTrue(items.isEmpty())
    }

    @Test
    fun autoFillsMatchingSiblingFieldsCaseInsensitivelyIncludingHiddenSourceFields() {
        val srcName = question("sq1", checklistId = "customers", title = "Name / Firma", sortno = 1)
        val srcKdnr = question("sq2", checklistId = "customers", title = "KDNR", sortno = 2, displayInOverview = "NO")
        val srcPhone = question("sq3", checklistId = "customers", title = "Telefon", sortno = 3, displayInOverview = "NO")

        val subs = listOf(
            submission("subA", checklistId = "customers", date = "2026-12-27"),
        )
        val answers = listOf(
            answer("subA", "sq1", "A001 Import"),
            answer("subA", "sq2", "A001"),
            answer("subA", "sq3", "+49 123 456"),
        )
        val protocols = OverviewSummaryUtil.buildSelectableProtocolSummaries(
            sourceChecklistId = "customers",
            allQuestions = listOf(srcName, srcKdnr, srcPhone),
            allSubmissions = subs,
            allAnswers = answers,
            preferredLang = "de",
        )

        val targetCustomer = question(
            id = "tq1",
            checklistId = "inspection",
            title = "Kunde",
            type = OverviewSummaryUtil.OTHER_CHECKLIST_TYPE,
            options = "customers",
        )
        val targetKdnr = question(id = "tq2", checklistId = "inspection", title = " kdnr ")
        val targetPhone = question(id = "tq3", checklistId = "inspection", title = "Telefon")
        val targetNotes = question(id = "tq4", checklistId = "inspection", title = "Prüfergebnis")

        val updates = OverviewSummaryUtil.resolveMatchingSiblingAnswers(
            triggerQuestionId = targetCustomer.id,
            selectedProtocol = protocols.first(),
            allSourceProtocols = protocols,
            targetQuestions = listOf(targetCustomer, targetKdnr, targetPhone, targetNotes),
            currentAnswersByQuestionId = mapOf(targetNotes.id to "Alles OK"),
        )

        assertEquals(
            mapOf(
                targetKdnr.id to "A001",
                targetPhone.id to "+49 123 456",
            ),
            updates,
        )
    }

    @Test
    fun switchingProtocolUpdatesAndClearsStaleAutoFilledValuesWithoutWipingManualText() {
        val protocolA = ProtocolSummaryItem(
            submissionId = "subA",
            summaryText = "Kunde A",
            answersByNormalizedTitle = mapOf("kdnr" to "A001", "notiz" to ""),
        )
        val protocolC = ProtocolSummaryItem(
            submissionId = "subC",
            summaryText = "Kunde C",
            answersByNormalizedTitle = mapOf("kdnr" to "", "notiz" to ""),
        )

        val targetTrigger = question(
            id = "tq1",
            checklistId = "inspection",
            title = "Kunde",
            type = OverviewSummaryUtil.OTHER_CHECKLIST_TYPE,
        )
        val targetKdnr = question(id = "tq2", checklistId = "inspection", title = "KDNR")
        val targetNote = question(id = "tq3", checklistId = "inspection", title = "Notiz")

        val updates = OverviewSummaryUtil.resolveMatchingSiblingAnswers(
            triggerQuestionId = targetTrigger.id,
            selectedProtocol = protocolC,
            allSourceProtocols = listOf(protocolA, protocolC),
            targetQuestions = listOf(targetTrigger, targetKdnr, targetNote),
            currentAnswersByQuestionId = mapOf(
                targetKdnr.id to "A001",
                targetNote.id to "Manuell eingegeben",
            ),
        )

        assertEquals(
            mapOf(targetKdnr.id to ""),
            updates,
        )
    }

    @Test
    fun skipsFormulaAndOtherChecklistAndAdaptsTypedTargets() {
        val protocol = ProtocolSummaryItem(
            submissionId = "subA",
            summaryText = "Kunde A",
            answersByNormalizedTitle = mapOf(
                "aktiv" to "Ja",
                "status" to "ok",
                "kategorie" to "ungültig",
                "tags" to "wartung, prüfung",
                "summe" to "99",
                "referenz" to "Andere",
            ),
        )

        val trigger = question("tq0", checklistId = "inspection", title = "Kunde", type = OverviewSummaryUtil.OTHER_CHECKLIST_TYPE)
        val qCheckbox = question("tq1", checklistId = "inspection", title = "Aktiv", type = "checkbox")
        val qComboValid = question("tq2", checklistId = "inspection", title = "Status", type = "combobox", options = "OK, Mangel")
        val qComboInvalid = question("tq3", checklistId = "inspection", title = "Kategorie", type = "combobox", options = "A, B")
        val qMulti = question("tq4", checklistId = "inspection", title = "Tags", type = "multiselect", options = "Prüfung, Wartung, Service")
        val qFormula = question("tq5", checklistId = "inspection", title = "Summe", type = "formula")
        val qOtherRef = question("tq6", checklistId = "inspection", title = "Referenz", type = OverviewSummaryUtil.OTHER_CHECKLIST_TYPE)

        val updates = OverviewSummaryUtil.resolveMatchingSiblingAnswers(
            triggerQuestionId = trigger.id,
            selectedProtocol = protocol,
            allSourceProtocols = listOf(protocol),
            targetQuestions = listOf(trigger, qCheckbox, qComboValid, qComboInvalid, qMulti, qFormula, qOtherRef),
            currentAnswersByQuestionId = emptyMap(),
        )

        assertEquals(
            mapOf(
                qCheckbox.id to "true",
                qComboValid.id to "OK",
                qMulti.id to "Prüfung, Wartung",
            ),
            updates,
        )
    }

    @Test
    fun buildOverviewSummaryInsertsLineBreakBeforeNewlineQuestionsWithoutLeadingBlankLine() {
        val qCustomer = question(
            id = "q1",
            title = "Kunde",
            sortno = 1,
            displayInOverview = OverviewSummaryUtil.OVERVIEW_NEWLINE_VALUE,
        )
        val qKdnr = question(
            id = "q2",
            title = "KDNR",
            sortno = 2,
            displayInOverview = OverviewSummaryUtil.OVERVIEW_TITLE_VALUE,
        )
        val qLadderNo = question(
            id = "q3",
            title = "Leiter-Nr.",
            sortno = 3,
            displayInOverview = OverviewSummaryUtil.OVERVIEW_NEWLINE_TITLE_VALUE,
        )
        val qLadderType = question(
            id = "q4",
            title = "Typ",
            sortno = 4,
            displayInOverview = OverviewSummaryUtil.OVERVIEW_VALUE,
        )
        val qResult = question(
            id = "q5",
            title = "Ergebnis",
            sortno = 5,
            displayInOverview = OverviewSummaryUtil.OVERVIEW_NEWLINE_VALUE,
        )

        val summary = OverviewSummaryUtil.buildOverviewSummary(
            overviewQuestions = listOf(qCustomer, qKdnr, qLadderNo, qLadderType, qResult),
            answersByQuestionId = mapOf(
                "q1" to answer("s1", "q1", "A001 Import"),
                "q2" to answer("s1", "q2", "A001"),
                "q3" to answer("s1", "q3", "L-42"),
                "q4" to answer("s1", "q4", "Stehleiter"),
                "q5" to answer("s1", "q5", "OK"),
            ),
            preferredLang = "de",
        )

        assertEquals(
            "A001 Import / KDNR: A001\nLeiter-Nr.: L-42 / Stehleiter\nOK",
            summary,
        )
    }
}
