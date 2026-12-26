package com.hust.studyplanner.reminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.hust.studyplanner.data.StudyRepository
import com.hust.studyplanner.widget.StudyWidgetProvider

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val notifId = intent.getIntExtra(NotificationHelper.EXTRA_NOTIF_ID, (System.currentTimeMillis() % 100000).toInt())
        val title = intent.getStringExtra(NotificationHelper.EXTRA_TITLE) ?: "Nhắc ca học HUST"
        val body = intent.getStringExtra(NotificationHelper.EXTRA_BODY) ?: "Đến giờ ôn thi rồi!"
        val dateIso = intent.getStringExtra(NotificationHelper.EXTRA_DATE) ?: StudyRepository.todayIso()
        val slotId = intent.getStringExtra(NotificationHelper.EXTRA_SLOT_ID) ?: ""
        val kind = intent.getStringExtra(NotificationHelper.EXTRA_KIND) ?: "pre"

        if (slotId.isNotBlank() && kind != "test" && kind != "sleep" && kind != "snooze") {
            if (slotId in StudyRepository.getState(context).completedSlots) {
                return
            }
        }

        NotificationHelper.showReminderNotification(context, notifId, title, body, dateIso, slotId, kind)
        StudyWidgetProvider.refreshAll(context)
    }
}
