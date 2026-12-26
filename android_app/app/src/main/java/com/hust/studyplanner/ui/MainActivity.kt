package com.hust.studyplanner.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.fragment.app.Fragment
import com.hust.studyplanner.R
import com.hust.studyplanner.data.GistSyncManager
import com.hust.studyplanner.data.StudyRepository
import com.hust.studyplanner.databinding.ActivityMainBinding
import com.hust.studyplanner.reminder.NotificationHelper
import com.hust.studyplanner.reminder.ReminderScheduler
import com.hust.studyplanner.widget.StudyWidgetProvider

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        WindowInsetsControllerCompat(window, window.decorView).apply {
            isAppearanceLightStatusBars = true
            isAppearanceLightNavigationBars = true
        }

        val initialTopBarTop = binding.topBarContainer.paddingTop
        val initialTopBarLeft = binding.topBarContainer.paddingLeft
        val initialTopBarRight = binding.topBarContainer.paddingRight
        val initialBottomNavBottom = binding.bottomNav.paddingBottom

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, windowInsets ->
            val insets = windowInsets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            binding.topBarContainer.setPadding(
                initialTopBarLeft + insets.left,
                initialTopBarTop + insets.top,
                initialTopBarRight + insets.right,
                binding.topBarContainer.paddingBottom
            )
            windowInsets
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.bottomNav) { v, windowInsets ->
            val insets = windowInsets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(v.paddingLeft, v.paddingTop, v.paddingRight, initialBottomNavBottom + insets.bottom)
            WindowInsetsCompat.CONSUMED
        }

        NotificationHelper.ensureChannels(this)
        if (StudyRepository.getReminderSettings(this).enabled) {
            ReminderScheduler.rescheduleAll(this)
        }
        StudyWidgetProvider.refreshAll(this)

        binding.btnOpenFocus.setOnClickListener {
            FocusModeActivity.open(this)
        }

        handleJumpIntent(intent)

        binding.bottomNav.setOnItemSelectedListener { item ->
            val fragment: Fragment = when (item.itemId) {
                R.id.nav_schedule -> ScheduleFragment()
                R.id.nav_reminders -> RemindersCalendarFragment()
                R.id.nav_topics -> TopicsLibraryFragment()
                R.id.nav_sync -> SyncSettingsFragment()
                else -> ScheduleFragment()
            }
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit()
            true
        }

        if (savedInstanceState == null) {
            binding.bottomNav.selectedItemId = R.id.nav_schedule
            val cfg = StudyRepository.getGistConfig(this)
            if (cfg.token.isNotBlank() && cfg.gistId.isNotBlank() && cfg.autoSync) {
                GistSyncManager.pull(this, silent = true) { res ->
                    if (res.ok) {
                        (supportFragmentManager.findFragmentById(R.id.fragmentContainer) as? Refreshable)
                            ?.refreshUi()
                    }
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        if (handleJumpIntent(intent)) {
            binding.bottomNav.selectedItemId = R.id.nav_schedule
            (supportFragmentManager.findFragmentById(R.id.fragmentContainer) as? Refreshable)
                ?.refreshUi()
        }
    }

    private fun handleJumpIntent(intent: Intent?): Boolean {
        val dateIso = intent?.getStringExtra(NotificationHelper.EXTRA_DATE) ?: return false
        val validDates = StudyRepository.getPlan(this).schedule.map { it.date }.toSet()
        if (dateIso in validDates) {
            val st = StudyRepository.getState(this)
            st.scheduleMode = "today"
            st.selectedDay = dateIso
            StudyRepository.saveState(this, st, skipCloudSync = true)
            return true
        }
        return false
    }

    interface Refreshable {
        fun refreshUi()
    }
}
