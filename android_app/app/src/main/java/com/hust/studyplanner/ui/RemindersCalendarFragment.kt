package com.hust.studyplanner.ui

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.app.DatePickerDialog
import android.app.NotificationManager
import android.app.TimePickerDialog
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.drawable.GradientDrawable
import android.media.RingtoneManager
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
import com.hust.studyplanner.data.AlarmMode
import com.hust.studyplanner.data.CustomReminder
import com.hust.studyplanner.data.DeviceCalendar
import com.hust.studyplanner.data.ReminderSettings
import com.hust.studyplanner.data.StudyRepository
import com.hust.studyplanner.data.SubjectStyle
import com.hust.studyplanner.data.VibrateLevel
import com.hust.studyplanner.databinding.DialogCustomReminderBinding
import com.hust.studyplanner.databinding.FragmentRemindersCalendarBinding
import com.hust.studyplanner.databinding.ItemCustomReminderRowBinding
import com.hust.studyplanner.databinding.ItemSubjectAlarmRowBinding
import com.hust.studyplanner.reminder.AlarmRingingService
import com.hust.studyplanner.reminder.NotificationHelper
import com.hust.studyplanner.reminder.ReminderScheduler
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.util.Date
import java.util.Locale

class RemindersCalendarFragment : Fragment(), MainActivity.Refreshable {

    private var _binding: FragmentRemindersCalendarBinding? = null
    private val binding get() = _binding!!
    private var calendars: List<DeviceCalendar> = emptyList()
    private var bindingControls = false
    private var pickingExamRingtone = false

    private val notifPermLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { refreshUi() }

    private val calendarPermLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { refreshUi() }

    private val ringtonePickerLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode != Activity.RESULT_OK) return@registerForActivityResult
        val ctx = context ?: return@registerForActivityResult
        val uri: Uri? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            result.data?.getParcelableExtra(RingtoneManager.EXTRA_RINGTONE_PICKED_URI, Uri::class.java)
        } else {
            @Suppress("DEPRECATION")
            result.data?.getParcelableExtra(RingtoneManager.EXTRA_RINGTONE_PICKED_URI)
        }
        val title = if (uri != null) {
            try {
                RingtoneManager.getRingtone(ctx, uri)?.getTitle(ctx) ?: "Âm thanh tùy chỉnh"
            } catch (_: Exception) {
                "Âm thanh tùy chỉnh"
            }
        } else {
            "Im lặng"
        }
        val uriStr = uri?.toString().orEmpty()
        updateSettingsAndReschedule { s ->
            if (pickingExamRingtone) {
                s.copy(examRingtoneUri = uriStr, examRingtoneTitle = title)
            } else {
                s.copy(studyRingtoneUri = uriStr, studyRingtoneTitle = title)
            }
        }
        NotificationHelper.ensureChannels(ctx)
        refreshUi()
    }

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

        // 3-section toggle
        binding.toggleRemSection.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (!isChecked) return@addOnButtonCheckedListener
            binding.sectionAlarm.visibility = if (checkedId == R.id.btnSecAlarm) View.VISIBLE else View.GONE
            binding.sectionSubjects.visibility = if (checkedId == R.id.btnSecSubjects) View.VISIBLE else View.GONE
            binding.sectionCalendar.visibility = if (checkedId == R.id.btnSecCalendar) View.VISIBLE else View.GONE
        }

        // Permissions
        binding.btnPermNotif.setOnClickListener {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                notifPermLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }

        binding.btnPermAlarm.setOnClickListener {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                try {
                    startActivity(Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM).apply {
                        data = Uri.parse("package:${ctx.packageName}")
                    })
                } catch (_: Exception) {
                    startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                        data = Uri.parse("package:${ctx.packageName}")
                    })
                }
            }
        }

        binding.btnPermFullScreen.setOnClickListener {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                try {
                    startActivity(Intent(Settings.ACTION_MANAGE_APP_USE_FULL_SCREEN_INTENT).apply {
                        data = Uri.parse("package:${ctx.packageName}")
                    })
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
                startActivity(Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS).apply {
                    data = Uri.parse("package:${ctx.packageName}")
                })
            } catch (_: Exception) {
                startActivity(Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS))
            }
        }

        // Master & timing switches
        binding.swRemindersEnabled.setOnCheckedChangeListener { _, checked ->
            if (!bindingControls) updateSettingsAndReschedule { it.copy(enabled = checked) }
        }

        val leadChips = listOf(
            binding.chipLead5 to 5,
            binding.chipLead10 to 10,
            binding.chipLead15 to 15,
            binding.chipLead30 to 30,
            binding.chipLead60 to 60
        )
        leadChips.forEach { (chip, _) ->
            chip.setOnCheckedChangeListener { _, _ ->
                if (!bindingControls) {
                    val selected = leadChips.filter { it.first.isChecked }.map { it.second }
                    updateSettingsAndReschedule { it.copy(leadMinutesList = selected, calendarLeadMinutes = selected.minOrNull() ?: 15) }
                }
            }
        }

        binding.swRemindAtStart.setOnCheckedChangeListener { _, checked ->
            if (!bindingControls) updateSettingsAndReschedule { it.copy(remindAtStart = checked) }
        }

        binding.swFullScreenAlarm.setOnCheckedChangeListener { _, checked ->
            if (!bindingControls) updateSettingsAndReschedule { it.copy(fullScreenAlarmEnabled = checked) }
        }

        binding.swRemindExams.setOnCheckedChangeListener { _, checked ->
            if (!bindingControls) updateSettingsAndReschedule { it.copy(remindExams = checked) }
        }

        binding.chipGroupSnooze.setOnCheckedStateChangeListener { _, checkedIds ->
            if (!bindingControls && checkedIds.isNotEmpty()) {
                val mins = when (checkedIds.first()) {
                    R.id.chipSnooze5 -> 5
                    R.id.chipSnooze15 -> 15
                    else -> 10
                }
                updateSettingsAndReschedule { it.copy(snoozeMinutes = mins) }
            }
        }

        // Ringtone pickers & vibration
        binding.btnPickStudyRingtone.setOnClickListener {
            pickingExamRingtone = false
            launchRingtonePicker(StudyRepository.getReminderSettings(ctx).studyRingtoneUri, isExam = false)
        }
        binding.btnPickExamRingtone.setOnClickListener {
            pickingExamRingtone = true
            launchRingtonePicker(StudyRepository.getReminderSettings(ctx).examRingtoneUri, isExam = true)
        }

        binding.chipGroupVibrate.setOnCheckedStateChangeListener { _, checkedIds ->
            if (!bindingControls && checkedIds.isNotEmpty()) {
                val level = when (checkedIds.first()) {
                    R.id.chipVibOff -> VibrateLevel.OFF
                    R.id.chipVibNormal -> VibrateLevel.NORMAL
                    else -> VibrateLevel.STRONG
                }
                updateSettingsAndReschedule { it.copy(vibrateLevel = level) }
                NotificationHelper.ensureChannels(ctx)
            }
        }

        // Sleep & Quiet hours
        binding.swRemindSleep.setOnCheckedChangeListener { _, checked ->
            if (!bindingControls) updateSettingsAndReschedule { it.copy(remindSleep = checked) }
        }

        binding.btnPickSleepTime.setOnClickListener {
            val s = StudyRepository.getReminderSettings(ctx)
            TimePickerDialog(ctx, { _, hour, minute ->
                updateSettingsAndReschedule { it.copy(sleepHour = hour, sleepMinute = minute) }
                binding.btnPickSleepTime.text = String.format("%02d:%02d", hour, minute)
            }, s.sleepHour, s.sleepMinute, true).show()
        }

        binding.swQuietHours.setOnCheckedChangeListener { _, checked ->
            if (!bindingControls) updateSettingsAndReschedule { it.copy(quietHoursEnabled = checked) }
        }

        binding.btnPickQuietStart.setOnClickListener {
            val s = StudyRepository.getReminderSettings(ctx)
            TimePickerDialog(ctx, { _, hour, minute ->
                updateSettingsAndReschedule { it.copy(quietStartHour = hour, quietStartMinute = minute) }
                binding.btnPickQuietStart.text = String.format("Từ %02d:%02d", hour, minute)
            }, s.quietStartHour, s.quietStartMinute, true).show()
        }

        binding.btnPickQuietEnd.setOnClickListener {
            val s = StudyRepository.getReminderSettings(ctx)
            TimePickerDialog(ctx, { _, hour, minute ->
                updateSettingsAndReschedule { it.copy(quietEndHour = hour, quietEndMinute = minute) }
                binding.btnPickQuietEnd.text = String.format("Đến %02d:%02d", hour, minute)
            }, s.quietEndHour, s.quietEndMinute, true).show()
        }

        // Personalized content
        binding.btnSaveContent.setOnClickListener {
            val nick = binding.etNickname.text?.toString()?.trim().orEmpty()
            val quote = binding.etMotivation.text?.toString()?.trim().orEmpty()
            val incGoal = binding.swIncludeGoal.isChecked
            val incTrap = binding.swIncludeTrap.isChecked
            updateSettingsAndReschedule {
                it.copy(
                    nickname = nick,
                    motivationText = quote,
                    includeExamGoal = incGoal,
                    includeRandomTrap = incTrap
                )
            }
            Toast.makeText(ctx, "Đã lưu nội dung cá nhân hóa ✓", Toast.LENGTH_SHORT).show()
        }

        // Tests
        binding.btnTestNotifNow.setOnClickListener {
            val next = StudyRepository.getNextSlotForToday(ctx)
            val subj = next?.subject ?: "TRR"
            val title = NotificationHelper.buildPersonalizedTitle(ctx, "Thử thông báo HUST Ôn Thi")
            val body = NotificationHelper.buildPersonalizedBody(
                ctx,
                next?.let { "Ca tiếp theo: ${it.start}–${it.end} · ${it.text}" }
                    ?: "Thông báo cá nhân hóa hoạt động tốt trên máy Vivo!",
                subj,
                "test"
            )
            NotificationHelper.showReminderNotification(
                ctx, 99901, title, body,
                StudyRepository.findDefaultDayIso(ctx),
                next?.id.orEmpty(), subj, "test"
            )
            Toast.makeText(ctx, "Đã gửi thông báo thử ✓", Toast.LENGTH_SHORT).show()
        }

        binding.btnTestAlarm10s.setOnClickListener {
            ReminderScheduler.scheduleTestAlarmIn10Sec(ctx)
            Toast.makeText(ctx, "Đã đặt báo thức sau 10 giây — thử khóa màn hình hoặc thoát app!", Toast.LENGTH_LONG).show()
        }

        binding.btnTestFullScreenNow.setOnClickListener {
            val next = StudyRepository.getNextSlotForToday(ctx)
            val subj = next?.subject ?: "TRR"
            val title = NotificationHelper.buildPersonalizedTitle(
                ctx,
                "Bắt đầu ca ${SubjectStyle.label(subj)}"
            )
            val body = NotificationHelper.buildPersonalizedBody(
                ctx,
                next?.text ?: "Đây là màn hình báo thức toàn màn hình giống app Đồng hồ.",
                subj,
                "start"
            )
            val si = Intent(ctx, AlarmRingingService::class.java).apply {
                action = AlarmRingingService.ACTION_START_ALARM
                putExtra(NotificationHelper.EXTRA_TITLE, title)
                putExtra(NotificationHelper.EXTRA_BODY, body)
                putExtra(NotificationHelper.EXTRA_DATE, StudyRepository.findDefaultDayIso(ctx))
                putExtra(NotificationHelper.EXTRA_SLOT_ID, next?.id.orEmpty())
                putExtra(NotificationHelper.EXTRA_SUBJECT, subj)
                putExtra(NotificationHelper.EXTRA_KIND, "start")
            }
            ContextCompat.startForegroundService(ctx, si)
        }

        // Custom reminders
        binding.btnAddCustomReminder.setOnClickListener {
            showAddCustomReminderDialog()
        }

        // Calendar sync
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
                ctx, selectedCal.id, s.calendarLeadMinutes, s.includeFixedInCalendar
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
                .setMessage("Chỉ các sự kiện gắn thẻ [HUST-STUDY-PLANNER-2026] sẽ bị xóa. Lịch cá nhân khác vẫn an toàn.")
                .setPositiveButton("Xóa") { _, _ ->
                    val res = CalendarSyncManager.clearSyncedEvents(ctx, selectedCal?.id ?: -1L)
                    binding.tvCalendarStatus.text = res.message
                    Toast.makeText(ctx, res.message, Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("Hủy", null)
                .show()
        }
    }

    private fun launchRingtonePicker(currentUri: String, isExam: Boolean) {
        val intent = Intent(RingtoneManager.ACTION_RINGTONE_PICKER).apply {
            putExtra(RingtoneManager.EXTRA_RINGTONE_TYPE, RingtoneManager.TYPE_ALL)
            putExtra(RingtoneManager.EXTRA_RINGTONE_TITLE, if (isExam) "Chọn chuông ngày thi" else "Chọn chuông ca học")
            putExtra(RingtoneManager.EXTRA_RINGTONE_SHOW_DEFAULT, true)
            putExtra(RingtoneManager.EXTRA_RINGTONE_SHOW_SILENT, true)
            if (currentUri.isNotBlank()) {
                putExtra(RingtoneManager.EXTRA_RINGTONE_EXISTING_URI, Uri.parse(currentUri))
            }
        }
        ringtonePickerLauncher.launch(intent)
    }

    private fun showAddCustomReminderDialog() {
        val ctx = requireContext()
        val db = DialogCustomReminderBinding.inflate(LayoutInflater.from(ctx))
        val subjects = SubjectStyle.ORDER + "MIX"
        db.spinnerCustomSubject.adapter = ArrayAdapter(
            ctx, R.layout.item_spinner_compact,
            subjects.map { SubjectStyle.label(it) }
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        var chosenDate = LocalDate.parse(StudyRepository.findDefaultDayIso(ctx))
        var chosenHour = 19
        var chosenMinute = 30
        db.btnPickCustomDate.text = String.format("%02d/%02d/%04d", chosenDate.dayOfMonth, chosenDate.monthValue, chosenDate.year)
        db.btnPickCustomTime.text = String.format("%02d:%02d", chosenHour, chosenMinute)

        db.btnPickCustomDate.setOnClickListener {
            DatePickerDialog(ctx, { _, y, m, d ->
                chosenDate = LocalDate.of(y, m + 1, d)
                db.btnPickCustomDate.text = String.format("%02d/%02d/%04d", d, m + 1, y)
            }, chosenDate.year, chosenDate.monthValue - 1, chosenDate.dayOfMonth).show()
        }

        db.btnPickCustomTime.setOnClickListener {
            TimePickerDialog(ctx, { _, h, min ->
                chosenHour = h
                chosenMinute = min
                db.btnPickCustomTime.text = String.format("%02d:%02d", h, min)
            }, chosenHour, chosenMinute, true).show()
        }

        MaterialAlertDialogBuilder(ctx)
            .setTitle("Thêm nhắc nhở / ca học mới")
            .setView(db.root)
            .setPositiveButton("Lưu") { _, _ ->
                val title = db.etCustomTitle.text?.toString()?.trim().orEmpty()
                if (title.isBlank()) {
                    Toast.makeText(ctx, "Vui lòng nhập tiêu đề nhắc nhở.", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }
                val item = CustomReminder(
                    id = "custom-${System.currentTimeMillis()}",
                    title = title,
                    note = db.etCustomNote.text?.toString()?.trim().orEmpty(),
                    subject = subjects.getOrElse(db.spinnerCustomSubject.selectedItemPosition) { "MIX" },
                    date = chosenDate.toString(),
                    time = String.format("%02d:%02d", chosenHour, chosenMinute),
                    useFullScreenAlarm = db.swCustomFullScreen.isChecked,
                    enabled = true
                )
                StudyRepository.upsertCustomReminder(ctx, item)
                renderCustomReminders()
                renderAlarmPreview(ReminderScheduler.getScheduledCount(ctx))
                Toast.makeText(ctx, "Đã thêm nhắc nhở ✓", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Hủy", null)
            .show()
    }

    private fun updateSettingsAndReschedule(transform: (ReminderSettings) -> ReminderSettings) {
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

        val s = StudyRepository.getReminderSettings(ctx)
        binding.swRemindersEnabled.isChecked = s.enabled
        binding.swRemindAtStart.isChecked = s.remindAtStart
        binding.swFullScreenAlarm.isChecked = s.fullScreenAlarmEnabled
        binding.swRemindExams.isChecked = s.remindExams
        binding.swRemindSleep.isChecked = s.remindSleep
        binding.swQuietHours.isChecked = s.quietHoursEnabled
        binding.swIncludeFixed.isChecked = s.includeFixedInCalendar

        binding.chipLead5.isChecked = 5 in s.leadMinutesList
        binding.chipLead10.isChecked = 10 in s.leadMinutesList
        binding.chipLead15.isChecked = 15 in s.leadMinutesList
        binding.chipLead30.isChecked = 30 in s.leadMinutesList
        binding.chipLead60.isChecked = 60 in s.leadMinutesList

        binding.chipGroupSnooze.check(
            when (s.snoozeMinutes) {
                5 -> R.id.chipSnooze5
                15 -> R.id.chipSnooze15
                else -> R.id.chipSnooze10
            }
        )

        binding.tvStudyRingtone.text = s.studyRingtoneTitle
        binding.tvExamRingtone.text = s.examRingtoneTitle
        binding.chipGroupVibrate.check(
            when (s.vibrateLevel) {
                VibrateLevel.OFF -> R.id.chipVibOff
                VibrateLevel.NORMAL -> R.id.chipVibNormal
                else -> R.id.chipVibStrong
            }
        )

        binding.btnPickSleepTime.text = String.format("%02d:%02d", s.sleepHour, s.sleepMinute)
        binding.btnPickQuietStart.text = String.format("Từ %02d:%02d", s.quietStartHour, s.quietStartMinute)
        binding.btnPickQuietEnd.text = String.format("Đến %02d:%02d", s.quietEndHour, s.quietEndMinute)

        binding.etNickname.setText(s.nickname)
        binding.etMotivation.setText(s.motivationText)
        binding.swIncludeGoal.isChecked = s.includeExamGoal
        binding.swIncludeTrap.isChecked = s.includeRandomTrap

        renderAlarmPreview(ReminderScheduler.getScheduledCount(ctx))
        renderSubjectModes(s)
        renderCustomReminders()
        renderPermissionsAndCalendars(s)

        bindingControls = false
    }

    private fun renderSubjectModes(s: ReminderSettings) {
        val ctx = requireContext()
        val container = binding.subjectModesContainer
        container.removeAllViews()
        val inflater = LayoutInflater.from(ctx)
        val examsByCode = StudyRepository.getPlan(ctx).exams.associateBy { it.code }

        for (code in SubjectStyle.ORDER) {
            val row = ItemSubjectAlarmRowBinding.inflate(inflater, container, false)
            val ex = examsByCode[code]
            row.tvSubjectBadge.text = if (ex != null) "${ex.name} (${ex.course})" else SubjectStyle.label(code)
            row.tvSubjectBadge.setTextColor(SubjectStyle.textColor(code))
            row.tvSubjectBadge.background = GradientDrawable().apply {
                cornerRadius = 999f
                setColor(SubjectStyle.bgColor(code))
                setStroke(2, SubjectStyle.borderColor(code))
            }

            val currentMode = s.modeForSubject(code)
            val checkedId = when (currentMode) {
                AlarmMode.NOTIFICATION -> R.id.btnModeNotif
                AlarmMode.OFF -> R.id.btnModeOff
                else -> R.id.btnModeAlarm
            }
            row.toggleSubjectMode.check(checkedId)
            row.toggleSubjectMode.addOnButtonCheckedListener { _, id, isChecked ->
                if (!isChecked) return@addOnButtonCheckedListener
                val newMode = when (id) {
                    R.id.btnModeNotif -> AlarmMode.NOTIFICATION
                    R.id.btnModeOff -> AlarmMode.OFF
                    else -> AlarmMode.ALARM
                }
                updateSettingsAndReschedule { cur ->
                    val map = cur.subjectModes.toMutableMap()
                    map[code] = newMode
                    cur.copy(subjectModes = map)
                }
            }
            container.addView(row.root)
        }
    }

    private fun renderCustomReminders() {
        val ctx = requireContext()
        val list = StudyRepository.getCustomReminders(ctx)
        val container = binding.customRemindersContainer
        container.removeAllViews()
        binding.tvCustomEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE

        val inflater = LayoutInflater.from(ctx)
        for (item in list) {
            val rb = ItemCustomReminderRowBinding.inflate(inflater, container, false)
            val modeLabel = if (item.useFullScreenAlarm) "Báo thức" else "Thông báo"
            rb.tvCustomWhen.text = "${item.date} · ${item.time} · ${SubjectStyle.shortLabel(item.subject)} · $modeLabel"
            rb.tvCustomTitle.text = item.title
            if (item.note.isNotBlank()) {
                rb.tvCustomNote.visibility = View.VISIBLE
                rb.tvCustomNote.text = item.note
            }
            rb.swCustomEnabled.isChecked = item.enabled
            rb.swCustomEnabled.setOnCheckedChangeListener { _, checked ->
                StudyRepository.upsertCustomReminder(ctx, item.copy(enabled = checked))
                renderAlarmPreview(ReminderScheduler.getScheduledCount(ctx))
            }
            rb.btnDeleteCustom.setOnClickListener {
                StudyRepository.deleteCustomReminder(ctx, item.id)
                renderCustomReminders()
                renderAlarmPreview(ReminderScheduler.getScheduledCount(ctx))
            }
            container.addView(rb.root)
        }
    }

    private fun renderPermissionsAndCalendars(s: ReminderSettings) {
        val ctx = requireContext()
        val notifOk = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(ctx, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED
        } else true
        binding.tvPermNotif.text = if (notifOk) "✓ Thông báo: Đã cấp" else "⚠ Thông báo: Chưa cấp"
        binding.btnPermNotif.isEnabled = !notifOk

        val exactOk = ReminderScheduler.canScheduleExact(ctx)
        binding.tvPermAlarm.text = if (exactOk) "✓ Báo thức chính xác: Đã bật" else "⚠ Báo thức chính xác: Chưa bật"
        binding.btnPermAlarm.isEnabled = !exactOk

        val fsOk = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            ctx.getSystemService(NotificationManager::class.java)?.canUseFullScreenIntent() == true
        } else true
        binding.tvPermFullScreen.text = if (fsOk) "✓ Báo thức toàn màn hình: Đã bật" else "⚠ Báo thức toàn màn hình: Chưa bật"
        binding.btnPermFullScreen.isEnabled = !fsOk

        val calOk = CalendarSyncManager.hasCalendarPermissions(ctx)
        binding.tvPermCalendar.text = if (calOk) "✓ Lịch điện thoại: Đã cấp" else "⚠ Lịch điện thoại: Chưa cấp"
        binding.btnPermCalendar.isEnabled = !calOk

        val pm = ctx.getSystemService(PowerManager::class.java)
        val batteryOk = pm?.isIgnoringBatteryOptimizations(ctx.packageName) == true
        binding.tvPermBattery.text = if (batteryOk) "✓ Chạy nền (Pin): Đã bỏ giới hạn" else "⚠ Chạy nền (Pin): Đang bị giới hạn"
        binding.btnPermBattery.isEnabled = !batteryOk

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
            binding.spinnerCalendars.adapter = ArrayAdapter(
                ctx, R.layout.item_spinner_compact, listOf("Cấp quyền Lịch để chọn lịch đích...")
            ).apply {
                setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            }
        }
    }

    private fun renderAlarmPreview(count: Int) {
        val ctx = requireContext()
        val s = StudyRepository.getReminderSettings(ctx)
        binding.tvAlarmSummary.text = if (!s.enabled) {
            "Đang tắt nhắc nhở ca học."
        } else {
            "Đang lên lịch $count nhắc nhở/báo thức (mốc: ${s.leadMinutesList.joinToString(", ") { "${it}p" }}${if (s.remindAtStart) " + đúng giờ" else ""})."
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
