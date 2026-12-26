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
                val title = intent.getStringExtra(NotificationHelper.EXTRA_TITLE) ?: "Nhắc ca học HUST"
                val body = intent.getStringExtra(NotificationHelper.EXTRA_BODY) ?: ""
                val dateIso = intent.getStringExtra(NotificationHelper.EXTRA_DATE) ?: StudyRepository.todayIso()
                val slotId = intent.getStringExtra(NotificationHelper.EXTRA_SLOT_ID) ?: ""
                val kind = intent.getStringExtra(NotificationHelper.EXTRA_KIND) ?: "pre"
                ReminderScheduler.scheduleSnooze(context, title, body, dateIso, slotId, kind, minutes = 10)
                if (notifId != -1) NotificationHelper.cancelNotification(context, notifId)
                Toast.makeText(context, "Sẽ nhắc lại sau 10 phút", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
