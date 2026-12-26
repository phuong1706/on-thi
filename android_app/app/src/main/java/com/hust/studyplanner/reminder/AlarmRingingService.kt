package com.hust.studyplanner.reminder

import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.RingtoneManager
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.PowerManager
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.widget.Toast
import com.hust.studyplanner.data.StudyRepository
import com.hust.studyplanner.ui.AlarmRingingActivity

class AlarmRingingService : Service() {

    private var mediaPlayer: MediaPlayer? = null
    private var vibrator: Vibrator? = null
    private var wakeLock: PowerManager.WakeLock? = null
    private val autoStopHandler = Handler(Looper.getMainLooper())
    private val autoStopRunnable = Runnable { stopAlarmAndFinish() }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when (intent?.action) {
            ACTION_STOP_ALARM -> {
                stopAlarmAndFinish()
                return START_NOT_STICKY
            }
            ACTION_SNOOZE_ALARM -> {
                val settings = StudyRepository.getReminderSettings(this)
                val title = intent.getStringExtra(NotificationHelper.EXTRA_TITLE) ?: "Báo thức HUST"
                val body = intent.getStringExtra(NotificationHelper.EXTRA_BODY) ?: ""
                val dateIso = intent.getStringExtra(NotificationHelper.EXTRA_DATE) ?: StudyRepository.todayIso()
                val slotId = intent.getStringExtra(NotificationHelper.EXTRA_SLOT_ID) ?: ""
                val subject = intent.getStringExtra(NotificationHelper.EXTRA_SUBJECT) ?: ""
                val kind = intent.getStringExtra(NotificationHelper.EXTRA_KIND) ?: "start"
                ReminderScheduler.scheduleSnooze(
                    this, title, body, dateIso, slotId, subject, kind,
                    minutes = settings.snoozeMinutes, useFullScreen = true
                )
                Toast.makeText(this, "Sẽ báo lại sau ${settings.snoozeMinutes} phút", Toast.LENGTH_SHORT).show()
                stopAlarmAndFinish()
                return START_NOT_STICKY
            }
            ACTION_DONE_ALARM -> {
                val slotId = intent.getStringExtra(NotificationHelper.EXTRA_SLOT_ID).orEmpty()
                if (slotId.isNotBlank()) {
                    StudyRepository.toggleSlotDone(this, slotId, true)
                    Toast.makeText(this, "Đã đánh dấu hoàn thành ca học ✓", Toast.LENGTH_SHORT).show()
                }
                stopAlarmAndFinish()
                return START_NOT_STICKY
            }
            else -> {
                val title = intent?.getStringExtra(NotificationHelper.EXTRA_TITLE) ?: "Báo thức ca học HUST"
                val body = intent?.getStringExtra(NotificationHelper.EXTRA_BODY) ?: "Đến giờ học rồi!"
                val dateIso = intent?.getStringExtra(NotificationHelper.EXTRA_DATE) ?: StudyRepository.todayIso()
                val slotId = intent?.getStringExtra(NotificationHelper.EXTRA_SLOT_ID) ?: ""
                val subject = intent?.getStringExtra(NotificationHelper.EXTRA_SUBJECT) ?: ""
                val kind = intent?.getStringExtra(NotificationHelper.EXTRA_KIND) ?: "start"

                val notif = NotificationHelper.buildFullScreenAlarmNotification(
                    this, title, body, dateIso, slotId, subject, kind
                )
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    startForeground(ALARM_NOTIF_ID, notif, ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK)
                } else {
                    startForeground(ALARM_NOTIF_ID, notif)
                }

                acquireWakeLock()
                startAudioAndVibration(kind.startsWith("exam"))
                autoStopHandler.removeCallbacks(autoStopRunnable)
                autoStopHandler.postDelayed(autoStopRunnable, 120_000L)

                try {
                    val activityIntent = Intent(this, AlarmRingingActivity::class.java).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                        putExtra(NotificationHelper.EXTRA_TITLE, title)
                        putExtra(NotificationHelper.EXTRA_BODY, body)
                        putExtra(NotificationHelper.EXTRA_DATE, dateIso)
                        putExtra(NotificationHelper.EXTRA_SLOT_ID, slotId)
                        putExtra(NotificationHelper.EXTRA_SUBJECT, subject)
                        putExtra(NotificationHelper.EXTRA_KIND, kind)
                    }
                    startActivity(activityIntent)
                } catch (_: Exception) {
                    // Fallback relies on full-screen intent notification
                }
                return START_NOT_STICKY
            }
        }
    }

    private fun startAudioAndVibration(isExam: Boolean) {
        stopAudioAndVibration()
        val settings = StudyRepository.getReminderSettings(this)

        val uri = NotificationHelper.resolveRingtoneUri(
            if (isExam) settings.examRingtoneUri else settings.studyRingtoneUri,
            RingtoneManager.TYPE_ALARM
        )
        if (uri != null) {
            try {
                mediaPlayer = MediaPlayer().apply {
                    setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_ALARM)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    setDataSource(this@AlarmRingingService, uri)
                    isLooping = true
                    prepare()
                    start()
                }
            } catch (_: Exception) {
                try {
                    val fallback = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
                        ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
                    if (fallback != null) {
                        mediaPlayer = MediaPlayer().apply {
                            setAudioAttributes(
                                AudioAttributes.Builder()
                                    .setUsage(AudioAttributes.USAGE_ALARM)
                                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                                    .build()
                            )
                            setDataSource(this@AlarmRingingService, fallback)
                            isLooping = true
                            prepare()
                            start()
                        }
                    }
                } catch (_: Exception) {
                }
            }
        }

        val pattern = NotificationHelper.vibrationPattern(settings.vibrateLevel, isExam = isExam)
        if (pattern != null) {
            vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                getSystemService(VibratorManager::class.java)?.defaultVibrator
            } else {
                @Suppress("DEPRECATION")
                getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            }
            vibrator?.vibrate(VibrationEffect.createWaveform(pattern, 0))
        }
    }

    private fun stopAudioAndVibration() {
        try {
            mediaPlayer?.stop()
            mediaPlayer?.release()
        } catch (_: Exception) {
        }
        mediaPlayer = null
        try {
            vibrator?.cancel()
        } catch (_: Exception) {
        }
        vibrator = null
    }

    private fun acquireWakeLock() {
        try {
            val pm = getSystemService(PowerManager::class.java) ?: return
            if (wakeLock?.isHeld == true) return
            wakeLock = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "hust:AlarmRingingWakeLock").apply {
                acquire(130_000L)
            }
        } catch (_: Exception) {
        }
    }

    private fun releaseWakeLock() {
        try {
            if (wakeLock?.isHeld == true) wakeLock?.release()
        } catch (_: Exception) {
        }
        wakeLock = null
    }

    private fun stopAlarmAndFinish() {
        autoStopHandler.removeCallbacks(autoStopRunnable)
        stopAudioAndVibration()
        releaseWakeLock()
        sendBroadcast(Intent(ACTION_ALARM_DISMISSED).setPackage(packageName))
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    override fun onDestroy() {
        autoStopHandler.removeCallbacks(autoStopRunnable)
        stopAudioAndVibration()
        releaseWakeLock()
        super.onDestroy()
    }

    companion object {
        const val ALARM_NOTIF_ID = 95000
        const val ACTION_START_ALARM = "com.hust.studyplanner.ACTION_START_ALARM"
        const val ACTION_STOP_ALARM = "com.hust.studyplanner.ACTION_STOP_ALARM"
        const val ACTION_SNOOZE_ALARM = "com.hust.studyplanner.ACTION_SNOOZE_ALARM"
        const val ACTION_DONE_ALARM = "com.hust.studyplanner.ACTION_DONE_ALARM"
        const val ACTION_ALARM_DISMISSED = "com.hust.studyplanner.ACTION_ALARM_DISMISSED"
    }
}
