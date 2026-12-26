package com.hust.studyplanner.calendar

import android.Manifest
import android.content.ContentValues
import android.content.Context
import android.content.pm.PackageManager
import android.provider.CalendarContract
import androidx.core.content.ContextCompat
import com.hust.studyplanner.data.DeviceCalendar
import com.hust.studyplanner.data.StudyRepository
import com.hust.studyplanner.data.SubjectStyle
import java.time.LocalDate
import java.time.ZonedDateTime

object CalendarSyncManager {
    const val SYNC_MARKER = "[HUST-STUDY-PLANNER-2026]"

    data class CalendarSyncResult(val ok: Boolean, val message: String, val insertedCount: Int = 0, val deletedCount: Int = 0)

    fun hasCalendarPermissions(context: Context): Boolean {
        val read = ContextCompat.checkSelfPermission(context, Manifest.permission.READ_CALENDAR) == PackageManager.PERMISSION_GRANTED
        val write = ContextCompat.checkSelfPermission(context, Manifest.permission.WRITE_CALENDAR) == PackageManager.PERMISSION_GRANTED
        return read && write
    }

    fun listWritableCalendars(context: Context): List<DeviceCalendar> {
        if (!hasCalendarPermissions(context)) return emptyList()
        val results = mutableListOf<DeviceCalendar>()
        val projection = arrayOf(
            CalendarContract.Calendars._ID,
            CalendarContract.Calendars.CALENDAR_DISPLAY_NAME,
            CalendarContract.Calendars.ACCOUNT_NAME,
            CalendarContract.Calendars.ACCOUNT_TYPE,
            CalendarContract.Calendars.CALENDAR_ACCESS_LEVEL
        )
        val selection = "${CalendarContract.Calendars.CALENDAR_ACCESS_LEVEL} >= ?"
        val selectionArgs = arrayOf(CalendarContract.Calendars.CAL_ACCESS_CONTRIBUTOR.toString())

        context.contentResolver.query(
            CalendarContract.Calendars.CONTENT_URI,
            projection,
            selection,
            selectionArgs,
            null
        )?.use { cursor ->
            val idIdx = cursor.getColumnIndexOrThrow(CalendarContract.Calendars._ID)
            val nameIdx = cursor.getColumnIndexOrThrow(CalendarContract.Calendars.CALENDAR_DISPLAY_NAME)
            val accIdx = cursor.getColumnIndexOrThrow(CalendarContract.Calendars.ACCOUNT_NAME)
            val typeIdx = cursor.getColumnIndexOrThrow(CalendarContract.Calendars.ACCOUNT_TYPE)
            val levelIdx = cursor.getColumnIndexOrThrow(CalendarContract.Calendars.CALENDAR_ACCESS_LEVEL)
            while (cursor.moveToNext()) {
                results.add(
                    DeviceCalendar(
                        id = cursor.getLong(idIdx),
                        displayName = cursor.getString(nameIdx) ?: "Lịch #${cursor.getLong(idIdx)}",
                        accountName = cursor.getString(accIdx) ?: "",
                        accountType = cursor.getString(typeIdx) ?: "",
                        accessLevel = cursor.getInt(levelIdx)
                    )
                )
            }
        }

        // Prioritize Vivo custom "Học", then Google calendars, then Local
        return results.sortedBy { cal ->
            when {
                cal.displayName.equals("Học", ignoreCase = true) -> 0
                cal.accountType.equals("com.google", ignoreCase = true) -> 1
                cal.displayName.contains("Local", ignoreCase = true) -> 2
                else -> 3
            }
        }
    }

    fun syncStudyPlanToCalendar(
        context: Context,
        calendarId: Long,
        reminderMinutes: Int,
        includeFixed: Boolean
    ): CalendarSyncResult {
        if (!hasCalendarPermissions(context)) {
            return CalendarSyncResult(false, "Chưa có quyền Đọc/Ghi Lịch.")
        }
        if (calendarId <= 0L) {
            return CalendarSyncResult(false, "Vui lòng chọn một lịch đích trên điện thoại.")
        }

        return try {
            val cr = context.contentResolver
            val deleted = deleteSyncedEventsInternal(context, calendarId)
            val plan = StudyRepository.getPlan(context)
            var inserted = 0

            for (day in plan.schedule) {
                val localDate = LocalDate.parse(day.date)
                for (rawSlot in day.slots) {
                    val slot = StudyRepository.getEffectiveSlot(context, rawSlot)
                    if (!slot.isTrackable && !(includeFixed && slot.isFixed)) continue
                    val startTime = StudyRepository.parseTimeSafe(slot.start) ?: continue
                    val endTime = StudyRepository.parseTimeSafe(slot.end) ?: continue

                    val startMillis = ZonedDateTime.of(localDate, startTime, StudyRepository.ZONE_ID)
                        .toInstant().toEpochMilli()
                    val endMillis = ZonedDateTime.of(localDate, endTime, StudyRepository.ZONE_ID)
                        .toInstant().toEpochMilli()
                    if (endMillis <= startMillis) continue

                    val prefix = when {
                        slot.isExam -> "[THI] "
                        slot.isFixed -> "[Cố định] "
                        else -> "[${SubjectStyle.label(slot.subject)}] "
                    }
                    val desc = buildString {
                        append(day.stage)
                        append(" (").append(slot.period).append(")")
                        if (slot.sleepReminder) append("\nNhắc ngủ sớm lúc 22h30 trước ngày thi.")
                        append("\n\n").append(SYNC_MARKER)
                    }

                    val values = ContentValues().apply {
                        put(CalendarContract.Events.CALENDAR_ID, calendarId)
                        put(CalendarContract.Events.TITLE, prefix + slot.text)
                        put(CalendarContract.Events.DESCRIPTION, desc)
                        put(CalendarContract.Events.DTSTART, startMillis)
                        put(CalendarContract.Events.DTEND, endMillis)
                        put(CalendarContract.Events.EVENT_TIMEZONE, StudyRepository.ZONE_ID_STR)
                        put(CalendarContract.Events.HAS_ALARM, if (slot.isFixed) 0 else 1)
                        put(CalendarContract.Events.AVAILABILITY, CalendarContract.Events.AVAILABILITY_BUSY)
                    }

                    val uri = cr.insert(CalendarContract.Events.CONTENT_URI, values)
                    val eventId = uri?.lastPathSegment?.toLongOrNull()
                    if (eventId != null && !slot.isFixed) {
                        val remValues = ContentValues().apply {
                            put(CalendarContract.Reminders.EVENT_ID, eventId)
                            put(CalendarContract.Reminders.MINUTES, reminderMinutes.coerceAtLeast(1))
                            put(CalendarContract.Reminders.METHOD, CalendarContract.Reminders.METHOD_ALERT)
                        }
                        cr.insert(CalendarContract.Reminders.CONTENT_URI, remValues)

                        if (slot.isExam) {
                            val extraValues = ContentValues().apply {
                                put(CalendarContract.Reminders.EVENT_ID, eventId)
                                put(CalendarContract.Reminders.MINUTES, 60)
                                put(CalendarContract.Reminders.METHOD, CalendarContract.Reminders.METHOD_ALERT)
                            }
                            cr.insert(CalendarContract.Reminders.CONTENT_URI, extraValues)
                        }
                    }
                    if (uri != null) inserted++
                }
            }

            CalendarSyncResult(
                ok = true,
                message = "Đã đồng bộ $inserted sự kiện vào Lịch điện thoại (đã làm mới $deleted sự kiện cũ, không trùng lặp).",
                insertedCount = inserted,
                deletedCount = deleted
            )
        } catch (e: Exception) {
            CalendarSyncResult(false, "Lỗi ghi Lịch: ${e.localizedMessage ?: "không rõ"}")
        }
    }

    fun clearSyncedEvents(context: Context, calendarId: Long): CalendarSyncResult {
        if (!hasCalendarPermissions(context)) {
            return CalendarSyncResult(false, "Chưa có quyền Đọc/Ghi Lịch.")
        }
        return try {
            val deleted = deleteSyncedEventsInternal(context, calendarId)
            CalendarSyncResult(
                ok = true,
                message = "Đã xóa $deleted sự kiện HUST đã đồng bộ (các sự kiện cá nhân khác được giữ nguyên).",
                deletedCount = deleted
            )
        } catch (e: Exception) {
            CalendarSyncResult(false, "Lỗi xóa sự kiện: ${e.localizedMessage ?: "không rõ"}")
        }
    }

    private fun deleteSyncedEventsInternal(context: Context, calendarId: Long): Int {
        val where = if (calendarId > 0L) {
            "${CalendarContract.Events.CALENDAR_ID} = ? AND ${CalendarContract.Events.DESCRIPTION} LIKE ?"
        } else {
            "${CalendarContract.Events.DESCRIPTION} LIKE ?"
        }
        val args = if (calendarId > 0L) {
            arrayOf(calendarId.toString(), "%$SYNC_MARKER%")
        } else {
            arrayOf("%$SYNC_MARKER%")
        }
        return context.contentResolver.delete(CalendarContract.Events.CONTENT_URI, where, args)
    }
}
