package com.hust.studyplanner.data

import android.graphics.Color

data class ExamInfo(
    val code: String,
    val name: String,
    val course: String,
    val date: String,
    val displayDate: String,
    val time: String,
    val goal: String,
    val pair: String?,
    val pending: Boolean
)

data class StudySlot(
    val id: String,
    val date: String,
    val displayDate: String,
    val weekday: String,
    val stage: String,
    val period: String,
    val start: String,
    val end: String,
    val subject: String,
    val type: String,
    val text: String,
    val pendingMaterial: Boolean,
    val sleepReminder: Boolean
) {
    val isTrackable: Boolean get() = type == "study" || type == "exam"
    val isExam: Boolean get() = type == "exam"
    val isFixed: Boolean get() = type == "fixed"
}

data class StudyDay(
    val date: String,
    val displayDate: String,
    val weekday: String,
    val stage: String,
    val slots: List<StudySlot>
)

data class TopicItem(
    val id: String,
    val subject: String,
    val chapter: String,
    val title: String,
    val summary: String,
    val trap: String,
    val mapHref: String
)

data class LibraryMap(
    val subject: String,
    val title: String,
    val href: String
)

data class LibrarySolution(
    val subject: String,
    val title: String,
    val html: String,
    val pdf: String?,
    val docx: String?
)

data class StudyPlanData(
    val baseUrl: String,
    val exams: List<ExamInfo>,
    val schedule: List<StudyDay>,
    val topics: Map<String, List<TopicItem>>,
    val examSuggestions: List<String>,
    val maps: List<LibraryMap>,
    val solutions: List<LibrarySolution>
)

data class ExamLog(
    val id: String,
    val subject: String,
    val name: String,
    val date: String,
    val score: String,
    val error: String
)

data class UserState(
    val completedSlots: MutableSet<String> = mutableSetOf(),
    val topicDone: MutableSet<String> = mutableSetOf(),
    val dayNotes: MutableMap<String, String> = mutableMapOf(),
    val examLogs: MutableList<ExamLog> = mutableListOf(),
    var activeTab: String = "schedule",
    var scheduleMode: String = "today",
    var selectedDay: String = "",
    var scheduleSubject: String = "ALL",
    var activeTopicSub: String = "DSDC",
    var topicFilter: String = "all",
    var librarySubject: String = "ALL",
    var rawDriveUrl: String = "",
    var countdownCollapsed: Boolean = false,
    var updatedAt: Long = 0L
)

object AlarmMode {
    const val ALARM = "ALARM"
    const val NOTIFICATION = "NOTIFICATION"
    const val OFF = "OFF"
}

object VibrateLevel {
    const val OFF = "OFF"
    const val NORMAL = "NORMAL"
    const val STRONG = "STRONG"
}

data class SlotOverride(
    val customStart: String? = null,
    val customEnd: String? = null,
    val reminderEnabled: Boolean = true,
    val alarmModeOverride: String? = null
)

data class CustomReminder(
    val id: String,
    val title: String,
    val note: String,
    val subject: String,
    val date: String,
    val time: String,
    val useFullScreenAlarm: Boolean = true,
    val enabled: Boolean = true
)

data class ReminderSettings(
    val enabled: Boolean = true,
    val leadMinutesList: List<Int> = listOf(15),
    val remindAtStart: Boolean = true,
    val fullScreenAlarmEnabled: Boolean = true,
    val snoozeMinutes: Int = 10,
    val studyRingtoneUri: String = "",
    val studyRingtoneTitle: String = "Mặc định hệ thống",
    val examRingtoneUri: String = "",
    val examRingtoneTitle: String = "Chuông báo thức mặc định",
    val vibrateLevel: String = VibrateLevel.STRONG,
    val remindSleep: Boolean = true,
    val sleepHour: Int = 22,
    val sleepMinute: Int = 30,
    val remindExams: Boolean = true,
    val quietHoursEnabled: Boolean = false,
    val quietStartHour: Int = 12,
    val quietStartMinute: Int = 0,
    val quietEndHour: Int = 13,
    val quietEndMinute: Int = 30,
    val subjectModes: Map<String, String> = defaultSubjectModes(),
    val nickname: String = "",
    val motivationText: String = "Tập trung hết mình — Bứt phá kỳ thi cuối kỳ HUST!",
    val includeExamGoal: Boolean = true,
    val includeRandomTrap: Boolean = true,
    val selectedCalendarId: Long = -1L,
    val selectedCalendarName: String = "",
    val calendarLeadMinutes: Int = 15,
    val includeFixedInCalendar: Boolean = false
) {
    val leadMinutes: Int get() = leadMinutesList.firstOrNull() ?: 15

    fun modeForSubject(subject: String): String =
        subjectModes[subject] ?: if (subject == "VLDC2" || subject == "GTH") AlarmMode.NOTIFICATION else AlarmMode.ALARM

    companion object {
        fun defaultSubjectModes(): Map<String, String> = mapOf(
            "TRR" to AlarmMode.ALARM,
            "DSDC" to AlarmMode.ALARM,
            "TRIET" to AlarmMode.ALARM,
            "HDH" to AlarmMode.ALARM,
            "MIX" to AlarmMode.ALARM,
            "VLDC2" to AlarmMode.NOTIFICATION,
            "GTH" to AlarmMode.NOTIFICATION
        )
    }
}

data class GistSyncConfig(
    val token: String = "",
    val gistId: String = "",
    val autoSync: Boolean = true,
    val lastSyncedAt: String = ""
)

data class DeviceCalendar(
    val id: Long,
    val displayName: String,
    val accountName: String,
    val accountType: String,
    val accessLevel: Int
) {
    val label: String
        get() = if (displayName.equals(accountName, ignoreCase = true) || accountName.isBlank()) {
            displayName
        } else {
            "$displayName ($accountName)"
        }
}

data class UpcomingAlarmInfo(
    val requestCode: Int,
    val triggerAtMillis: Long,
    val title: String,
    val kind: String,
    val slotId: String
)

object SubjectStyle {
    val LABELS = mapOf(
        "TRR" to "Toán rời rạc",
        "VLDC2" to "VLĐC II",
        "DSDC" to "Đại số đại cương",
        "TRIET" to "Triết học",
        "HDH" to "Hệ điều hành",
        "GTH" to "Giải tích hàm",
        "MIX" to "Tổng hợp",
        "FIXED" to "Lịch cố định"
    )

    val SHORT_LABELS = mapOf(
        "TRR" to "TRR",
        "VLDC2" to "VLĐC II",
        "DSDC" to "ĐSĐC",
        "TRIET" to "Triết",
        "HDH" to "HĐH",
        "GTH" to "GTH",
        "MIX" to "Tổng hợp",
        "FIXED" to "Cố định"
    )

    val ORDER = listOf("TRR", "VLDC2", "DSDC", "TRIET", "HDH", "GTH")

    fun label(code: String): String = LABELS[code] ?: code
    fun shortLabel(code: String): String = SHORT_LABELS[code] ?: code

    fun bgColor(code: String): Int = Color.parseColor(
        when (code) {
            "TRR" -> "#EBF3FC"
            "VLDC2" -> "#FDF0E6"
            "DSDC" -> "#F1ECFA"
            "TRIET" -> "#FCECF2"
            "HDH" -> "#E8F4EF"
            "GTH" -> "#FCF6E2"
            "MIX" -> "#F2EFE9"
            "FIXED" -> "#F1EFEA"
            else -> "#F2EFE9"
        }
    )

    fun borderColor(code: String): Int = Color.parseColor(
        when (code) {
            "TRR" -> "#BDD6F0"
            "VLDC2" -> "#F2C9AD"
            "DSDC" -> "#D1C3ED"
            "TRIET" -> "#EBC1D2"
            "HDH" -> "#BBDACB"
            "GTH" -> "#EAD699"
            "MIX" -> "#DDD6CA"
            "FIXED" -> "#DCD6CA"
            else -> "#DDD6CA"
        }
    )

    fun textColor(code: String): Int = Color.parseColor(
        when (code) {
            "TRR" -> "#2A5783"
            "VLDC2" -> "#944A1C"
            "DSDC" -> "#553B8A"
            "TRIET" -> "#8D3255"
            "HDH" -> "#28614E"
            "GTH" -> "#7B5B12"
            "MIX" -> "#595F68"
            "FIXED" -> "#656D78"
            else -> "#2D333B"
        }
    )

    fun mapPathForSubject(code: String): String? = when (code) {
        "DSDC" -> "./knowledge_maps/Dai_so_dai_cuong_Tong_hop_knowledge_map.html"
        "TRR" -> "./knowledge_maps/Toan_roi_rac_Tong_hop_knowledge_map.html"
        "HDH" -> "./knowledge_maps/He_dieu_hanh_C1-C5_Tong_hop_knowledge_map.html"
        "GTH" -> "./knowledge_maps/Giai_tich_ham_Tuan_1-11_Tong_hop_knowledge_map.html"
        "TRIET" -> "./dap_an/Triet/Triet_K71_De_Cuong_Dap_An.html"
        else -> null
    }

    fun slotMatchesFilter(slot: StudySlot, filter: String): Boolean {
        if (filter == "ALL") return true
        if (slot.subject == filter) return true
        if (slot.subject == "MIX") {
            val token = when (filter) {
                "TRR" -> "TRR"
                "VLDC2" -> "VLĐC II"
                "DSDC" -> "ĐSĐC"
                "TRIET" -> "Triết"
                "HDH" -> "HĐH"
                "GTH" -> "GTH"
                else -> return false
            }
            return slot.text.contains(token)
        }
        return false
    }
}
