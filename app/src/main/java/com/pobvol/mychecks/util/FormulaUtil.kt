/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import com.pobvol.mychecks.data.local.ChecklistQuestionEntity
import java.math.BigDecimal
import java.math.RoundingMode
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone
import kotlin.math.abs

enum class FormulaOperation(val code: String) {
    SUB("SUB"),
    ADD("ADD"),
    MUL("MUL"),
    DIV("DIV"),
    TIME_DIFF("TIME_DIFF"),
    LOOKUP("LOOKUP");

    val isTimeOperation: Boolean
        get() = this == TIME_DIFF

    val isLookupOperation: Boolean
        get() = this == LOOKUP

    companion object {
        fun fromCode(code: String?): FormulaOperation {
            return entries.find { it.code.equals(code, ignoreCase = true) } ?: SUB
        }
    }
}

enum class FormulaTimeFormat(val code: String) {
    BOTH("BOTH"),
    HOURS_MINUTES("HOURS_MINUTES"),
    DECIMAL_HOURS("DECIMAL_HOURS"),
    MINUTES("MINUTES"),
    DAYS("DAYS");

    companion object {
        fun fromCode(code: String?): FormulaTimeFormat {
            return entries.find { it.code.equals(code, ignoreCase = true) } ?: BOTH
        }
    }
}

data class FormulaConfig(
    val operation: FormulaOperation = FormulaOperation.SUB,
    val fieldAId: String = "",
    val fieldBId: String = "",
    val unit: String = "",
    /** -1 = auto (up to 2 decimals without trailing zeros), 0/1/2 = fixed decimals */
    val decimals: Int = -1,
    val timeFormat: FormulaTimeFormat = FormulaTimeFormat.BOTH,
)

object FormulaUtil {

    private val HOURS_MINUTES_ONLY_REGEX =
        Regex(
            """^\s*(-)?(\d+)\s*(?:Std|h|hr|hrs)\.?\s+(\d+)\s*(?:Min|min)\.?\s*$""",
            RegexOption.IGNORE_CASE
        )

    private val LEADING_NUMBER_REGEX =
        Regex("""^\s*([-+]?\d[\d\s.,]*\d|[-+]?\d)""")

    fun serialize(config: FormulaConfig): String {
        return buildString {
            append("{")
            append("\"op\":\"").append(escapeJson(config.operation.code)).append("\",")
            append("\"a\":\"").append(escapeJson(config.fieldAId)).append("\",")
            append("\"b\":\"").append(escapeJson(config.fieldBId)).append("\",")
            append("\"unit\":\"").append(escapeJson(config.unit.trim())).append("\",")
            append("\"decimals\":").append(config.decimals).append(",")
            append("\"timeFormat\":\"").append(escapeJson(config.timeFormat.code)).append("\"")
            append("}")
        }
    }

    fun parse(optionsJson: String?): FormulaConfig? {
        if (optionsJson.isNullOrBlank()) return null
        val trimmed = optionsJson.trim()
        if (!trimmed.startsWith("{")) return null

        val op = extractJsonString(trimmed, "op") ?: return null
        val a = extractJsonString(trimmed, "a") ?: ""
        val b = extractJsonString(trimmed, "b") ?: ""
        val unit = extractJsonString(trimmed, "unit") ?: ""
        val decimals = extractJsonInt(trimmed, "decimals") ?: -1
        val timeFormat = extractJsonString(trimmed, "timeFormat")

        return FormulaConfig(
            operation = FormulaOperation.fromCode(op),
            fieldAId = a,
            fieldBId = b,
            unit = unit,
            decimals = decimals.coerceIn(-1, 2),
            timeFormat = FormulaTimeFormat.fromCode(timeFormat),
        )
    }

    fun remapQuestionIds(optionsJson: String?, idMap: Map<String, String>): String? {
        val parsed = parse(optionsJson) ?: return optionsJson
        val mapped = parsed.copy(
            fieldAId = idMap[parsed.fieldAId] ?: parsed.fieldAId,
            fieldBId = idMap[parsed.fieldBId] ?: parsed.fieldBId,
        )
        return serialize(mapped)
    }

    private const val LOOKUP_SUMMARY_MAX_LENGTH = 500

    fun evaluateAllFormulas(
        questions: List<ChecklistQuestionEntity>,
        answerValues: Map<String, String>,
        preferredLang: String,
        otherChecklistSummariesBySourceId: Map<String, List<ProtocolSummaryItem>> = emptyMap(),
        selectedProtocolIdsByQuestionId: Map<String, String> = emptyMap(),
    ): Map<String, String> {
        val questionById = questions.associateBy { it.id }
        val formattedResults = mutableMapOf<String, String>()
        val numericResults = mutableMapOf<String, Double?>()
        val visiting = mutableSetOf<String>()

        fun resolveLookup(config: FormulaConfig): String =
            resolveLookupValue(
                config = config,
                questionById = questionById,
                answerValues = answerValues,
                otherChecklistSummariesBySourceId = otherChecklistSummariesBySourceId,
                selectedProtocolIdsByQuestionId = selectedProtocolIdsByQuestionId,
            )

        fun resolveNumeric(questionId: String): Double? {
            val q = questionById[questionId] ?: return null
            if (q.type.equals("formula", ignoreCase = true)) {
                if (numericResults.containsKey(questionId)) {
                    return numericResults[questionId]
                }
                if (!visiting.add(questionId)) {
                    return null
                }
                val config = parse(q.options)
                val computed = if (config != null) {
                    if (config.operation.isLookupOperation) {
                        extractNumericValue(resolveLookup(config))
                    } else {
                        evaluateConfigNumeric(
                            config,
                            questionById,
                            answerValues,
                            preferredLang,
                            ::resolveNumeric
                        )
                    }
                } else {
                    null
                }
                visiting.remove(questionId)
                numericResults[questionId] = computed
                return computed
            }
            return extractNumericValue(answerValues[questionId])
        }

        questions.filter { it.type.equals("formula", ignoreCase = true) }.forEach { q ->
            val config = parse(q.options)
            if (config == null || config.fieldAId.isBlank() || config.fieldBId.isBlank()) {
                formattedResults[q.id] = ""
                return@forEach
            }

            if (config.operation.isLookupOperation) {
                val lookupText = resolveLookup(config)
                formattedResults[q.id] = lookupText
                numericResults[q.id] = extractNumericValue(lookupText)
            } else if (config.operation.isTimeOperation) {
                val diffMinutes = computeTimeDiffMinutes(
                    valueA = answerValues[config.fieldAId],
                    valueB = answerValues[config.fieldBId],
                    preferredLang = preferredLang,
                )
                if (diffMinutes == null) {
                    formattedResults[q.id] = ""
                    numericResults[q.id] = null
                } else {
                    formattedResults[q.id] = formatTimeDiff(
                        diffMinutes = diffMinutes,
                        timeFormat = config.timeFormat,
                        preferredLang = preferredLang,
                    )
                    numericResults[q.id] = when (config.timeFormat) {
                        FormulaTimeFormat.MINUTES -> diffMinutes.toDouble()
                        FormulaTimeFormat.DAYS -> diffMinutes.toDouble() / (60.0 * 24.0)
                        else -> diffMinutes.toDouble() / 60.0
                    }
                }
            } else {
                val num = resolveNumeric(q.id)
                if (num == null || num.isNaN() || num.isInfinite()) {
                    formattedResults[q.id] = ""
                } else {
                    formattedResults[q.id] = formatNumericResult(
                        value = num,
                        decimals = config.decimals,
                        unit = config.unit,
                        preferredLang = preferredLang,
                    )
                }
            }
        }

        return formattedResults
    }

    private fun resolveLookupValue(
        config: FormulaConfig,
        questionById: Map<String, ChecklistQuestionEntity>,
        answerValues: Map<String, String>,
        otherChecklistSummariesBySourceId: Map<String, List<ProtocolSummaryItem>>,
        selectedProtocolIdsByQuestionId: Map<String, String>,
    ): String {
        val refQuestion = questionById[config.fieldAId] ?: return ""
        if (!refQuestion.type.equals(OverviewSummaryUtil.OTHER_CHECKLIST_TYPE, ignoreCase = true)) {
            return ""
        }
        val sourceChecklistId = refQuestion.options?.trim().orEmpty()
        if (sourceChecklistId.isEmpty()) return ""

        val selectedAnswer = answerValues[config.fieldAId]?.trim().orEmpty()
        if (selectedAnswer.isEmpty()) return ""

        val protocols = otherChecklistSummariesBySourceId[sourceChecklistId].orEmpty()
        if (protocols.isEmpty()) return ""

        fun matchesAnswer(protocol: ProtocolSummaryItem): Boolean {
            val fullSummary = protocol.summaryText.trim()
            if (fullSummary.equals(selectedAnswer, ignoreCase = true)) return true
            val truncatedSummary = protocol.summaryText.take(LOOKUP_SUMMARY_MAX_LENGTH).trim()
            return truncatedSummary.equals(selectedAnswer, ignoreCase = true)
        }

        val preferredSubmissionId = selectedProtocolIdsByQuestionId[config.fieldAId]
        val matchedProtocol = if (!preferredSubmissionId.isNullOrBlank()) {
            protocols.firstOrNull { it.submissionId == preferredSubmissionId && matchesAnswer(it) }
                ?: protocols.firstOrNull(::matchesAnswer)
        } else {
            protocols.firstOrNull(::matchesAnswer)
        }

        return matchedProtocol?.answersByQuestionId?.get(config.fieldBId).orEmpty()
    }

    private fun evaluateConfigNumeric(
        config: FormulaConfig,
        questionById: Map<String, ChecklistQuestionEntity>,
        answerValues: Map<String, String>,
        preferredLang: String,
        resolveNumeric: (String) -> Double?,
    ): Double? {
        if (config.fieldAId.isBlank() || config.fieldBId.isBlank()) return null
        if (config.operation.isTimeOperation) {
            val diffMinutes = computeTimeDiffMinutes(
                valueA = answerValues[config.fieldAId],
                valueB = answerValues[config.fieldBId],
                preferredLang = preferredLang,
            ) ?: return null
            return when (config.timeFormat) {
                FormulaTimeFormat.MINUTES -> diffMinutes.toDouble()
                FormulaTimeFormat.DAYS -> diffMinutes.toDouble() / (60.0 * 24.0)
                else -> diffMinutes.toDouble() / 60.0
            }
        }

        if (!questionById.containsKey(config.fieldAId) || !questionById.containsKey(config.fieldBId)) {
            return null
        }
        val a = resolveNumeric(config.fieldAId) ?: return null
        val b = resolveNumeric(config.fieldBId) ?: return null
        return when (config.operation) {
            FormulaOperation.SUB -> a - b
            FormulaOperation.ADD -> a + b
            FormulaOperation.MUL -> a * b
            FormulaOperation.DIV -> if (b == 0.0) null else a / b
            FormulaOperation.TIME_DIFF,
            FormulaOperation.LOOKUP -> null
        }
    }

    fun computeTimeDiffMinutes(
        valueA: String?,
        valueB: String?,
        preferredLang: String,
    ): Long? {
        val millisA = parseDateOrDateTimeMillisUtc(valueA, preferredLang) ?: return null
        val millisB = parseDateOrDateTimeMillisUtc(valueB, preferredLang) ?: return null
        return (millisA - millisB) / 60_000L
    }

    private fun parseDateOrDateTimeMillisUtc(raw: String?, preferredLang: String): Long? {
        if (raw.isNullOrBlank()) return null
        val clean = raw.trim()
        val parts = clean.split(Regex("[-T: ]")).filter { it.isNotBlank() }
        if (parts.size >= 5) {
            val year = parts[0].toIntOrNull()
            val month = parts[1].toIntOrNull()
            val day = parts[2].toIntOrNull()
            val hour = parts[3].toIntOrNull()
            val minute = parts[4].toIntOrNull()
            if (year != null && year >= 1000 && month != null && month in 1..12 &&
                day != null && day in 1..31 && hour != null && hour in 0..23 &&
                minute != null && minute in 0..59
            ) {
                return Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
                    clear()
                    set(year, month - 1, day, hour, minute, 0)
                }.timeInMillis
            }
        }

        val isoDate = DateUtil.toIsoDate(clean, preferredLang)
        val dateParts = isoDate.split("-")
        if (dateParts.size >= 3) {
            val year = dateParts[0].toIntOrNull()
            val month = dateParts[1].toIntOrNull()
            val day = dateParts[2].toIntOrNull()
            if (year != null && month != null && month in 1..12 && day != null && day in 1..31) {
                return Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
                    clear()
                    set(year, month - 1, day, 0, 0, 0)
                }.timeInMillis
            }
        }
        return null
    }

    fun formatNumericResult(
        value: Double,
        decimals: Int,
        unit: String,
        preferredLang: String,
    ): String {
        val symbols = decimalFormatSymbolsForLanguage(preferredLang)
        val rounded = if (decimals >= 0) {
            BigDecimal.valueOf(value).setScale(decimals, RoundingMode.HALF_UP).toDouble()
        } else {
            BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).toDouble()
        }
        val normalized = if (rounded == -0.0) 0.0 else rounded

        val pattern = when {
            decimals == 0 -> "#,##0"
            decimals > 0 -> "#,##0." + "0".repeat(decimals)
            else -> "#,##0.##"
        }
        val formattedNumber = DecimalFormat(pattern, symbols).format(normalized)
        val trimmedUnit = unit.trim()
        return if (trimmedUnit.isNotEmpty()) {
            "$formattedNumber $trimmedUnit"
        } else {
            formattedNumber
        }
    }

    fun formatTimeDiff(
        diffMinutes: Long,
        timeFormat: FormulaTimeFormat,
        preferredLang: String,
    ): String {
        val isDe = preferredLang.startsWith("de", ignoreCase = true)
        val isEs = preferredLang.startsWith("es", ignoreCase = true)
        val isFr = preferredLang.startsWith("fr", ignoreCase = true)

        val hourUnit = if (isDe) "Std" else "h"
        val minUnit = if (isDe) "Min" else "min"

        val sign = if (diffMinutes < 0) "-" else ""
        val absMinutes = abs(diffMinutes)
        val wholeHours = absMinutes / 60L
        val remMinutes = absMinutes % 60L
        val decimalHours = diffMinutes.toDouble() / 60.0
        val symbols = decimalFormatSymbolsForLanguage(preferredLang)
        val decimalHoursFormatted = DecimalFormat("#,##0.##", symbols).format(
            BigDecimal.valueOf(decimalHours).setScale(2, RoundingMode.HALF_UP).toDouble()
                .let { if (it == -0.0) 0.0 else it }
        )

        return when (timeFormat) {
            FormulaTimeFormat.BOTH ->
                "$decimalHoursFormatted $hourUnit (${sign}$wholeHours $hourUnit $remMinutes $minUnit)"

            FormulaTimeFormat.HOURS_MINUTES ->
                "${sign}$wholeHours $hourUnit $remMinutes $minUnit"

            FormulaTimeFormat.DECIMAL_HOURS ->
                "$decimalHoursFormatted $hourUnit"

            FormulaTimeFormat.MINUTES ->
                "$diffMinutes $minUnit"

            FormulaTimeFormat.DAYS -> {
                val days = diffMinutes.toDouble() / (60.0 * 24.0)
                val roundedDays =
                    BigDecimal.valueOf(days).setScale(2, RoundingMode.HALF_UP).toDouble()
                        .let { if (it == -0.0) 0.0 else it }
                val daysFormatted = DecimalFormat("#,##0.##", symbols).format(roundedDays)
                val isSingular = abs(roundedDays) == 1.0
                val dayUnit = when {
                    isDe -> if (isSingular) "Tag" else "Tage"
                    isEs -> if (isSingular) "día" else "días"
                    isFr -> if (isSingular) "jour" else "jours"
                    else -> if (isSingular) "day" else "days"
                }
                "$daysFormatted $dayUnit"
            }
        }
    }

    /**
     * Extracts a numeric value from plain numbers ("45120", "48,5"), formatted formula results
     * ("48,5 km", "1.234,50 €", "1,25 Std (1 Std 15 Min)"), or hour/minute strings ("1 Std 15 Min").
     */
    fun extractNumericValue(raw: String?): Double? {
        if (raw.isNullOrBlank()) return null
        val trimmed = raw.trim()

        // First check pure "X Std Y Min" / "X h Y min" strings -> convert to decimal hours
        val hmMatch = HOURS_MINUTES_ONLY_REGEX.matchEntire(trimmed)
        if (hmMatch != null) {
            val negative = hmMatch.groupValues[1] == "-"
            val hours = hmMatch.groupValues[2].toDoubleOrNull() ?: return null
            val minutes = hmMatch.groupValues[3].toDoubleOrNull() ?: return null
            val totalHours = hours + (minutes / 60.0)
            return if (negative) -totalHours else totalHours
        }

        // Direct simple parse
        val direct = trimmed.replace(',', '.').toDoubleOrNull()
        if (direct != null) return direct

        // Extract leading numeric token (ignoring trailing units or parenthetical notes)
        val numToken = LEADING_NUMBER_REGEX.find(trimmed)?.groupValues?.get(1) ?: return null
        val cleaned = numToken.replace(" ", "").replace("\u00A0", "")
        val lastDot = cleaned.lastIndexOf('.')
        val lastComma = cleaned.lastIndexOf(',')

        val normalized = when {
            lastDot >= 0 && lastComma >= 0 -> {
                if (lastComma > lastDot) {
                    // e.g. 1.234,56 -> 1234.56
                    cleaned.replace(".", "").replace(",", ".")
                } else {
                    // e.g. 1,234.56 -> 1234.56
                    cleaned.replace(",", "")
                }
            }

            lastComma >= 0 -> {
                // If multiple commas or comma followed by exactly 3 digits & >1 groups, treat as thousands
                val commaCount = cleaned.count { it == ',' }
                if (commaCount > 1) {
                    cleaned.replace(",", "")
                } else {
                    cleaned.replace(",", ".")
                }
            }

            lastDot >= 0 -> {
                val dotCount = cleaned.count { it == '.' }
                if (dotCount > 1) {
                    cleaned.replace(".", "")
                } else {
                    cleaned
                }
            }

            else -> cleaned
        }

        return normalized.toDoubleOrNull()
    }

    private fun decimalFormatSymbolsForLanguage(preferredLang: String): DecimalFormatSymbols {
        return DecimalFormatSymbols.getInstance(Locale.US).apply {
            when {
                preferredLang.startsWith("fr", ignoreCase = true) -> {
                    groupingSeparator = ' '
                    decimalSeparator = ','
                }

                preferredLang.startsWith("de", ignoreCase = true) ||
                        preferredLang.startsWith("es", ignoreCase = true) -> {
                    groupingSeparator = '.'
                    decimalSeparator = ','
                }

                else -> {
                    groupingSeparator = ','
                    decimalSeparator = '.'
                }
            }
        }
    }

    private fun escapeJson(value: String): String {
        return value
            .replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\n", "\\n")
            .replace("\r", "\\r")
    }

    private fun unescapeJson(value: String): String {
        val sb = StringBuilder(value.length)
        var i = 0
        while (i < value.length) {
            val ch = value[i]
            if (ch == '\\' && i + 1 < value.length) {
                when (val next = value[i + 1]) {
                    '\\' -> sb.append('\\')
                    '"' -> sb.append('"')
                    'n' -> sb.append('\n')
                    'r' -> sb.append('\r')
                    else -> sb.append(next)
                }
                i += 2
            } else {
                sb.append(ch)
                i++
            }
        }
        return sb.toString()
    }

    private fun extractJsonString(json: String, key: String): String? {
        val regex = Regex("\"$key\"\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"")
        val raw = regex.find(json)?.groupValues?.get(1) ?: return null
        return unescapeJson(raw)
    }

    private fun extractJsonInt(json: String, key: String): Int? {
        val regex = Regex("\"$key\"\\s*:\\s*(-?\\d+)")
        return regex.find(json)?.groupValues?.get(1)?.toIntOrNull()
    }
}
