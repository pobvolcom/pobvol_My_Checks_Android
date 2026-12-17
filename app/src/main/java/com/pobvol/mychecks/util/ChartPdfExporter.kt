/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import com.pobvol.mychecks.data.local.ChecklistEntity
import java.io.ByteArrayOutputStream
import java.io.File
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.log10
import kotlin.math.pow

data class ChartPdfExportData(
    val checklist: ChecklistEntity,
    val preferredLang: String,
    val timeFilterLabel: String,
    val dateRangeStr: String,
    val submissionsChartTitle: String,
    val submissionsPerPeriod: List<Pair<String, Int>>,
    val areaChartTitle: String? = null,
    val areaChartData: List<Pair<String, Double>> = emptyList(),
    val singleLineChartTitle: String? = null,
    val singleLineChartData: List<Pair<String, Double>> = emptyList(),
    val dualLineChartTitle: String? = null,
    val dualSeries1Legend: String? = null,
    val dualSeries2Legend: String? = null,
    val dualLineChartData: List<Triple<String, Double, Double>> = emptyList(),
    val extraSingleLineCharts: List<Pair<String, List<Pair<String, Double>>>> = emptyList(),
    val noSubmissionsText: String = "No submissions recorded yet.",
    val noAnswersText: String = "No submission answers recorded.",
    val footerText: String = "",
)

data class ChartPdfExportResult(
    val fileName: String,
    val cacheFile: File,
)

object ChartPdfExporter {

    private const val PAGE_WIDTH = 595
    private const val PAGE_HEIGHT = 842
    private const val MARGIN_H = 36f
    private const val CONTENT_WIDTH = PAGE_WIDTH - MARGIN_H * 2f
    private const val BOTTOM_LIMIT = PAGE_HEIGHT - 44f

    private val COLOR_PRIMARY = Color.rgb(25, 118, 210)
    private val COLOR_GOLD = Color.rgb(212, 175, 55)
    private val COLOR_GOLD_FILL = Color.argb(64, 212, 175, 55)
    private val COLOR_BLUE = Color.rgb(41, 182, 246)
    private val COLOR_CARD_BG = Color.rgb(248, 249, 251)
    private val COLOR_CARD_BORDER = Color.rgb(220, 224, 230)
    private val COLOR_GRID = Color.rgb(224, 224, 224)
    private val COLOR_TEXT_PRIMARY = Color.rgb(28, 30, 33)
    private val COLOR_TEXT_SECONDARY = Color.rgb(95, 99, 104)

    fun buildFileName(checklist: ChecklistEntity, timestamp: Date = Date()): String {
        val safeTitle = checklist.title
            .replace(Regex("[\\\\/:*?\"<>|\\r\\n]+"), "_")
            .trim()
            .ifBlank { "Checklist" }
        val safeId = checklist.id
            .replace(Regex("[\\\\/:*?\"<>|\\r\\n]+"), "_")
            .trim()
        val dateTime = SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(timestamp)
        return "Charts-$safeTitle-$safeId- $dateTime.pdf"
    }

    fun exportChartsPdf(
        context: Context,
        data: ChartPdfExportData,
    ): ChartPdfExportResult? {
        val exportDate = Date()
        val fileName = buildFileName(data.checklist, exportDate)
        val pdfDocument = createChartsPdfDocument(data, exportDate)
        val pdfBytes = try {
            val baos = ByteArrayOutputStream()
            pdfDocument.writeTo(baos)
            baos.toByteArray()
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        } finally {
            pdfDocument.close()
        }

        val saved = PdfExporter.savePdfBytesToMyChecks(context, fileName, pdfBytes)
        if (!saved) return null

        val cacheFile = File(context.cacheDir, fileName)
        return try {
            cacheFile.writeBytes(pdfBytes)
            ChartPdfExportResult(fileName = fileName, cacheFile = cacheFile)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun createChartsPdfDocument(data: ChartPdfExportData, exportDate: Date): PdfDocument {
        val pdfDocument = PdfDocument()
        var pageNumber = 1
        var page = pdfDocument.startPage(
            PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageNumber).create()
        )
        var canvas = page.canvas
        var y = 36f

        fun drawPageFooter() {
            val footerY = PAGE_HEIGHT - 20f
            val dividerPaint = Paint().apply {
                color = COLOR_CARD_BORDER
                strokeWidth = 0.8f
                isAntiAlias = true
            }
            canvas.drawLine(
                MARGIN_H,
                footerY - 12f,
                PAGE_WIDTH - MARGIN_H,
                footerY - 12f,
                dividerPaint
            )

            val footerPaint = Paint().apply {
                color = COLOR_TEXT_SECONDARY
                textSize = 8.5f
                isAntiAlias = true
            }
            if (data.footerText.isNotBlank()) {
                canvas.drawText(
                    truncateText(footerPaint, data.footerText, CONTENT_WIDTH - 60f),
                    MARGIN_H,
                    footerY,
                    footerPaint,
                )
            }
            footerPaint.textAlign = Paint.Align.RIGHT
            canvas.drawText("$pageNumber", PAGE_WIDTH - MARGIN_H, footerY, footerPaint)
        }

        fun ensureSpace(requiredHeight: Float) {
            if (y + requiredHeight > BOTTOM_LIMIT) {
                drawPageFooter()
                pdfDocument.finishPage(page)
                pageNumber++
                page = pdfDocument.startPage(
                    PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageNumber).create()
                )
                canvas = page.canvas
                y = 36f
            }
        }

        // Document Header
        val titlePaint = Paint().apply {
            color = COLOR_TEXT_PRIMARY
            textSize = 16f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            isAntiAlias = true
        }
        val subtitlePaint = Paint().apply {
            color = COLOR_TEXT_SECONDARY
            textSize = 10f
            isAntiAlias = true
        }
        val dateIso = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(exportDate)
        val formattedDate = DateUtil.formatDateForDisplay(dateIso, data.preferredLang)

        canvas.drawText(
            truncateText(titlePaint, data.checklist.title, CONTENT_WIDTH - 90f),
            MARGIN_H,
            y + 14f,
            titlePaint,
        )
        val datePaint = Paint(subtitlePaint).apply { textAlign = Paint.Align.RIGHT }
        canvas.drawText(formattedDate, PAGE_WIDTH - MARGIN_H, y + 14f, datePaint)

        y += 28f
        val filterSummary = buildString {
            append(data.timeFilterLabel)
            if (data.dateRangeStr.isNotBlank()) {
                append(data.dateRangeStr)
            }
        }
        canvas.drawText(
            truncateText(subtitlePaint, filterSummary, CONTENT_WIDTH),
            MARGIN_H,
            y,
            subtitlePaint,
        )
        y += 10f

        val headerDivider = Paint().apply {
            color = COLOR_PRIMARY
            strokeWidth = 1.5f
            isAntiAlias = true
        }
        canvas.drawLine(MARGIN_H, y, PAGE_WIDTH - MARGIN_H, y, headerDivider)
        y += 16f

        // 1. Submissions per period chart
        val submissionsCardHeight = if (data.submissionsPerPeriod.isEmpty()) 72f else 215f
        ensureSpace(submissionsCardHeight)
        drawCardContainer(canvas, y, submissionsCardHeight)
        drawCardTitle(canvas, data.submissionsChartTitle, y + 22f)
        if (data.submissionsPerPeriod.isEmpty()) {
            drawEmptyMessage(canvas, data.noSubmissionsText, MARGIN_H + 14f, y + 48f)
        } else {
            drawSubmissionsLineChart(
                canvas = canvas,
                rect = RectF(
                    MARGIN_H + 12f,
                    y + 32f,
                    PAGE_WIDTH - MARGIN_H - 12f,
                    y + submissionsCardHeight - 10f
                ),
                data = data.submissionsPerPeriod,
                preferredLang = data.preferredLang,
            )
        }
        y += submissionsCardHeight + 14f

        // 2. Single-series area chart
        if (data.areaChartTitle != null) {
            val areaCardHeight = if (data.areaChartData.isEmpty()) 72f else 215f
            ensureSpace(areaCardHeight)
            drawCardContainer(canvas, y, areaCardHeight)
            drawCardTitle(canvas, data.areaChartTitle, y + 22f)
            if (data.areaChartData.isEmpty()) {
                drawEmptyMessage(canvas, data.noAnswersText, MARGIN_H + 14f, y + 48f)
            } else {
                drawSingleSeriesAreaChart(
                    canvas = canvas,
                    rect = RectF(
                        MARGIN_H + 12f,
                        y + 32f,
                        PAGE_WIDTH - MARGIN_H - 12f,
                        y + areaCardHeight - 10f
                    ),
                    data = data.areaChartData,
                    preferredLang = data.preferredLang,
                )
            }
            y += areaCardHeight + 14f
        }

        // 3. Single-series or dual-series numeric line chart
        if (data.singleLineChartTitle != null) {
            val lineCardHeight = if (data.singleLineChartData.isEmpty()) 72f else 215f
            ensureSpace(lineCardHeight)
            drawCardContainer(canvas, y, lineCardHeight)
            drawCardTitle(canvas, data.singleLineChartTitle, y + 22f)
            if (data.singleLineChartData.isEmpty()) {
                drawEmptyMessage(canvas, data.noAnswersText, MARGIN_H + 14f, y + 48f)
            } else {
                drawSingleSeriesLineChart(
                    canvas = canvas,
                    rect = RectF(
                        MARGIN_H + 12f,
                        y + 32f,
                        PAGE_WIDTH - MARGIN_H - 12f,
                        y + lineCardHeight - 10f
                    ),
                    data = data.singleLineChartData,
                    preferredLang = data.preferredLang,
                )
            }
            y += lineCardHeight + 14f
        } else if (data.dualLineChartTitle != null) {
            val hasLegend =
                !data.dualSeries1Legend.isNullOrBlank() || !data.dualSeries2Legend.isNullOrBlank()
            val legendExtra = if (hasLegend) 26f else 0f
            val dualCardHeight =
                if (data.dualLineChartData.isEmpty()) 72f + legendExtra else 215f + legendExtra
            ensureSpace(dualCardHeight)
            drawCardContainer(canvas, y, dualCardHeight)
            drawCardTitle(canvas, data.dualLineChartTitle, y + 22f)

            var chartTop = y + 32f
            if (hasLegend) {
                val legendPaint = Paint().apply {
                    textSize = 8.5f
                    isAntiAlias = true
                }
                if (!data.dualSeries1Legend.isNullOrBlank()) {
                    legendPaint.color = COLOR_GOLD
                    canvas.drawCircle(MARGIN_H + 18f, chartTop + 4f, 3.5f, legendPaint)
                    legendPaint.color = COLOR_TEXT_SECONDARY
                    canvas.drawText(
                        truncateText(legendPaint, data.dualSeries1Legend, CONTENT_WIDTH - 40f),
                        MARGIN_H + 26f,
                        chartTop + 7f,
                        legendPaint,
                    )
                    chartTop += 13f
                }
                if (!data.dualSeries2Legend.isNullOrBlank()) {
                    legendPaint.color = COLOR_BLUE
                    canvas.drawCircle(MARGIN_H + 18f, chartTop + 4f, 3.5f, legendPaint)
                    legendPaint.color = COLOR_TEXT_SECONDARY
                    canvas.drawText(
                        truncateText(legendPaint, data.dualSeries2Legend, CONTENT_WIDTH - 40f),
                        MARGIN_H + 26f,
                        chartTop + 7f,
                        legendPaint,
                    )
                    chartTop += 13f
                }
            }

            if (data.dualLineChartData.isEmpty()) {
                drawEmptyMessage(canvas, data.noAnswersText, MARGIN_H + 14f, chartTop + 18f)
            } else {
                drawDualSeriesLineChart(
                    canvas = canvas,
                    rect = RectF(
                        MARGIN_H + 12f,
                        chartTop + 4f,
                        PAGE_WIDTH - MARGIN_H - 12f,
                        y + dualCardHeight - 10f
                    ),
                    data = data.dualLineChartData,
                    preferredLang = data.preferredLang,
                )
            }
            y += dualCardHeight + 14f
        }

        // 4. Any additional selected numeric/formula series beyond the first two
        data.extraSingleLineCharts.forEach { (extraTitle, extraData) ->
            val extraCardHeight = if (extraData.isEmpty()) 72f else 215f
            ensureSpace(extraCardHeight)
            drawCardContainer(canvas, y, extraCardHeight)
            drawCardTitle(canvas, extraTitle, y + 22f)
            if (extraData.isEmpty()) {
                drawEmptyMessage(canvas, data.noAnswersText, MARGIN_H + 14f, y + 48f)
            } else {
                drawSingleSeriesLineChart(
                    canvas = canvas,
                    rect = RectF(
                        MARGIN_H + 12f,
                        y + 32f,
                        PAGE_WIDTH - MARGIN_H - 12f,
                        y + extraCardHeight - 10f
                    ),
                    data = extraData,
                    preferredLang = data.preferredLang,
                )
            }
            y += extraCardHeight + 14f
        }

        drawPageFooter()
        pdfDocument.finishPage(page)
        return pdfDocument
    }

    private fun drawCardContainer(canvas: Canvas, top: Float, height: Float) {
        val rect = RectF(MARGIN_H, top, MARGIN_H + CONTENT_WIDTH, top + height)
        val bgPaint = Paint().apply {
            color = COLOR_CARD_BG
            style = Paint.Style.FILL
            isAntiAlias = true
        }
        val borderPaint = Paint().apply {
            color = COLOR_CARD_BORDER
            style = Paint.Style.STROKE
            strokeWidth = 1f
            isAntiAlias = true
        }
        canvas.drawRoundRect(rect, 8f, 8f, bgPaint)
        canvas.drawRoundRect(rect, 8f, 8f, borderPaint)
    }

    private fun drawCardTitle(canvas: Canvas, title: String, y: Float) {
        val paint = Paint().apply {
            color = COLOR_TEXT_PRIMARY
            textSize = 11.5f
            typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
            isAntiAlias = true
        }
        canvas.drawText(truncateText(paint, title, CONTENT_WIDTH - 28f), MARGIN_H + 14f, y, paint)
    }

    private fun drawEmptyMessage(canvas: Canvas, message: String, x: Float, y: Float) {
        val paint = Paint().apply {
            color = COLOR_TEXT_SECONDARY
            textSize = 9.5f
            isAntiAlias = true
        }
        canvas.drawText(message, x, y, paint)
    }

    private fun drawSubmissionsLineChart(
        canvas: Canvas,
        rect: RectF,
        data: List<Pair<String, Int>>,
        preferredLang: String,
    ) {
        val maxValData = maxOf(data.maxOfOrNull { it.second } ?: 1, 1).toFloat()
        val (step, niceMax, gridSteps) = calculateNiceScale(maxValData)

        val plotLeft = rect.left + 12f
        val plotRight = rect.right - 34f
        val plotTop = rect.top + 16f
        val plotBottom = rect.bottom - 28f
        val effectiveWidth = plotRight - plotLeft
        val effectiveHeight = plotBottom - plotTop

        drawHorizontalGridAndRightAxis(
            canvas,
            plotLeft,
            plotRight,
            plotTop,
            plotBottom,
            step,
            gridSteps
        )

        val stepX = if (data.size > 1) effectiveWidth / (data.size - 1) else 0f
        val points = data.mapIndexed { index, pair ->
            val x = plotLeft + (if (data.size == 1) effectiveWidth / 2f else index * stepX)
            val y = plotBottom - (pair.second.toFloat() / niceMax) * effectiveHeight
            Pair(x, y)
        }

        drawSmoothLine(canvas, points, COLOR_PRIMARY)

        val labelStep = computeLabelStep(data.size, maxLabels = 12)
        val dotRadius = if (data.size > 25) 2.2f else 3.5f
        val valuePaint = Paint().apply {
            color = COLOR_TEXT_PRIMARY
            textSize = 8f
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }
        val datePaint = Paint().apply {
            color = COLOR_TEXT_SECONDARY
            textSize = 7.5f
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }

        points.forEachIndexed { index, (px, py) ->
            drawPointDot(canvas, px, py, COLOR_PRIMARY, dotRadius)
            val showLabel = shouldShowIndexLabel(index, data.size, labelStep)
            if (showLabel) {
                canvas.drawText(data[index].second.toString(), px, py - 6f, valuePaint)
                canvas.drawText(
                    shortDate(data[index].first, preferredLang),
                    px,
                    plotBottom + 14f,
                    datePaint,
                )
            }
        }
    }

    private fun drawSingleSeriesAreaChart(
        canvas: Canvas,
        rect: RectF,
        data: List<Pair<String, Double>>,
        preferredLang: String,
    ) {
        val maxValData = maxOf(data.maxOfOrNull { it.second } ?: 1.0, 1.0).toFloat()
        val (step, niceMax, gridSteps) = calculateNiceScale(maxValData)

        val plotLeft = rect.left + 12f
        val plotRight = rect.right - 38f
        val plotTop = rect.top + 14f
        val plotBottom = rect.bottom - 24f
        val effectiveWidth = plotRight - plotLeft
        val effectiveHeight = plotBottom - plotTop

        drawHorizontalGridAndRightAxis(
            canvas,
            plotLeft,
            plotRight,
            plotTop,
            plotBottom,
            step,
            gridSteps
        )

        val stepX = if (data.size > 1) effectiveWidth / (data.size - 1) else 0f
        val points = data.mapIndexed { index, pair ->
            val x = plotLeft + (if (data.size == 1) effectiveWidth / 2f else index * stepX)
            val y = plotBottom - (pair.second.toFloat() / niceMax) * effectiveHeight
            Pair(x, y)
        }

        if (points.isNotEmpty()) {
            val fillPath = Path().apply {
                moveTo(points.first().first, plotBottom)
                lineTo(points.first().first, points.first().second)
                for (i in 0 until points.size - 1) {
                    val p1 = points[i]
                    val p2 = points[i + 1]
                    val midX = (p1.first + p2.first) / 2f
                    cubicTo(midX, p1.second, midX, p2.second, p2.first, p2.second)
                }
                lineTo(points.last().first, plotBottom)
                close()
            }
            val fillPaint = Paint().apply {
                color = COLOR_GOLD_FILL
                style = Paint.Style.FILL
                isAntiAlias = true
            }
            canvas.drawPath(fillPath, fillPaint)
        }

        drawSmoothLine(canvas, points, COLOR_GOLD)

        val labelStep = computeLabelStep(data.size, maxLabels = 10)
        val dotRadius = if (data.size > 25) 2.0f else 3.0f
        val datePaint = Paint().apply {
            color = COLOR_TEXT_SECONDARY
            textSize = 7.5f
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }

        points.forEachIndexed { index, (px, py) ->
            drawPointDot(canvas, px, py, COLOR_GOLD, dotRadius)
            if (shouldShowIndexLabel(index, data.size, labelStep)) {
                canvas.drawText(
                    shortDate(data[index].first, preferredLang),
                    px,
                    plotBottom + 14f,
                    datePaint,
                )
            }
        }
    }

    private fun drawSingleSeriesLineChart(
        canvas: Canvas,
        rect: RectF,
        data: List<Pair<String, Double>>,
        preferredLang: String,
    ) {
        val maxValData = maxOf(data.maxOfOrNull { it.second } ?: 1.0, 1.0).toFloat()
        val (step, niceMax, gridSteps) = calculateNiceScale(maxValData)

        val plotLeft = rect.left + 12f
        val plotRight = rect.right - 38f
        val plotTop = rect.top + 16f
        val plotBottom = rect.bottom - 24f
        val effectiveWidth = plotRight - plotLeft
        val effectiveHeight = plotBottom - plotTop

        drawHorizontalGridAndRightAxis(
            canvas,
            plotLeft,
            plotRight,
            plotTop,
            plotBottom,
            step,
            gridSteps
        )

        val stepX = if (data.size > 1) effectiveWidth / (data.size - 1) else 0f
        val points = data.mapIndexed { index, pair ->
            val x = plotLeft + (if (data.size == 1) effectiveWidth / 2f else index * stepX)
            val y = plotBottom - (pair.second.toFloat() / niceMax) * effectiveHeight
            Pair(x, y)
        }

        drawSmoothLine(canvas, points, COLOR_GOLD)

        val labelStep = computeLabelStep(data.size, maxLabels = 12)
        val dotRadius = if (data.size > 25) 2.2f else 3.5f
        val valuePaint = Paint().apply {
            color = COLOR_TEXT_PRIMARY
            textSize = 8f
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }
        val datePaint = Paint().apply {
            color = COLOR_TEXT_SECONDARY
            textSize = 7.5f
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }

        points.forEachIndexed { index, (px, py) ->
            drawPointDot(canvas, px, py, COLOR_GOLD, dotRadius)
            if (shouldShowIndexLabel(index, data.size, labelStep)) {
                canvas.drawText(formatValue(data[index].second), px, py - 6f, valuePaint)
                canvas.drawText(
                    shortDate(data[index].first, preferredLang),
                    px,
                    plotBottom + 14f,
                    datePaint,
                )
            }
        }
    }

    private fun drawDualSeriesLineChart(
        canvas: Canvas,
        rect: RectF,
        data: List<Triple<String, Double, Double>>,
        preferredLang: String,
    ) {
        val maxValData = maxOf(
            data.maxOfOrNull { maxOf(it.second, it.third) } ?: 1.0,
            1.0,
        ).toFloat()
        val (step, niceMax, gridSteps) = calculateNiceScale(maxValData)

        val plotLeft = rect.left + 12f
        val plotRight = rect.right - 38f
        val plotTop = rect.top + 16f
        val plotBottom = rect.bottom - 24f
        val effectiveWidth = plotRight - plotLeft
        val effectiveHeight = plotBottom - plotTop

        drawHorizontalGridAndRightAxis(
            canvas,
            plotLeft,
            plotRight,
            plotTop,
            plotBottom,
            step,
            gridSteps
        )

        val stepX = if (data.size > 1) effectiveWidth / (data.size - 1) else 0f
        val points1 = data.mapIndexed { index, triple ->
            val x = plotLeft + (if (data.size == 1) effectiveWidth / 2f else index * stepX)
            val y = plotBottom - (triple.second.toFloat() / niceMax) * effectiveHeight
            Pair(x, y)
        }
        val points2 = data.mapIndexed { index, triple ->
            val x = plotLeft + (if (data.size == 1) effectiveWidth / 2f else index * stepX)
            val y = plotBottom - (triple.third.toFloat() / niceMax) * effectiveHeight
            Pair(x, y)
        }

        drawSmoothLine(canvas, points1, COLOR_GOLD)
        drawSmoothLine(canvas, points2, COLOR_BLUE)

        val labelStep = computeLabelStep(data.size, maxLabels = 12)
        val dotRadius = if (data.size > 25) 2.2f else 3.5f
        val valuePaint1 = Paint().apply {
            color = COLOR_TEXT_PRIMARY
            textSize = 7.5f
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }
        val valuePaint2 = Paint().apply {
            color = COLOR_TEXT_PRIMARY
            textSize = 7.5f
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }
        val datePaint = Paint().apply {
            color = COLOR_TEXT_SECONDARY
            textSize = 7.5f
            textAlign = Paint.Align.CENTER
            isAntiAlias = true
        }

        points1.forEachIndexed { index, (px, py) ->
            drawPointDot(canvas, px, py, COLOR_GOLD, dotRadius)
            if (shouldShowIndexLabel(index, data.size, labelStep)) {
                canvas.drawText(formatValue(data[index].second), px, py - 6f, valuePaint1)
            }
        }
        points2.forEachIndexed { index, (px, py) ->
            drawPointDot(canvas, px, py, COLOR_BLUE, dotRadius)
            if (shouldShowIndexLabel(index, data.size, labelStep)) {
                canvas.drawText(formatValue(data[index].third), px, py + 11f, valuePaint2)
                canvas.drawText(
                    shortDate(data[index].first, preferredLang),
                    px,
                    plotBottom + 14f,
                    datePaint,
                )
            }
        }
    }

    private fun drawHorizontalGridAndRightAxis(
        canvas: Canvas,
        plotLeft: Float,
        plotRight: Float,
        plotTop: Float,
        plotBottom: Float,
        step: Float,
        gridSteps: Int,
    ) {
        val gridPaint = Paint().apply {
            color = COLOR_GRID
            strokeWidth = 0.7f
            isAntiAlias = true
        }
        val yLabelPaint = Paint().apply {
            color = COLOR_TEXT_SECONDARY
            textSize = 7.5f
            textAlign = Paint.Align.LEFT
            isAntiAlias = true
        }
        val effectiveHeight = plotBottom - plotTop
        for (i in 0..gridSteps) {
            val ratio = i.toFloat() / gridSteps
            val y = plotBottom - ratio * effectiveHeight
            canvas.drawLine(plotLeft, y, plotRight, y, gridPaint)
            canvas.drawText((i * step).toLong().toString(), plotRight + 5f, y + 3f, yLabelPaint)
        }
    }

    private fun drawSmoothLine(
        canvas: Canvas,
        points: List<Pair<Float, Float>>,
        color: Int,
    ) {
        if (points.size <= 1) return
        val path = Path().apply {
            moveTo(points.first().first, points.first().second)
            for (i in 0 until points.size - 1) {
                val p1 = points[i]
                val p2 = points[i + 1]
                val midX = (p1.first + p2.first) / 2f
                cubicTo(midX, p1.second, midX, p2.second, p2.first, p2.second)
            }
        }
        val linePaint = Paint().apply {
            this.color = color
            style = Paint.Style.STROKE
            strokeWidth = 2.2f
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
            isAntiAlias = true
        }
        canvas.drawPath(path, linePaint)
    }

    private fun drawPointDot(canvas: Canvas, x: Float, y: Float, color: Int, radius: Float) {
        val outerPaint = Paint().apply {
            this.color = color
            style = Paint.Style.FILL
            isAntiAlias = true
        }
        val innerPaint = Paint().apply {
            this.color = Color.WHITE
            style = Paint.Style.FILL
            isAntiAlias = true
        }
        canvas.drawCircle(x, y, radius, outerPaint)
        canvas.drawCircle(x, y, radius * 0.48f, innerPaint)
    }

    private fun computeLabelStep(count: Int, maxLabels: Int): Int {
        if (count <= maxLabels) return 1
        return ceil(count.toFloat() / maxLabels.toFloat()).toInt().coerceAtLeast(1)
    }

    private fun shouldShowIndexLabel(index: Int, total: Int, step: Int): Boolean {
        if (step <= 1 || total <= 1) return true
        if (index == 0 || index == total - 1) return true
        if (index % step != 0) return false
        // Avoid colliding with the always-shown final point label
        return (total - 1 - index) >= (step + 1) / 2
    }

    private fun calculateNiceScale(maxDataVal: Float): Triple<Float, Float, Int> {
        val maxVal = maxOf(maxDataVal, 1f)
        val roughStep = maxVal / 4f
        val magnitude = 10.0.pow(floor(log10(roughStep.toDouble()))).toFloat()
        val residual = roughStep / magnitude
        val niceResidual = when {
            residual <= 1f -> 1f
            residual <= 2f -> 2f
            residual <= 2.5f -> 2.5f
            residual <= 5f -> 5f
            else -> 10f
        }
        val step = maxOf(niceResidual * magnitude, 1f)
        val actualMax = ceil(maxVal / step) * step
        val actualSteps = maxOf((actualMax / step + 0.5f).toInt(), 1)
        return Triple(step, actualMax, actualSteps)
    }

    private fun formatValue(value: Double): String {
        return if (value % 1.0 == 0.0) {
            value.toLong().toString()
        } else {
            DecimalFormat("#.##", DecimalFormatSymbols.getInstance(Locale.US)).format(value)
        }
    }

    private fun shortDate(dateStr: String, preferredLang: String): String {
        if (dateStr.length < 4) return dateStr
        val iso = DateUtil.toIsoDate(dateStr, preferredLang)
        try {
            val parts = iso.split("-")
            if (parts.size >= 3) {
                val month = parts[1]
                val day = parts[2]
                return when {
                    preferredLang.startsWith("de", ignoreCase = true) -> "$day.$month."
                    preferredLang.startsWith("es", ignoreCase = true) ||
                            preferredLang.startsWith("fr", ignoreCase = true) -> "$day/$month"

                    else -> "$month/$day"
                }
            }
        } catch (_: Exception) {
        }
        return dateStr
    }

    private fun truncateText(paint: Paint, text: String, maxWidth: Float): String {
        if (paint.measureText(text) <= maxWidth) return text
        var truncated = text
        while (truncated.isNotEmpty() && paint.measureText("$truncated...") > maxWidth) {
            truncated = truncated.dropLast(1)
        }
        return "$truncated..."
    }
}
