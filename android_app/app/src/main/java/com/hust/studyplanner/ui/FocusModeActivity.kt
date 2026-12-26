package com.hust.studyplanner.ui

import android.content.Context
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.media.RingtoneManager
import android.os.Build
import android.os.Bundle
import android.os.CountDownTimer
import android.os.Handler
import android.os.Looper
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.view.View
import android.view.WindowManager
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.google.android.material.chip.Chip
import com.hust.studyplanner.R
import com.hust.studyplanner.data.StudyRepository
import com.hust.studyplanner.data.StudySlot
import com.hust.studyplanner.data.SubjectStyle
import com.hust.studyplanner.databinding.ActivityFocusModeBinding
import java.time.Duration
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

class FocusModeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFocusModeBinding
    private val clockHandler = Handler(Looper.getMainLooper())
    private var countDownTimer: CountDownTimer? = null

    private var slotsPool: List<StudySlot> = emptyList()
    private var currentIndex: Int = 0
    private var isDimmed: Boolean = false

    private enum class Mode { CLOCK, POMO_25_5, DEEP_50_10, EXAM_90 }
    private var mode: Mode = Mode.CLOCK
    private var isBreakPhase: Boolean = false
    private var timerRunning: Boolean = false
    private var totalDurationMillis: Long = 25 * 60_000L
    private var remainingMillis: Long = 25 * 60_000L

    private val timeFmt = DateTimeFormatter.ofPattern("HH:mm")
    private val secFmt = DateTimeFormatter.ofPattern(":ss")
    private val dateFmt = DateTimeFormatter.ofPattern("EEEE · dd/MM/yyyy", Locale("vi", "VN"))

    private val clockTick = object : Runnable {
        override fun run() {
            updateClockAndProgress()
            clockHandler.postDelayed(this, 1000L)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        binding = ActivityFocusModeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        WindowInsetsControllerCompat(window, window.decorView).apply {
            isAppearanceLightStatusBars = false
            isAppearanceLightNavigationBars = false
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            hide(WindowInsetsCompat.Type.systemBars())
        }

        val basePadH = binding.focusRoot.paddingLeft
        val basePadV = binding.focusRoot.paddingTop
        ViewCompat.setOnApplyWindowInsetsListener(binding.focusRoot) { v, wi ->
            val cutout = wi.getInsets(WindowInsetsCompat.Type.displayCutout())
            v.setPadding(
                basePadH + cutout.left,
                basePadV + cutout.top,
                basePadH + cutout.right,
                basePadV + cutout.bottom
            )
            wi
        }

        loadSlotsPool()
        setupControls()
        renderActiveSlot()
        styleModeChips()
        updateClockAndProgress()
    }

    override fun onResume() {
        super.onResume()
        clockHandler.removeCallbacks(clockTick)
        clockHandler.post(clockTick)
    }

    override fun onPause() {
        clockHandler.removeCallbacks(clockTick)
        super.onPause()
    }

    override fun onDestroy() {
        clockHandler.removeCallbacks(clockTick)
        countDownTimer?.cancel()
        super.onDestroy()
    }

    private fun loadSlotsPool() {
        val targetDate = intent.getStringExtra(EXTRA_DATE) ?: StudyRepository.findDefaultDayIso(this)
        val targetSlotId = intent.getStringExtra(EXTRA_SLOT_ID)
        val plan = StudyRepository.getPlan(this)

        val daySlots = plan.schedule.firstOrNull { it.date == targetDate }
            ?.slots?.filter { it.isTrackable }.orEmpty()
        slotsPool = if (daySlots.isNotEmpty()) {
            daySlots
        } else {
            StudyRepository.getAllTrackableSlots(this)
        }

        currentIndex = when {
            !targetSlotId.isNullOrBlank() -> slotsPool.indexOfFirst { it.id == targetSlotId }.takeIf { it >= 0 } ?: 0
            else -> {
                val next = StudyRepository.getNextSlotForToday(this)
                slotsPool.indexOfFirst { it.id == next?.id }.takeIf { it >= 0 } ?: 0
            }
        }
    }

    private fun setupControls() {
        binding.chipGroupFocusMode.setOnCheckedStateChangeListener { _, ids ->
            if (ids.isEmpty()) return@setOnCheckedStateChangeListener
            val newMode = when (ids.first()) {
                R.id.chipFocusPomo -> Mode.POMO_25_5
                R.id.chipFocusDeep -> Mode.DEEP_50_10
                R.id.chipFocusExam -> Mode.EXAM_90
                else -> Mode.CLOCK
            }
            switchMode(newMode)
        }

        binding.btnTimerToggle.setOnClickListener {
            if (timerRunning) pauseTimer() else startTimer()
        }

        binding.btnTimerReset.setOnClickListener {
            resetTimerForPhase()
        }

        binding.btnTimerPhase.setOnClickListener {
            isBreakPhase = !isBreakPhase
            resetTimerForPhase()
        }

        binding.btnPrevSlot.setOnClickListener {
            if (slotsPool.isNotEmpty()) {
                currentIndex = (currentIndex - 1 + slotsPool.size) % slotsPool.size
                renderActiveSlot()
                updateClockAndProgress()
            }
        }

        binding.btnNextSlot.setOnClickListener {
            if (slotsPool.isNotEmpty()) {
                currentIndex = (currentIndex + 1) % slotsPool.size
                renderActiveSlot()
                updateClockAndProgress()
            }
        }

        binding.btnDimScreen.setOnClickListener {
            isDimmed = !isDimmed
            val lp = window.attributes
            lp.screenBrightness = if (isDimmed) 0.12f else -1f
            window.attributes = lp
            binding.btnDimScreen.setTextColor(Color.parseColor(if (isDimmed) "#6AD1B3" else "#A7CBC0"))
            binding.btnDimScreen.text = if (isDimmed) "Sáng" else "Dịu"
        }

        binding.btnExitFocus.setOnClickListener { finish() }

        binding.btnFocusMarkDone.setOnClickListener {
            val raw = slotsPool.getOrNull(currentIndex) ?: return@setOnClickListener
            val currentlyDone = raw.id in StudyRepository.getState(this).completedSlots
            StudyRepository.toggleSlotDone(this, raw.id, !currentlyDone)
            Toast.makeText(
                this,
                if (!currentlyDone) "Đã hoàn thành ca học ✓" else "Đã bỏ đánh dấu hoàn thành",
                Toast.LENGTH_SHORT
            ).show()
            if (!currentlyDone) {
                val doneSet = StudyRepository.getState(this).completedSlots
                val nextUndone = slotsPool.indexOfFirst { it.id !in doneSet }
                if (nextUndone >= 0 && nextUndone != currentIndex) {
                    currentIndex = nextUndone
                }
            }
            renderActiveSlot()
        }

        binding.btnFocusOpenMap.setOnClickListener {
            val raw = slotsPool.getOrNull(currentIndex) ?: return@setOnClickListener
            val mapPath = SubjectStyle.mapPathForSubject(raw.subject) ?: return@setOnClickListener
            WebViewerActivity.open(this, SubjectStyle.label(raw.subject), mapPath)
        }
    }

    private fun switchMode(newMode: Mode) {
        countDownTimer?.cancel()
        timerRunning = false
        mode = newMode
        isBreakPhase = false
        styleModeChips()

        if (mode == Mode.CLOCK) {
            binding.layoutTimerControls.visibility = View.GONE
            binding.tvFocusSeconds.visibility = View.VISIBLE
            updateClockAndProgress()
        } else {
            binding.layoutTimerControls.visibility = View.VISIBLE
            binding.tvFocusSeconds.visibility = View.GONE
            binding.btnTimerPhase.visibility = if (mode == Mode.EXAM_90) View.GONE else View.VISIBLE
            resetTimerForPhase()
        }
    }

    private fun styleModeChips() {
        val pairs = listOf(
            binding.chipFocusClock to (mode == Mode.CLOCK),
            binding.chipFocusPomo to (mode == Mode.POMO_25_5),
            binding.chipFocusDeep to (mode == Mode.DEEP_50_10),
            binding.chipFocusExam to (mode == Mode.EXAM_90)
        )
        pairs.forEach { (chip: Chip, selected) ->
            chip.chipBackgroundColor = ColorStateList.valueOf(
                Color.parseColor(if (selected) "#2D594E" else "#182924")
            )
            chip.chipStrokeColor = ColorStateList.valueOf(
                Color.parseColor(if (selected) "#6AD1B3" else "#2E4E45")
            )
            chip.setTextColor(Color.parseColor(if (selected) "#FFFFFF" else "#BFD9D1"))
        }
    }

    private fun phaseDurationMinutes(): Int = when (mode) {
        Mode.POMO_25_5 -> if (isBreakPhase) 5 else 25
        Mode.DEEP_50_10 -> if (isBreakPhase) 10 else 50
        Mode.EXAM_90 -> 90
        Mode.CLOCK -> 0
    }

    private fun resetTimerForPhase() {
        countDownTimer?.cancel()
        timerRunning = false
        totalDurationMillis = phaseDurationMinutes() * 60_000L
        remainingMillis = totalDurationMillis
        binding.btnTimerToggle.text = "Bắt đầu"
        updatePhaseLabel()
        updateTimerUi()
    }

    private fun updatePhaseLabel() {
        binding.btnTimerPhase.text = when (mode) {
            Mode.POMO_25_5 -> if (isBreakPhase) "Học 25p" else "Nghỉ 5p"
            Mode.DEEP_50_10 -> if (isBreakPhase) "Học 50p" else "Nghỉ 10p"
            else -> ""
        }
    }

    private fun startTimer() {
        if (remainingMillis <= 0L) resetTimerForPhase()
        timerRunning = true
        binding.btnTimerToggle.text = "Tạm dừng"
        countDownTimer?.cancel()
        countDownTimer = object : CountDownTimer(remainingMillis, 500L) {
            override fun onTick(millisUntilFinished: Long) {
                remainingMillis = millisUntilFinished
                updateTimerUi()
            }

            override fun onFinish() {
                remainingMillis = 0L
                timerRunning = false
                binding.btnTimerToggle.text = "Bắt đầu"
                updateTimerUi()
                playFinishChime()

                val msg = if (isBreakPhase) "Hết giờ nghỉ — quay lại tập trung nhé!" else "Hoàn thành phiên học! Nghỉ ngắn chút nhé."
                Toast.makeText(this@FocusModeActivity, msg, Toast.LENGTH_LONG).show()
                if (mode == Mode.POMO_25_5 || mode == Mode.DEEP_50_10) {
                    isBreakPhase = !isBreakPhase
                    resetTimerForPhase()
                }
            }
        }.start()
    }

    private fun pauseTimer() {
        countDownTimer?.cancel()
        timerRunning = false
        binding.btnTimerToggle.text = "Tiếp tục"
    }

    private data class SlotTiming(
        val totalSec: Long,
        val elapsedSec: Long,
        val remainSec: Long,
        val pct: Int,
        val statusLabel: String,
        val isActiveDate: Boolean
    )

    private fun computeSlotTiming(slot: StudySlot, now: ZonedDateTime): SlotTiming? {
        val stTime = StudyRepository.parseTimeSafe(slot.start) ?: return null
        val enTime = StudyRepository.parseTimeSafe(slot.end) ?: return null
        val slotDate = try { LocalDate.parse(slot.date) } catch (_: Exception) { return null }
        val startZdt = ZonedDateTime.of(slotDate, stTime, StudyRepository.ZONE_ID)
        val endZdt = ZonedDateTime.of(slotDate, enTime, StudyRepository.ZONE_ID)
        val totalSec = Duration.between(startZdt, endZdt).seconds.coerceAtLeast(1L)

        if (slotDate != now.toLocalDate()) {
            return SlotTiming(
                totalSec = totalSec,
                elapsedSec = 0L,
                remainSec = totalSec,
                pct = 0,
                statusLabel = "Lịch ngày ${slot.displayDate}",
                isActiveDate = false
            )
        }

        val rawElapsed = Duration.between(startZdt, now).seconds
        return when {
            rawElapsed < 0 -> {
                val waitMin = ((-rawElapsed) + 59L) / 60L
                SlotTiming(totalSec, 0L, totalSec, 0, "Bắt đầu sau ${formatMinutes(waitMin)}", true)
            }
            rawElapsed <= totalSec -> {
                val remSec = (totalSec - rawElapsed).coerceAtLeast(0L)
                val pct = ((rawElapsed * 100L) / totalSec).toInt().coerceIn(0, 100)
                SlotTiming(totalSec, rawElapsed, remSec, pct, "Còn lại: ${formatMinutes(remSec / 60L)}", true)
            }
            else -> {
                SlotTiming(totalSec, totalSec, 0L, 100, "Đã hết giờ ca", true)
            }
        }
    }

    private fun updateTimerUi() {
        val totalSec = (remainingMillis / 1000L).coerceAtLeast(0L)
        val elapsedMs = (totalDurationMillis - remainingMillis).coerceAtLeast(0L)
        val mins = totalSec / 60L
        val secs = totalSec % 60L
        binding.tvFocusClock.text = String.format("%02d:%02d", mins, secs)
        val pct = if (totalDurationMillis > 0L) {
            ((elapsedMs * 100L) / totalDurationMillis).toInt().coerceIn(0, 100)
        } else 0
        binding.pbFocusProgress.progress = pct
        binding.pbFocusProgress.setIndicatorColor(
            Color.parseColor(if (isBreakPhase) "#F0C97D" else "#6AD1B3")
        )
        binding.tvProgressElapsed.text = "Đã qua: ${formatMmSs(elapsedMs)}"
        binding.tvProgressPercent.text = "$pct%"
        binding.tvProgressTotal.text = "Tổng: ${phaseDurationMinutes()}p"
        binding.tvTimelineStart.text = "00:00"
        binding.tvTimelineRemain.text = "Còn lại: ${formatMmSs(remainingMillis)}"
        binding.tvTimelineEnd.text = String.format("%02d:00", phaseDurationMinutes())

        val label = when {
            isBreakPhase -> "Nghỉ giải lao · ${phaseDurationMinutes()} phút"
            mode == Mode.EXAM_90 -> "Bấm giờ luyện đề · 90 phút"
            else -> "Tập trung sâu · Phiên ${phaseDurationMinutes()} phút"
        }
        binding.tvFocusSubClock.text = if (timerRunning) label else "$label (đang tạm dừng)"
    }

    private fun updateClockAndProgress() {
        val now = ZonedDateTime.now(StudyRepository.ZONE_ID)
        val raw = slotsPool.getOrNull(currentIndex)
        val slot = raw?.let { StudyRepository.getEffectiveSlot(this, it) }
        val timing = slot?.let { computeSlotTiming(it, now) }

        // Always keep mini slot progress bar updated in Timer modes
        if (mode != Mode.CLOCK && slot != null && timing != null) {
            binding.layoutCardSlotBar.visibility = View.VISIBLE
            binding.pbCardSlotProgress.progress = timing.pct
            binding.tvCardSlotTimeline.text =
                "Ca học ${slot.start}–${slot.end}: Đã qua ${formatMinutes(timing.elapsedSec / 60L)} / ${formatMinutes(timing.totalSec / 60L)} (${timing.pct}%)"
        } else {
            binding.layoutCardSlotBar.visibility = View.GONE
        }

        if (mode != Mode.CLOCK) return

        binding.tvFocusClock.text = now.format(timeFmt)
        binding.tvFocusSeconds.text = now.format(secFmt)
        binding.pbFocusProgress.setIndicatorColor(Color.parseColor("#6AD1B3"))

        val dateStr = now.format(dateFmt).replaceFirstChar { it.uppercase() }
        if (slot != null && timing != null) {
            binding.pbFocusProgress.progress = timing.pct
            binding.tvProgressElapsed.text = "Đã qua: ${formatMinutes(timing.elapsedSec / 60L)}"
            binding.tvProgressPercent.text = "${timing.pct}%"
            binding.tvProgressTotal.text = "Tổng: ${formatMinutes(timing.totalSec / 60L)}"
            binding.tvTimelineStart.text = slot.start
            binding.tvTimelineRemain.text = timing.statusLabel
            binding.tvTimelineEnd.text = slot.end
            binding.tvFocusSubClock.text = if (timing.isActiveDate) "$dateStr · ${timing.statusLabel}" else dateStr
            return
        }
        binding.pbFocusProgress.progress = 0
        binding.tvProgressElapsed.text = "Đã qua: 0p"
        binding.tvProgressPercent.text = "0%"
        binding.tvProgressTotal.text = "Tổng: 0p"
        binding.tvTimelineStart.text = "--:--"
        binding.tvTimelineRemain.text = "Chưa có ca học"
        binding.tvTimelineEnd.text = "--:--"
        binding.tvFocusSubClock.text = dateStr
    }

    private fun renderActiveSlot() {
        val raw = slotsPool.getOrNull(currentIndex) ?: return
        val slot = StudyRepository.getEffectiveSlot(this, raw)
        val isDone = raw.id in StudyRepository.getState(this).completedSlots
        val (doneToday, totalToday) = StudyRepository.getDayProgress(this, raw.date)

        binding.tvFocusSubjectBadge.text = if (slot.isExam) "THI ${SubjectStyle.shortLabel(slot.subject)}" else SubjectStyle.shortLabel(slot.subject)
        binding.tvFocusSubjectBadge.setTextColor(if (slot.isExam) Color.WHITE else SubjectStyle.textColor(slot.subject))
        binding.tvFocusSubjectBadge.background = GradientDrawable().apply {
            cornerRadius = 999f
            setColor(if (slot.isExam) Color.parseColor("#B84242") else SubjectStyle.bgColor(slot.subject))
            setStroke(2, if (slot.isExam) Color.parseColor("#9A3333") else SubjectStyle.borderColor(slot.subject))
        }

        binding.tvFocusSlotTime.text = "${slot.start}–${slot.end}"
        val dayPrefix = if (raw.date == StudyRepository.todayIso()) "Hôm nay" else raw.displayDate
        binding.tvFocusTaskTitle.text = "$dayPrefix · Ca ${slot.period} · Tiến độ ngày $doneToday/$totalToday ca"
        binding.tvFocusTaskBody.text = slot.text

        val goal = StudyRepository.getExamGoalSummaryForSubject(this, slot.subject)
        val trap = StudyRepository.getRandomTrapForSubject(this, slot.subject)
        val extra = buildString {
            goal?.let { append("🎯 ").append(it) }
            if (trap != null) {
                if (isNotEmpty()) append("\n")
                append("⚠ Bẫy: ").append(trap)
            }
        }
        if (extra.isNotBlank()) {
            binding.tvFocusGoalTrap.visibility = View.VISIBLE
            binding.tvFocusGoalTrap.text = extra
            binding.tvFocusGoalTrap.background = GradientDrawable().apply {
                cornerRadius = 22f
                setColor(Color.parseColor("#213832"))
            }
        } else {
            binding.tvFocusGoalTrap.visibility = View.GONE
        }

        binding.btnFocusMarkDone.text = if (isDone) "✓ Đã xong ca (chạm để hoàn tác)" else "✓ Hoàn thành ca"
        binding.btnFocusMarkDone.backgroundTintList = ColorStateList.valueOf(
            Color.parseColor(if (isDone) "#31534A" else "#4A7C6F")
        )

        val mapPath = SubjectStyle.mapPathForSubject(slot.subject)
        if (mapPath != null) {
            binding.btnFocusOpenMap.visibility = View.VISIBLE
            binding.btnFocusOpenMap.text = if (slot.subject == "TRIET") "Đáp án ↗" else "Bản đồ ↗"
        } else {
            binding.btnFocusOpenMap.visibility = View.GONE
        }
    }

    private fun playFinishChime() {
        try {
            val uri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)
            RingtoneManager.getRingtone(this, uri)?.play()
        } catch (_: Exception) {
        }
        try {
            val vib = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                getSystemService(VibratorManager::class.java)?.defaultVibrator
            } else {
                @Suppress("DEPRECATION")
                getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            }
            vib?.vibrate(VibrationEffect.createWaveform(longArrayOf(0, 260, 140, 260), -1))
        } catch (_: Exception) {
        }
    }

    private fun formatMinutes(minutes: Long): String {
        val h = minutes / 60L
        val m = minutes % 60L
        return if (h > 0) "${h}g ${m}p" else "${m}p"
    }

    private fun formatMmSs(millis: Long): String {
        val totalSec = (millis / 1000L).coerceAtLeast(0L)
        return String.format("%02d:%02d", totalSec / 60L, totalSec % 60L)
    }

    companion object {
        private const val EXTRA_DATE = "extra_focus_date"
        private const val EXTRA_SLOT_ID = "extra_focus_slot_id"

        fun open(context: Context, dateIso: String? = null, slotId: String? = null) {
            val intent = Intent(context, FocusModeActivity::class.java).apply {
                if (!dateIso.isNullOrBlank()) putExtra(EXTRA_DATE, dateIso)
                if (!slotId.isNullOrBlank()) putExtra(EXTRA_SLOT_ID, slotId)
            }
            context.startActivity(intent)
        }
    }
}
