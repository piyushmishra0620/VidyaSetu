package com.example.vidyasetu.core.common

import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Locale

/**
 * Utility object for date and time formatting, parsing, comparison, and deadline calculation.
 * Designed for VidyaSetu admission deadlines, scholarship tracking, schedule displays, and notifications.
 *
 * Built on java.time APIs with safe null and exception handling.
 */
object DateTimeUtils {

    // Date Pattern Definitions
    private const val PATTERN_DD_MM_YYYY = "dd-MM-yyyy"
    private const val PATTERN_DD_MMM_YYYY = "dd MMM yyyy"
    private const val PATTERN_FULL_DATE = "EEEE, dd MMMM yyyy"
    private const val PATTERN_TIME_12H = "hh:mm a"

    // Dynamic DateTimeFormatter Providers (respecting active locale)
    private fun getFormatter(pattern: String): DateTimeFormatter {
        return DateTimeFormatter.ofPattern(pattern, Locale.getDefault())
    }

    // ==========================================
    // ISO-8601 Parsing Functions
    // ==========================================

    /**
     * Parses an ISO-8601 date-time string (e.g. "2026-03-31T18:30:00Z" or "2026-03-31T18:30:00+05:30")
     * into a [ZonedDateTime] in the system default time zone.
     * Returns null safely if string is null, blank, or malformed.
     */
    fun parseIsoDateTime(isoString: String?): ZonedDateTime? {
        if (isoString.isNullOrBlank()) return null
        return runCatching {
            ZonedDateTime.parse(isoString)
        }.recoverCatching {
            Instant.parse(isoString).atZone(ZoneId.systemDefault())
        }.recoverCatching {
            LocalDateTime.parse(isoString).atZone(ZoneId.systemDefault())
        }.getOrNull()
    }

    /**
     * Parses an ISO-8601 date string or date-time string into a [LocalDate].
     * Returns null safely if input is null, blank, or invalid.
     */
    fun parseIsoDate(isoString: String?): LocalDate? {
        if (isoString.isNullOrBlank()) return null
        return runCatching {
            LocalDate.parse(isoString)
        }.recoverCatching {
            parseIsoDateTime(isoString)?.toLocalDate()
        }.getOrNull()
    }

    // ==========================================
    // Date & Time Formatting Functions
    // ==========================================

    /**
     * Formats a [LocalDate] as "dd-MM-yyyy" (e.g., "15-08-2026").
     * Returns empty string if date is null.
     */
    fun formatDdMmYyyy(date: LocalDate?): String {
        if (date == null) return ""
        return runCatching { date.format(getFormatter(PATTERN_DD_MM_YYYY)) }.getOrDefault("")
    }

    /**
     * Formats an ISO date string as "dd-MM-yyyy".
     * Returns empty string if string is null or invalid.
     */
    fun formatDdMmYyyy(isoString: String?): String {
        return formatDdMmYyyy(parseIsoDate(isoString))
    }

    /**
     * Formats a [LocalDate] as "dd MMM yyyy" (e.g., "15 Aug 2026").
     * Returns empty string if date is null.
     */
    fun formatDdMmmYyyy(date: LocalDate?): String {
        if (date == null) return ""
        return runCatching { date.format(getFormatter(PATTERN_DD_MMM_YYYY)) }.getOrDefault("")
    }

    /**
     * Formats an ISO date string as "dd MMM yyyy".
     * Returns empty string if string is null or invalid.
     */
    fun formatDdMmmYyyy(isoString: String?): String {
        return formatDdMmmYyyy(parseIsoDate(isoString))
    }

    /**
     * Formats a [LocalDate] as "EEEE, dd MMMM yyyy" (e.g., "Saturday, 15 August 2026").
     * Returns empty string if date is null.
     */
    fun formatFullDate(date: LocalDate?): String {
        if (date == null) return ""
        return runCatching { date.format(getFormatter(PATTERN_FULL_DATE)) }.getOrDefault("")
    }

    /**
     * Formats an ISO date string as "EEEE, dd MMMM yyyy".
     * Returns empty string if string is null or invalid.
     */
    fun formatFullDate(isoString: String?): String {
        return formatFullDate(parseIsoDate(isoString))
    }

    /**
     * Formats a [LocalTime] in 12-hour format with AM/PM (e.g., "10:30 AM").
     * Returns empty string if time is null.
     */
    fun format12HourTime(time: LocalTime?): String {
        if (time == null) return ""
        return runCatching { time.format(getFormatter(PATTERN_TIME_12H)) }.getOrDefault("")
    }

    /**
     * Formats a [LocalDateTime] in 12-hour format with AM/PM.
     * Returns empty string if dateTime is null.
     */
    fun format12HourTime(dateTime: LocalDateTime?): String {
        if (dateTime == null) return ""
        return format12HourTime(dateTime.toLocalTime())
    }

    /**
     * Formats an ISO date-time string in 12-hour format with AM/PM.
     * Returns empty string if isoString is null or invalid.
     */
    fun format12HourTime(isoString: String?): String {
        val parsed = parseIsoDateTime(isoString) ?: return ""
        return format12HourTime(parsed.toLocalTime())
    }

    // ==========================================
    // Deadline Calculations & Comparisons
    // ==========================================

    /**
     * Calculates the remaining days until the given deadline date relative to today or [fromDate].
     * Returns a negative value if the deadline has passed.
     * Returns null if deadline is null.
     */
    fun getRemainingDays(deadline: LocalDate?, fromDate: LocalDate = LocalDate.now()): Long? {
        if (deadline == null) return null
        return ChronoUnit.DAYS.between(fromDate, deadline)
    }

    /**
     * Calculates the remaining days until an ISO deadline date.
     * Returns null if deadline string is null or unparseable.
     */
    fun getRemainingDays(deadlineIsoString: String?, fromDate: LocalDate = LocalDate.now()): Long? {
        val parsedDeadline = parseIsoDate(deadlineIsoString) ?: return null
        return getRemainingDays(parsedDeadline, fromDate)
    }

    /**
     * Checks if the given deadline date has passed relative to today (or [targetDate]).
     * Returns true if deadline is strictly before targetDate, false otherwise.
     * Returns false if deadline is null.
     */
    fun isDeadlinePassed(deadline: LocalDate?, targetDate: LocalDate = LocalDate.now()): Boolean {
        return deadline?.isBefore(targetDate) ?: false
    }

    /**
     * Checks if the given deadline date-time has passed relative to current time (or [targetDateTime]).
     * Returns false if deadline is null.
     */
    fun isDeadlinePassed(deadline: LocalDateTime?, targetDateTime: LocalDateTime = LocalDateTime.now()): Boolean {
        return deadline?.isBefore(targetDateTime) ?: false
    }

    /**
     * Checks if an ISO deadline string has passed.
     * Returns false if input is null or invalid.
     */
    fun isDeadlinePassed(deadlineIsoString: String?): Boolean {
        val parsedDate = parseIsoDate(deadlineIsoString) ?: return false
        return isDeadlinePassed(parsedDate)
    }

    /**
     * Checks if a given date is today.
     */
    fun isToday(date: LocalDate?): Boolean {
        return date == LocalDate.now()
    }

    /**
     * Checks if a date is in the future relative to today.
     */
    fun isUpcoming(date: LocalDate?): Boolean {
        return date?.isAfter(LocalDate.now()) ?: false
    }

    /**
     * Safely compares two dates.
     * Returns negative if date1 < date2, 0 if equal, positive if date1 > date2.
     * Null is treated as earlier than non-null values.
     */
    fun compareDates(date1: LocalDate?, date2: LocalDate?): Int {
        if ((date1 == null) && (date2 == null)) return 0
        if (date1 == null) return -1
        if (date2 == null) return 1
        return date1.compareTo(date2)
    }
}
