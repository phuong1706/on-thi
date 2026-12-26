package com.hust.studyplanner.reminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat
import com.hust.studyplanner.data.StudyRepository
import com.hust.studyplanner.widget.StudyWidgetProvider

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val notifId = intent.getIntExtra(NotificationHelper.EXTRA_NOTIF_ID, (System.currentTimeMillis() % 100000).toInt())
        val rawTitle = intent.getStringExtra(NotificationHelper.EXTRA_TITLE) ?: "Nhắc ca học HUST"
        val rawBody = intent.getStringExtra(NotificationHelper.EXTRA_BODY) ?: "Đến giờ ôn thi rồi!"
        val dateIso = intent.getStringExtra(NotificationHelper.EXTRA_DATE) ?: StudyRepository.todayIso()
        val slotId = intent.getStringExtra(NotificationHelper.EXTRA_SLOT_ID) ?: ""
        val subject = intent.getStringExtra(NotificationHelper.EXTRA_SUBJECT) ?: ""
        val kind = intent.getStringExtra(NotificationHelper.EXTRA_KIND) ?: "pre"
        val useFullScreen = intent.getBooleanExtra(NotificationHelper.EXTRA_USE_FULLSCREEN, false)

        if (slotId.isNotBlank() && kind != "test" && kind != "sleep" && kind != "snooze" && kind != "custom") {
            if (slotId in StudyRepository.getState(context).completedSlots) {
                return
            }
        }

        val title = NotificationHelper.buildPersonalizedTitle(context, rawTitle)
        val body = NotificationHelper.buildPersonalizedBody(context, rawBody, subject, kind)
        val settings = StudyRepository.getReminderSettings(context)

        if (useFullScreen && settings.fullScreenAlarmEnabled) {
            val serviceIntent = Intent(context, AlarmRingingService::class.java).apply {
                action = AlarmRingingService.ACTION_START_ALARM
                putExtra(NotificationHelper.EXTRA_TITLE, title)
                putExtra(NotificationHelper.EXTRA_BODY, body)
                putExtra(NotificationHelper.EXTRA_DATE, dateIso)
                putExtra(NotificationHelper.EXTRA_SLOT_ID, slotId)
                putExtra(NotificationHelper.EXTRA_SUBJECT, subject)
                putExtra(NotificationHelper.EXTRA_KIND, kind)
            }
            try {
                ContextCompat.startForegroundService(context, serviceIntent)
            } catch (_: Exception) {
                NotificationHelper.showReminderNotification(context, notifId, title, body, dateIso, slotId, subject, kind)
            }
        } else {
            NotificationHelper.showReminderNotification(context, notifId, title, body, dateIso, slotId, subject, kind)
        }
        StudyWidgetProvider.refreshAll(context)
    }
}
