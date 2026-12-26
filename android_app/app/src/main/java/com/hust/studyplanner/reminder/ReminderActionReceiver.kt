package com.hust.studyplanner.reminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast
import com.hust.studyplanner.data.StudyRepository

class ReminderActionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val notifId = intent.getIntExtra(NotificationHelper.EXTRA_NOTIF_ID, -1)
        when (intent.action) {
            NotificationHelper.ACTION_MARK_DONE -> {
                val slotId = intent.getStringExtra(NotificationHelper.EXTRA_SLOT_ID).orEmpty()
                if (slotId.isNotBlank()) {
                    StudyRepository.toggleSlotDone(context, slotId, true)
                    Toast.makeText(context, "Đã đánh dấu hoàn thành ca học ✓", Toast.LENGTH_SHORT).show()
                }
                if (notifId != -1) NotificationHelper.cancelNotification(context, notifId)
            }
            NotificationHelper.ACTION_SNOOZE -> {
                val settings = StudyRepository.getReminderSettings(context)
                val title = intent.getStringExtra(NotificationHelper.EXTRA_TITLE) ?: "Nhắc ca học HUST"
                val body = intent.getStringExtra(NotificationHelper.EXTRA_BODY) ?: ""
                val dateIso = intent.getStringExtra(NotificationHelper.EXTRA_DATE) ?: StudyRepository.todayIso()
                val slotId = intent.getStringExtra(NotificationHelper.EXTRA_SLOT_ID) ?: ""
                val subject = intent.getStringExtra(NotificationHelper.EXTRA_SUBJECT) ?: ""
                val kind = intent.getStringExtra(NotificationHelper.EXTRA_KIND) ?: "pre"
                val useFs = intent.getBooleanExtra(NotificationHelper.EXTRA_USE_FULLSCREEN, false)
                ReminderScheduler.scheduleSnooze(
                    context, title, body, dateIso, slotId, subject, kind,
                    minutes = settings.snoozeMinutes, useFullScreen = useFs
                )
                if (notifId != -1) NotificationHelper.cancelNotification(context, notifId)
                Toast.makeText(context, "Sẽ nhắc lại sau ${settings.snoozeMinutes} phút", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
