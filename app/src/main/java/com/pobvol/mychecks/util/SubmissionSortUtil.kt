/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import com.pobvol.mychecks.data.local.ChecklistAnswerEntity
import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import com.pobvol.mychecks.data.local.ChecklistSubmissionEntity
import java.text.Collator
import java.util.Locale

enum class SubmissionSortDirection(val code: String) {
    ASC("ASC"),
    DESC("DESC");

    fun toggle(): SubmissionSortDirection = if (this == ASC) DESC else ASC

    companion object {
        fun fromCode(code: String?): SubmissionSortDirection? = when (code?.trim()?.uppercase()) {
            "ASC" -> ASC
            "DESC" -> DESC
            else -> null
        }
    }
}

data class SubmissionSortSpec(
    val questionId: String? = null,
    val direction: SubmissionSortDirection = SubmissionSortDirection.DESC,
)

object SubmissionSortUtil {

    private val TIME_REGEX = Regex("""(\d{1,2}):(\d{2})(?:\s*(AM|PM))?""", RegexOption.IGNORE_CASE)

    fun resolveDefaultSortForChecklist(
        allQuestions: List<ChecklistQuestionEntity>,
        checklistId: String?,
    ): SubmissionSortSpec {
        if (checklistId.isNullOrBlank()) {
            return SubmissionSortSpec(questionId = null, direction = SubmissionSortDirection.DESC)
        }
        val configuredQuestion = allQuestions
            .asSequence()
            .filter {
                it.checklistid == checklistId &&
                        !it.type.equals("header", ignoreCase = true) &&
                        SubmissionSortDirection.fromCode(it.sortInOverview) != null
            }
            .sortedWith(compareBy<ChecklistQuestionEntity> { it.sortno }.thenBy { it.id })
            .firstOrNull()

        val direction = SubmissionSortDirection.fromCode(configuredQuestion?.sortInOverview)
        return if (configuredQuestion != null && direction != null) {
            SubmissionSortSpec(questionId = configuredQuestion.id, direction = direction)
        } else {
            SubmissionSortSpec(questionId = null, direction = SubmissionSortDirection.DESC)
        }
    }

    fun sortSubmissions(
        submissions: List<ChecklistSubmissionEntity>,
        answers: List<ChecklistAnswerEntity>,
        questionsById: Map<String, ChecklistQuestionEntity>,
        sortSpec: SubmissionSortSpec,
        preferredLang: String,
    ): List<ChecklistSubmissionEntity> {
        if (submissions.size <= 1) return submissions

        val dateKeyById = submissions.associate {
            it.id to parseSubmissionDateKey(it.date, preferredLang)
        }

        val targetQuestionId = sortSpec.questionId
        if (targetQuestionId.isNullOrBlank()) {
            val dateComparator = if (sortSpec.direction == SubmissionSortDirection.ASC) {
                compareBy<ChecklistSubmissionEntity> { dateKeyById[it.id] ?: 0L }
                    .thenBy { it.timestamp }
            } else {
                compareByDescending<ChecklistSubmissionEntity> { dateKeyById[it.id] ?: 0L }
                    .thenByDescending { it.timestamp }
            }
            return submissions.sortedWith(dateComparator)
        }

        val question = questionsById[targetQuestionId]
        val questionType = question?.type?.lowercase(Locale.ROOT) ?: "text"

        val answerBySubmissionId = HashMap<String, String>(submissions.size)
        for (ans in answers) {
            if (ans.questionid == targetQuestionId) {
                answerBySubmissionId[ans.submissionid] = ans.value
            }
        }

        val collator = Collator.getInstance(localeForLanguage(preferredLang)).apply {
            strength = Collator.SECONDARY
        }

        val parsedKeyBySubmissionId = HashMap<String, ParsedSortKey?>(submissions.size)
        for (sub in submissions) {
            val raw = answerBySubmissionId[sub.id]?.trim()
            parsedKeyBySubmissionId[sub.id] = if (raw.isNullOrEmpty()) {
                null
            } else {
                parseAnswerSortKey(raw, questionType, preferredLang)
            }
        }

        val dirSign = if (sortSpec.direction == SubmissionSortDirection.ASC) 1 else -1

        return submissions.sortedWith { a, b ->
            val keyA = parsedKeyBySubmissionId[a.id]
            val keyB = parsedKeyBySubmissionId[b.id]

            val primaryCmp = when {
                keyA == null && keyB == null -> 0
                keyA == null -> 1 // Empty/missing answers always go at the bottom
                keyB == null -> -1
                else -> compareParsedKeys(keyA, keyB, collator) * dirSign
            }

            if (primaryCmp != 0) {
                primaryCmp
            } else {
                // Tie-breaker: always submission date descending, then timestamp descending
                val dateCmp = (dateKeyById[b.id] ?: 0L).compareTo(dateKeyById[a.id] ?: 0L)
                if (dateCmp != 0) dateCmp else b.timestamp.compareTo(a.timestamp)
            }
        }
    }

    internal fun parseSubmissionDateKey(dateStr: String, preferredLang: String = "de"): Long {
        if (dateStr.isBlank()) return 0L
        val iso = DateUtil.toIsoDate(dateStr, preferredLang)
        val parts = iso.split("-")
        if (parts.size >= 3) {
            val year = parts[0].toLongOrNull() ?: return 0L
            val month = parts[1].toLongOrNull() ?: return 0L
            val day = parts[2].toLongOrNull() ?: return 0L
            if (year in 1..9999 && month in 1..12 && day in 1..31) {
                return year * 10000L + month * 100L + day
            }
        }
        return 0L
    }

    internal fun parseDateTimeSortKey(raw: String, preferredLang: String): Long? {
        val trimmed = raw.trim()
        if (trimmed.isEmpty()) return null

        val datePart = trimmed.split('T', ' ').firstOrNull()?.trim().orEmpty()
        val dateKey = parseSubmissionDateKey(datePart, preferredLang)
        if (dateKey == 0L) return null

        val timeSource = trimmed.removePrefix(datePart).trimStart('T', ' ')
        val timeMatch = TIME_REGEX.find(timeSource)
        val timeKey = if (timeMatch != null) {
            var hour = timeMatch.groupValues[1].toIntOrNull() ?: 0
            val minute = timeMatch.groupValues[2].toIntOrNull() ?: 0
            val amPm = timeMatch.groupValues[3]
            if (amPm.equals("PM", ignoreCase = true) && hour in 1..11) {
                hour += 12
            } else if (amPm.equals("AM", ignoreCase = true) && hour == 12) {
                hour = 0
            }
            hour.coerceIn(0, 23) * 100L + minute.coerceIn(0, 59)
        } else {
            0L
        }

        return dateKey * 10000L + timeKey
    }

    private sealed class ParsedSortKey {
        data class Numeric(val value: Double, val raw: String) : ParsedSortKey()
        data class Temporal(val value: Long, val raw: String) : ParsedSortKey()
        data class Bool(val value: Int, val raw: String) : ParsedSortKey()
        data class Text(val value: String) : ParsedSortKey()
    }

    private fun parseAnswerSortKey(
        raw: String,
        questionType: String,
        preferredLang: String,
    ): ParsedSortKey {
        return when (questionType) {
            "number", "formula" -> {
                val num = FormulaUtil.extractNumericValue(raw)
                if (num != null && num.isFinite()) {
                    ParsedSortKey.Numeric(num, raw)
                } else {
                    ParsedSortKey.Text(raw)
                }
            }

            "date" -> {
                val dateKey = parseSubmissionDateKey(raw, preferredLang)
                if (dateKey > 0L) {
                    ParsedSortKey.Temporal(dateKey, raw)
                } else {
                    ParsedSortKey.Text(raw)
                }
            }

            "date_time", "datetime" -> {
                val dtKey = parseDateTimeSortKey(raw, preferredLang)
                if (dtKey != null) {
                    ParsedSortKey.Temporal(dtKey, raw)
                } else {
                    ParsedSortKey.Text(raw)
                }
            }

            "checkbox" -> {
                val isChecked = raw.equals("true", ignoreCase = true) ||
                        raw.equals("yes", ignoreCase = true) ||
                        raw.equals("ja", ignoreCase = true) ||
                        raw.equals("sí", ignoreCase = true) ||
                        raw.equals("si", ignoreCase = true) ||
                        raw.equals("oui", ignoreCase = true) ||
                        raw == "1" ||
                        raw == "✓"
                ParsedSortKey.Bool(if (isChecked) 1 else 0, raw)
            }

            else -> ParsedSortKey.Text(raw)
        }
    }

    private fun compareParsedKeys(
        a: ParsedSortKey,
        b: ParsedSortKey,
        collator: Collator,
    ): Int {
        return when {
            a is ParsedSortKey.Numeric && b is ParsedSortKey.Numeric -> a.value.compareTo(b.value)
            a is ParsedSortKey.Temporal && b is ParsedSortKey.Temporal -> a.value.compareTo(b.value)
            a is ParsedSortKey.Bool && b is ParsedSortKey.Bool -> a.value.compareTo(b.value)
            a is ParsedSortKey.Numeric && b !is ParsedSortKey.Numeric -> -1
            a !is ParsedSortKey.Numeric && b is ParsedSortKey.Numeric -> 1
            a is ParsedSortKey.Temporal && b !is ParsedSortKey.Temporal -> -1
            a !is ParsedSortKey.Temporal && b is ParsedSortKey.Temporal -> 1
            else -> collator.compare(a.rawText(), b.rawText())
        }
    }

    private fun ParsedSortKey.rawText(): String = when (this) {
        is ParsedSortKey.Numeric -> raw
        is ParsedSortKey.Temporal -> raw
        is ParsedSortKey.Bool -> raw
        is ParsedSortKey.Text -> value
    }

    private fun localeForLanguage(preferredLang: String): Locale {
        return when {
            preferredLang.startsWith("de", ignoreCase = true) -> Locale.GERMAN
            preferredLang.startsWith("es", ignoreCase = true) -> Locale.forLanguageTag("es")
            preferredLang.startsWith("fr", ignoreCase = true) -> Locale.FRENCH
            else -> Locale.ENGLISH
        }
    }
}
