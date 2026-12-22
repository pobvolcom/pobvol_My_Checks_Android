/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import com.pobvol.mychecks.data.local.ChecklistAnswerEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.data.local.ChecklistSubmissionEntity

data class ProtocolSummaryItem(
    val submissionId: String,
    val summaryText: String,
)

object OverviewSummaryUtil {

    const val OTHER_CHECKLIST_TYPE = "other_checklist"

    fun isDisplayedInOverview(displayInOverview: String?): Boolean {
        if (displayInOverview.isNullOrBlank()) return false
        return !displayInOverview.equals("NO", ignoreCase = true) &&
                !displayInOverview.equals("false", ignoreCase = true) &&
                !displayInOverview.equals("0", ignoreCase = true)
    }

    fun overviewQuestionsFor(
        questions: List<ChecklistQuestionEntity>,
        activeSortQuestionId: String? = null,
    ): List<ChecklistQuestionEntity> {
        val sorted = questions.sortedWith(compareBy<ChecklistQuestionEntity> { it.sortno }.thenBy { it.id })
        val baseOverview = sorted.filter { isDisplayedInOverview(it.displayInOverview) }
        val sortQ = activeSortQuestionId?.let { id -> sorted.find { it.id == id } }
        return if (sortQ != null && baseOverview.none { it.id == sortQ.id }) {
            listOf(sortQ) + baseOverview
        } else {
            baseOverview
        }
    }

    fun formatAnswerForOverview(
        question: ChecklistQuestionEntity,
        rawValue: String,
        preferredLang: String,
    ): String {
        return when (question.type.lowercase()) {
            "checkbox" -> if (
                rawValue.equals("true", ignoreCase = true) ||
                rawValue.equals("yes", ignoreCase = true) ||
                rawValue.equals("ja", ignoreCase = true)
            ) {
                "✓"
            } else {
                rawValue
            }

            "date" -> DateUtil.formatDateForDisplay(rawValue, preferredLang)

            "date_time", "datetime" -> DateUtil.formatDateTimeForDisplay(rawValue, preferredLang)

            "number" -> DateUtil.formatNumberForPdf(rawValue, preferredLang)

            else -> rawValue
        }
    }

    fun buildOverviewSummary(
        overviewQuestions: List<ChecklistQuestionEntity>,
        answersByQuestionId: Map<String, ChecklistAnswerEntity>,
        preferredLang: String,
        activeSortQuestionId: String? = null,
    ): String {
        val itemStrings = overviewQuestions.mapNotNull { q ->
            val rawValue = answersByQuestionId[q.id]?.value
            if (!rawValue.isNullOrBlank()) {
                val formattedValue = formatAnswerForOverview(q, rawValue, preferredLang)
                val forceTitleForActiveSort =
                    q.id == activeSortQuestionId && !isDisplayedInOverview(q.displayInOverview)
                val includeTitle = forceTitleForActiveSort ||
                        q.displayInOverview.equals("TITLE_VALUE", ignoreCase = true) ||
                        q.displayInOverview.equals("1", ignoreCase = true)
                if (includeTitle) {
                    "${q.title}: $formattedValue"
                } else {
                    formattedValue
                }
            } else {
                null
            }
        }
        return itemStrings.joinToString(" / ")
    }

    fun buildSelectableProtocolSummaries(
        sourceChecklistId: String?,
        allQuestions: List<ChecklistQuestionEntity>,
        allSubmissions: List<ChecklistSubmissionEntity>,
        allAnswers: List<ChecklistAnswerEntity>,
        preferredLang: String,
    ): List<ProtocolSummaryItem> {
        if (sourceChecklistId.isNullOrBlank()) return emptyList()

        val sourceSubmissions = allSubmissions.filter { it.checklistid == sourceChecklistId }
        if (sourceSubmissions.isEmpty()) return emptyList()

        val sourceQuestions = allQuestions.filter { it.checklistid == sourceChecklistId }
        val overviewQuestions = overviewQuestionsFor(sourceQuestions, activeSortQuestionId = null)
        if (overviewQuestions.isEmpty()) return emptyList()

        val sortSpec = SubmissionSortUtil.resolveDefaultSortForChecklist(
            allQuestions = sourceQuestions,
            checklistId = sourceChecklistId,
        )
        val questionsById = sourceQuestions.associateBy { it.id }
        val sortedSubmissions = SubmissionSortUtil.sortSubmissions(
            submissions = sourceSubmissions,
            answers = allAnswers,
            questionsById = questionsById,
            sortSpec = sortSpec,
            preferredLang = preferredLang,
        )

        val sourceSubmissionIds = sourceSubmissions.mapTo(HashSet(sourceSubmissions.size)) { it.id }
        val answersBySubmission = HashMap<String, MutableMap<String, ChecklistAnswerEntity>>(sourceSubmissions.size)
        for (ans in allAnswers) {
            if (ans.submissionid in sourceSubmissionIds) {
                answersBySubmission
                    .getOrPut(ans.submissionid) { HashMap() }[ans.questionid] = ans
            }
        }

        return sortedSubmissions.mapNotNull { submission ->
            val subAnswers = answersBySubmission[submission.id].orEmpty()
            val summary = buildOverviewSummary(
                overviewQuestions = overviewQuestions,
                answersByQuestionId = subAnswers,
                preferredLang = preferredLang,
                activeSortQuestionId = null,
            )
            if (summary.isNotBlank()) {
                ProtocolSummaryItem(
                    submissionId = submission.id,
                    summaryText = summary,
                )
            } else {
                null
            }
        }
    }
}
