package com.hust.studyplanner.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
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
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        NotificationHelper.ensureChannels(this)
        if (StudyRepository.getReminderSettings(this).enabled) {
            ReminderScheduler.rescheduleAll(this)
        }
        StudyWidgetProvider.refreshAll(this)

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
