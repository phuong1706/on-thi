package com.hust.studyplanner.ui

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.hust.studyplanner.R
import com.hust.studyplanner.data.ExamLog
import com.hust.studyplanner.data.StudyRepository
import com.hust.studyplanner.data.SubjectStyle
import com.hust.studyplanner.data.TopicItem
import com.hust.studyplanner.databinding.DialogAddExamLogBinding
import com.hust.studyplanner.databinding.FragmentTopicsLibraryBinding
import com.hust.studyplanner.databinding.ItemExamLogRowBinding
import com.hust.studyplanner.databinding.ItemLibraryRowBinding
import com.hust.studyplanner.databinding.ItemTopicRowBinding

class TopicsLibraryFragment : Fragment(), MainActivity.Refreshable {

    private var _binding: FragmentTopicsLibraryBinding? = null
    private val binding get() = _binding!!

    private data class LibEntry(val subject: String, val kind: String, val title: String, val href: String)

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTopicsLibraryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvTopics.layoutManager = LinearLayoutManager(requireContext())
        binding.rvLibrary.layoutManager = LinearLayoutManager(requireContext())
        binding.rvExamLogs.layoutManager = LinearLayoutManager(requireContext())

        setupSectionToggle()
        setupTopicsControls()
        setupLibraryControls()
        setupLogsControls()
        refreshUi()
    }

    private fun setupSectionToggle() {
        binding.toggleSection.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (!isChecked) return@addOnButtonCheckedListener
            binding.sectionTopics.visibility = if (checkedId == R.id.btnTabTopics) View.VISIBLE else View.GONE
            binding.sectionLibrary.visibility = if (checkedId == R.id.btnTabLibrary) View.VISIBLE else View.GONE
            binding.sectionLogs.visibility = if (checkedId == R.id.btnTabLogs) View.VISIBLE else View.GONE
        }
    }

    private fun setupTopicsControls() {
        val ctx = requireContext()
        binding.etTopicSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) = renderTopics()
        })

        val st = StudyRepository.getState(ctx)
        when (st.topicFilter) {
            "todo" -> binding.chipTopicFilter.check(R.id.chipTopicTodo)
            "done" -> binding.chipTopicFilter.check(R.id.chipTopicDone)
            else -> binding.chipTopicFilter.check(R.id.chipTopicAll)
        }
        binding.chipTopicFilter.setOnCheckedStateChangeListener { _, ids ->
            if (ids.isEmpty()) return@setOnCheckedStateChangeListener
            val state = StudyRepository.getState(ctx)
            state.topicFilter = when (ids.first()) {
                R.id.chipTopicTodo -> "todo"
                R.id.chipTopicDone -> "done"
                else -> "all"
            }
            StudyRepository.saveState(ctx, state, skipCloudSync = true)
            renderTopics()
        }
    }

    private fun setupLibraryControls() {
        val ctx = requireContext()
        binding.etLibrarySearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) = renderLibrary()
        })

        val filters = listOf("ALL" to "Tất cả", "DSDC" to "ĐSĐC", "TRR" to "TRR", "HDH" to "HĐH", "GTH" to "GTH", "TRIET" to "Triết")
        val cur = StudyRepository.getState(ctx).librarySubject
        binding.chipLibrarySubjects.removeAllViews()
        for ((code, label) in filters) {
            binding.chipLibrarySubjects.addView(Chip(ctx).apply {
                text = label
                isCheckable = true
                isChecked = code == cur
                setOnClickListener {
                    val state = StudyRepository.getState(ctx)
                    state.librarySubject = code
                    StudyRepository.saveState(ctx, state, skipCloudSync = true)
                    renderLibrary()
                }
            })
        }
    }

    private fun setupLogsControls() {
        binding.btnAddExamLog.setOnClickListener { showAddExamLogDialog() }
    }

    override fun refreshUi() {
        if (_binding == null) return
        renderTopicSubjectChips()
        renderTopics()
        renderLibrary()
        renderLogs()
    }

    private fun renderTopicSubjectChips() {
        val ctx = requireContext()
        val plan = StudyRepository.getPlan(ctx)
        val st = StudyRepository.getState(ctx)
        val order = listOf("DSDC", "TRR", "HDH", "GTH", "TRIET", "VLDC2")

        binding.chipTopicSubjects.removeAllViews()
        for (code in order) {
            val list = plan.topics[code].orEmpty()
            val done = list.count { it.id in st.topicDone }
            val pct = if (list.isNotEmpty()) done * 100 / list.size else 0
            val chip = Chip(ctx).apply {
                text = "${SubjectStyle.shortLabel(code)} ($pct%)"
                isCheckable = true
                isChecked = code == st.activeTopicSub
                setOnClickListener {
                    val state = StudyRepository.getState(ctx)
                    state.activeTopicSub = code
                    StudyRepository.saveState(ctx, state, skipCloudSync = true)
                    renderTopics()
                }
            }
            binding.chipTopicSubjects.addView(chip)
        }
    }

    private fun renderTopics() {
        val ctx = requireContext()
        val plan = StudyRepository.getPlan(ctx)
        val st = StudyRepository.getState(ctx)
        val list = plan.topics[st.activeTopicSub].orEmpty()
        val q = binding.etTopicSearch.text?.toString()?.trim()?.lowercase().orEmpty()

        val doneTotal = list.count { it.id in st.topicDone }
        binding.tvTopicCount.text = "$doneTotal/${list.size}"

        val filtered = list.filter { item ->
            val done = item.id in st.topicDone
            if (st.topicFilter == "done" && !done) return@filter false
            if (st.topicFilter == "todo" && done) return@filter false
            if (q.isNotBlank()) {
                val hay = "${item.chapter} ${item.title} ${item.summary} ${item.trap}".lowercase()
                if (!hay.contains(q)) return@filter false
            }
            true
        }

        binding.rvTopics.adapter = TopicsAdapter(filtered)
    }

    private fun renderLibrary() {
        val ctx = requireContext()
        val plan = StudyRepository.getPlan(ctx)
        val st = StudyRepository.getState(ctx)
        val q = binding.etLibrarySearch.text?.toString()?.trim()?.lowercase().orEmpty()

        val entries = mutableListOf<LibEntry>()
        for (m in plan.maps) {
            entries.add(LibEntry(m.subject, "Bản đồ kiến thức 80/20", m.title, m.href))
        }
        for (s in plan.solutions) {
            entries.add(LibEntry(s.subject, "Đáp án HTML", s.title, s.html))
        }

        val filtered = entries.filter { e ->
            if (st.librarySubject != "ALL" && e.subject != st.librarySubject) return@filter false
            if (q.isNotBlank()) {
                val hay = "${e.subject} ${SubjectStyle.label(e.subject)} ${e.title} ${e.kind}".lowercase()
                if (!hay.contains(q)) return@filter false
            }
            true
        }

        binding.rvLibrary.adapter = LibraryAdapter(filtered)
    }

    private fun renderLogs() {
        val ctx = requireContext()
        val logs = StudyRepository.getState(ctx).examLogs
        if (logs.isEmpty()) {
            binding.tvLogSummary.text = "Chưa có đề nào được ghi lại."
        } else {
            val grouped = logs.groupBy { it.subject }
            binding.tvLogSummary.text = grouped.entries.joinToString("  ·  ") { (code, list) ->
                val avg = list.mapNotNull { it.score.toDoubleOrNull() }.average()
                val avgStr = if (avg.isNaN()) "—" else String.format("%.2f", avg)
                "${SubjectStyle.shortLabel(code)}: ${list.size} đề (TB $avgStr)"
            }
        }
        binding.rvExamLogs.adapter = ExamLogAdapter(logs)
    }

    private fun showAddExamLogDialog() {
        val ctx = requireContext()
        val db = DialogAddExamLogBinding.inflate(LayoutInflater.from(ctx))
        val subjects = SubjectStyle.ORDER
        db.spinnerLogSubject.adapter = ArrayAdapter(
            ctx,
            android.R.layout.simple_spinner_dropdown_item,
            subjects.map { SubjectStyle.label(it) }
        )
        db.etLogName.setAdapter(
            ArrayAdapter(
                ctx,
                android.R.layout.simple_dropdown_item_1line,
                StudyRepository.getPlan(ctx).examSuggestions
            )
        )

        MaterialAlertDialogBuilder(ctx)
            .setTitle("Ghi nhật ký luyện đề")
            .setView(db.root)
            .setPositiveButton("Lưu") { _, _ ->
                val subj = subjects.getOrElse(db.spinnerLogSubject.selectedItemPosition) { "TRR" }
                val name = db.etLogName.text?.toString()?.trim().orEmpty()
                val score = db.etLogScore.text?.toString()?.trim().orEmpty()
                val err = db.etLogError.text?.toString()?.trim().orEmpty()
                if (name.isBlank()) {
                    Toast.makeText(ctx, "Vui lòng nhập tên đề.", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }
                StudyRepository.addExamLog(ctx, subj, name, StudyRepository.todayIso(), score.ifBlank { "0" }, err)
                renderLogs()
                Toast.makeText(ctx, "Đã lưu nhật ký ✓", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Hủy", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private inner class TopicsAdapter(private val items: List<TopicItem>) : RecyclerView.Adapter<TopicsAdapter.VH>() {
        inner class VH(val b: ItemTopicRowBinding) : RecyclerView.ViewHolder(b.root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
            VH(ItemTopicRowBinding.inflate(LayoutInflater.from(parent.context), parent, false))

        override fun getItemCount(): Int = items.size

        override fun onBindViewHolder(holder: VH, position: Int) {
            val ctx = requireContext()
            val item = items[position]
            val b = holder.b
            val done = item.id in StudyRepository.getState(ctx).topicDone

            b.tvTopicChapter.text = item.chapter
            b.tvTopicTitle.text = item.title
            b.tvTopicSummary.text = item.summary
            if (item.trap.isNotBlank()) {
                b.tvTopicTrap.visibility = View.VISIBLE
                b.tvTopicTrap.text = "Bẫy cần tránh: ${item.trap}"
            } else {
                b.tvTopicTrap.visibility = View.GONE
            }

            b.cbTopicDone.setOnCheckedChangeListener(null)
            b.cbTopicDone.isChecked = done
            b.cbTopicDone.setOnCheckedChangeListener { _, checked ->
                StudyRepository.toggleTopicDone(ctx, item.id, checked)
                renderTopicSubjectChips()
                val st = StudyRepository.getState(ctx)
                val full = StudyRepository.getPlan(ctx).topics[st.activeTopicSub].orEmpty()
                binding.tvTopicCount.text = "${full.count { it.id in st.topicDone }}/${full.size}"
            }

            if (item.mapHref.isNotBlank()) {
                b.btnOpenTopicMap.visibility = View.VISIBLE
                b.btnOpenTopicMap.text = if (item.subject == "TRIET") "Mở đáp án ↗" else "Mở bản đồ ↗"
                b.btnOpenTopicMap.setOnClickListener {
                    WebViewerActivity.open(ctx, item.title, item.mapHref)
                }
            } else {
                b.btnOpenTopicMap.visibility = View.GONE
            }
        }
    }

    private inner class LibraryAdapter(private val items: List<LibEntry>) : RecyclerView.Adapter<LibraryAdapter.VH>() {
        inner class VH(val b: ItemLibraryRowBinding) : RecyclerView.ViewHolder(b.root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
            VH(ItemLibraryRowBinding.inflate(LayoutInflater.from(parent.context), parent, false))

        override fun getItemCount(): Int = items.size

        override fun onBindViewHolder(holder: VH, position: Int) {
            val e = items[position]
            val b = holder.b
            b.tvLibBadge.text = SubjectStyle.shortLabel(e.subject)
            b.tvLibBadge.setTextColor(SubjectStyle.textColor(e.subject))
            b.tvLibBadge.background = GradientDrawable().apply {
                cornerRadius = 999f
                setColor(SubjectStyle.bgColor(e.subject))
                setStroke(2, SubjectStyle.borderColor(e.subject))
            }
            b.tvLibKind.text = e.kind
            b.tvLibTitle.text = e.title
            b.root.setOnClickListener {
                WebViewerActivity.open(requireContext(), e.title, e.href)
            }
        }
    }

    private inner class ExamLogAdapter(private val items: List<ExamLog>) : RecyclerView.Adapter<ExamLogAdapter.VH>() {
        inner class VH(val b: ItemExamLogRowBinding) : RecyclerView.ViewHolder(b.root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
            VH(ItemExamLogRowBinding.inflate(LayoutInflater.from(parent.context), parent, false))

        override fun getItemCount(): Int = items.size

        override fun onBindViewHolder(holder: VH, position: Int) {
            val log = items[position]
            val b = holder.b
            b.tvLogSubject.text = SubjectStyle.shortLabel(log.subject)
            b.tvLogSubject.setTextColor(SubjectStyle.textColor(log.subject))
            b.tvLogSubject.background = GradientDrawable().apply {
                cornerRadius = 999f
                setColor(SubjectStyle.bgColor(log.subject))
                setStroke(2, SubjectStyle.borderColor(log.subject))
            }
            b.tvLogDate.text = log.date
            b.tvLogScore.text = "${log.score}đ"
            b.tvLogName.text = log.name
            b.tvLogError.text = if (log.error.isBlank()) "Không ghi chú lỗi sai." else log.error
            b.btnDeleteLog.setOnClickListener {
                StudyRepository.deleteExamLog(requireContext(), log.id)
                renderLogs()
            }
        }
    }
}
