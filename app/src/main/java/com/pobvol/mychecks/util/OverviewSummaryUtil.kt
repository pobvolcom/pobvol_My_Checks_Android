/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import com.pobvol.mychecks.data.local.ChecklistAnswerEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.data.local.ChecklistSubmissionEntity
import java.util.Locale

data class ProtocolSummaryItem(
    val submissionId: String,
    val summaryText: String,
    val answersByNormalizedTitle: Map<String, String> = emptyMap(),
    val answersByQuestionId: Map<String, String> = emptyMap(),
)

object OverviewSummaryUtil {

    const val OTHER_CHECKLIST_TYPE = "other_checklist"
    const val OVERVIEW_NO = "NO"
    const val OVERVIEW_VALUE = "VALUE"
    const val OVERVIEW_TITLE_VALUE = "TITLE_VALUE"
    const val OVERVIEW_NEWLINE_VALUE = "NEWLINE_VALUE"
    const val OVERVIEW_NEWLINE_TITLE_VALUE = "NEWLINE_TITLE_VALUE"

    fun normalizeQuestionTitle(title: String?): String =
        title?.trim()?.lowercase(Locale.ROOT).orEmpty()

    fun isDisplayedInOverview(displayInOverview: String?): Boolean {
        if (displayInOverview.isNullOrBlank()) return false
        return !displayInOverview.equals(OVERVIEW_NO, ignoreCase = true) &&
                !displayInOverview.equals("false", ignoreCase = true) &&
                !displayInOverview.equals("0", ignoreCase = true)
    }

    fun includesTitleInOverview(displayInOverview: String?): Boolean {
        if (displayInOverview.isNullOrBlank()) return false
        return displayInOverview.equals(OVERVIEW_TITLE_VALUE, ignoreCase = true) ||
                displayInOverview.equals(OVERVIEW_NEWLINE_TITLE_VALUE, ignoreCase = true) ||
                displayInOverview.equals("1", ignoreCase = true)
    }

    fun startsOnNewLineInOverview(displayInOverview: String?): Boolean {
        if (displayInOverview.isNullOrBlank()) return false
        return displayInOverview.equals(OVERVIEW_NEWLINE_VALUE, ignoreCase = true) ||
                displayInOverview.equals(OVERVIEW_NEWLINE_TITLE_VALUE, ignoreCase = true)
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
        val items = overviewQuestions.mapNotNull { q ->
            val rawValue = answersByQuestionId[q.id]?.value
            if (!rawValue.isNullOrBlank()) {
                val formattedValue = formatAnswerForOverview(q, rawValue, preferredLang)
                val forceTitleForActiveSort =
                    q.id == activeSortQuestionId && !isDisplayedInOverview(q.displayInOverview)
                val includeTitle = forceTitleForActiveSort ||
                        includesTitleInOverview(q.displayInOverview)
                val text = if (includeTitle) {
                    "${q.title}: $formattedValue"
                } else {
                    formattedValue
                }
                startsOnNewLineInOverview(q.displayInOverview) to text
            } else {
                null
            }
        }
        if (items.isEmpty()) return ""
        return buildString {
            items.forEachIndexed { index, (startsOnNewLine, text) ->
                if (index > 0) {
                    append(if (startsOnNewLine) "\n" else " / ")
                }
                append(text)
            }
        }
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

        val sourceQuestions = allQuestions
            .filter { it.checklistid == sourceChecklistId }
            .sortedWith(compareBy<ChecklistQuestionEntity> { it.sortno }.thenBy { it.id })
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
                val answersByTitle = LinkedHashMap<String, String>(sourceQuestions.size)
                val answersById = LinkedHashMap<String, String>(sourceQuestions.size)
                for (q in sourceQuestions) {
                    val rawValue = subAnswers[q.id]?.value?.trim().orEmpty()
                    val displayValue = if (rawValue.isNotEmpty()) {
                        formatAnswerForOverview(q, rawValue, preferredLang)
                    } else {
                        ""
                    }
                    answersById[q.id] = displayValue
                    val normalizedTitle = normalizeQuestionTitle(q.title)
                    if (normalizedTitle.isEmpty()) continue
                    if (normalizedTitle !in answersByTitle ||
                        (answersByTitle[normalizedTitle].isNullOrEmpty() && rawValue.isNotEmpty())
                    ) {
                        answersByTitle[normalizedTitle] = rawValue
                    }
                }
                ProtocolSummaryItem(
                    submissionId = submission.id,
                    summaryText = summary,
                    answersByNormalizedTitle = answersByTitle,
                    answersByQuestionId = answersById,
                )
            } else {
                null
            }
        }
    }

    /**
     * Resolves automatic answer updates for sibling questions in the target checklist whose
     * title matches a question title in the selected protocol of a linked source checklist
     * (case-insensitive, trimmed).
     */
    fun resolveMatchingSiblingAnswers(
        triggerQuestionId: String,
        selectedProtocol: ProtocolSummaryItem,
        allSourceProtocols: List<ProtocolSummaryItem>,
        targetQuestions: List<ChecklistQuestionEntity>,
        currentAnswersByQuestionId: Map<String, String>,
        maxTextLength: Int = 500,
    ): Map<String, String> {
        if (selectedProtocol.answersByNormalizedTitle.isEmpty()) return emptyMap()

        val updates = LinkedHashMap<String, String>()
        for (targetQuestion in targetQuestions) {
            if (targetQuestion.id == triggerQuestionId) continue

            val targetType = targetQuestion.type.lowercase(Locale.ROOT)
            if (targetType == "formula" || targetType == OTHER_CHECKLIST_TYPE) continue

            val normalizedTitle = normalizeQuestionTitle(targetQuestion.title)
            if (normalizedTitle.isEmpty()) continue
            if (normalizedTitle !in selectedProtocol.answersByNormalizedTitle) continue

            val rawSourceValue = selectedProtocol.answersByNormalizedTitle[normalizedTitle]
                .orEmpty()
                .trim()

            if (rawSourceValue.isNotEmpty()) {
                val adaptedValue = adaptAnswerValueForTargetQuestion(
                    targetQuestion = targetQuestion,
                    rawSourceValue = rawSourceValue,
                    maxTextLength = maxTextLength,
                )
                if (adaptedValue != null) {
                    updates[targetQuestion.id] = adaptedValue
                }
            } else {
                val currentValue = currentAnswersByQuestionId[targetQuestion.id].orEmpty().trim()
                if (currentValue.isNotEmpty()) {
                    val matchesPreviousSourceValue = allSourceProtocols.any { candidate ->
                        val candidateRaw = candidate.answersByNormalizedTitle[normalizedTitle]
                            .orEmpty()
                            .trim()
                        if (candidateRaw.isEmpty()) {
                            false
                        } else {
                            val adaptedCandidate = adaptAnswerValueForTargetQuestion(
                                targetQuestion = targetQuestion,
                                rawSourceValue = candidateRaw,
                                maxTextLength = maxTextLength,
                            )
                            adaptedCandidate != null &&
                                    adaptedCandidate.equals(currentValue, ignoreCase = true)
                        }
                    }
                    if (matchesPreviousSourceValue) {
                        updates[targetQuestion.id] = ""
                    }
                }
            }
        }
        return updates
    }

    private fun adaptAnswerValueForTargetQuestion(
        targetQuestion: ChecklistQuestionEntity,
        rawSourceValue: String,
        maxTextLength: Int,
    ): String? {
        return when (targetQuestion.type.lowercase(Locale.ROOT)) {
            "checkbox" -> when (rawSourceValue.lowercase(Locale.ROOT)) {
                "true", "yes", "ja", "1", "x", "✓" -> "true"
                "false", "no", "nein", "0" -> "false"
                else -> null
            }

            "combobox" -> {
                val optionsList = targetQuestion.options
                    ?.split(",")
                    ?.map { it.trim() }
                    ?.filter { it.isNotBlank() }
                    .orEmpty()
                if (optionsList.isEmpty()) {
                    rawSourceValue.take(maxTextLength)
                } else {
                    optionsList.firstOrNull { it.equals(rawSourceValue, ignoreCase = true) }
                }
            }

            "multiselect" -> {
                val optionsList = targetQuestion.options
                    ?.split(",")
                    ?.map { it.trim() }
                    ?.filter { it.isNotBlank() }
                    .orEmpty()
                val sourceTokens = rawSourceValue
                    .split(",")
                    .map { it.trim() }
                    .filter { it.isNotBlank() }
                if (optionsList.isEmpty()) {
                    sourceTokens.joinToString(", ").take(maxTextLength)
                } else {
                    val matched = optionsList.filter { opt ->
                        sourceTokens.any { token -> token.equals(opt, ignoreCase = true) }
                    }
                    if (matched.isEmpty()) null else matched.joinToString(", ")
                }
            }

            else -> rawSourceValue.take(maxTextLength)
        }
    }
}
