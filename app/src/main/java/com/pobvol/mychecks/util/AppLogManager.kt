/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import android.content.ContentUris
import android.content.ContentValues
import android.content.Context
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Persistent CSV Import Log stored in the import directory
 * (`Download/pobvolMyChecks/import/CSV-Import-Log.log`).
 * Uses the confirmed SAF export folder via [AppStorageManager] when available and falls back
 * to MediaStore Downloads / direct external storage (and internal storage only as a last resort).
 */
object AppLogManager {

    const val LOG_FILE_NAME = "CSV-Import-Log.log"
    private const val LEGACY_INTERNAL_LOG_FILE_NAME = "mychecks_app.log"

    // Use application/octet-stream so SAF / MediaStore do not auto-append ".txt" to ".log".
    private const val MIME_TYPE_LOG = "application/octet-stream"
    private const val MAX_LOG_BYTES = 200_000L
    private const val MAX_KEPT_LINES = 1500

    private val duplicateRegex =
        Regex(
            """^CSV-Import-Log(\s*\(\d+\)\.log|\.log\.txt|\.log\s*\(\d+\)\.txt)$""",
            RegexOption.IGNORE_CASE
        )

    enum class Level {
        INFO,
        WARN,
        ERROR,
    }

    private val lock = Any()

    fun getDisplayLogPath(context: Context): String {
        val rootPath = AppStorageManager.getDisplayFolderPath(context)
        return "$rootPath/${AppStorageManager.SUBFOLDER_IMPORT}/$LOG_FILE_NAME"
    }

    private fun getDirectExternalLogFile(): File = File(
        File(
            File(
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
                AppStorageManager.DEFAULT_ROOT_FOLDER_NAME,
            ),
            AppStorageManager.SUBFOLDER_IMPORT,
        ),
        LOG_FILE_NAME,
    )

    private fun getFallbackInternalLogFile(context: Context): File =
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
                val existing = readLogLocked(context)
                val combined = trimContent(existing + line)
                writeLogLocked(context, combined.toByteArray(Charsets.UTF_8))
            } catch (_: Exception) {
            }
        }
    }

    fun readLog(context: Context): String {
        synchronized(lock) {
            return readLogLocked(context)
        }
    }

    fun clearLog(context: Context): Boolean {
        synchronized(lock) {
            return try {
                val written = writeLogLocked(context, ByteArray(0))
                try {
                    val internalFile = getFallbackInternalLogFile(context)
                    if (internalFile.exists()) {
                        internalFile.writeText("", Charsets.UTF_8)
                    }
                    val legacyFile =
                        File(context.applicationContext.filesDir, LEGACY_INTERNAL_LOG_FILE_NAME)
                    if (legacyFile.exists()) {
                        legacyFile.delete()
                    }
                } catch (_: Exception) {
                }
                written
            } catch (_: Exception) {
                false
            }
        }
    }

    internal fun trimContent(content: String): String {
        if (content.toByteArray(Charsets.UTF_8).size <= MAX_LOG_BYTES) return content
        val lines = content.split('\n').filter { it.isNotEmpty() }
        return if (lines.size > MAX_KEPT_LINES) {
            lines.takeLast(MAX_KEPT_LINES).joinToString("\n", postfix = "\n")
        } else {
            content
        }
    }

    private fun readLogLocked(context: Context): String {
        // 1. Confirmed SAF folder: <exportFolder>/import/CSV-Import-Log.log
        if (AppStorageManager.hasValidConfirmedFolder(context)) {
            val safBytes = AppStorageManager.readSubfolderFileBytes(
                context = context,
                subFolder = AppStorageManager.SUBFOLDER_IMPORT,
                fileName = LOG_FILE_NAME,
            )
            if (safBytes != null) {
                return safBytes.toString(Charsets.UTF_8)
            }
        }

        // 2. Fallback: MediaStore Downloads or direct Download/pobvolMyChecks/import/CSV-Import-Log.log
        val fallbackBytes = readFromMediaStoreOrExternal(context)
        if (fallbackBytes != null) {
            return fallbackBytes.toString(Charsets.UTF_8)
        }

        // 3. Last resort: internal fallback file (only if external storage was unavailable)
        return try {
            val file = getFallbackInternalLogFile(context)
            if (file.exists()) file.readText(Charsets.UTF_8) else ""
        } catch (_: Exception) {
            ""
        }
    }

    private fun writeLogLocked(context: Context, bytes: ByteArray): Boolean {
        // 1. Confirmed SAF folder: <exportFolder>/import/CSV-Import-Log.log
        val safUri = AppStorageManager.writeFile(
            context = context,
            subFolder = AppStorageManager.SUBFOLDER_IMPORT,
            fileName = LOG_FILE_NAME,
            mimeType = MIME_TYPE_LOG,
            bytes = bytes,
            cleanDuplicatePredicate = { name -> duplicateRegex.matches(name) },
        )
        if (safUri != null) return true

        // 2. Fallback: MediaStore Downloads (API 29+) or direct file (API < 29)
        if (writeToMediaStoreOrExternal(context, bytes)) return true

        // 3. Last resort: internal fallback file
        return try {
            val file = getFallbackInternalLogFile(context)
            file.parentFile?.mkdirs()
            file.writeBytes(bytes)
            true
        } catch (_: Exception) {
            false
        }
    }

    private fun importRelativePath(): String =
        "${Environment.DIRECTORY_DOWNLOADS}/${AppStorageManager.DEFAULT_ROOT_FOLDER_NAME}/${AppStorageManager.SUBFOLDER_IMPORT}"

    private fun writeToMediaStoreOrExternal(context: Context, bytes: ByteArray): Boolean {
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val resolver = context.contentResolver
                val relativePath = importRelativePath()

                // Remove existing entry owned by this app so we overwrite cleanly without (1)
                try {
                    resolver.query(
                        MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                        arrayOf(MediaStore.MediaColumns._ID),
                        "${MediaStore.MediaColumns.DISPLAY_NAME} = ? AND ${MediaStore.MediaColumns.RELATIVE_PATH} LIKE ?",
                        arrayOf(LOG_FILE_NAME, "$relativePath%"),
                        null,
                    )?.use { cursor ->
                        val idIdx = cursor.getColumnIndex(MediaStore.MediaColumns._ID)
                        while (cursor.moveToNext()) {
                            if (idIdx >= 0) {
                                val existingUri = ContentUris.withAppendedId(
                                    MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                                    cursor.getLong(idIdx),
                                )
                                try {
                                    resolver.delete(existingUri, null, null)
                                } catch (_: Exception) {
                                }
                            }
                        }
                    }
                } catch (_: Exception) {
                }

                val values = ContentValues().apply {
                    put(MediaStore.MediaColumns.DISPLAY_NAME, LOG_FILE_NAME)
                    put(MediaStore.MediaColumns.MIME_TYPE, MIME_TYPE_LOG)
                    put(MediaStore.MediaColumns.RELATIVE_PATH, relativePath)
                }
                val uri =
                    resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
                        ?: return false
                resolver.openOutputStream(uri, "wt")?.use { out ->
                    out.write(bytes)
                    out.flush()
                    true
                } ?: false
            } else {
                val file = getDirectExternalLogFile()
                file.parentFile?.mkdirs()
                file.writeBytes(bytes)
                true
            }
        } catch (_: Exception) {
            false
        }
    }

    private fun readFromMediaStoreOrExternal(context: Context): ByteArray? {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            try {
                val resolver = context.contentResolver
                val relativePath = importRelativePath()
                resolver.query(
                    MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                    arrayOf(MediaStore.MediaColumns._ID),
                    "${MediaStore.MediaColumns.DISPLAY_NAME} = ? AND ${MediaStore.MediaColumns.RELATIVE_PATH} LIKE ?",
                    arrayOf(LOG_FILE_NAME, "$relativePath%"),
                    "${MediaStore.MediaColumns.DATE_MODIFIED} DESC",
                )?.use { cursor ->
                    if (cursor.moveToFirst()) {
                        val idIdx = cursor.getColumnIndex(MediaStore.MediaColumns._ID)
                        if (idIdx >= 0) {
                            val uri = ContentUris.withAppendedId(
                                MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                                cursor.getLong(idIdx),
                            )
                            val bytes = resolver.openInputStream(uri)?.use { it.readBytes() }
                            if (bytes != null) return bytes
                        }
                    }
                }
            } catch (_: Exception) {
            }
        }

        return try {
            val file = getDirectExternalLogFile()
            if (file.exists() && file.isFile && file.canRead()) {
                file.readBytes()
            } else {
                null
            }
        } catch (_: Exception) {
            null
        }
    }
}
