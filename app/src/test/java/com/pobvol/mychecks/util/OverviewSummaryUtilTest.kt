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
        options = null,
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
                ProtocolSummaryItem("sNew", "Zeta AG / Ort: Hamburg"),
                ProtocolSummaryItem("sOld", "Alpha GmbH / Ort: Berlin"),
            ),
            items,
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
                ProtocolSummaryItem("s2", "Alpha GmbH / 10115"),
                ProtocolSummaryItem("s3", "Muster KG / 80331"),
                ProtocolSummaryItem("s1", "Zeta AG / 20095"),
            ),
            items,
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
}
