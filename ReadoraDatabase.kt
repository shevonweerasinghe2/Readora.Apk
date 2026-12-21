package com.readora.app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        BookEntity::class,
        ReadingScheduleEntity::class,
        JournalEntryEntity::class,
        QuoteEntity::class,
        BookmarkEntity::class,
        ReadingSessionEntity::class,
        ChallengeEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class ReadoraDatabase : RoomDatabase() {
    abstract fun readoraDao(): ReadoraDao

    companion object {
        @Volatile
        private var INSTANCE: ReadoraDatabase? = null

        fun getInstance(context: Context): ReadoraDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    ReadoraDatabase::class.java,
                    "readora.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
