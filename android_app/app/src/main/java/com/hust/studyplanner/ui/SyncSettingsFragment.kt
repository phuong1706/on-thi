package com.hust.studyplanner.ui

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import com.hust.studyplanner.data.GistSyncConfig
import com.hust.studyplanner.data.GistSyncManager
import com.hust.studyplanner.data.StudyRepository
import com.hust.studyplanner.databinding.FragmentSyncSettingsBinding
import com.hust.studyplanner.widget.StudyWidgetProvider

class SyncSettingsFragment : Fragment(), MainActivity.Refreshable {

    private var _binding: FragmentSyncSettingsBinding? = null
    private val binding get() = _binding!!

    private val exportJsonLauncher = registerForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        uri ?: return@registerForActivityResult
        try {
            val json = StudyRepository.exportStateJson(requireContext())
            requireContext().contentResolver.openOutputStream(uri)?.use { out ->
                out.write(json.toByteArray(Charsets.UTF_8))
            }
            Toast.makeText(requireContext(), "Đã xuất tệp sao lưu JSON ✓", Toast.LENGTH_SHORT).show()
        } catch (_: Exception) {
            Toast.makeText(requireContext(), "Không thể ghi tệp JSON.", Toast.LENGTH_SHORT).show()
        }
    }

    private val importJsonLauncher = registerForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri ?: return@registerForActivityResult
        try {
            val raw = requireContext().contentResolver.openInputStream(uri)
                ?.bufferedReader(Charsets.UTF_8)?.use { it.readText() } ?: return@registerForActivityResult
            val ok = StudyRepository.importStateJson(requireContext(), raw)
            Toast.makeText(
                requireContext(),
                if (ok) "Đã khôi phục dữ liệu JSON ✓" else "Tệp JSON không hợp lệ.",
                Toast.LENGTH_SHORT
            ).show()
        } catch (_: Exception) {
            Toast.makeText(requireContext(), "Không thể đọc tệp JSON.", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSyncSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupListeners()
        refreshUi()
    }

    private fun setupListeners() {
        val ctx = requireContext()

        binding.btnGistConnect.setOnClickListener {
            val cfg = readConfigFromUi()
            if (cfg.token.isBlank()) {
                binding.tvGistStatus.text = "Vui lòng dán GitHub Personal Access Token (có quyền gist)."
                return@setOnClickListener
            }
            StudyRepository.saveGistConfig(ctx, cfg)
            binding.tvGistStatus.text = "Đang kết nối GitHub Gist..."
            if (cfg.gistId.isNotBlank()) {
                GistSyncManager.pull(ctx, silent = false) { res ->
                    if (_binding == null) return@pull
                    binding.tvGistStatus.text = res.message
                    Toast.makeText(ctx, if (res.ok) "Đã tải từ Cloud ✓" else res.message, Toast.LENGTH_SHORT).show()
                }
            } else {
                GistSyncManager.push(ctx, silent = false) { res ->
                    if (_binding == null) return@push
                    res.gistId?.let { binding.etGistId.setText(it) }
                    binding.tvGistStatus.text = res.message
                    Toast.makeText(ctx, if (res.ok) "Đã tạo Gist & đẩy tiến độ ✓" else res.message, Toast.LENGTH_SHORT).show()
                }
            }
        }

        binding.btnGistPush.setOnClickListener {
            StudyRepository.saveGistConfig(ctx, readConfigFromUi())
            binding.tvGistStatus.text = "Đang đẩy tiến độ lên Cloud..."
            GistSyncManager.push(ctx, silent = false) { res ->
                if (_binding == null) return@push
                res.gistId?.let { binding.etGistId.setText(it) }
                binding.tvGistStatus.text = res.message
                Toast.makeText(ctx, if (res.ok) "Đã đẩy lên Cloud ✓" else res.message, Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnGistPull.setOnClickListener {
            StudyRepository.saveGistConfig(ctx, readConfigFromUi())
            binding.tvGistStatus.text = "Đang tải tiến độ từ Cloud..."
            GistSyncManager.pull(ctx, silent = false) { res ->
                if (_binding == null) return@pull
                binding.tvGistStatus.text = res.message
                Toast.makeText(ctx, if (res.ok) "Đã đồng bộ từ Cloud ✓" else res.message, Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnGistClear.setOnClickListener {
            StudyRepository.clearGistConfig(ctx)
            binding.etGistToken.setText("")
            binding.etGistId.setText("")
            binding.tvGistStatus.text = "Đã xóa cấu hình đồng bộ Cloud trên máy này."
        }

        binding.btnExportJson.setOnClickListener {
            exportJsonLauncher.launch("sao_luu_on_thi_${StudyRepository.todayIso()}.json")
        }

        binding.btnImportJson.setOnClickListener {
            importJsonLauncher.launch(arrayOf("application/json", "text/plain"))
        }

        binding.btnPinWidget.setOnClickListener {
            val awm = AppWidgetManager.getInstance(ctx)
            val provider = ComponentName(ctx, StudyWidgetProvider::class.java)
            if (awm.isRequestPinAppWidgetSupported) {
                val requested = awm.requestPinAppWidget(provider, null, null)
                if (!requested) {
                    Toast.makeText(ctx, "Hãy chạm giữ màn hình chính → Widget → HUST Study Planner.", Toast.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(ctx, "Launcher chưa hỗ trợ ghim nhanh — hãy thêm Widget thủ công từ màn hình chính.", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun readConfigFromUi(): GistSyncConfig {
        val old = StudyRepository.getGistConfig(requireContext())
        return GistSyncConfig(
            token = binding.etGistToken.text?.toString()?.trim().orEmpty(),
            gistId = binding.etGistId.text?.toString()?.trim().orEmpty(),
            autoSync = binding.swAutoSync.isChecked,
            lastSyncedAt = old.lastSyncedAt
        )
    }

    override fun refreshUi() {
        if (_binding == null) return
        val cfg = StudyRepository.getGistConfig(requireContext())
        binding.etGistToken.setText(cfg.token)
        binding.etGistId.setText(cfg.gistId)
        binding.swAutoSync.isChecked = cfg.autoSync
        binding.tvGistStatus.text = if (cfg.gistId.isNotBlank()) {
            "Đã kết nối Gist (${cfg.gistId}). ${if (cfg.lastSyncedAt.isNotBlank()) "Đồng bộ cuối: ${cfg.lastSyncedAt}" else ""}"
        } else {
            "Chưa cấu hình đồng bộ Cloud."
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
