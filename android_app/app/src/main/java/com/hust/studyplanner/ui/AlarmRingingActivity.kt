package com.hust.studyplanner.ui

import android.app.KeyguardManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Build
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import com.hust.studyplanner.data.StudyRepository
import com.hust.studyplanner.data.SubjectStyle
import com.hust.studyplanner.databinding.ActivityAlarmRingingBinding
import com.hust.studyplanner.reminder.AlarmRingingService
import com.hust.studyplanner.reminder.NotificationHelper
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AlarmRingingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAlarmRingingBinding
    private var dateIso: String = ""
    private var slotId: String = ""
    private var subject: String = ""
    private var titleText: String = ""
    private var bodyText: String = ""
    private var kind: String = "start"

    private val dismissReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            finish()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
            setShowWhenLocked(true)
            setTurnScreenOn(true)
            getSystemService(KeyguardManager::class.java)?.requestDismissKeyguard(this, null)
        } else {
            @Suppress("DEPRECATION")
            window.addFlags(
                WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
                    WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON or
                    WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
            )
        }
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        binding = ActivityAlarmRingingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val baseTop = binding.alarmRoot.paddingTop
        val baseBottom = binding.alarmRoot.paddingBottom
        val baseLeft = binding.alarmRoot.paddingLeft
        val baseRight = binding.alarmRoot.paddingRight
        ViewCompat.setOnApplyWindowInsetsListener(binding.alarmRoot) { v, wi ->
            val insets = wi.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            v.setPadding(baseLeft + insets.left, baseTop + insets.top, baseRight + insets.right, baseBottom + insets.bottom)
            wi
        }

        readExtrasAndBind(intent)

        val filter = IntentFilter(AlarmRingingService.ACTION_ALARM_DISMISSED)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(dismissReceiver, filter, Context.RECEIVER_NOT_EXPORTED)
        } else {
            registerReceiver(dismissReceiver, filter)
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        readExtrasAndBind(intent)
    }

    private fun readExtrasAndBind(intent: Intent) {
        titleText = intent.getStringExtra(NotificationHelper.EXTRA_TITLE) ?: "Báo thức ca học HUST"
        bodyText = intent.getStringExtra(NotificationHelper.EXTRA_BODY) ?: "Đến giờ ôn thi rồi!"
        dateIso = intent.getStringExtra(NotificationHelper.EXTRA_DATE) ?: StudyRepository.todayIso()
        slotId = intent.getStringExtra(NotificationHelper.EXTRA_SLOT_ID).orEmpty()
        subject = intent.getStringExtra(NotificationHelper.EXTRA_SUBJECT).orEmpty()
        kind = intent.getStringExtra(NotificationHelper.EXTRA_KIND) ?: "start"

        val isExam = kind.startsWith("exam")
        val grad = GradientDrawable(
            GradientDrawable.Orientation.TOP_BOTTOM,
            if (isExam) intArrayOf(Color.parseColor("#7E2424"), Color.parseColor("#471313"))
            else intArrayOf(Color.parseColor("#356156"), Color.parseColor("#1B3831"))
        )
        binding.alarmRoot.background = grad

        val now = Date()
        binding.tvAlarmClock.text = SimpleDateFormat("HH:mm", Locale.getDefault()).format(now)
        binding.tvAlarmDate.text = SimpleDateFormat("EEEE · dd/MM/yyyy", Locale("vi", "VN")).format(now)

        binding.tvAlarmSubjectBadge.text = when {
            isExam -> "LỊCH THI · ${SubjectStyle.label(subject).uppercase()}"
            kind == "sleep" -> "GIỜ NGỦ TRƯỚC NGÀY THI"
            subject.isNotBlank() -> SubjectStyle.label(subject).uppercase()
            else -> "HUST ÔN THI"
        }
        binding.tvAlarmTitle.text = titleText
        binding.tvAlarmBody.text = bodyText
        binding.tvAlarmBody.background = GradientDrawable().apply {
            cornerRadius = 28f
            setColor(Color.parseColor("#26FFFFFF"))
        }

        val snoozeMins = StudyRepository.getReminderSettings(this).snoozeMinutes
        binding.btnAlarmSnooze.text = "Báo lại $snoozeMins phút"
        binding.btnAlarmDone.visibility = if (slotId.isNotBlank() && kind != "sleep") View.VISIBLE else View.GONE

        binding.btnAlarmStart.setOnClickListener {
            sendServiceAction(AlarmRingingService.ACTION_STOP_ALARM)
            val open = Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                putExtra(NotificationHelper.EXTRA_DATE, dateIso)
                putExtra(NotificationHelper.EXTRA_SLOT_ID, slotId)
            }
            startActivity(open)
            finish()
        }

        binding.btnAlarmSnooze.setOnClickListener {
            sendServiceAction(AlarmRingingService.ACTION_SNOOZE_ALARM)
            finish()
        }

        binding.btnAlarmDone.setOnClickListener {
            sendServiceAction(AlarmRingingService.ACTION_DONE_ALARM)
            finish()
        }
    }

    private fun sendServiceAction(action: String) {
        val si = Intent(this, AlarmRingingService::class.java).apply {
            this.action = action
            putExtra(NotificationHelper.EXTRA_TITLE, titleText)
            putExtra(NotificationHelper.EXTRA_BODY, bodyText)
            putExtra(NotificationHelper.EXTRA_DATE, dateIso)
            putExtra(NotificationHelper.EXTRA_SLOT_ID, slotId)
            putExtra(NotificationHelper.EXTRA_SUBJECT, subject)
            putExtra(NotificationHelper.EXTRA_KIND, kind)
        }
        startService(si)
    }

    override fun onDestroy() {
        try {
            unregisterReceiver(dismissReceiver)
        } catch (_: Exception) {
        }
        super.onDestroy()
    }
}
