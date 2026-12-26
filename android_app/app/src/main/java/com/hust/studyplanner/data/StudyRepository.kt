package com.hust.studyplanner.data

import android.content.Context
import android.content.SharedPreferences
import com.hust.studyplanner.reminder.ReminderScheduler
import com.hust.studyplanner.widget.StudyWidgetProvider
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.temporal.ChronoUnit

object StudyRepository {
    const val PREFS_NAME = "hust_study_planner_prefs"
    private const val KEY_USER_STATE = "user_state_json"
    private const val KEY_REMINDER_SETTINGS = "reminder_settings_json"
    private const val KEY_GIST_CONFIG = "gist_sync_config_json"
    const val ZONE_ID_STR = "Asia/Ho_Chi_Minh"
    val ZONE_ID: ZoneId = ZoneId.of(ZONE_ID_STR)

    @Volatile
    private var cachedPlan: StudyPlanData? = null

    @Volatile
    private var cachedState: UserState? = null

    private fun prefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getPlan(context: Context): StudyPlanData {
        cachedPlan?.let { return it }
        synchronized(this) {
            cachedPlan?.let { return it }
            val jsonText = context.applicationContext.assets
                .open("study_plan.json")
                .bufferedReader(Charsets.UTF_8)
                .use { it.readText() }
            val root = JSONObject(jsonText)
            val baseUrl = root.optString("baseUrl", "https://phuong1706.github.io/on-thi/")

            val examsArr = root.getJSONArray("exams")
            val exams = buildList {
                for (i in 0 until examsArr.length()) {
                    val o = examsArr.getJSONObject(i)
                    add(
                        ExamInfo(
                            code = o.getString("code"),
                            name = o.getString("name"),
                            course = o.getString("course"),
                            date = o.getString("date"),
                            displayDate = o.getString("displayDate"),
                            time = o.getString("time"),
                            goal = o.getString("goal"),
                            pair = if (o.isNull("pair")) null else o.optString("pair"),
                            pending = o.optBoolean("pending", false)
                        )
                    )
                }
            }

            val scheduleArr = root.getJSONArray("schedule")
            val schedule = buildList {
                for (i in 0 until scheduleArr.length()) {
                    val d = scheduleArr.getJSONObject(i)
                    val date = d.getString("date")
                    val displayDate = d.getString("displayDate")
                    val weekday = d.getString("weekday")
                    val stage = d.getString("stage")
                    val slotsArr = d.getJSONArray("slots")
                    val slots = buildList {
                        for (j in 0 until slotsArr.length()) {
                            val s = slotsArr.getJSONObject(j)
                            add(
                                StudySlot(
                                    id = s.getString("id"),
                                    date = date,
                                    displayDate = displayDate,
                                    weekday = weekday,
                                    stage = stage,
                                    period = s.optString("period", ""),
                                    start = s.optString("start", ""),
                                    end = s.optString("end", ""),
                                    subject = s.optString("subject", "MIX"),
                                    type = s.optString("type", "study"),
                                    text = s.optString("text", ""),
                                    pendingMaterial = s.optBoolean("pendingMaterial", false),
                                    sleepReminder = s.optBoolean("sleepReminder", false)
                                )
                            )
                        }
                    }
                    add(StudyDay(date, displayDate, weekday, stage, slots))
                }
            }

            val topicsObj = root.getJSONObject("topics")
            val topics = mutableMapOf<String, List<TopicItem>>()
            val topicKeys = topicsObj.keys()
            while (topicKeys.hasNext()) {
                val subj = topicKeys.next()
                val arr = topicsObj.getJSONArray(subj)
                val list = buildList {
                    for (i in 0 until arr.length()) {
                        val t = arr.getJSONObject(i)
                        add(
                            TopicItem(
                                id = t.getString("id"),
                                subject = subj,
                                chapter = t.optString("chapter", ""),
                                title = t.optString("title", ""),
                                summary = t.optString("summary", ""),
                                trap = t.optString("trap", ""),
                                mapHref = t.optString("mapHref", "")
                            )
                        )
                    }
                }
                topics[subj] = list
            }

            val sugArr = root.optJSONArray("examSuggestions") ?: JSONArray()
            val examSuggestions = buildList {
                for (i in 0 until sugArr.length()) add(sugArr.optString(i))
            }

            val mapsArr = root.optJSONArray("maps") ?: JSONArray()
            val maps = buildList {
                for (i in 0 until mapsArr.length()) {
                    val m = mapsArr.getJSONObject(i)
                    add(LibraryMap(m.getString("subject"), m.getString("title"), m.getString("href")))
                }
            }

            val solArr = root.optJSONArray("solutions") ?: JSONArray()
            val solutions = buildList {
                for (i in 0 until solArr.length()) {
                    val s = solArr.getJSONObject(i)
                    add(
                        LibrarySolution(
                            subject = s.getString("subject"),
                            title = s.getString("title"),
                            html = s.getString("html"),
                            pdf = if (s.isNull("pdf")) null else s.optString("pdf").takeIf { it.isNotBlank() },
                            docx = if (s.isNull("docx")) null else s.optString("docx").takeIf { it.isNotBlank() }
                        )
                    )
                }
            }

            val parsed = StudyPlanData(baseUrl, exams, schedule, topics, examSuggestions, maps, solutions)
            cachedPlan = parsed
            return parsed
        }
    }

    fun resolveWebUrl(context: Context, relativePath: String): String {
        val trimmed = relativePath.trim()
        if (trimmed.startsWith("http://") || trimmed.startsWith("https://")) return trimmed
        val base = getPlan(context).baseUrl
        val clean = trimmed.removePrefix("./").removePrefix("/")
        return base + clean
    }

    fun getState(context: Context): UserState {
        cachedState?.let { return it }
        synchronized(this) {
            cachedState?.let { return it }
            val raw = prefs(context).getString(KEY_USER_STATE, null)
            val parsed = if (raw.isNullOrBlank()) {
                UserState(selectedDay = findDefaultDayIso(context))
            } else {
                parseUserStateJson(context, raw)
            }
            cachedState = parsed
            return parsed
        }
    }

    fun saveState(
        context: Context,
        state: UserState,
        skipCloudSync: Boolean = false,
        preserveUpdatedAt: Boolean = false,
        rescheduleReminders: Boolean = false
    ) {
        if (!preserveUpdatedAt) {
            state.updatedAt = System.currentTimeMillis()
        }
        cachedState = state
        prefs(context).edit().putString(KEY_USER_STATE, serializeUserState(state).toString()).apply()
        StudyWidgetProvider.refreshAll(context)
        if (rescheduleReminders) {
            ReminderScheduler.rescheduleAll(context)
        }
        if (!skipCloudSync) {
            GistSyncManager.scheduleAutoPush(context)
        }
    }

    fun toggleSlotDone(context: Context, slotId: String, done: Boolean) {
        val st = getState(context)
        if (done) st.completedSlots.add(slotId) else st.completedSlots.remove(slotId)
        saveState(context, st, rescheduleReminders = true)
    }

    fun toggleTopicDone(context: Context, topicId: String, done: Boolean) {
        val st = getState(context)
        if (done) st.topicDone.add(topicId) else st.topicDone.remove(topicId)
        saveState(context, st)
    }

    fun setDayNote(context: Context, dateIso: String, note: String) {
        val st = getState(context)
        if (note.isBlank()) st.dayNotes.remove(dateIso) else st.dayNotes[dateIso] = note
        saveState(context, st)
    }

    fun addExamLog(context: Context, subject: String, name: String, date: String, score: String, error: String) {
        val st = getState(context)
        st.examLogs.add(
            0,
            ExamLog(
                id = "log-${System.currentTimeMillis()}",
                subject = subject,
                name = name.trim(),
                date = date,
                score = score,
                error = error.trim()
            )
        )
        saveState(context, st)
    }

    fun deleteExamLog(context: Context, id: String) {
        val st = getState(context)
        st.examLogs.removeAll { it.id == id }
        saveState(context, st)
    }

    fun exportStateJson(context: Context): String =
        serializeUserState(getState(context)).toString(2)

    fun importStateJson(context: Context, rawJson: String, skipCloudSync: Boolean = false): Boolean {
        return try {
            val parsed = parseUserStateJson(context, rawJson)
            saveState(
                context,
                parsed,
                skipCloudSync = skipCloudSync,
                preserveUpdatedAt = skipCloudSync,
                rescheduleReminders = true
            )
            true
        } catch (_: Exception) {
            false
        }
    }

    fun hasLocalProgress(state: UserState): Boolean =
        state.completedSlots.isNotEmpty() ||
            state.topicDone.isNotEmpty() ||
            state.examLogs.isNotEmpty() ||
            state.dayNotes.isNotEmpty()

    fun getReminderSettings(context: Context): ReminderSettings {
        val raw = prefs(context).getString(KEY_REMINDER_SETTINGS, null) ?: return ReminderSettings()
        return try {
            val o = JSONObject(raw)
            ReminderSettings(
                enabled = o.optBoolean("enabled", true),
                leadMinutes = o.optInt("leadMinutes", 15),
                remindAtStart = o.optBoolean("remindAtStart", true),
                remindSleep = o.optBoolean("remindSleep", true),
                remindExams = o.optBoolean("remindExams", true),
                selectedCalendarId = o.optLong("selectedCalendarId", -1L),
                selectedCalendarName = o.optString("selectedCalendarName", ""),
                calendarLeadMinutes = o.optInt("calendarLeadMinutes", 15),
                includeFixedInCalendar = o.optBoolean("includeFixedInCalendar", false)
            )
        } catch (_: Exception) {
            ReminderSettings()
        }
    }

    fun saveReminderSettings(context: Context, settings: ReminderSettings) {
        val o = JSONObject().apply {
            put("enabled", settings.enabled)
            put("leadMinutes", settings.leadMinutes)
            put("remindAtStart", settings.remindAtStart)
            put("remindSleep", settings.remindSleep)
            put("remindExams", settings.remindExams)
            put("selectedCalendarId", settings.selectedCalendarId)
            put("selectedCalendarName", settings.selectedCalendarName)
            put("calendarLeadMinutes", settings.calendarLeadMinutes)
            put("includeFixedInCalendar", settings.includeFixedInCalendar)
        }
        prefs(context).edit().putString(KEY_REMINDER_SETTINGS, o.toString()).apply()
    }

    fun getGistConfig(context: Context): GistSyncConfig {
        val raw = prefs(context).getString(KEY_GIST_CONFIG, null) ?: return GistSyncConfig()
        return try {
            val o = JSONObject(raw)
            GistSyncConfig(
                token = o.optString("token", ""),
                gistId = o.optString("gistId", ""),
                autoSync = o.optBoolean("autoSync", true),
                lastSyncedAt = o.optString("lastSyncedAt", "")
            )
        } catch (_: Exception) {
            GistSyncConfig()
        }
    }

    fun saveGistConfig(context: Context, cfg: GistSyncConfig) {
        val o = JSONObject().apply {
            put("token", cfg.token)
            put("gistId", cfg.gistId)
            put("autoSync", cfg.autoSync)
            put("lastSyncedAt", cfg.lastSyncedAt)
        }
        prefs(context).edit().putString(KEY_GIST_CONFIG, o.toString()).apply()
    }

    fun clearGistConfig(context: Context) {
        prefs(context).edit().remove(KEY_GIST_CONFIG).apply()
    }

    fun todayIso(): String = LocalDate.now(ZONE_ID).toString()

    fun findDefaultDayIso(context: Context): String {
        val today = todayIso()
        val dates = getPlan(context).schedule.map { it.date }
        if (dates.isEmpty()) return today
        if (today in dates) return today
        if (today < dates.first()) return dates.first()
        return dates.last()
    }

    fun daysUntil(targetIso: String): Long {
        val today = LocalDate.now(ZONE_ID)
        val target = LocalDate.parse(targetIso)
        return ChronoUnit.DAYS.between(today, target)
    }

    fun getNextUpcomingExam(context: Context): ExamInfo? {
        val exams = getPlan(context).exams
        val today = LocalDate.now(ZONE_ID)
        return exams.firstOrNull { !LocalDate.parse(it.date).isBefore(today) } ?: exams.lastOrNull()
    }

    fun getSlotById(context: Context, slotId: String): StudySlot? {
        return getPlan(context).schedule.asSequence()
            .flatMap { it.slots.asSequence() }
            .firstOrNull { it.id == slotId }
    }

    fun getAllTrackableSlots(context: Context): List<StudySlot> =
        getPlan(context).schedule.flatMap { it.slots }.filter { it.isTrackable }

    fun getAllTopicIds(context: Context): List<String> =
        getPlan(context).topics.values.flatten().map { it.id }

    fun getNextSlotForToday(context: Context): StudySlot? {
        val dayIso = findDefaultDayIso(context)
        val day = getPlan(context).schedule.firstOrNull { it.date == dayIso } ?: return null
        val doneSet = getState(context).completedSlots
        val nowTime = LocalTime.now(ZONE_ID)
        val isActualToday = dayIso == todayIso()
        val trackable = day.slots.filter { it.isTrackable }
        if (isActualToday) {
            trackable.firstOrNull { slot ->
                if (slot.id in doneSet) return@firstOrNull false
                val endTime = parseTimeSafe(slot.end)
                endTime == null || !endTime.isBefore(nowTime)
            }?.let { return it }
        }
        return trackable.firstOrNull { it.id !in doneSet } ?: trackable.lastOrNull()
    }

    fun getDayProgress(context: Context, dateIso: String): Pair<Int, Int> {
        val day = getPlan(context).schedule.firstOrNull { it.date == dateIso } ?: return 0 to 0
        val trackable = day.slots.filter { it.isTrackable }
        val doneSet = getState(context).completedSlots
        return trackable.count { it.id in doneSet } to trackable.size
    }

    fun parseTimeSafe(hhmm: String): LocalTime? {
        return try {
            val parts = hhmm.trim().split(":")
            if (parts.size != 2) null else LocalTime.of(parts[0].toInt(), parts[1].toInt())
        } catch (_: Exception) {
            null
        }
    }

    private fun serializeUserState(state: UserState): JSONObject {
        return JSONObject().apply {
            put("completedSlots", JSONObject().apply {
                state.completedSlots.forEach { put(it, true) }
            })
            put("topicDone", JSONObject().apply {
                state.topicDone.forEach { put(it, true) }
            })
            put("dayNotes", JSONObject().apply {
                state.dayNotes.forEach { (k, v) -> put(k, v) }
            })
            put("examLogs", JSONArray().apply {
                state.examLogs.forEach { log ->
                    put(JSONObject().apply {
                        put("id", log.id)
                        put("subject", log.subject)
                        put("name", log.name)
                        put("date", log.date)
                        put("score", log.score)
                        put("error", log.error)
                    })
                }
            })
            put("activeTab", state.activeTab)
            put("scheduleMode", state.scheduleMode)
            put("selectedDay", state.selectedDay)
            put("scheduleSubject", state.scheduleSubject)
            put("activeTopicSub", state.activeTopicSub)
            put("topicFilter", state.topicFilter)
            put("librarySubject", state.librarySubject)
            put("rawDriveUrl", state.rawDriveUrl)
            put("countdownCollapsed", state.countdownCollapsed)
            put("updatedAt", state.updatedAt)
        }
    }

    private fun parseUserStateJson(context: Context, raw: String): UserState {
        val o = JSONObject(raw)
        val state = UserState()

        o.optJSONObject("completedSlots")?.let { cs ->
            val keys = cs.keys()
            while (keys.hasNext()) {
                val k = keys.next()
                if (cs.optBoolean(k, false)) state.completedSlots.add(k)
            }
        }
        o.optJSONObject("topicDone")?.let { td ->
            val keys = td.keys()
            while (keys.hasNext()) {
                val k = keys.next()
                if (td.optBoolean(k, false)) state.topicDone.add(k)
            }
        }
        o.optJSONObject("dayNotes")?.let { dn ->
            val keys = dn.keys()
            while (keys.hasNext()) {
                val k = keys.next()
                val v = dn.optString(k, "")
                if (v.isNotBlank()) state.dayNotes[k] = v
            }
        }
        o.optJSONArray("examLogs")?.let { arr ->
            for (i in 0 until arr.length()) {
                val logObj = arr.optJSONObject(i) ?: continue
                state.examLogs.add(
                    ExamLog(
                        id = logObj.optString("id", "log-$i"),
                        subject = logObj.optString("subject", "TRR"),
                        name = logObj.optString("name", ""),
                        date = logObj.optString("date", todayIso()),
                        score = logObj.optString("score", "0"),
                        error = logObj.optString("error", "")
                    )
                )
            }
        }

        state.activeTab = o.optString("activeTab", "schedule")
        state.scheduleMode = o.optString("scheduleMode", "today")
        val selDay = o.optString("selectedDay", "")
        val validDates = getPlan(context).schedule.map { it.date }.toSet()
        state.selectedDay = if (selDay in validDates) selDay else findDefaultDayIso(context)
        state.scheduleSubject = o.optString("scheduleSubject", "ALL")
        state.activeTopicSub = o.optString("activeTopicSub", "DSDC")
        state.topicFilter = o.optString("topicFilter", "all")
        state.librarySubject = o.optString("librarySubject", "ALL")
        state.rawDriveUrl = o.optString("rawDriveUrl", "")
        state.countdownCollapsed = o.optBoolean("countdownCollapsed", false)
        state.updatedAt = o.optLong("updatedAt", 0L)
        return state
    }
}
