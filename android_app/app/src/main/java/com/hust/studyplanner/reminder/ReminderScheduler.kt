package com.hust.studyplanner.reminder

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import com.hust.studyplanner.data.AlarmMode
import com.hust.studyplanner.data.ReminderSettings
import com.hust.studyplanner.data.StudyRepository
import com.hust.studyplanner.data.StudySlot
import com.hust.studyplanner.data.SubjectStyle
import com.hust.studyplanner.data.UpcomingAlarmInfo
import com.hust.studyplanner.ui.MainActivity
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZonedDateTime

object ReminderScheduler {
    private const val KEY_SCHEDULED_ALARMS = "scheduled_alarms_meta_v1"

    fun canScheduleExact(context: Context): Boolean {
        val am = context.getSystemService(AlarmManager::class.java) ?: return false
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            am.canScheduleExactAlarms()
        } else {
            true
        }
    }

    fun isInQuietHours(time: LocalTime, settings: ReminderSettings): Boolean {
        if (!settings.quietHoursEnabled) return false
        val start = LocalTime.of(settings.quietStartHour, settings.quietStartMinute)
        val end = LocalTime.of(settings.quietEndHour, settings.quietEndMinute)
        if (start == end) return false
        return if (start.isBefore(end)) {
            !time.isBefore(start) && time.isBefore(end)
        } else {
            // Overnight range (e.g. 23:00 -> 06:00)
            !time.isBefore(start) || time.isBefore(end)
        }
    }

    fun rescheduleAll(context: Context): Int {
        val appCtx = context.applicationContext
        NotificationHelper.ensureChannels(appCtx)
        cancelAll(appCtx)

        val settings = StudyRepository.getReminderSettings(appCtx)
        if (!settings.enabled) return 0

        val plan = StudyRepository.getPlan(appCtx)
        val doneSet = StudyRepository.getState(appCtx).completedSlots
        val overrides = StudyRepository.getAllSlotOverrides(appCtx)
        val nowMillis = System.currentTimeMillis()
        val alarmsMeta = mutableListOf<UpcomingAlarmInfo>()
        var reqCode = 1001

        val sortedLeads = settings.leadMinutesList.distinct().filter { it > 0 }.sortedDescending()
        val minLead = sortedLeads.lastOrNull()

        for (day in plan.schedule) {
            val localDate = LocalDate.parse(day.date)
            var hasSleep = false

            for (rawSlot in day.slots) {
                if (rawSlot.sleepReminder) hasSleep = true
                if (!rawSlot.isTrackable || rawSlot.id in doneSet) continue

                val ov = overrides[rawSlot.id]
                if (ov != null && !ov.reminderEnabled) continue

                val slot = StudyRepository.getEffectiveSlot(appCtx, rawSlot)
                val mode = ov?.alarmModeOverride ?: settings.modeForSubject(slot.subject)

                if (slot.isExam && !settings.remindExams) continue
                if (!slot.isExam && mode == AlarmMode.OFF) continue

                val startTime = StudyRepository.parseTimeSafe(slot.start) ?: continue
                val startZdt = ZonedDateTime.of(localDate, startTime, StudyRepository.ZONE_ID)
                val startMillis = startZdt.toInstant().toEpochMilli()
                val subjName = SubjectStyle.label(slot.subject)

                // Pre-slot lead reminders (supports multiple lead times)
                for (lead in sortedLeads) {
                    val leadMillis = startMillis - lead * 60_000L
                    if (leadMillis <= nowMillis + 5_000L) continue
                    val triggerTime = startTime.minusMinutes(lead.toLong())
                    if (!slot.isExam && isInQuietHours(triggerTime, settings)) continue

                    val title = if (slot.isExam) {
                        "THI sau ${lead}p: $subjName"
                    } else {
                        "Sắp tới ca $subjName (còn ${lead}p · ${slot.start})"
                    }
                    val kind = if (slot.isExam) "exam" else "pre"
                    val useFs = slot.isExam && settings.fullScreenAlarmEnabled && lead == minLead
                    scheduleOne(
                        appCtx, reqCode, leadMillis, title, slot.text,
                        day.date, slot.id, slot.subject, kind,
                        useAlarmClock = slot.isExam || useFs,
                        useFullScreen = useFs
                    )
                    alarmsMeta.add(UpcomingAlarmInfo(reqCode, leadMillis, title, kind, slot.id))
                    reqCode++
                }

                // Exact start reminder
                if (settings.remindAtStart && startMillis > nowMillis + 5_000L) {
                    if (slot.isExam || !isInQuietHours(startTime, settings)) {
                        val title = if (slot.isExam) {
                            "BẮT ĐẦU THI: $subjName (Kíp 2)"
                        } else {
                            "Bắt đầu ca $subjName (${slot.start}–${slot.end})"
                        }
                        val kind = if (slot.isExam) "exam_start" else "start"
                        val useFs = settings.fullScreenAlarmEnabled && (slot.isExam || mode == AlarmMode.ALARM)
                        scheduleOne(
                            appCtx, reqCode, startMillis, title, slot.text,
                            day.date, slot.id, slot.subject, kind,
                            useAlarmClock = slot.isExam || mode == AlarmMode.ALARM,
                            useFullScreen = useFs
                        )
                        alarmsMeta.add(UpcomingAlarmInfo(reqCode, startMillis, title, kind, slot.id))
                        reqCode++
                    }
                }
            }

            // Custom exam-eve sleep reminder
            if (hasSleep && settings.remindSleep) {
                val sleepTime = LocalTime.of(settings.sleepHour, settings.sleepMinute)
                val sleepZdt = ZonedDateTime.of(localDate, sleepTime, StudyRepository.ZONE_ID)
                val sleepMillis = sleepZdt.toInstant().toEpochMilli()
                if (sleepMillis > nowMillis + 5_000L) {
                    val hhmm = String.format("%02d:%02d", settings.sleepHour, settings.sleepMinute)
                    val title = "Nghỉ ngủ sớm lúc $hhmm"
                    val body = "Đêm trước ngày thi (${day.displayDate}). Dừng học, chuẩn bị thẻ sinh viên/bút và ngủ đủ giấc!"
                    scheduleOne(
                        appCtx, reqCode, sleepMillis, title, body,
                        day.date, "", "", "sleep",
                        useAlarmClock = true,
                        useFullScreen = settings.fullScreenAlarmEnabled
                    )
                    alarmsMeta.add(UpcomingAlarmInfo(reqCode, sleepMillis, title, "sleep", ""))
                    reqCode++
                }
            }
        }

        // User-created custom reminders
        for (custom in StudyRepository.getCustomReminders(appCtx)) {
            if (!custom.enabled) continue
            val cDate = try {
                LocalDate.parse(custom.date)
            } catch (_: Exception) {
                continue
            }
            val cTime = StudyRepository.parseTimeSafe(custom.time) ?: continue
            val cMillis = ZonedDateTime.of(cDate, cTime, StudyRepository.ZONE_ID).toInstant().toEpochMilli()
            if (cMillis <= nowMillis + 5_000L) continue
            val title = custom.title.ifBlank { "Nhắc nhở tự tạo (${custom.time})" }
            val body = custom.note.ifBlank { "Nhắc nhở học tập cá nhân hóa lúc ${custom.time} ngày ${custom.date}." }
            val useFs = custom.useFullScreenAlarm && settings.fullScreenAlarmEnabled
            scheduleOne(
                appCtx, reqCode, cMillis, title, body,
                custom.date, "", custom.subject, "custom",
                useAlarmClock = useFs,
                useFullScreen = useFs
            )
            alarmsMeta.add(UpcomingAlarmInfo(reqCode, cMillis, title, "custom", ""))
            reqCode++
        }

        saveMeta(appCtx, alarmsMeta)
        return alarmsMeta.size
    }

    fun cancelAll(context: Context) {
        val am = context.getSystemService(AlarmManager::class.java) ?: return
        val existing = loadMeta(context)
        for (item in existing) {
            val intent = Intent(context, ReminderReceiver::class.java)
            val pi = PendingIntent.getBroadcast(
                context,
                item.requestCode,
                intent,
                PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
            )
            if (pi != null) {
                am.cancel(pi)
                pi.cancel()
            }
        }
        saveMeta(context, emptyList())
    }

    fun scheduleSlotQuickReminder(context: Context, slot: StudySlot, leadMinutes: Int): Boolean {
        val effective = StudyRepository.getEffectiveSlot(context, slot)
        val startTime = StudyRepository.parseTimeSafe(effective.start) ?: return false
        val localDate = LocalDate.parse(effective.date)
        val startMillis = ZonedDateTime.of(localDate, startTime, StudyRepository.ZONE_ID)
            .toInstant().toEpochMilli()
        val triggerMillis = startMillis - leadMinutes * 60_000L
        if (triggerMillis <= System.currentTimeMillis() + 3_000L) return false

        val settings = StudyRepository.getReminderSettings(context)
        val reqCode = 90000 + (effective.id.hashCode() and 0x7FFF)
        val title = "Nhắc riêng: ${SubjectStyle.label(effective.subject)} (${effective.start})"
        scheduleOne(
            context.applicationContext,
            reqCode,
            triggerMillis,
            title,
            effective.text,
            effective.date,
            effective.id,
            effective.subject,
            if (effective.isExam) "exam" else "pre",
            useAlarmClock = true,
            useFullScreen = settings.fullScreenAlarmEnabled
        )
        return true
    }

    fun scheduleSnooze(
        context: Context,
        title: String,
        body: String,
        dateIso: String,
        slotId: String,
        subject: String,
        kind: String,
        minutes: Int = 10,
        useFullScreen: Boolean = false
    ) {
        val triggerMillis = System.currentTimeMillis() + minutes * 60_000L
        val reqCode = 80000 + ((System.currentTimeMillis() % 9000).toInt())
        scheduleOne(
            context.applicationContext,
            reqCode,
            triggerMillis,
            "⏰ Báo lại: $title",
            body,
            dateIso,
            slotId,
            subject,
            if (kind == "sleep") "sleep" else if (kind.startsWith("exam")) "exam" else "snooze",
            useAlarmClock = true,
            useFullScreen = useFullScreen
        )
    }

    fun scheduleTestAlarmIn10Sec(context: Context) {
        val appCtx = context.applicationContext
        NotificationHelper.ensureChannels(appCtx)
        val settings = StudyRepository.getReminderSettings(appCtx)
        val triggerMillis = System.currentTimeMillis() + 10_000L
        val nextSlot = StudyRepository.getNextSlotForToday(appCtx)
        val body = nextSlot?.let {
            "Thử báo thức sau 10s thành công! Ca tiếp theo: ${it.start}–${it.end} (${SubjectStyle.label(it.subject)})."
        } ?: "Báo thức AlarmManager hoạt động chính xác trên máy Vivo của bạn!"
        scheduleOne(
            appCtx,
            77777,
            triggerMillis,
            "Thử báo thức HUST Ôn Thi",
            body,
            StudyRepository.findDefaultDayIso(appCtx),
            nextSlot?.id ?: "",
            nextSlot?.subject ?: "TRR",
            "test",
            useAlarmClock = true,
            useFullScreen = settings.fullScreenAlarmEnabled
        )
    }

    fun getUpcomingAlarms(context: Context, limit: Int = 5): List<UpcomingAlarmInfo> {
        val now = System.currentTimeMillis()
        return loadMeta(context)
            .filter { it.triggerAtMillis > now }
            .sortedBy { it.triggerAtMillis }
            .take(limit)
    }

    fun getScheduledCount(context: Context): Int {
        val now = System.currentTimeMillis()
        return loadMeta(context).count { it.triggerAtMillis > now }
    }

    private fun scheduleOne(
        context: Context,
        requestCode: Int,
        triggerAtMillis: Long,
        title: String,
        body: String,
        dateIso: String,
        slotId: String,
        subject: String,
        kind: String,
        useAlarmClock: Boolean,
        useFullScreen: Boolean
    ) {
        val am = context.getSystemService(AlarmManager::class.java) ?: return
        val intent = Intent(context, ReminderReceiver::class.java).apply {
            putExtra(NotificationHelper.EXTRA_NOTIF_ID, requestCode)
            putExtra(NotificationHelper.EXTRA_TITLE, title)
            putExtra(NotificationHelper.EXTRA_BODY, body)
            putExtra(NotificationHelper.EXTRA_DATE, dateIso)
            putExtra(NotificationHelper.EXTRA_SLOT_ID, slotId)
            putExtra(NotificationHelper.EXTRA_SUBJECT, subject)
            putExtra(NotificationHelper.EXTRA_KIND, kind)
            putExtra(NotificationHelper.EXTRA_USE_FULLSCREEN, useFullScreen)
        }
        val pi = PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val exactAllowed = canScheduleExact(context)
        try {
            if (exactAllowed && useAlarmClock) {
                val showIntent = Intent(context, MainActivity::class.java).apply {
                    putExtra(NotificationHelper.EXTRA_DATE, dateIso)
                }
                val showPi = PendingIntent.getActivity(
                    context,
                    requestCode + 50000,
                    showIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                am.setAlarmClock(AlarmManager.AlarmClockInfo(triggerAtMillis, showPi), pi)
            } else if (exactAllowed) {
                am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, pi)
            } else {
                am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, pi)
            }
        } catch (_: SecurityException) {
            am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, pi)
        }
    }

    private fun saveMeta(context: Context, list: List<UpcomingAlarmInfo>) {
        val arr = JSONArray()
        for (item in list) {
            arr.put(JSONObject().apply {
                put("requestCode", item.requestCode)
                put("triggerAtMillis", item.triggerAtMillis)
                put("title", item.title)
                put("kind", item.kind)
                put("slotId", item.slotId)
            })
        }
        context.getSharedPreferences(StudyRepository.PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_SCHEDULED_ALARMS, arr.toString())
            .apply()
    }

    private fun loadMeta(context: Context): List<UpcomingAlarmInfo> {
        val raw = context.getSharedPreferences(StudyRepository.PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_SCHEDULED_ALARMS, null) ?: return emptyList()
        return try {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val o = arr.getJSONObject(i)
                    add(
                        UpcomingAlarmInfo(
                            requestCode = o.getInt("requestCode"),
                            triggerAtMillis = o.getLong("triggerAtMillis"),
                            title = o.optString("title", ""),
                            kind = o.optString("kind", "pre"),
                            slotId = o.optString("slotId", "")
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }
}
