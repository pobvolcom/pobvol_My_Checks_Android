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
    version = 8,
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
                var instance = buildDatabase(context)
                try {
                    // Force opening the database to trigger migrations immediately and catch any migration/schema exception
                    instance.openHelper.writableDatabase
                } catch (e: Exception) {
                    e.printStackTrace()
                    try {
                        instance.close()
                    } catch (_: Exception) {
                    }

                    // Wipe corrupted or incompatible database files
                    try {
                        val dbFile = context.getDatabasePath("mychecksdb.sqlite3")
                        if (dbFile.exists()) dbFile.delete()
                        val walFile = context.getDatabasePath("mychecksdb.sqlite3-wal")
                        if (walFile.exists()) walFile.delete()
                        val shmFile = context.getDatabasePath("mychecksdb.sqlite3-shm")
                        if (shmFile.exists()) shmFile.delete()
                    } catch (_: Exception) {
                    }

                    // Rebuild a fresh clean database
                    instance = buildDatabase(context)
                    instance.openHelper.writableDatabase
                }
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

                            db.execSQL("INSERT OR IGNORE INTO answer_types (type, title) VALUES ('text', 'Text')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (type, title) VALUES ('number', 'Number')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (type, title) VALUES ('date', 'Date')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (type, title) VALUES ('date_time', 'Date & Time')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (type, title) VALUES ('checkbox', 'Checkbox')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (type, title) VALUES ('combobox', 'Combobox')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (type, title) VALUES ('multiselect', 'Multi-select')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (type, title) VALUES ('nfc', 'NFC')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (type, title) VALUES ('qr-code', 'QR-Code')")
                            db.execSQL("INSERT OR IGNORE INTO answer_types (type, title) VALUES ('header', 'Section Header / Checkpoint')")

                            db.execSQL("INSERT OR IGNORE INTO categories (category, title) VALUES ('HEALTH', 'Health')")
                            db.execSQL("INSERT OR IGNORE INTO categories (category, title) VALUES ('UVV', 'UVV')")
                            db.execSQL("INSERT OR IGNORE INTO categories (category, title) VALUES ('PERSONAL', 'Personal')")
                            db.execSQL("INSERT OR IGNORE INTO categories (category, title) VALUES ('DEMO', 'Demo')")

                        }

                        override fun onOpen(db: SupportSQLiteDatabase) {
                            super.onOpen(db)
                            try {
                                db.execSQL("UPDATE checklist_questions SET pos = CAST(sortno AS TEXT) WHERE pos IS NULL OR pos = ''")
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
