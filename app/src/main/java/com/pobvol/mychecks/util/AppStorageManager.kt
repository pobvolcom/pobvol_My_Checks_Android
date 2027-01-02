/*
 *  Copyright © Volker Pobloth, pobvol Software Services. Developed with Google Android Studio and Gemini
 */

package com.pobvol.mychecks.util

import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.DocumentsContract
import android.provider.MediaStore
import androidx.core.content.edit
import androidx.core.net.toUri
import androidx.documentfile.provider.DocumentFile
import java.io.File
import java.util.concurrent.ConcurrentHashMap

object AppStorageManager {

    const val DEFAULT_ROOT_FOLDER_NAME = "pobvolMyChecks"
    const val SUBFOLDER_PDF = "pdf"
    const val SUBFOLDER_SQL = "sql"
    const val SUBFOLDER_PICTURES = "pictures"
    const val SUBFOLDER_DOCUMENTS = "documents"
    const val SUBFOLDER_DB_BACKUP = "dbbackup"
    const val SUBFOLDER_IMPORT = "import"

    private const val PREFS_NAME = "my_checks_prefs"
    private const val KEY_EXPORT_FOLDER_URI = "saved_export_folder_uri"
    private const val FOLDER_MARKER_FILE = "README.txt"

    val ALL_SUBFOLDERS = listOf(
        SUBFOLDER_PDF,
        SUBFOLDER_SQL,
        SUBFOLDER_PICTURES,
        SUBFOLDER_DOCUMENTS,
        SUBFOLDER_DB_BACKUP,
        SUBFOLDER_IMPORT,
    )

    class PendingImportFile(
        val name: String,
        val bytes: ByteArray,
        val safUri: Uri? = null,
        val directFile: File? = null,
    )

    private val CHILD_PROJECTION = arrayOf(
        DocumentsContract.Document.COLUMN_DOCUMENT_ID,
        DocumentsContract.Document.COLUMN_DISPLAY_NAME,
        DocumentsContract.Document.COLUMN_MIME_TYPE,
        DocumentsContract.Document.COLUMN_SIZE,
        DocumentsContract.Document.COLUMN_LAST_MODIFIED,
    )

    private data class SafDocEntry(
        val documentId: String,
        val uri: Uri,
        val name: String,
        val mimeType: String,
        val size: Long,
        val lastModified: Long,
    ) {
        val isDirectory: Boolean
            get() = mimeType == DocumentsContract.Document.MIME_TYPE_DIR
        val isFile: Boolean
            get() = !isDirectory
    }

    @Volatile
    private var cachedTreeUriStr: String? = null

    private val subfolderDocIdCache = ConcurrentHashMap<String, String>()

    private fun ensureCacheMatchesTree(treeUri: Uri) {
        val uriStr = treeUri.toString()
        if (cachedTreeUriStr != uriStr) {
            synchronized(this) {
                if (cachedTreeUriStr != uriStr) {
                    subfolderDocIdCache.clear()
                    cachedTreeUriStr = uriStr
                }
            }
        }
    }

    private fun hasPersistedReadWriteGrant(context: Context, uri: Uri): Boolean {
        return try {
            context.contentResolver.persistedUriPermissions.any { perm ->
                perm.uri == uri && perm.isReadPermission && perm.isWritePermission
            }
        } catch (_: Exception) {
            false
        }
    }

    private fun getActiveTreeUri(context: Context): Uri? {
        val uri = getSavedTreeUri(context) ?: return null
        if (!hasPersistedReadWriteGrant(context, uri)) return null
        ensureCacheMatchesTree(uri)
        return uri
    }

    /**
     * Fetches all direct children of [parentDocId] in a single `ContentResolver.query()` IPC call
     * instead of `DocumentFile.listFiles()` which performs 3-4 IPC calls per child file.
     * Returns `null` if the query fails (for example if the folder was deleted externally).
     */
    private fun queryChildren(
        context: Context,
        treeUri: Uri,
        parentDocId: String,
    ): List<SafDocEntry>? {
        val childrenUri = DocumentsContract.buildChildDocumentsUriUsingTree(treeUri, parentDocId)
        return try {
            val result = ArrayList<SafDocEntry>()
            context.contentResolver.query(
                childrenUri,
                CHILD_PROJECTION,
                null,
                null,
                null,
            )?.use { cursor ->
                val idIdx = cursor.getColumnIndex(DocumentsContract.Document.COLUMN_DOCUMENT_ID)
                val nameIdx = cursor.getColumnIndex(DocumentsContract.Document.COLUMN_DISPLAY_NAME)
                val mimeIdx = cursor.getColumnIndex(DocumentsContract.Document.COLUMN_MIME_TYPE)
                val sizeIdx = cursor.getColumnIndex(DocumentsContract.Document.COLUMN_SIZE)
                val modIdx = cursor.getColumnIndex(DocumentsContract.Document.COLUMN_LAST_MODIFIED)

                while (cursor.moveToNext()) {
                    if (idIdx < 0 || nameIdx < 0) continue
                    val docId = cursor.getString(idIdx) ?: continue
                    val name = cursor.getString(nameIdx) ?: continue
                    val mime = if (mimeIdx >= 0 && !cursor.isNull(mimeIdx)) {
                        cursor.getString(mimeIdx) ?: ""
                    } else {
                        ""
                    }
                    val size = if (sizeIdx >= 0 && !cursor.isNull(sizeIdx)) {
                        cursor.getLong(sizeIdx)
                    } else {
                        0L
                    }
                    val lastMod = if (modIdx >= 0 && !cursor.isNull(modIdx)) {
                        cursor.getLong(modIdx)
                    } else {
                        0L
                    }
                    val docUri = DocumentsContract.buildDocumentUriUsingTree(treeUri, docId)
                    result.add(
                        SafDocEntry(
                            documentId = docId,
                            uri = docUri,
                            name = name,
                            mimeType = mime,
                            size = size,
                            lastModified = lastMod,
                        )
                    )
                }
            } ?: return null
            result
        } catch (_: Exception) {
            null
        }
    }

    private fun getOrCreateSubfolderDocId(
        context: Context,
        treeUri: Uri,
        subFolder: String,
        forceRefresh: Boolean = false,
    ): String? {
        ensureCacheMatchesTree(treeUri)
        val key = subFolder.lowercase()
        if (!forceRefresh) {
            subfolderDocIdCache[key]?.let { return it }
        } else {
            subfolderDocIdCache.remove(key)
        }

        val rootDocId = try {
            DocumentsContract.getTreeDocumentId(treeUri)
        } catch (_: Exception) {
            return null
        }

        val rootChildren = queryChildren(context, treeUri, rootDocId) ?: return null
        rootChildren.forEach { entry ->
            if (entry.isDirectory) {
                subfolderDocIdCache[entry.name.lowercase()] = entry.documentId
            }
        }

        subfolderDocIdCache[key]?.let { return it }

        val rootDocUri = DocumentsContract.buildDocumentUriUsingTree(treeUri, rootDocId)
        val createdUri = try {
            DocumentsContract.createDocument(
                context.contentResolver,
                rootDocUri,
                DocumentsContract.Document.MIME_TYPE_DIR,
                subFolder,
            )
        } catch (_: Exception) {
            null
        } ?: return null

        val createdDocId = try {
            DocumentsContract.getDocumentId(createdUri)
        } catch (_: Exception) {
            return null
        }
        subfolderDocIdCache[key] = createdDocId
        return createdDocId
    }

    private fun querySubfolderChildren(
        context: Context,
        treeUri: Uri,
        subFolder: String,
    ): Pair<String, List<SafDocEntry>>? {
        val docId = getOrCreateSubfolderDocId(context, treeUri, subFolder) ?: return null
        val children = queryChildren(context, treeUri, docId)
        if (children != null) {
            return docId to children
        }
        // Retry once in case the cached subfolder was deleted externally
        val refreshedDocId = getOrCreateSubfolderDocId(
            context = context,
            treeUri = treeUri,
            subFolder = subFolder,
            forceRefresh = true,
        ) ?: return null
        val refreshedChildren = queryChildren(context, treeUri, refreshedDocId) ?: return null
        return refreshedDocId to refreshedChildren
    }

    private fun writeIntoDirectory(
        context: Context,
        treeUri: Uri,
        parentDocId: String,
        existingEntries: List<SafDocEntry>,
        fileName: String,
        mimeType: String,
        bytes: ByteArray,
        cleanDuplicatePredicate: ((String) -> Boolean)?,
    ): Uri? {
        val resolver = context.contentResolver

        if (cleanDuplicatePredicate != null) {
            existingEntries.forEach { entry ->
                if (entry.isFile &&
                    !entry.name.equals(fileName, ignoreCase = true) &&
                    cleanDuplicatePredicate(entry.name)
                ) {
                    try {
                        DocumentsContract.deleteDocument(resolver, entry.uri)
                    } catch (_: Exception) {
                    }
                }
            }
        }

        val existing = existingEntries.firstOrNull {
            it.isFile && it.name.equals(fileName, ignoreCase = true)
        }

        if (existing != null) {
            val overwritten = try {
                resolver.openOutputStream(existing.uri, "wt")?.use { out ->
                    out.write(bytes)
                    out.flush()
                    true
                } ?: false
            } catch (_: Exception) {
                false
            }
            if (overwritten) {
                return existing.uri
            }
            try {
                DocumentsContract.deleteDocument(resolver, existing.uri)
            } catch (_: Exception) {
            }
        }

        val parentDocUri = DocumentsContract.buildDocumentUriUsingTree(treeUri, parentDocId)
        val createdUri = try {
            DocumentsContract.createDocument(resolver, parentDocUri, mimeType, fileName)
        } catch (_: Exception) {
            null
        } ?: return null

        val written = try {
            resolver.openOutputStream(createdUri, "wt")?.use { out ->
                out.write(bytes)
                out.flush()
                true
            } ?: false
        } catch (_: Exception) {
            false
        }
        return if (written) createdUri else null
    }

    fun getSavedTreeUri(context: Context): Uri? {
        val uriStr = try {
            context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
                .getString(KEY_EXPORT_FOLDER_URI, null)
        } catch (_: Exception) {
            null
        }
        return uriStr?.takeIf { it.isNotBlank() }?.toUri()
    }

    fun hasValidConfirmedFolder(context: Context, uriString: String? = null): Boolean {
        val uri = uriString?.takeIf { it.isNotBlank() }?.toUri() ?: getSavedTreeUri(context)
        ?: return false

        return hasPersistedReadWriteGrant(context, uri) && try {
            val root = DocumentFile.fromTreeUri(context, uri)
            root != null && root.exists() && root.isDirectory && root.canWrite()
        } catch (_: Exception) {
            false
        }
    }

    fun getDisplayFolderPath(context: Context, uriString: String? = null): String {
        val uri = uriString?.takeIf { it.isNotBlank() }?.toUri() ?: getSavedTreeUri(context)
        ?: return "${Environment.DIRECTORY_DOWNLOADS}/$DEFAULT_ROOT_FOLDER_NAME"

        return try {
            val docId = DocumentsContract.getTreeDocumentId(uri)
            when {
                docId.startsWith("primary:") -> docId.removePrefix("primary:").ifBlank {
                    "${Environment.DIRECTORY_DOWNLOADS}/$DEFAULT_ROOT_FOLDER_NAME"
                }

                docId.contains(":") -> docId.replace(":", "/")
                else -> DocumentFile.fromTreeUri(context, uri)?.name
                    ?: "${Environment.DIRECTORY_DOWNLOADS}/$DEFAULT_ROOT_FOLDER_NAME"
            }
        } catch (_: Exception) {
            DocumentFile.fromTreeUri(context, uri)?.name
                ?: "${Environment.DIRECTORY_DOWNLOADS}/$DEFAULT_ROOT_FOLDER_NAME"
        }
    }

    /**
     * Ensures `/Download/pobvolMyChecks/` exists on disk before launching Android's
     * system folder picker so the user sees the folder immediately and only has to confirm it.
     */
    fun ensureDefaultDownloadFolderExists(context: Context) {
        try {
            val targetDir = File(
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
                DEFAULT_ROOT_FOLDER_NAME,
            )
            if (targetDir.exists() && targetDir.isDirectory) return

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val resolver = context.contentResolver
                val relativePath = "${Environment.DIRECTORY_DOWNLOADS}/$DEFAULT_ROOT_FOLDER_NAME"
                val alreadyHasMarker = resolver.query(
                    MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                    arrayOf(MediaStore.MediaColumns._ID),
                    "${MediaStore.MediaColumns.DISPLAY_NAME} = ? AND ${MediaStore.MediaColumns.RELATIVE_PATH} LIKE ?",
                    arrayOf(FOLDER_MARKER_FILE, "$relativePath%"),
                    null,
                )?.use { it.count > 0 } == true

                if (!alreadyHasMarker) {
                    val values = ContentValues().apply {
                        put(MediaStore.MediaColumns.DISPLAY_NAME, FOLDER_MARKER_FILE)
                        put(MediaStore.MediaColumns.MIME_TYPE, "text/plain")
                        put(MediaStore.MediaColumns.RELATIVE_PATH, relativePath)
                    }
                    val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
                    if (uri != null) {
                        resolver.openOutputStream(uri)?.use { out ->
                            out.write(
                                "My Checks export folder (pdf, sql, pictures, documents, dbbackup, import).\n"
                                    .toByteArray()
                            )
                        }
                    }
                }
            } else {
                targetDir.mkdirs()
            }
        } catch (_: Exception) {
        }
    }

    fun buildDefaultInitialPickerUri(): Uri = DocumentsContract.buildDocumentUri(
        "com.android.externalstorage.documents",
        "primary:${Environment.DIRECTORY_DOWNLOADS}/$DEFAULT_ROOT_FOLDER_NAME",
    )

    fun persistAndPrepareConfirmedFolder(context: Context, treeUri: Uri): Boolean {
        return try {
            val flags = Intent.FLAG_GRANT_READ_URI_PERMISSION or
                    Intent.FLAG_GRANT_WRITE_URI_PERMISSION
            context.contentResolver.takePersistableUriPermission(treeUri, flags)

            val root = DocumentFile.fromTreeUri(context, treeUri) ?: return false
            if (!root.exists() || !root.isDirectory || !root.canWrite()) return false

            try {
                context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit {
                    putString(KEY_EXPORT_FOLDER_URI, treeUri.toString())
                }
            } catch (_: Exception) {
            }

            synchronized(this) {
                subfolderDocIdCache.clear()
                cachedTreeUriStr = treeUri.toString()
            }

            ensureAllSubfoldersExist(context, treeUri)
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    fun ensureAllSubfoldersExist(context: Context, treeUri: Uri? = null) {
        val uri = treeUri ?: getActiveTreeUri(context) ?: return
        ensureCacheMatchesTree(uri)

        val rootDocId = try {
            DocumentsContract.getTreeDocumentId(uri)
        } catch (_: Exception) {
            return
        }

        val existing = queryChildren(context, uri, rootDocId) ?: return
        existing.forEach { entry ->
            if (entry.isDirectory) {
                subfolderDocIdCache[entry.name.lowercase()] = entry.documentId
            }
        }

        val rootDocUri = DocumentsContract.buildDocumentUriUsingTree(uri, rootDocId)
        ALL_SUBFOLDERS.forEach { folderName ->
            val key = folderName.lowercase()
            if (!subfolderDocIdCache.containsKey(key)) {
                try {
                    val created = DocumentsContract.createDocument(
                        context.contentResolver,
                        rootDocUri,
                        DocumentsContract.Document.MIME_TYPE_DIR,
                        folderName,
                    )
                    if (created != null) {
                        subfolderDocIdCache[key] = DocumentsContract.getDocumentId(created)
                    }
                } catch (_: Exception) {
                }
            }
        }
    }

    /**
     * Writes [bytes] into [subFolder]/[fileName] inside the confirmed SAF tree,
     * overwriting an existing file in place (`"wt"`) and optionally removing stale duplicates.
     * Returns the written file's [Uri], or `null` if no confirmed SAF folder is active.
     */
    fun writeFile(
        context: Context,
        subFolder: String,
        fileName: String,
        mimeType: String,
        bytes: ByteArray,
        cleanDuplicatePredicate: ((String) -> Boolean)? = null,
    ): Uri? {
        val treeUri = getActiveTreeUri(context) ?: return null
        val (subDocId, existingEntries) = querySubfolderChildren(context, treeUri, subFolder)
            ?: return null

        return try {
            val targetUri = writeIntoDirectory(
                context = context,
                treeUri = treeUri,
                parentDocId = subDocId,
                existingEntries = existingEntries,
                fileName = fileName,
                mimeType = mimeType,
                bytes = bytes,
                cleanDuplicatePredicate = cleanDuplicatePredicate,
            )

            if (targetUri != null) {
                updateCacheMirror(context, subFolder, fileName, bytes)
            }
            targetUri
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    /**
     * Writes [bytes] directly into the root of the confirmed SAF export folder as [fileName],
     * overwriting an existing file in place (`"wt"`) and optionally removing stale duplicates.
     * Returns the written file's [Uri], or `null` if no confirmed SAF folder is active.
     */
    fun writeRootFile(
        context: Context,
        fileName: String,
        mimeType: String,
        bytes: ByteArray,
        cleanDuplicatePredicate: ((String) -> Boolean)? = null,
    ): Uri? {
        val treeUri = getActiveTreeUri(context) ?: return null
        val rootDocId = try {
            DocumentsContract.getTreeDocumentId(treeUri)
        } catch (_: Exception) {
            return null
        }
        val existingEntries = queryChildren(context, treeUri, rootDocId) ?: return null

        return try {
            writeIntoDirectory(
                context = context,
                treeUri = treeUri,
                parentDocId = rootDocId,
                existingEntries = existingEntries,
                fileName = fileName,
                mimeType = mimeType,
                bytes = bytes,
                cleanDuplicatePredicate = cleanDuplicatePredicate,
            )
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    /**
     * Reads [fileName] directly from the root of the confirmed SAF export folder.
     * Returns `null` if no confirmed SAF folder is active or the file does not exist.
     */
    fun readRootFileBytes(
        context: Context,
        fileName: String,
    ): ByteArray? {
        val treeUri = getActiveTreeUri(context) ?: return null
        val rootDocId = try {
            DocumentsContract.getTreeDocumentId(treeUri)
        } catch (_: Exception) {
            return null
        }
        val entries = queryChildren(context, treeUri, rootDocId) ?: return null

        return try {
            val doc = entries.firstOrNull {
                it.isFile && it.name.equals(fileName, ignoreCase = true)
            } ?: return null

            context.contentResolver.openInputStream(doc.uri)?.use { input ->
                input.readBytes()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    /**
     * Reads [fileName] from [subFolder] inside the confirmed SAF export folder.
     * Returns `null` if no confirmed SAF folder is active or the file does not exist.
     */
    fun readSubfolderFileBytes(
        context: Context,
        subFolder: String,
        fileName: String,
    ): ByteArray? {
        val treeUri = getActiveTreeUri(context) ?: return null
        val (_, entries) = querySubfolderChildren(context, treeUri, subFolder) ?: return null

        return try {
            val doc = entries.firstOrNull {
                it.isFile && it.name.equals(fileName, ignoreCase = true)
            } ?: return null

            context.contentResolver.openInputStream(doc.uri)?.use { input ->
                input.readBytes()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    /**
     * Copies a file from the confirmed SAF subfolder into a local cache mirror so APIs
     * requiring a `java.io.File` (Coil, BitmapFactory, PdfRenderer, FileProvider) work seamlessly.
     */
    fun materializeToCacheFile(
        context: Context,
        subFolder: String,
        fileName: String,
    ): File? {
        val treeUri = getActiveTreeUri(context) ?: return null
        val (_, entries) = querySubfolderChildren(context, treeUri, subFolder) ?: return null

        return try {
            val doc = entries.firstOrNull {
                it.isFile && it.name.equals(fileName, ignoreCase = true)
            } ?: return null

            val cacheFile = getCacheMirrorFile(context, subFolder, fileName)
            val docLen = doc.size
            val docMod = doc.lastModified
            if (cacheFile.exists() &&
                cacheFile.length() > 0 &&
                (docLen <= 0L || cacheFile.length() == docLen) &&
                (docMod <= 0L || cacheFile.lastModified() >= docMod)
            ) {
                return cacheFile
            }

            cacheFile.parentFile?.mkdirs()
            val copied = context.contentResolver.openInputStream(doc.uri)?.use { input ->
                cacheFile.outputStream().use { output ->
                    input.copyTo(output)
                }
                true
            } ?: false

            if (copied && cacheFile.exists() && cacheFile.length() > 0) {
                if (docMod > 0L) {
                    cacheFile.setLastModified(docMod)
                }
                cacheFile
            } else {
                null
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun listFileNamesInSubfolder(context: Context, subFolder: String): Set<String>? {
        val treeUri = getActiveTreeUri(context) ?: return null
        val (_, entries) = querySubfolderChildren(context, treeUri, subFolder) ?: return null
        return entries
            .asSequence()
            .filter { it.isFile && it.size > 0L }
            .map { it.name }
            .toSet()
    }

    fun findLatestBackupToCache(context: Context): File? {
        val treeUri = getActiveTreeUri(context) ?: return null
        val rootDocId = try {
            DocumentsContract.getTreeDocumentId(treeUri)
        } catch (_: Exception) {
            return null
        }

        return try {
            val candidates = ArrayList<SafDocEntry>()

            querySubfolderChildren(context, treeUri, SUBFOLDER_DB_BACKUP)?.second
                ?.filter { it.isFile && it.name.endsWith(".sqlite3", ignoreCase = true) }
                ?.let { candidates.addAll(it) }

            queryChildren(context, treeUri, rootDocId)
                ?.filter { it.isFile && it.name.endsWith(".sqlite3", ignoreCase = true) }
                ?.let { candidates.addAll(it) }

            val latest = candidates.maxByOrNull { it.lastModified } ?: return null
            val cacheFile = File(context.cacheDir, "saf_import_latest.sqlite3")
            val copied = context.contentResolver.openInputStream(latest.uri)?.use { input ->
                cacheFile.outputStream().use { output -> input.copyTo(output) }
                true
            } ?: false

            if (copied && cacheFile.exists() && cacheFile.length() > 0) cacheFile else null
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    fun clearSubfolderFiles(context: Context, subFolder: String): Boolean {
        val treeUri = getActiveTreeUri(context) ?: return false
        val (_, entries) = querySubfolderChildren(context, treeUri, subFolder) ?: return false
        return try {
            val resolver = context.contentResolver
            entries.forEach { entry ->
                if (entry.isFile) {
                    try {
                        DocumentsContract.deleteDocument(resolver, entry.uri)
                    } catch (_: Exception) {
                    }
                }
            }
            val mirrorDir = File(File(context.cacheDir, "saf_cache"), subFolder)
            if (mirrorDir.exists()) {
                mirrorDir.listFiles()?.forEach { it.delete() }
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    fun getDisplayImportFolderPath(context: Context, folderUri: String? = null): String {
        val rootPath = getDisplayFolderPath(context, folderUri)
        return "$rootPath/$SUBFOLDER_IMPORT"
    }

    /**
     * Lists the filenames of all pending `*.csv` files in the `import` subfolder (ignoring
     * `*.csv.done` and other extensions), sorted alphabetically, without reading file contents.
     * Uses the confirmed SAF folder when available and falls back to the direct
     * `Download/pobvolMyChecks/import` directory otherwise.
     */
    fun listPendingImportCsvFileNames(context: Context): List<String> {
        val treeUri = getActiveTreeUri(context)
        if (treeUri != null) {
            val (_, entries) = querySubfolderChildren(context, treeUri, SUBFOLDER_IMPORT)
                ?: return emptyList()
            return entries
                .asSequence()
                .filter { it.isFile && it.name.endsWith(".csv", ignoreCase = true) }
                .map { it.name }
                .sortedBy { it.lowercase() }
                .toList()
        }

        val directImportDir = File(
            File(
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
                DEFAULT_ROOT_FOLDER_NAME,
            ),
            SUBFOLDER_IMPORT,
        )
        if (!directImportDir.exists() || !directImportDir.isDirectory) return emptyList()

        return try {
            directImportDir.listFiles()
                ?.asSequence()
                ?.filter { it.isFile && it.name.endsWith(".csv", ignoreCase = true) }
                ?.map { it.name }
                ?.sortedBy { it.lowercase() }
                ?.toList()
                ?: emptyList()
        } catch (_: Exception) {
            emptyList()
        }
    }

    /**
     * Lists all pending `*.csv` files in the `import` subfolder (ignoring `*.csv.done` and
     * other extensions), sorted alphabetically by filename.
     * Uses the confirmed SAF folder when available and falls back to the direct
     * `Download/pobvolMyChecks/import` directory otherwise.
     */
    fun listPendingImportCsvFiles(context: Context): List<PendingImportFile> {
        val treeUri = getActiveTreeUri(context)
        if (treeUri != null) {
            val (_, entries) = querySubfolderChildren(context, treeUri, SUBFOLDER_IMPORT)
                ?: return emptyList()
            return entries
                .asSequence()
                .filter { it.isFile && it.name.endsWith(".csv", ignoreCase = true) }
                .sortedBy { it.name.lowercase() }
                .mapNotNull { entry ->
                    try {
                        val bytes = context.contentResolver.openInputStream(entry.uri)?.use {
                            it.readBytes()
                        } ?: return@mapNotNull null
                        PendingImportFile(
                            name = entry.name,
                            bytes = bytes,
                            safUri = entry.uri,
                            directFile = null,
                        )
                    } catch (_: Exception) {
                        null
                    }
                }
                .toList()
        }

        val directImportDir = File(
            File(
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
                DEFAULT_ROOT_FOLDER_NAME,
            ),
            SUBFOLDER_IMPORT,
        )
        if (!directImportDir.exists() || !directImportDir.isDirectory) return emptyList()

        return try {
            directImportDir.listFiles()
                ?.asSequence()
                ?.filter { it.isFile && it.name.endsWith(".csv", ignoreCase = true) }
                ?.sortedBy { it.name.lowercase() }
                ?.mapNotNull { file ->
                    try {
                        PendingImportFile(
                            name = file.name,
                            bytes = file.readBytes(),
                            safUri = null,
                            directFile = file,
                        )
                    } catch (_: Exception) {
                        null
                    }
                }
                ?.toList()
                ?: emptyList()
        } catch (_: Exception) {
            emptyList()
        }
    }

    /**
     * Renames a processed CSV file `<name>.csv` to `<name>.csv.done` inside `import/`.
     * Replaces any existing `<name>.csv.done` to avoid duplicate numbered suffixes.
     */
    fun markImportCsvFileDone(context: Context, file: PendingImportFile): Boolean {
        val targetName = "${file.name}.done"

        val safUri = file.safUri
        if (safUri != null) {
            val resolver = context.contentResolver
            val treeUri = getActiveTreeUri(context)
            if (treeUri != null) {
                querySubfolderChildren(context, treeUri, SUBFOLDER_IMPORT)?.second
                    ?.firstOrNull { it.isFile && it.name.equals(targetName, ignoreCase = true) }
                    ?.let { existingDone ->
                        try {
                            DocumentsContract.deleteDocument(resolver, existingDone.uri)
                        } catch (_: Exception) {
                        }
                    }
            }

            val renamed = try {
                DocumentsContract.renameDocument(resolver, safUri, targetName) != null
            } catch (_: Exception) {
                false
            }
            if (renamed) return true

            // Fallback for DocumentsProviders that reject renameDocument: copy to .done + delete original
            val writtenUri = writeFile(
                context = context,
                subFolder = SUBFOLDER_IMPORT,
                fileName = targetName,
                mimeType = "text/plain",
                bytes = file.bytes,
            )
            return writtenUri != null && try {
                DocumentsContract.deleteDocument(resolver, safUri)
            } catch (_: Exception) {
                false
            }
        }

        val directFile = file.directFile ?: return false
        return try {
            val targetFile = File(directFile.parentFile, targetName)
            if (targetFile.exists()) {
                targetFile.delete()
            }
            if (directFile.renameTo(targetFile)) {
                true
            } else {
                targetFile.writeBytes(file.bytes)
                directFile.delete()
            }
        } catch (_: Exception) {
            false
        }
    }

    private fun getCacheMirrorFile(context: Context, subFolder: String, fileName: String): File {
        return File(File(File(context.cacheDir, "saf_cache"), subFolder), fileName)
    }

    private fun updateCacheMirror(
        context: Context,
        subFolder: String,
        fileName: String,
        bytes: ByteArray,
    ) {
        try {
            val cacheFile = getCacheMirrorFile(context, subFolder, fileName)
            cacheFile.parentFile?.mkdirs()
            cacheFile.writeBytes(bytes)
        } catch (_: Exception) {
        }
    }
}
