package com.readora.app.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate

class ReadoraRepository(private val dao: ReadoraDao) {
    val books: Flow<List<BookEntity>> = dao.observeBooks()
    val schedules: Flow<List<ReadingScheduleEntity>> = dao.observeSchedules()
    val journal: Flow<List<JournalEntryEntity>> = dao.observeJournal()
    val quotes: Flow<List<QuoteEntity>> = dao.observeQuotes()
    val bookmarks: Flow<List<BookmarkEntity>> = dao.observeBookmarks()
    val sessions: Flow<List<ReadingSessionEntity>> = dao.observeSessions()
    val challenges: Flow<List<ChallengeEntity>> = dao.observeChallenges()

    val streakDays: Flow<Int> = sessions.map { list ->
        val activeDays = list.map { it.dayEpochDay }.toSet()
        var streak = 0
        var cursor = LocalDate.now().toEpochDay()
        while (activeDays.contains(cursor)) {
            streak++
            cursor--
        }
        streak
    }

    suspend fun addBook(title: String, author: String, totalPages: Int, priority: Int, isWishlist: Boolean) {
        dao.insertBook(
            BookEntity(
                title = title.trim(),
                author = author.trim(),
                totalPages = totalPages.coerceAtLeast(1),
                priority = priority.coerceIn(1, 3),
                isWishlist = isWishlist
            )
        )
    }

    suspend fun updateProgress(book: BookEntity, newPage: Int, minutesRead: Int, mode: String) {
        val clampedPage = newPage.coerceIn(0, book.totalPages)
        val deltaPages = (clampedPage - book.currentPage).coerceAtLeast(0)
        dao.updateBook(
            book.copy(
                currentPage = clampedPage,
                isCompleted = clampedPage >= book.totalPages,
                updatedAtEpochMs = System.currentTimeMillis()
            )
        )
        dao.insertSession(
            ReadingSessionEntity(
                bookId = book.id,
                minutesRead = minutesRead.coerceAtLeast(1),
                pagesRead = deltaPages,
                mode = mode,
                dayEpochDay = LocalDate.now().toEpochDay()
            )
        )
    }

    suspend fun addSchedule(bookId: Long, hour: Int, minute: Int, targetMinutes: Int): Long {
        return dao.insertSchedule(
            ReadingScheduleEntity(
                bookId = bookId,
                hourOfDay = hour.coerceIn(0, 23),
                minute = minute.coerceIn(0, 59),
                targetMinutes = targetMinutes.coerceAtLeast(5)
            )
        )
    }

    suspend fun addJournal(bookId: Long, note: String, mood: String, pageNumber: Int) {
        dao.insertJournal(JournalEntryEntity(bookId = bookId, note = note, mood = mood, pageNumber = pageNumber))
    }

    suspend fun addQuote(bookId: Long, quoteText: String, pageNumber: Int) {
        dao.insertQuote(QuoteEntity(bookId = bookId, quoteText = quoteText, pageNumber = pageNumber))
    }

    suspend fun addBookmark(bookId: Long, pageNumber: Int, label: String) {
        dao.insertBookmark(BookmarkEntity(bookId = bookId, pageNumber = pageNumber, label = label))
    }

    suspend fun addChallenge(title: String, targetBooks: Int) {
        dao.insertChallenge(ChallengeEntity(title = title, targetBooks = targetBooks.coerceAtLeast(1)))
    }
}
