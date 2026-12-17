/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        DeviceEntity::class,
        RecordEntity::class,
        LanguageEntity::class,
        CategoryEntity::class,
        AnswerTypeEntity::class,
        TextBlockEntity::class,
        ChecklistEntity::class,
        ChecklistQuestionEntity::class,
        ChecklistSubmissionEntity::class,
        ChecklistAnswerEntity::class,
    ],
    version = 14,
    exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun deviceDao(): DeviceDAO
    abstract fun recordDao(): RecordDAO
    abstract fun languageDao(): LanguageDAO
    abstract fun answertypeDao(): AnswerTypeDAO

    abstract fun textblockDao(): TextBlockDAO
    abstract fun categoryDao(): CategoryDAO
    abstract fun checklistDao(): ChecklistDAO
    abstract fun checklistquestionDao(): ChecklistQuestionDAO
    abstract fun checklistsubmissionDao(): ChecklistSubmissionDAO
    abstract fun checklistanswerDao(): ChecklistAnswerDAO

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null


        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = buildDatabase(context)
                INSTANCE = instance
                instance
            }
        }

        private fun buildDatabase(context: Context): AppDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "mychecksdb.sqlite3",
            )
                .addMigrations(
                    object : Migration(6, 7) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            db.execSQL("PRAGMA foreign_keys=OFF")
                            try {
                                val cursor = db.query("PRAGMA table_info(categories)")
                                var hasIcon = false
                                var hasColor = false
                                while (cursor.moveToNext()) {
                                    val nameCol = cursor.getColumnIndex("name")
                                    if (nameCol >= 0) {
                                        val colName = cursor.getString(nameCol)
                                        if (colName == "icon") hasIcon = true
                                        if (colName == "color") hasColor = true
                                    }
                                }
                                cursor.close()

                                if (!hasIcon) db.execSQL("ALTER TABLE categories ADD COLUMN icon TEXT DEFAULT NULL")
                                if (!hasColor) db.execSQL("ALTER TABLE categories ADD COLUMN color TEXT DEFAULT NULL")
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                            db.execSQL("PRAGMA foreign_keys=ON")
                        }
                    },
                    object : Migration(7, 8) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            db.execSQL("PRAGMA foreign_keys=OFF")
                            try {
                                val cursor = db.query("PRAGMA table_info(checklist_questions)")
                                var hasPos = false
                                while (cursor.moveToNext()) {
                                    val nameCol = cursor.getColumnIndex("name")
                                    if (nameCol >= 0 && cursor.getString(nameCol) == "pos") {
                                        hasPos = true
                                        break
                                    }
                                }
                                cursor.close()

                                if (!hasPos) {
                                    db.execSQL("ALTER TABLE checklist_questions ADD COLUMN pos TEXT DEFAULT NULL")
                                    db.execSQL("UPDATE checklist_questions SET pos = CAST(sortno AS TEXT) WHERE pos IS NULL OR pos = ''")
                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                            db.execSQL("PRAGMA foreign_keys=ON")
                        }
                    },
                    object : Migration(8, 9) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            db.execSQL("PRAGMA foreign_keys=OFF")
                            try {
                                val cursor = db.query("PRAGMA table_info(checklist_questions)")
                                var hasCol = false
                                while (cursor.moveToNext()) {
                                    val nameIndex = cursor.getColumnIndex("name")
                                    if (nameIndex != -1 && cursor.getString(nameIndex) == "displayInOverview") {
                                        hasCol = true
                                        break
                                    }
                                }
                                cursor.close()

                                if (!hasCol) {
                                    db.execSQL("ALTER TABLE checklist_questions ADD COLUMN displayInOverview INTEGER NOT NULL DEFAULT 0")
                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                            db.execSQL("PRAGMA foreign_keys=ON")
                        }
                    },
                    object : Migration(9, 10) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            db.execSQL("PRAGMA foreign_keys=OFF")
                            try {
                                db.execSQL("DROP INDEX IF EXISTS index_checklist_questions_checklistid")
                                db.execSQL("ALTER TABLE checklist_questions RENAME TO checklist_questions_old")
                                db.execSQL(
                                    """
                                    CREATE TABLE IF NOT EXISTS checklist_questions (
                                        id TEXT NOT NULL, 
                                        checklistid TEXT NOT NULL, 
                                        sortno INTEGER NOT NULL DEFAULT 0, 
                                        pos TEXT DEFAULT NULL, 
                                        title TEXT NOT NULL, 
                                        description TEXT DEFAULT NULL, 
                                        type TEXT NOT NULL, 
                                        options TEXT DEFAULT NULL, 
                                        required INTEGER NOT NULL DEFAULT 1, 
                                        minValue REAL DEFAULT NULL, 
                                        maxValue REAL DEFAULT NULL, 
                                        displayInOverview TEXT NOT NULL DEFAULT 'NO', 
                                        timestamp INTEGER NOT NULL DEFAULT 0, 
                                        PRIMARY KEY(id), 
                                        FOREIGN KEY(checklistid) REFERENCES checklists(id) ON UPDATE NO ACTION ON DELETE CASCADE
                                    )
                                    """.trimIndent()
                                )
                                db.execSQL("CREATE INDEX IF NOT EXISTS index_checklist_questions_checklistid ON checklist_questions (checklistid)")
                                db.execSQL(
                                    """
                                    INSERT INTO checklist_questions (id, checklistid, sortno, pos, title, description, type, options, required, minValue, maxValue, displayInOverview, timestamp)
                                    SELECT id, checklistid, sortno, pos, title, description, type, options, required, minValue, maxValue, 
                                    CASE WHEN displayInOverview = '1' OR displayInOverview = 1 OR displayInOverview = 'YES' THEN 'TITLE_VALUE' WHEN displayInOverview = 'VALUE' THEN 'VALUE' WHEN displayInOverview = 'TITLE_VALUE' THEN 'TITLE_VALUE' ELSE 'NO' END, 
                                    timestamp FROM checklist_questions_old
                                    """.trimIndent()
                                )
                                db.execSQL("DROP TABLE checklist_questions_old")
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                            db.execSQL("PRAGMA foreign_keys=ON")
                        }
                    },
                    object : Migration(10, 11) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            try {
                                val cursor = db.query("PRAGMA table_info(checklist_submissions)")
                                var hasLocation = false
                                while (cursor.moveToNext()) {
                                    val nameCol = cursor.getColumnIndex("name")
                                    if (nameCol >= 0 && cursor.getString(nameCol) == "location") {
                                        hasLocation = true
                                    }
                                }
                                cursor.close()
                                if (!hasLocation) {
                                    db.execSQL("ALTER TABLE checklist_submissions ADD COLUMN location TEXT DEFAULT NULL")
                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }
                    },
                    object : Migration(11, 12) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            val existingCols = mutableSetOf<String>()
                            db.query("PRAGMA table_info(checklist_questions)").use { cursor ->
                                val nameCol = cursor.getColumnIndex("name")
                                while (cursor.moveToNext()) {
                                    if (nameCol >= 0) {
                                        existingCols.add(cursor.getString(nameCol))
                                    }
                                }
                            }

                            val posExpr = if ("pos" in existingCols) {
                                "COALESCE(NULLIF(pos, ''), CAST(sortno AS TEXT))"
                            } else {
                                "CAST(sortno AS TEXT)"
                            }
                            val displayExpr = if ("displayInOverview" in existingCols) {
                                """
                                CASE
                                    WHEN UPPER(CAST(displayInOverview AS TEXT)) IN ('1', 'YES', 'TITLE_VALUE') THEN 'TITLE_VALUE'
                                    WHEN UPPER(CAST(displayInOverview AS TEXT)) IN ('VALUE', 'VALUE_ONLY') THEN 'VALUE'
                                    ELSE 'NO'
                                END
                                """.trimIndent()
                            } else {
                                "'NO'"
                            }
                            val showInChartsExpr = if ("showInCharts" in existingCols) {
                                "COALESCE(showInCharts, 1)"
                            } else {
                                "1"
                            }

                            db.execSQL("DROP TABLE IF EXISTS `checklist_questions_new`")
                            db.execSQL(
                                """
                                CREATE TABLE `checklist_questions_new` (
                                    `id` TEXT NOT NULL,
                                    `checklistid` TEXT NOT NULL,
                                    `sortno` INTEGER NOT NULL,
                                    `pos` TEXT,
                                    `title` TEXT NOT NULL,
                                    `description` TEXT,
                                    `type` TEXT NOT NULL,
                                    `options` TEXT,
                                    `required` INTEGER NOT NULL,
                                    `minValue` REAL,
                                    `maxValue` REAL,
                                    `displayInOverview` TEXT NOT NULL,
                                    `showInCharts` INTEGER NOT NULL,
                                    `timestamp` INTEGER NOT NULL,
                                    PRIMARY KEY(`id`),
                                    FOREIGN KEY(`checklistid`) REFERENCES `checklists`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE
                                )
                                """.trimIndent()
                            )
                            db.execSQL(
                                """
                                INSERT INTO `checklist_questions_new` (
                                    `id`, `checklistid`, `sortno`, `pos`, `title`, `description`, `type`, `options`,
                                    `required`, `minValue`, `maxValue`, `displayInOverview`, `showInCharts`, `timestamp`
                                )
                                SELECT
                                    `id`,
                                    `checklistid`,
                                    COALESCE(`sortno`, 0),
                                    $posExpr,
                                    `title`,
                                    `description`,
                                    `type`,
                                    `options`,
                                    COALESCE(`required`, 1),
                                    `minValue`,
                                    `maxValue`,
                                    $displayExpr,
                                    $showInChartsExpr,
                                    COALESCE(`timestamp`, 0)
                                FROM `checklist_questions`
                                """.trimIndent()
                            )
                            db.execSQL("DROP TABLE `checklist_questions`")
                            db.execSQL("ALTER TABLE `checklist_questions_new` RENAME TO `checklist_questions`")
                            db.execSQL("CREATE INDEX IF NOT EXISTS `index_checklist_questions_checklistid` ON `checklist_questions` (`checklistid`)")
                        }
                    },
                    object : Migration(12, 13) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            db.execSQL("PRAGMA foreign_keys=OFF")
                            try {
                                val cursor = db.query("PRAGMA table_info(checklist_answers)")
                                var hasDocumentPath = false
                                while (cursor.moveToNext()) {
                                    val nameCol = cursor.getColumnIndex("name")
                                    if (nameCol >= 0 && cursor.getString(nameCol) == "documentPath") {
                                        hasDocumentPath = true
                                        break
                                    }
                                }
                                cursor.close()
                                if (!hasDocumentPath) {
                                    db.execSQL("ALTER TABLE checklist_answers ADD COLUMN documentPath TEXT DEFAULT NULL")
                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                            db.execSQL("PRAGMA foreign_keys=ON")
                        }
                    },
                    object : Migration(13, 14) {
                        override fun migrate(db: SupportSQLiteDatabase) {
                            db.execSQL("PRAGMA foreign_keys=OFF")
                            try {
                                val cursor = db.query("PRAGMA table_info(checklist_questions)")
                                var hasSortInOverview = false
                                while (cursor.moveToNext()) {
                                    val nameCol = cursor.getColumnIndex("name")
                                    if (nameCol >= 0 && cursor.getString(nameCol) == "sortInOverview") {
                                        hasSortInOverview = true
                                        break
                                    }
                                }
                                cursor.close()
                                if (!hasSortInOverview) {
                                    db.execSQL("ALTER TABLE checklist_questions ADD COLUMN sortInOverview TEXT NOT NULL DEFAULT 'NONE'")
                                }
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                            db.execSQL("PRAGMA foreign_keys=ON")
                        }
                    }
                )
                .fallbackToDestructiveMigration(false)
                .fallbackToDestructiveMigrationOnDowngrade(true)
                .addCallback(
                    object : Callback() {
                        override fun onDestructiveMigration(db: SupportSQLiteDatabase) {
                            super.onDestructiveMigration(db)
                            try {
                                db.execSQL("PRAGMA foreign_keys=OFF")
                            } catch (_: Exception) {
                            }
                        }

                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)

                            db.execSQL("INSERT OR IGNORE INTO languages (language, title) VALUES ('de', 'Deutsch')")
                            db.execSQL("INSERT OR IGNORE INTO languages (language, title) VALUES ('en', 'English')")
                            db.execSQL("INSERT OR IGNORE INTO languages (language, title) VALUES ('es', 'Español')")
                            db.execSQL("INSERT OR IGNORE INTO languages (language, title) VALUES ('fr', 'French')")

                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (5, 'text', 'Text')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (4, 'number', 'Number')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (9, 'date', 'Date')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (10, 'date_time', 'Date & Time')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (1, 'checkbox', 'Checkbox')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (2, 'combobox', 'Combobox')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (3, 'multiselect', 'Multi-select')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (6, 'nfc', 'NFC')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (7, 'qr-code', 'QR-Code')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (8, 'header', 'Section Header / Checkpoint')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (11, 'gps', 'GPS Coordinates')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (12, 'formula', 'Calculation')")

                            db.execSQL("INSERT OR IGNORE INTO categories (category, title) VALUES ('HEALTH', 'Health')")
                            db.execSQL("INSERT OR IGNORE INTO categories (category, title) VALUES ('UVV', 'UVV')")
                            db.execSQL("INSERT OR IGNORE INTO categories (category, title) VALUES ('PERSONAL', 'Personal')")
                            db.execSQL("INSERT OR IGNORE INTO categories (category, title) VALUES ('DEMO', 'Demo')")
                        }

                        override fun onOpen(db: SupportSQLiteDatabase) {
                            super.onOpen(db)
                            try {
                                db.execSQL("UPDATE checklist_questions SET pos = CAST(sortno AS TEXT) WHERE pos IS NULL OR pos = ''")
                                db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (11, 'gps', 'GPS Coordinates')")
                                db.execSQL("INSERT OR IGNORE INTO answer_types (id, type, title) VALUES (12, 'formula', 'Calculation')")
                            } catch (_: Exception) {
                            }
                        }
                    },
                )
                .build()
        }

        fun resetDatabaseInstance() {
            synchronized(this) {
                try {
                    INSTANCE?.close()
                } catch (_: Exception) {
                }
                INSTANCE = null
            }
        }
    }
}
