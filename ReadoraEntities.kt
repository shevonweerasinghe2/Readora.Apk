package com.readora.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val author: String,
    val totalPages: Int,
    val currentPage: Int = 0,
    val priority: Int = 2, // 1 = High, 2 = Medium, 3 = Low
    val isWishlist: Boolean = false,
    val isCompleted: Boolean = false,
    val mood: String = "Calm",
    val updatedAtEpochMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "reading_schedules")
data class ReadingScheduleEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val bookId: Long,
    val hourOfDay: Int,
    val minute: Int,
    val targetMinutes: Int = 25,
    val alarmEnabled: Boolean = true
)

@Entity(tableName = "journal_entries")
data class JournalEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val bookId: Long,
    val note: String,
    val mood: String,
    val pageNumber: Int,
    val createdAtEpochMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "favorite_quotes")
data class QuoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val bookId: Long,
    val quoteText: String,
    val pageNumber: Int
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val bookId: Long,
    val pageNumber: Int,
    val label: String
)

@Entity(tableName = "reading_sessions")
data class ReadingSessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val bookId: Long,
    val minutesRead: Int,
    val pagesRead: Int,
    val mode: String, // FOCUS, POMODORO, STANDARD
    val dayEpochDay: Long
)

@Entity(tableName = "reading_challenges")
data class ChallengeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val targetBooks: Int,
    val completedBooks: Int = 0
)
