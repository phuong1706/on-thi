package com.hust.studyplanner.reminder

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.RingtoneManager
import android.net.Uri
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.hust.studyplanner.R
import com.hust.studyplanner.data.StudyRepository
import com.hust.studyplanner.data.VibrateLevel
import com.hust.studyplanner.ui.AlarmRingingActivity
import com.hust.studyplanner.ui.MainActivity

object NotificationHelper {
    private const val STUDY_CHANNEL_PREFIX = "hust_study_notif_"
    private const val EXAM_CHANNEL_PREFIX = "hust_exam_notif_"
    const val CHANNEL_FULLSCREEN_ALARM = "hust_fullscreen_alarm"

    const val EXTRA_DATE = "extra_date"
    const val EXTRA_SLOT_ID = "extra_slot_id"
    const val EXTRA_SUBJECT = "extra_subject"
    const val EXTRA_TITLE = "extra_title"
    const val EXTRA_BODY = "extra_body"
    const val EXTRA_KIND = "extra_kind"
    const val EXTRA_NOTIF_ID = "extra_notif_id"
    const val EXTRA_USE_FULLSCREEN = "extra_use_fullscreen"

    const val ACTION_MARK_DONE = "com.hust.studyplanner.ACTION_MARK_DONE"
    const val ACTION_SNOOZE = "com.hust.studyplanner.ACTION_SNOOZE"

    fun ensureChannels(context: Context) {
        val manager = context.getSystemService(NotificationManager::class.java) ?: return
        val settings = StudyRepository.getReminderSettings(context)

        val studyChannelId = getStudyChannelId(context)
        val examChannelId = getExamChannelId(context)

        // Remove stale dynamic channels when ringtone/vibration changes
        manager.notificationChannels.toList().forEach { ch ->
            if ((ch.id.startsWith(STUDY_CHANNEL_PREFIX) && ch.id != studyChannelId) ||
                (ch.id.startsWith(EXAM_CHANNEL_PREFIX) && ch.id != examChannelId)
            ) {
                manager.deleteNotificationChannel(ch.id)
            }
        }

        val studySound = resolveRingtoneUri(settings.studyRingtoneUri, RingtoneManager.TYPE_NOTIFICATION)
        val examSound = resolveRingtoneUri(settings.examRingtoneUri, RingtoneManager.TYPE_ALARM)
            ?: resolveRingtoneUri("", RingtoneManager.TYPE_NOTIFICATION)

        val studyAttr = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_NOTIFICATION_EVENT)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()
        val examAttr = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_ALARM)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()

        val studyVib = vibrationPattern(settings.vibrateLevel, isExam = false)
        val examVib = vibrationPattern(settings.vibrateLevel, isExam = true)

        val studyChannel = NotificationChannel(
            studyChannelId,
            "Nhắc ca học & giờ ngủ",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Thông báo trước ca học, bắt đầu ca và nhắc ngủ đêm trước ngày thi"
            if (studyVib != null) {
                enableVibration(true)
                vibrationPattern = studyVib
            } else {
                enableVibration(false)
            }
            if (studySound != null) setSound(studySound, studyAttr)
        }

        val examChannel = NotificationChannel(
            examChannelId,
            "Thông báo ngày thi HUST",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Thông báo quan trọng cho 6 buổi thi cuối kỳ (Kíp 2)"
            if (examVib != null) {
                enableVibration(true)
                vibrationPattern = examVib
            } else {
                enableVibration(false)
            }
            if (examSound != null) setSound(examSound, examAttr)
        }

        // Silent high-priority channel for full-screen alarms (AlarmRingingService plays USAGE_ALARM audio)
        val alarmChannel = NotificationChannel(
            CHANNEL_FULLSCREEN_ALARM,
            "Báo thức toàn màn hình",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Hiển thị báo thức toàn màn hình giống đồng hồ báo thức"
            setSound(null, null)
            enableVibration(false)
            lockscreenVisibility = Notification.VISIBILITY_PUBLIC
        }

        manager.createNotificationChannel(studyChannel)
        manager.createNotificationChannel(examChannel)
        manager.createNotificationChannel(alarmChannel)
    }

    fun getStudyChannelId(context: Context): String {
        val s = StudyRepository.getReminderSettings(context)
        val h = "${s.studyRingtoneUri}|${s.vibrateLevel}".hashCode()
        return "$STUDY_CHANNEL_PREFIX$h"
    }

    fun getExamChannelId(context: Context): String {
        val s = StudyRepository.getReminderSettings(context)
        val h = "${s.examRingtoneUri}|${s.vibrateLevel}".hashCode()
        return "$EXAM_CHANNEL_PREFIX$h"
    }

    fun resolveRingtoneUri(rawUri: String, fallbackType: Int): Uri? {
        if (rawUri.isNotBlank()) {
            return try {
                Uri.parse(rawUri)
            } catch (_: Exception) {
                RingtoneManager.getDefaultUri(fallbackType)
            }
        }
        return RingtoneManager.getDefaultUri(fallbackType)
            ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
    }

    fun vibrationPattern(level: String, isExam: Boolean): LongArray? = when (level) {
        VibrateLevel.OFF -> null
        VibrateLevel.NORMAL -> if (isExam) longArrayOf(0, 350, 200, 350) else longArrayOf(0, 200, 120, 200)
        else -> if (isExam) longArrayOf(0, 600, 200, 600, 200, 600) else longArrayOf(0, 420, 180, 420)
    }

    fun buildPersonalizedTitle(context: Context, baseTitle: String): String {
        val nick = StudyRepository.getReminderSettings(context).nickname.trim()
        return if (nick.isNotBlank() && !baseTitle.startsWith(nick)) "$nick · $baseTitle" else baseTitle
    }

    fun buildPersonalizedBody(context: Context, baseBody: String, subject: String, kind: String): String {
        val s = StudyRepository.getReminderSettings(context)
        return buildString {
            append(baseBody)
            if (kind != "sleep") {
                if (s.includeExamGoal && subject.isNotBlank()) {
                    StudyRepository.getExamGoalSummaryForSubject(context, subject)?.let {
                        append("\n🎯 ").append(it)
                    }
                }
                if (s.includeRandomTrap && subject.isNotBlank() && kind != "custom") {
                    StudyRepository.getRandomTrapForSubject(context, subject)?.let {
                        append("\n⚠ Bẫy cần tránh: ").append(it)
                    }
                }
            }
            val quote = s.motivationText.trim()
            if (quote.isNotBlank()) {
                append("\n💪 ").append(quote)
            }
        }
    }

    fun showReminderNotification(
        context: Context,
        notifId: Int,
        title: String,
        body: String,
        dateIso: String,
        slotId: String,
        subject: String,
        kind: String
    ) {
        ensureChannels(context)
        val settings = StudyRepository.getReminderSettings(context)
        val channelId = if (kind == "exam" || kind == "exam_start") getExamChannelId(context) else getStudyChannelId(context)

        val openIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            putExtra(EXTRA_DATE, dateIso)
            putExtra(EXTRA_SLOT_ID, slotId)
        }
        val openPending = PendingIntent.getActivity(
            context,
            notifId,
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.ic_stat_study)
            .setContentTitle(title)
            .setContentText(body)
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(if (kind.startsWith("exam")) NotificationCompat.CATEGORY_ALARM else NotificationCompat.CATEGORY_REMINDER)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setAutoCancel(true)
            .setContentIntent(openPending)

        if (slotId.isNotBlank() && kind != "sleep") {
            val doneIntent = Intent(context, ReminderActionReceiver::class.java).apply {
                action = ACTION_MARK_DONE
                putExtra(EXTRA_SLOT_ID, slotId)
                putExtra(EXTRA_NOTIF_ID, notifId)
            }
            val donePending = PendingIntent.getBroadcast(
                context,
                notifId + 100000,
                doneIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            builder.addAction(R.drawable.ic_check, "✓ Đã xong ca", donePending)
        }

        val snoozeIntent = Intent(context, ReminderActionReceiver::class.java).apply {
            action = ACTION_SNOOZE
            putExtra(EXTRA_TITLE, title)
            putExtra(EXTRA_BODY, body)
            putExtra(EXTRA_DATE, dateIso)
            putExtra(EXTRA_SLOT_ID, slotId)
            putExtra(EXTRA_SUBJECT, subject)
            putExtra(EXTRA_KIND, kind)
            putExtra(EXTRA_NOTIF_ID, notifId)
            putExtra(EXTRA_USE_FULLSCREEN, false)
        }
        val snoozePending = PendingIntent.getBroadcast(
            context,
            notifId + 200000,
            snoozeIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        builder.addAction(R.drawable.ic_alarm, "Báo lại ${settings.snoozeMinutes}p", snoozePending)

        try {
            NotificationManagerCompat.from(context).notify(notifId, builder.build())
        } catch (_: SecurityException) {
            // POST_NOTIFICATIONS chưa được cấp quyền
        }
    }

    fun buildFullScreenAlarmNotification(
        context: Context,
        title: String,
        body: String,
        dateIso: String,
        slotId: String,
        subject: String,
        kind: String
    ): Notification {
        ensureChannels(context)
        val settings = StudyRepository.getReminderSettings(context)

        val fsIntent = Intent(context, AlarmRingingActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            putExtra(EXTRA_TITLE, title)
            putExtra(EXTRA_BODY, body)
            putExtra(EXTRA_DATE, dateIso)
            putExtra(EXTRA_SLOT_ID, slotId)
            putExtra(EXTRA_SUBJECT, subject)
            putExtra(EXTRA_KIND, kind)
        }
        val fsPending = PendingIntent.getActivity(
            context,
            AlarmRingingService.ALARM_NOTIF_ID,
            fsIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val stopIntent = Intent(context, AlarmRingingService::class.java).apply {
            action = AlarmRingingService.ACTION_STOP_ALARM
        }
        val stopPending = PendingIntent.getService(
            context,
            AlarmRingingService.ALARM_NOTIF_ID + 1,
            stopIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val snoozeIntent = Intent(context, AlarmRingingService::class.java).apply {
            action = AlarmRingingService.ACTION_SNOOZE_ALARM
            putExtra(EXTRA_TITLE, title)
            putExtra(EXTRA_BODY, body)
            putExtra(EXTRA_DATE, dateIso)
            putExtra(EXTRA_SLOT_ID, slotId)
            putExtra(EXTRA_SUBJECT, subject)
            putExtra(EXTRA_KIND, kind)
        }
        val snoozePending = PendingIntent.getService(
            context,
            AlarmRingingService.ALARM_NOTIF_ID + 2,
            snoozeIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(context, CHANNEL_FULLSCREEN_ALARM)
            .setSmallIcon(R.drawable.ic_stat_study)
            .setContentTitle(title)
            .setContentText(body)
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setOngoing(true)
            .setAutoCancel(false)
            .setFullScreenIntent(fsPending, true)
            .setContentIntent(fsPending)
            .addAction(R.drawable.ic_alarm, "Tắt chuông", stopPending)
            .addAction(R.drawable.ic_refresh, "Báo lại ${settings.snoozeMinutes}p", snoozePending)

        if (slotId.isNotBlank() && kind != "sleep") {
            val doneIntent = Intent(context, AlarmRingingService::class.java).apply {
                action = AlarmRingingService.ACTION_DONE_ALARM
                putExtra(EXTRA_SLOT_ID, slotId)
            }
            val donePending = PendingIntent.getService(
                context,
                AlarmRingingService.ALARM_NOTIF_ID + 3,
                doneIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            builder.addAction(R.drawable.ic_check, "✓ Đã xong", donePending)
        }

        return builder.build()
    }

    fun cancelNotification(context: Context, notifId: Int) {
        NotificationManagerCompat.from(context).cancel(notifId)
    }
}
