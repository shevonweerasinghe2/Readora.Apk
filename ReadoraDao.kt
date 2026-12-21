package com.readora.app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ReadoraDao {
    @Query("SELECT * FROM books ORDER BY priority ASC, updatedAtEpochMs DESC")
    fun observeBooks(): Flow<List<BookEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBook(book: BookEntity): Long

    @Update
    suspend fun updateBook(book: BookEntity)

    @Query("SELECT * FROM reading_schedules")
    fun observeSchedules(): Flow<List<ReadingScheduleEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSchedule(schedule: ReadingScheduleEntity): Long

    @Query("SELECT * FROM journal_entries ORDER BY createdAtEpochMs DESC")
    fun observeJournal(): Flow<List<JournalEntryEntity>>

    @Insert
    suspend fun insertJournal(entry: JournalEntryEntity)

    @Query("SELECT * FROM favorite_quotes ORDER BY id DESC")
    fun observeQuotes(): Flow<List<QuoteEntity>>

    @Insert
    suspend fun insertQuote(quote: QuoteEntity)

    @Query("SELECT * FROM bookmarks ORDER BY id DESC")
    fun observeBookmarks(): Flow<List<BookmarkEntity>>

    @Insert
    suspend fun insertBookmark(bookmark: BookmarkEntity)

    @Query("SELECT * FROM reading_sessions ORDER BY dayEpochDay DESC")
    fun observeSessions(): Flow<List<ReadingSessionEntity>>

    @Insert
    suspend fun insertSession(session: ReadingSessionEntity)

    @Query("SELECT * FROM reading_challenges")
    fun observeChallenges(): Flow<List<ChallengeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChallenge(challenge: ChallengeEntity)
}
