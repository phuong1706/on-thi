package com.hust.studyplanner.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.hust.studyplanner.R
import com.hust.studyplanner.data.StudyRepository
import com.hust.studyplanner.data.SubjectStyle
import com.hust.studyplanner.reminder.NotificationHelper
import com.hust.studyplanner.ui.MainActivity

class StudyWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        for (id in appWidgetIds) {
            updateWidget(context, appWidgetManager, id)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == ACTION_REFRESH) {
            refreshAll(context)
        }
    }

    companion object {
        const val ACTION_REFRESH = "com.hust.studyplanner.ACTION_WIDGET_REFRESH"

        fun refreshAll(context: Context) {
            val appCtx = context.applicationContext
            val manager = AppWidgetManager.getInstance(appCtx)
            val ids = manager.getAppWidgetIds(ComponentName(appCtx, StudyWidgetProvider::class.java))
            for (id in ids) {
                updateWidget(appCtx, manager, id)
            }
        }

        private fun updateWidget(context: Context, manager: AppWidgetManager, appWidgetId: Int) {
            val views = RemoteViews(context.packageName, R.layout.widget_study_planner)

            val nextExam = StudyRepository.getNextUpcomingExam(context)
            val examLabel = if (nextExam != null) {
                val days = StudyRepository.daysUntil(nextExam.date)
                val suffix = when {
                    days > 0 -> "còn $days ngày"
                    days == 0L -> "THI HÔM NAY"
                    else -> "đã thi xong"
                }
                "${nextExam.code} · $suffix"
            } else {
                "HUST Ôn Thi"
            }

            val dayIso = StudyRepository.findDefaultDayIso(context)
            val (doneToday, totalToday) = StudyRepository.getDayProgress(context, dayIso)
            val nextSlot = StudyRepository.getNextSlotForToday(context)

            views.setTextViewText(R.id.widgetExamBadge, examLabel)
            views.setTextViewText(R.id.widgetProgressText, "Hôm nay: $doneToday/$totalToday ca")

            if (nextSlot != null) {
                val isDone = nextSlot.id in StudyRepository.getState(context).completedSlots
                val prefix = if (isDone) "✓ " else ""
                views.setTextViewText(
                    R.id.widgetNextTime,
                    "$prefix${nextSlot.start}–${nextSlot.end} · ${SubjectStyle.label(nextSlot.subject)}"
                )
                views.setTextViewText(R.id.widgetNextTask, nextSlot.text)
            } else {
                views.setTextViewText(R.id.widgetNextTime, "Hoàn thành lịch hôm nay")
                views.setTextViewText(R.id.widgetNextTask, "Nghỉ ngơi hoặc xem lại bản đồ kiến thức 80/20.")
            }

            val openIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                putExtra(NotificationHelper.EXTRA_DATE, dayIso)
            }
            val openPending = PendingIntent.getActivity(
                context,
                appWidgetId + 1000,
                openIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widgetRoot, openPending)

            val refreshIntent = Intent(context, StudyWidgetProvider::class.java).apply {
                action = ACTION_REFRESH
            }
            val refreshPending = PendingIntent.getBroadcast(
                context,
                appWidgetId + 2000,
                refreshIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widgetRefreshBtn, refreshPending)

            manager.updateAppWidget(appWidgetId, views)
        }
    }
}
