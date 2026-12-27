/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import android.content.Context
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Persistent local application log stored in internal app storage (`filesDir/mychecks_app.log`).
 * Used to record automatic CSV imports and other diagnostic events so users can inspect them
 * directly from the Settings menu without external tools.
 */
object AppLogManager {

    const val LOG_FILE_NAME = "mychecks_app.log"
    private const val MAX_LOG_BYTES = 200_000L
    private const val MAX_KEPT_LINES = 1500

    enum class Level {
        INFO,
        WARN,
        ERROR,
    }

    private val lock = Any()

    fun getLogFile(context: Context): File =
        File(context.applicationContext.filesDir, LOG_FILE_NAME)

    fun info(context: Context, message: String) {
        append(context, Level.INFO, message)
    }

    fun warn(context: Context, message: String) {
        append(context, Level.WARN, message)
    }

    fun error(context: Context, message: String, throwable: Throwable? = null) {
        val fullMessage = if (throwable != null) {
            val detail =
                throwable.message?.takeIf { it.isNotBlank() } ?: throwable.javaClass.simpleName
            "$message ($detail)"
        } else {
            message
        }
        append(context, Level.ERROR, fullMessage)
    }

    fun append(context: Context, level: Level, message: String) {
        val timestamp = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(Date())
        val sanitized = message.replace("\r\n", " ").replace('\n', ' ').trim()
        val line = "$timestamp [${level.name}] $sanitized\n"
        synchronized(lock) {
            try {
                val file = getLogFile(context)
                file.parentFile?.mkdirs()
                file.appendText(line, Charsets.UTF_8)
                trimIfNeededLocked(file)
            } catch (_: Exception) {
            }
        }
    }

    fun readLog(context: Context): String {
        synchronized(lock) {
            return try {
                val file = getLogFile(context)
                if (!file.exists()) "" else file.readText(Charsets.UTF_8)
            } catch (_: Exception) {
                ""
            }
        }
    }

    fun clearLog(context: Context): Boolean {
        synchronized(lock) {
            return try {
                val file = getLogFile(context)
                if (file.exists()) {
                    file.writeText("", Charsets.UTF_8)
                }
                true
            } catch (_: Exception) {
                false
            }
        }
    }

    private fun trimIfNeededLocked(file: File) {
        if (!file.exists() || file.length() <= MAX_LOG_BYTES) return
        try {
            val lines = file.readLines(Charsets.UTF_8)
            if (lines.size > MAX_KEPT_LINES) {
                val kept = lines.takeLast(MAX_KEPT_LINES)
                file.writeText(kept.joinToString("\n", postfix = "\n"), Charsets.UTF_8)
            }
        } catch (_: Exception) {
        }
    }
}
