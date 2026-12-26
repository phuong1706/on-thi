package com.hust.studyplanner.reminder

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.RingtoneManager
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.hust.studyplanner.R
import com.hust.studyplanner.ui.MainActivity

object NotificationHelper {
    const val CHANNEL_STUDY = "hust_study_reminders"
    const val CHANNEL_EXAM = "hust_exam_reminders"

    const val EXTRA_DATE = "extra_date"
    const val EXTRA_SLOT_ID = "extra_slot_id"
    const val EXTRA_TITLE = "extra_title"
    const val EXTRA_BODY = "extra_body"
    const val EXTRA_KIND = "extra_kind"
    const val EXTRA_NOTIF_ID = "extra_notif_id"

    const val ACTION_MARK_DONE = "com.hust.studyplanner.ACTION_MARK_DONE"
    const val ACTION_SNOOZE = "com.hust.studyplanner.ACTION_SNOOZE"

    fun ensureChannels(context: Context) {
        val manager = context.getSystemService(NotificationManager::class.java) ?: return
        val soundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
        val alarmSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
            ?: soundUri
        val audioAttr = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_NOTIFICATION_EVENT)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()
        val alarmAudioAttr = AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_ALARM)
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .build()

        val studyChannel = NotificationChannel(
            CHANNEL_STUDY,
            "Nhắc ca học & giờ ngủ",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Thông báo trước ca học, bắt đầu ca và nhắc ngủ 22h30 trước ngày thi"
            enableVibration(true)
            vibrationPattern = longArrayOf(0, 280, 140, 280)
            setSound(soundUri, audioAttr)
        }

        val examChannel = NotificationChannel(
            CHANNEL_EXAM,
            "Báo thức ngày thi HUST",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description = "Thông báo quan trọng cho 6 buổi thi cuối kỳ (Kíp 2: 08h30–12h00)"
            enableVibration(true)
            vibrationPattern = longArrayOf(0, 500, 200, 500, 200, 500)
            setSound(alarmSoundUri, alarmAudioAttr)
        }

        manager.createNotificationChannel(studyChannel)
        manager.createNotificationChannel(examChannel)
    }

    fun showReminderNotification(
        context: Context,
        notifId: Int,
        title: String,
        body: String,
        dateIso: String,
        slotId: String,
        kind: String
    ) {
        ensureChannels(context)
        val channelId = if (kind == "exam" || kind == "exam_start") CHANNEL_EXAM else CHANNEL_STUDY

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
            putExtra(EXTRA_KIND, kind)
            putExtra(EXTRA_NOTIF_ID, notifId)
        }
        val snoozePending = PendingIntent.getBroadcast(
            context,
            notifId + 200000,
            snoozeIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        builder.addAction(R.drawable.ic_alarm, "Báo lại 10p", snoozePending)

        try {
            NotificationManagerCompat.from(context).notify(notifId, builder.build())
        } catch (_: SecurityException) {
            // POST_NOTIFICATIONS chưa được cấp quyền
        }
    }

    fun cancelNotification(context: Context, notifId: Int) {
        NotificationManagerCompat.from(context).cancel(notifId)
    }
}
