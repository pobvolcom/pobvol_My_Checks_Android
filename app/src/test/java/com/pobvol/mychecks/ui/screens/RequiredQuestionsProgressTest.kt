/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.screens

import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.ui.AnswerInput
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RequiredQuestionsProgressTest {

    private fun question(
        id: String,
        type: String = "text",
        required: Boolean = true,
    ) = ChecklistQuestionEntity(
        id = id,
        checklistid = "c1",
        title = "Question $id",
        description = null,
        type = type,
        options = null,
        required = required,
    )

    @Test
    fun ignoresHeadersAndOptionalQuestions() {
        val questions = listOf(
            question(id = "h1", type = "header", required = true),
            question(id = "h2", type = "HEADER", required = true),
            question(id = "opt1", type = "text", required = false),
            question(id = "req1", type = "text", required = true),
            question(id = "req2", type = "checkbox", required = true),
            question(id = "req3", type = "number", required = true),
        )
        val answers = mapOf(
            "opt1" to AnswerInput(value = "answered optional"),
            "req1" to AnswerInput(value = "hello"),
            "req2" to AnswerInput(value = "   "),
        )

        val progress = calculateRequiredQuestionsProgress(questions, answers)

        assertEquals(1, progress.answeredCount)
        assertEquals(3, progress.totalCount)
        assertEquals(1f / 3f, progress.fraction, 0.0001f)
        assertEquals(33, progress.percent)
        assertFalse(progress.isComplete)
    }

    @Test
    fun reportsCompleteWhenAllRequiredAnswered() {
        val questions = listOf(
            question(id = "req1", required = true),
            question(id = "req2", required = true),
            question(id = "opt1", required = false),
        )
        val answers = mapOf(
            "req1" to AnswerInput(value = "yes"),
            "req2" to AnswerInput(value = "42"),
        )

        val progress = calculateRequiredQuestionsProgress(questions, answers)

        assertEquals(2, progress.answeredCount)
        assertEquals(2, progress.totalCount)
        assertEquals(1f, progress.fraction, 0.0001f)
        assertEquals(100, progress.percent)
        assertTrue(progress.isComplete)
    }

    @Test
    fun handlesZeroRequiredQuestionsSafely() {
        val questions = listOf(
            question(id = "h1", type = "header", required = true),
            question(id = "opt1", type = "text", required = false),
        )

        val progress = calculateRequiredQuestionsProgress(questions, emptyMap())

        assertEquals(0, progress.answeredCount)
        assertEquals(0, progress.totalCount)
        assertEquals(0f, progress.fraction, 0.0001f)
        assertEquals(0, progress.percent)
        assertFalse(progress.isComplete)
    }
}
