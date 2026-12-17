/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import com.pobvol.mychecks.data.local.ChecklistAnswerEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.data.local.ChecklistSubmissionEntity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SubmissionSortUtilTest {

    private fun submission(id: String, date: String, timestamp: Long = 1000L) =
        ChecklistSubmissionEntity(
            id = id,
            checklistid = "c1",
            status = "COMPLETED",
            inspector = "Volker",
            notes = null,
            date = date,
            timestamp = timestamp,
        )

    private fun question(
        id: String,
        type: String,
        sortno: Int = 1,
        sortInOverview: String = "NONE",
    ) = ChecklistQuestionEntity(
        id = id,
        checklistid = "c1",
        sortno = sortno,
        title = "Q-$id",
        description = null,
        type = type,
        options = null,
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
    fun sortBySubmissionDateDescAndAsc() {
        val subs = listOf(
            submission("s1", "01.03.2026", timestamp = 100L),
            submission("s2", "15.04.2026", timestamp = 200L),
            submission("s3", "15.04.2026", timestamp = 500L),
            submission("s4", "20.02.2026", timestamp = 300L),
        )

        val desc = SubmissionSortUtil.sortSubmissions(
            submissions = subs,
            answers = emptyList(),
            questionsById = emptyMap(),
            sortSpec = SubmissionSortSpec(null, SubmissionSortDirection.DESC),
            preferredLang = "de",
        )
        assertEquals(listOf("s3", "s2", "s1", "s4"), desc.map { it.id })

        val asc = SubmissionSortUtil.sortSubmissions(
            submissions = subs,
            answers = emptyList(),
            questionsById = emptyMap(),
            sortSpec = SubmissionSortSpec(null, SubmissionSortDirection.ASC),
            preferredLang = "de",
        )
        assertEquals(listOf("s4", "s1", "s2", "s3"), asc.map { it.id })
    }

    @Test
    fun sortByNumberAndFormulaNumericallyWithEmptyAlwaysLast() {
        val qAmount = question("qAmt", "number")
        val subs = listOf(
            submission("s1", "01.04.2026"),
            submission("s2", "02.04.2026"),
            submission("s3", "03.04.2026"),
            submission("s4", "04.04.2026"),
        )
        val answers = listOf(
            answer("s1", "qAmt", "100"),
            answer("s2", "qAmt", "12,50 €"),
            answer("s3", "qAmt", ""),
            answer("s4", "qAmt", "2,5"),
        )

        val asc = SubmissionSortUtil.sortSubmissions(
            submissions = subs,
            answers = answers,
            questionsById = mapOf(qAmount.id to qAmount),
            sortSpec = SubmissionSortSpec("qAmt", SubmissionSortDirection.ASC),
            preferredLang = "de",
        )
        assertEquals(listOf("s4", "s2", "s1", "s3"), asc.map { it.id })

        val desc = SubmissionSortUtil.sortSubmissions(
            submissions = subs,
            answers = answers,
            questionsById = mapOf(qAmount.id to qAmount),
            sortSpec = SubmissionSortSpec("qAmt", SubmissionSortDirection.DESC),
            preferredLang = "de",
        )
        assertEquals(listOf("s1", "s2", "s4", "s3"), desc.map { it.id })
    }

    @Test
    fun sortByDateTimeChronologically() {
        val qTime = question("qDt", "date_time")
        val subs = listOf(
            submission("s1", "01.04.2026"),
            submission("s2", "02.04.2026"),
            submission("s3", "03.04.2026"),
        )
        val answers = listOf(
            answer("s1", "qDt", "2026-04-10 14:30"),
            answer("s2", "qDt", "2026-04-10 09:05"),
            answer("s3", "qDt", "2026-04-12 08:00"),
        )

        val asc = SubmissionSortUtil.sortSubmissions(
            submissions = subs,
            answers = answers,
            questionsById = mapOf(qTime.id to qTime),
            sortSpec = SubmissionSortSpec("qDt", SubmissionSortDirection.ASC),
            preferredLang = "de",
        )
        assertEquals(listOf("s2", "s1", "s3"), asc.map { it.id })

        val desc = SubmissionSortUtil.sortSubmissions(
            submissions = subs,
            answers = answers,
            questionsById = mapOf(qTime.id to qTime),
            sortSpec = SubmissionSortSpec("qDt", SubmissionSortDirection.DESC),
            preferredLang = "de",
        )
        assertEquals(listOf("s3", "s1", "s2"), desc.map { it.id })
    }

    @Test
    fun sortByTextCaseInsensitiveWithDateTieBreaker() {
        val qCity = question("qCity", "text")
        val subs = listOf(
            submission("s1", "01.04.2026", timestamp = 100L),
            submission("s2", "10.04.2026", timestamp = 200L),
            submission("s3", "05.04.2026", timestamp = 300L),
            submission("s4", "20.04.2026", timestamp = 400L),
        )
        val answers = listOf(
            answer("s1", "qCity", "berlin"),
            answer("s2", "qCity", "Berlin"),
            answer("s3", "qCity", "Aachen"),
            // s4 has no answer -> must stay at bottom
        )

        val asc = SubmissionSortUtil.sortSubmissions(
            submissions = subs,
            answers = answers,
            questionsById = mapOf(qCity.id to qCity),
            sortSpec = SubmissionSortSpec("qCity", SubmissionSortDirection.ASC),
            preferredLang = "de",
        )
        // Aachen first, then Berlin (s2 newer date than s1), then empty s4
        assertEquals(listOf("s3", "s2", "s1", "s4"), asc.map { it.id })
    }

    @Test
    fun resolveDefaultSortIgnoresHeadersAndFallsBackToDateDesc() {
        val headerWithSort = question("qH", "header", sortno = 1, sortInOverview = "ASC")
        val normalNone = question("q1", "text", sortno = 2, sortInOverview = "NONE")
        val configuredDesc = question("q2", "number", sortno = 3, sortInOverview = "DESC")

        val resolved = SubmissionSortUtil.resolveDefaultSortForChecklist(
            allQuestions = listOf(headerWithSort, normalNone, configuredDesc),
            checklistId = "c1",
        )
        assertEquals("q2", resolved.questionId)
        assertEquals(SubmissionSortDirection.DESC, resolved.direction)

        val fallback = SubmissionSortUtil.resolveDefaultSortForChecklist(
            allQuestions = listOf(headerWithSort, normalNone),
            checklistId = "c1",
        )
        assertNull(fallback.questionId)
        assertEquals(SubmissionSortDirection.DESC, fallback.direction)
    }
}
