package com.hust.studyplanner.ui

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.PowerManager
import android.provider.Settings
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.hust.studyplanner.R
import com.hust.studyplanner.calendar.CalendarSyncManager
import com.hust.studyplanner.data.DeviceCalendar
import com.hust.studyplanner.data.StudyRepository
import com.hust.studyplanner.databinding.FragmentRemindersCalendarBinding
import com.hust.studyplanner.reminder.NotificationHelper
import com.hust.studyplanner.reminder.ReminderScheduler
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class RemindersCalendarFragment : Fragment(), MainActivity.Refreshable {

    private var _binding: FragmentRemindersCalendarBinding? = null
    private val binding get() = _binding!!
    private var calendars: List<DeviceCalendar> = emptyList()
    private var bindingControls = false

    private val notifPermLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { refreshUi() }

    private val calendarPermLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { refreshUi() }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRemindersCalendarBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupListeners()
        refreshUi()
    }

    override fun onResume() {
        super.onResume()
        refreshUi()
    }

    @SuppressLint("BatteryLife")
    private fun setupListeners() {
        val ctx = requireContext()

        binding.btnPermNotif.setOnClickListener {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                notifPermLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }

        binding.btnPermAlarm.setOnClickListener {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                try {
                    val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM).apply {
                        data = Uri.parse("package:${ctx.packageName}")
                    }
                    startActivity(intent)
                } catch (_: Exception) {
                    startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                        data = Uri.parse("package:${ctx.packageName}")
                    })
                }
            }
        }

        binding.btnPermCalendar.setOnClickListener {
            calendarPermLauncher.launch(
                arrayOf(Manifest.permission.READ_CALENDAR, Manifest.permission.WRITE_CALENDAR)
            )
        }

        binding.btnPermBattery.setOnClickListener {
            try {
                val intent = Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS).apply {
                    data = Uri.parse("package:${ctx.packageName}")
                }
                startActivity(intent)
            } catch (_: Exception) {
                startActivity(Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS))
            }
        }

        binding.swRemindersEnabled.setOnCheckedChangeListener { _, checked ->
            if (bindingControls) return@setOnCheckedChangeListener
            updateSettingsAndReschedule { it.copy(enabled = checked) }
        }

        binding.chipGroupLeadMinutes.setOnCheckedStateChangeListener { _, checkedIds ->
            if (bindingControls || checkedIds.isEmpty()) return@setOnCheckedStateChangeListener
            val mins = when (checkedIds.first()) {
                R.id.chipLead5 -> 5
                R.id.chipLead10 -> 10
                R.id.chipLead15 -> 15
                R.id.chipLead30 -> 30
                else -> 15
            }
            updateSettingsAndReschedule { it.copy(leadMinutes = mins, calendarLeadMinutes = mins) }
        }

        binding.swRemindAtStart.setOnCheckedChangeListener { _, checked ->
            if (!bindingControls) updateSettingsAndReschedule { it.copy(remindAtStart = checked) }
        }

        binding.swRemindSleep.setOnCheckedChangeListener { _, checked ->
            if (!bindingControls) updateSettingsAndReschedule { it.copy(remindSleep = checked) }
        }

        binding.swRemindExams.setOnCheckedChangeListener { _, checked ->
            if (!bindingControls) updateSettingsAndReschedule { it.copy(remindExams = checked) }
        }

        binding.swIncludeFixed.setOnCheckedChangeListener { _, checked ->
            if (!bindingControls) {
                val s = StudyRepository.getReminderSettings(ctx)
                StudyRepository.saveReminderSettings(ctx, s.copy(includeFixedInCalendar = checked))
            }
        }

        binding.spinnerCalendars.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (bindingControls) return
                val cal = calendars.getOrNull(position) ?: return
                val s = StudyRepository.getReminderSettings(ctx)
                StudyRepository.saveReminderSettings(
                    ctx,
                    s.copy(selectedCalendarId = cal.id, selectedCalendarName = cal.displayName)
                )
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        binding.btnTestNotifNow.setOnClickListener {
            val next = StudyRepository.getNextSlotForToday(ctx)
            NotificationHelper.showReminderNotification(
                ctx,
                99901,
                "Thử thông báo HUST Ôn Thi",
                next?.let { "Ca tiếp theo: ${it.start}–${it.end} · ${it.text}" }
                    ?: "Thông báo hoạt động bình thường trên Vivo!",
                StudyRepository.findDefaultDayIso(ctx),
                next?.id.orEmpty(),
                "test"
            )
            Toast.makeText(ctx, "Đã gửi thông báo thử ✓", Toast.LENGTH_SHORT).show()
        }

        binding.btnTestAlarm10s.setOnClickListener {
            ReminderScheduler.scheduleTestAlarmIn10Sec(ctx)
            Toast.makeText(ctx, "Đã đặt báo thức sau 10 giây — hãy thử khóa màn hình hoặc thoát app!", Toast.LENGTH_LONG).show()
        }

        binding.btnSyncCalendar.setOnClickListener {
            if (!CalendarSyncManager.hasCalendarPermissions(ctx)) {
                calendarPermLauncher.launch(
                    arrayOf(Manifest.permission.READ_CALENDAR, Manifest.permission.WRITE_CALENDAR)
                )
                return@setOnClickListener
            }
            val selectedCal = calendars.getOrNull(binding.spinnerCalendars.selectedItemPosition)
            if (selectedCal == null) {
                binding.tvCalendarStatus.text = "Không tìm thấy lịch có quyền ghi trên máy."
                return@setOnClickListener
            }
            val s = StudyRepository.getReminderSettings(ctx)
            val result = CalendarSyncManager.syncStudyPlanToCalendar(
                ctx,
                selectedCal.id,
                s.calendarLeadMinutes,
                s.includeFixedInCalendar
            )
            binding.tvCalendarStatus.text = "${result.message}\nLịch đích: ${selectedCal.label}"
            Toast.makeText(ctx, if (result.ok) "Đồng bộ Lịch thành công ✓" else result.message, Toast.LENGTH_SHORT).show()
        }

        binding.btnClearCalendar.setOnClickListener {
            if (!CalendarSyncManager.hasCalendarPermissions(ctx)) {
                Toast.makeText(ctx, "Cần cấp quyền Lịch trước.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val selectedCal = calendars.getOrNull(binding.spinnerCalendars.selectedItemPosition)
            MaterialAlertDialogBuilder(ctx)
                .setTitle("Xóa sự kiện HUST đã đồng bộ?")
                .setMessage("Chỉ các sự kiện có gắn thẻ [HUST-STUDY-PLANNER-2026] sẽ bị xóa. Lịch cá nhân khác của bạn vẫn an toàn.")
                .setPositiveButton("Xóa") { _, _ ->
                    val res = CalendarSyncManager.clearSyncedEvents(ctx, selectedCal?.id ?: -1L)
                    binding.tvCalendarStatus.text = res.message
                    Toast.makeText(ctx, res.message, Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("Hủy", null)
                .show()
        }
    }

    private fun updateSettingsAndReschedule(transform: (com.hust.studyplanner.data.ReminderSettings) -> com.hust.studyplanner.data.ReminderSettings) {
        val ctx = requireContext()
        val updated = transform(StudyRepository.getReminderSettings(ctx))
        StudyRepository.saveReminderSettings(ctx, updated)
        val count = ReminderScheduler.rescheduleAll(ctx)
        renderAlarmPreview(count)
    }

    override fun refreshUi() {
        if (_binding == null) return
        val ctx = requireContext()
        bindingControls = true

        // Permissions
        val notifOk = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(ctx, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED
        } else true
        binding.tvPermNotif.text = if (notifOk) "✓ Thông báo: Đã cấp" else "⚠ Thông báo: Chưa cấp"
        binding.btnPermNotif.isEnabled = !notifOk

        val exactOk = ReminderScheduler.canScheduleExact(ctx)
        binding.tvPermAlarm.text = if (exactOk) "✓ Báo thức chính xác: Đã bật" else "⚠ Báo thức chính xác: Chưa bật"
        binding.btnPermAlarm.isEnabled = !exactOk

        val calOk = CalendarSyncManager.hasCalendarPermissions(ctx)
        binding.tvPermCalendar.text = if (calOk) "✓ Lịch điện thoại: Đã cấp" else "⚠ Lịch điện thoại: Chưa cấp"
        binding.btnPermCalendar.isEnabled = !calOk

        val pm = ctx.getSystemService(PowerManager::class.java)
        val batteryOk = pm?.isIgnoringBatteryOptimizations(ctx.packageName) == true
        binding.tvPermBattery.text = if (batteryOk) "✓ Chạy nền (Pin): Đã bỏ giới hạn" else "⚠ Chạy nền (Pin): Đang bị giới hạn"
        binding.btnPermBattery.isEnabled = !batteryOk

        // Reminder switches
        val s = StudyRepository.getReminderSettings(ctx)
        binding.swRemindersEnabled.isChecked = s.enabled
        binding.swRemindAtStart.isChecked = s.remindAtStart
        binding.swRemindSleep.isChecked = s.remindSleep
        binding.swRemindExams.isChecked = s.remindExams
        binding.swIncludeFixed.isChecked = s.includeFixedInCalendar

        val chipId = when (s.leadMinutes) {
            5 -> R.id.chipLead5
            10 -> R.id.chipLead10
            30 -> R.id.chipLead30
            else -> R.id.chipLead15
        }
        binding.chipGroupLeadMinutes.check(chipId)

        renderAlarmPreview(ReminderScheduler.getScheduledCount(ctx))

        // Calendars
        if (calOk) {
            calendars = CalendarSyncManager.listWritableCalendars(ctx)
            val labels = if (calendars.isEmpty()) listOf("Không có lịch ghi được") else calendars.map { it.label }
            val calAdapter = ArrayAdapter(ctx, R.layout.item_spinner_compact, labels).apply {
                setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            }
            binding.spinnerCalendars.adapter = calAdapter
            if (calendars.isNotEmpty()) {
                val savedIdx = calendars.indexOfFirst { it.id == s.selectedCalendarId }.takeIf { it >= 0 } ?: 0
                binding.spinnerCalendars.setSelection(savedIdx)
                if (s.selectedCalendarId <= 0L) {
                    StudyRepository.saveReminderSettings(
                        ctx,
                        s.copy(selectedCalendarId = calendars[savedIdx].id, selectedCalendarName = calendars[savedIdx].displayName)
                    )
                }
            }
        } else {
            calendars = emptyList()
            val placeholderAdapter = ArrayAdapter(
                ctx,
                R.layout.item_spinner_compact,
                listOf("Cấp quyền Lịch để chọn lịch đích...")
            ).apply {
                setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            }
            binding.spinnerCalendars.adapter = placeholderAdapter
        }

        bindingControls = false
    }

    private fun renderAlarmPreview(count: Int) {
        val ctx = requireContext()
        val s = StudyRepository.getReminderSettings(ctx)
        binding.tvAlarmSummary.text = if (!s.enabled) {
            "Đang tắt nhắc nhở ca học."
        } else {
            "Đang lên lịch $count báo thức/nhắc nhở sắp tới (múi giờ Việt Nam)."
        }

        val upcoming = ReminderScheduler.getUpcomingAlarms(ctx, limit = 5)
        if (upcoming.isEmpty()) {
            binding.tvUpcomingAlarms.text = "Chưa có báo thức sắp tới."
            return
        }
        val fmt = SimpleDateFormat("HH:mm dd/MM", Locale("vi", "VN"))
        binding.tvUpcomingAlarms.text = upcoming.joinToString("\n") {
            "• ${fmt.format(Date(it.triggerAtMillis))} — ${it.title}"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
