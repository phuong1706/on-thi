package com.hust.studyplanner.ui

import android.app.TimePickerDialog
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.Paint
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.hust.studyplanner.R
import com.hust.studyplanner.data.AlarmMode
import com.hust.studyplanner.data.ExamInfo
import com.hust.studyplanner.data.SlotOverride
import com.hust.studyplanner.data.StudyRepository
import com.hust.studyplanner.data.StudySlot
import com.hust.studyplanner.data.SubjectStyle
import com.hust.studyplanner.databinding.DialogEditSlotBinding
import com.hust.studyplanner.databinding.FragmentScheduleBinding
import com.hust.studyplanner.databinding.ItemDayHeaderBinding
import com.hust.studyplanner.databinding.ItemExamCardBinding
import com.hust.studyplanner.databinding.ItemSlotRowBinding

class ScheduleFragment : Fragment(), MainActivity.Refreshable {

    private var _binding: FragmentScheduleBinding? = null
    private val binding get() = _binding!!
    private var suppressSpinnerCallback = false

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentScheduleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvExams.layoutManager = LinearLayoutManager(requireContext(), RecyclerView.HORIZONTAL, false)
        setupControls()
        refreshUi()
    }

    override fun onResume() {
        super.onResume()
        refreshUi()
    }

    private fun setupControls() {
        val ctx = requireContext()
        val plan = StudyRepository.getPlan(ctx)

        binding.btnToggleCountdown.setOnClickListener {
            val st = StudyRepository.getState(ctx)
            st.countdownCollapsed = !st.countdownCollapsed
            StudyRepository.saveState(ctx, st, skipCloudSync = true)
            renderSummary()
        }

        binding.btnModeToday.setOnClickListener {
            val st = StudyRepository.getState(ctx)
            st.scheduleMode = "today"
            if (st.selectedDay.isBlank()) st.selectedDay = StudyRepository.findDefaultDayIso(ctx)
            StudyRepository.saveState(ctx, st, skipCloudSync = true)
            renderSchedule()
        }

        binding.btnModeAll.setOnClickListener {
            val st = StudyRepository.getState(ctx)
            st.scheduleMode = "all"
            StudyRepository.saveState(ctx, st, skipCloudSync = true)
            renderSchedule()
        }

        binding.btnPrevDay.setOnClickListener {
            val st = StudyRepository.getState(ctx)
            val idx = plan.schedule.indexOfFirst { it.date == st.selectedDay }
            if (idx > 0) {
                st.scheduleMode = "today"
                st.selectedDay = plan.schedule[idx - 1].date
                StudyRepository.saveState(ctx, st, skipCloudSync = true)
                renderSchedule()
            }
        }

        binding.btnNextDay.setOnClickListener {
            val st = StudyRepository.getState(ctx)
            val idx = plan.schedule.indexOfFirst { it.date == st.selectedDay }
            if (idx in 0 until plan.schedule.size - 1) {
                st.scheduleMode = "today"
                st.selectedDay = plan.schedule[idx + 1].date
                StudyRepository.saveState(ctx, st, skipCloudSync = true)
                renderSchedule()
            }
        }

        val dayLabels = plan.schedule.map { "${it.displayDate} (${it.weekday})" }
        val dayAdapter = ArrayAdapter(ctx, R.layout.item_spinner_compact, dayLabels).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        binding.spinnerDay.adapter = dayAdapter
        binding.spinnerDay.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (suppressSpinnerCallback) return
                val st = StudyRepository.getState(ctx)
                val targetDate = plan.schedule.getOrNull(position)?.date ?: return
                if (st.selectedDay != targetDate || st.scheduleMode != "today") {
                    st.scheduleMode = "today"
                    st.selectedDay = targetDate
                    StudyRepository.saveState(ctx, st, skipCloudSync = true)
                    renderSchedule()
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        val filters = listOf("ALL" to "Tất cả", "TRR" to "TRR", "VLDC2" to "VLĐC II", "DSDC" to "ĐSĐC", "TRIET" to "Triết", "HDH" to "HĐH", "GTH" to "GTH")
        binding.chipGroupSubjects.removeAllViews()
        val currentFilter = StudyRepository.getState(ctx).scheduleSubject
        for ((code, label) in filters) {
            val chip = Chip(ctx).apply {
                text = label
                tag = code
                isCheckable = true
                isChecked = code == currentFilter
                setOnClickListener {
                    val st = StudyRepository.getState(ctx)
                    st.scheduleSubject = code
                    StudyRepository.saveState(ctx, st, skipCloudSync = true)
                    renderSchedule()
                }
            }
            binding.chipGroupSubjects.addView(chip)
        }
    }

    override fun refreshUi() {
        if (_binding == null) return
        renderSummary()
        renderSchedule()
    }

    private fun renderSummary() {
        val ctx = requireContext()
        val plan = StudyRepository.getPlan(ctx)
        val st = StudyRepository.getState(ctx)

        binding.rvExams.visibility = if (st.countdownCollapsed) View.GONE else View.VISIBLE
        binding.btnToggleCountdown.text = if (st.countdownCollapsed) "Hiện 6 môn" else "Thu gọn"
        binding.rvExams.adapter = ExamCountdownAdapter(plan.exams)

        val allSlots = StudyRepository.getAllTrackableSlots(ctx)
        val doneSlots = allSlots.count { it.id in st.completedSlots }
        val pctSlots = if (allSlots.isNotEmpty()) (doneSlots * 100 / allSlots.size) else 0
        binding.tvGlobalSlotStats.text = "$doneSlots/${allSlots.size} ca ($pctSlots%)"
        binding.pbGlobalSlots.progress = pctSlots

        val allTopics = StudyRepository.getAllTopicIds(ctx)
        val doneTopics = allTopics.count { it in st.topicDone }
        val pctTopics = if (allTopics.isNotEmpty()) (doneTopics * 100 / allTopics.size) else 0
        binding.tvGlobalTopicStats.text = "$doneTopics/${allTopics.size} mục ($pctTopics%)"
        binding.pbGlobalTopics.progress = pctTopics
    }

    private fun renderSchedule() {
        val ctx = requireContext()
        val plan = StudyRepository.getPlan(ctx)
        val st = StudyRepository.getState(ctx)
        val isAll = st.scheduleMode == "all"

        binding.dayNavRow.visibility = if (isAll) View.GONE else View.VISIBLE
        binding.btnModeToday.backgroundTintList = ColorStateList.valueOf(
            if (!isAll) Color.parseColor("#E7F2EE") else Color.TRANSPARENT
        )
        binding.btnModeAll.backgroundTintList = ColorStateList.valueOf(
            if (isAll) Color.parseColor("#E7F2EE") else Color.TRANSPARENT
        )

        val selectedIdx = plan.schedule.indexOfFirst { it.date == st.selectedDay }.coerceAtLeast(0)
        suppressSpinnerCallback = true
        binding.spinnerDay.setSelection(selectedIdx)
        suppressSpinnerCallback = false

        val daysToShow = if (isAll) plan.schedule else listOf(plan.schedule[selectedIdx])
        val todayIso = StudyRepository.todayIso()
        val container = binding.scheduleContainer
        container.removeAllViews()
        val inflater = LayoutInflater.from(ctx)

        for (day in daysToShow) {
            val visibleSlots = day.slots.filter { SubjectStyle.slotMatchesFilter(it, st.scheduleSubject) }
            if (visibleSlots.isEmpty()) continue

            val dayBinding = ItemDayHeaderBinding.inflate(inflater, container, false)
            val isToday = day.date == todayIso
            dayBinding.tvDayTitle.text = buildString {
                append(day.displayDate).append(" (").append(day.weekday).append(")")
                if (isToday) append(" · Hôm nay")
            }
            if (isToday) {
                dayBinding.dayCard.strokeColor = Color.parseColor("#4A7C6F")
                dayBinding.dayCard.strokeWidth = 3
            }

            dayBinding.tvDayStage.text = day.stage
            val trackable = day.slots.filter { it.isTrackable }
            val doneCount = trackable.count { it.id in st.completedSlots }
            val pct = if (trackable.isNotEmpty()) (doneCount * 100 / trackable.size) else 100
            dayBinding.tvDayProgress.text = "$doneCount/${trackable.size} ca ($pct%)"
            dayBinding.pbDay.progress = pct

            for (slot in visibleSlots) {
                val sb = ItemSlotRowBinding.inflate(inflater, dayBinding.slotsList, false)
                bindSlotRow(sb, slot, st.completedSlots.contains(slot.id)) {
                    renderSummary()
                    val refreshedDone = trackable.count { it.id in StudyRepository.getState(ctx).completedSlots }
                    val refreshedPct = if (trackable.isNotEmpty()) (refreshedDone * 100 / trackable.size) else 100
                    dayBinding.tvDayProgress.text = "$refreshedDone/${trackable.size} ca ($refreshedPct%)"
                    dayBinding.pbDay.progress = refreshedPct
                }
                dayBinding.slotsList.addView(sb.root)
            }

            dayBinding.etDayNote.setText(st.dayNotes[day.date].orEmpty())
            dayBinding.etDayNote.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    StudyRepository.setDayNote(ctx, day.date, s?.toString().orEmpty())
                }
            })

            container.addView(dayBinding.root)
        }
    }

    private fun bindSlotRow(
        sb: ItemSlotRowBinding,
        rawSlot: StudySlot,
        isDone: Boolean,
        onToggle: () -> Unit
    ) {
        val ctx = requireContext()
        val ov = StudyRepository.getSlotOverride(ctx, rawSlot.id)
        val slot = StudyRepository.getEffectiveSlot(ctx, rawSlot)
        sb.tvSlotTime.text = buildString {
            append(slot.period)
            if (slot.start.isNotBlank()) append(" · ").append(slot.start).append("–").append(slot.end)
            if (ov?.customStart != null || ov?.customEnd != null) append(" · ⏰ Giờ riêng")
            if (ov != null && !ov.reminderEnabled) append(" · 🔕 Tắt nhắc")
        }

        sb.tvSlotSubject.text = if (slot.isExam) "THI ${SubjectStyle.shortLabel(slot.subject)}" else SubjectStyle.label(slot.subject)
        sb.tvSlotSubject.setTextColor(if (slot.isExam) Color.WHITE else SubjectStyle.textColor(slot.subject))
        sb.tvSlotSubject.background = GradientDrawable().apply {
            cornerRadius = 999f
            setColor(if (slot.isExam) Color.parseColor("#B84242") else SubjectStyle.bgColor(slot.subject))
            setStroke(2, if (slot.isExam) Color.parseColor("#9A3333") else SubjectStyle.borderColor(slot.subject))
        }

        sb.tvSleepBadge.visibility = if (slot.sleepReminder) View.VISIBLE else View.GONE
        sb.tvSlotText.text = slot.text
        applyDoneVisuals(sb, slot, isDone)

        if (slot.isTrackable) {
            sb.cbSlotDone.visibility = View.VISIBLE
            sb.tvFixedDot.visibility = View.GONE
            sb.cbSlotDone.setOnCheckedChangeListener(null)
            sb.cbSlotDone.isChecked = isDone
            sb.cbSlotDone.setOnCheckedChangeListener { _, checked ->
                StudyRepository.toggleSlotDone(ctx, slot.id, checked)
                applyDoneVisuals(sb, slot, checked)
                onToggle()
            }
        } else {
            sb.cbSlotDone.visibility = View.GONE
            sb.tvFixedDot.visibility = View.VISIBLE
        }

        sb.root.setOnClickListener { showSlotActionDialog(rawSlot) }
    }

    private fun applyDoneVisuals(sb: ItemSlotRowBinding, slot: StudySlot, isDone: Boolean) {
        val bg = when {
            isDone -> Color.parseColor("#F1F8F5")
            slot.isExam -> Color.parseColor("#FFF4F3")
            slot.isFixed -> Color.parseColor("#F6F4EF")
            else -> Color.WHITE
        }
        val stroke = when {
            isDone -> Color.parseColor("#BBDACB")
            slot.isExam -> Color.parseColor("#E8BABA")
            else -> Color.parseColor("#E6DFD3")
        }
        sb.slotRowRoot.background = GradientDrawable().apply {
            cornerRadius = 24f
            setColor(bg)
            setStroke(2, stroke)
        }
        sb.tvSlotText.paintFlags = if (isDone) {
            sb.tvSlotText.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        } else {
            sb.tvSlotText.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }
        sb.tvSlotText.alpha = if (isDone) 0.65f else 1f
    }

    private fun showSlotActionDialog(rawSlot: StudySlot) {
        val ctx = requireContext()
        if (!rawSlot.isTrackable) return

        val ov = StudyRepository.getSlotOverride(ctx, rawSlot.id)
        val db = DialogEditSlotBinding.inflate(LayoutInflater.from(ctx))
        db.tvEditSlotContent.text = rawSlot.text

        var customStart = ov?.customStart
        var customEnd = ov?.customEnd

        fun updateTimeButtons() {
            db.btnPickStart.text = "Từ ${customStart ?: rawSlot.start}"
            db.btnPickEnd.text = "Đến ${customEnd ?: rawSlot.end}"
        }
        updateTimeButtons()

        db.btnPickStart.setOnClickListener {
            val cur = StudyRepository.parseTimeSafe(customStart ?: rawSlot.start)
            TimePickerDialog(ctx, { _, h, m ->
                customStart = String.format("%02d:%02d", h, m)
                updateTimeButtons()
            }, cur?.hour ?: 6, cur?.minute ?: 30, true).show()
        }

        db.btnPickEnd.setOnClickListener {
            val cur = StudyRepository.parseTimeSafe(customEnd ?: rawSlot.end)
            TimePickerDialog(ctx, { _, h, m ->
                customEnd = String.format("%02d:%02d", h, m)
                updateTimeButtons()
            }, cur?.hour ?: 9, cur?.minute ?: 0, true).show()
        }

        db.btnResetSlotTime.setOnClickListener {
            customStart = null
            customEnd = null
            updateTimeButtons()
        }

        db.swSlotRemind.isChecked = ov?.reminderEnabled ?: true
        val modeId = when (ov?.alarmModeOverride) {
            AlarmMode.ALARM -> R.id.btnSlotModeAlarm
            AlarmMode.NOTIFICATION -> R.id.btnSlotModeNotif
            else -> R.id.btnSlotModeDefault
        }
        db.toggleSlotMode.check(modeId)

        val done = rawSlot.id in StudyRepository.getState(ctx).completedSlots
        db.btnSlotQuickDone.text = if (done) "Bỏ xong ca" else "✓ Xong ca"

        val mapPath = SubjectStyle.mapPathForSubject(rawSlot.subject)
        if (mapPath == null) {
            db.btnSlotOpenMap.visibility = View.GONE
        } else {
            db.btnSlotOpenMap.text = if (rawSlot.subject == "TRIET") "Mở đáp án ↗" else "Mở bản đồ ↗"
        }

        val dialog = MaterialAlertDialogBuilder(ctx)
            .setTitle("${rawSlot.displayDate} · ${SubjectStyle.shortLabel(rawSlot.subject)}")
            .setView(db.root)
            .setPositiveButton("Lưu tùy chỉnh") { _, _ ->
                val modeOverride = when (db.toggleSlotMode.checkedButtonId) {
                    R.id.btnSlotModeAlarm -> AlarmMode.ALARM
                    R.id.btnSlotModeNotif -> AlarmMode.NOTIFICATION
                    else -> null
                }
                val newOv = SlotOverride(
                    customStart = customStart,
                    customEnd = customEnd,
                    reminderEnabled = db.swSlotRemind.isChecked,
                    alarmModeOverride = modeOverride
                )
                StudyRepository.saveSlotOverride(ctx, rawSlot.id, newOv)
                refreshUi()
                Toast.makeText(ctx, "Đã cập nhật ca học & lịch báo thức ✓", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Đóng", null)
            .create()

        db.btnSlotQuickDone.setOnClickListener {
            StudyRepository.toggleSlotDone(ctx, rawSlot.id, !done)
            dialog.dismiss()
            refreshUi()
        }

        db.btnSlotOpenMap.setOnClickListener {
            dialog.dismiss()
            if (mapPath != null) {
                WebViewerActivity.open(ctx, SubjectStyle.label(rawSlot.subject), mapPath)
            }
        }

        db.btnSlotFocusMode.setOnClickListener {
            dialog.dismiss()
            FocusModeActivity.open(ctx, rawSlot.date, rawSlot.id)
        }

        dialog.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private inner class ExamCountdownAdapter(private val items: List<ExamInfo>) :
        RecyclerView.Adapter<ExamCountdownAdapter.VH>() {

        inner class VH(val b: ItemExamCardBinding) : RecyclerView.ViewHolder(b.root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
            VH(ItemExamCardBinding.inflate(LayoutInflater.from(parent.context), parent, false))

        override fun getItemCount(): Int = items.size

        override fun onBindViewHolder(holder: VH, position: Int) {
            val ex = items[position]
            val b = holder.b
            val daysLeft = StudyRepository.daysUntil(ex.date)
            b.tvDaysLeft.text = when {
                daysLeft > 0 -> "Còn $daysLeft ngày"
                daysLeft == 0L -> "THI HÔM NAY"
                else -> "Đã thi"
            }
            b.tvCourse.text = ex.course
            b.tvCourse.setTextColor(SubjectStyle.textColor(ex.code))
            b.tvCourse.background = GradientDrawable().apply {
                cornerRadius = 999f
                setColor(SubjectStyle.bgColor(ex.code))
                setStroke(2, SubjectStyle.borderColor(ex.code))
            }
            b.tvExamName.text = ex.name
            b.tvExamDate.text = "${ex.displayDate} · Kíp 2"

            when {
                ex.date == "2027-01-07" || ex.date == "2027-01-08" -> {
                    b.examCard.setCardBackgroundColor(Color.parseColor("#FFF3EB"))
                    b.examCard.strokeColor = Color.parseColor("#F2C6AA")
                    b.tvPairTag.visibility = View.VISIBLE
                    b.tvPairTag.text = "Cặp sát ngày 07–08/01"
                    b.tvPairTag.setTextColor(Color.parseColor("#944A1C"))
                    b.tvPairTag.background = GradientDrawable().apply {
                        cornerRadius = 16f
                        setColor(Color.parseColor("#F8DEC9"))
                    }
                }
                ex.date == "2027-01-14" || ex.date == "2027-01-15" -> {
                    b.examCard.setCardBackgroundColor(Color.parseColor("#FDEFF4"))
                    b.examCard.strokeColor = Color.parseColor("#ECC1D1")
                    b.tvPairTag.visibility = View.VISIBLE
                    b.tvPairTag.text = "Cặp sát ngày 14–15/01"
                    b.tvPairTag.setTextColor(Color.parseColor("#8D3255"))
                    b.tvPairTag.background = GradientDrawable().apply {
                        cornerRadius = 16f
                        setColor(Color.parseColor("#F5D5E4"))
                    }
                }
                else -> {
                    b.examCard.setCardBackgroundColor(Color.WHITE)
                    b.examCard.strokeColor = Color.parseColor("#E6DFD3")
                    b.tvPairTag.visibility = View.GONE
                }
            }
        }
    }
}
