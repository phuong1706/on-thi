package com.hust.studyplanner.data

import android.content.Context
import android.os.Handler
import android.os.Looper
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.Executors

object GistSyncManager {
    private const val GIST_FILENAME = "hust_study_tracker_state.json"
    private val executor = Executors.newSingleThreadExecutor()
    private val mainHandler = Handler(Looper.getMainLooper())
    private var pendingAutoPush: Runnable? = null

    data class SyncResult(val ok: Boolean, val message: String, val gistId: String? = null)

    fun scheduleAutoPush(context: Context) {
        val appCtx = context.applicationContext
        val cfg = StudyRepository.getGistConfig(appCtx)
        if (cfg.token.isBlank() || cfg.gistId.isBlank() || !cfg.autoSync) return
        pendingAutoPush?.let { mainHandler.removeCallbacks(it) }
        val task = Runnable { push(appCtx, silent = true) {} }
        pendingAutoPush = task
        mainHandler.postDelayed(task, 2000L)
    }

    fun push(context: Context, silent: Boolean = false, callback: (SyncResult) -> Unit) {
        val appCtx = context.applicationContext
        executor.execute {
            val cfg = StudyRepository.getGistConfig(appCtx)
            if (cfg.token.isBlank()) {
                postResult(callback, SyncResult(false, "Vui lòng nhập GitHub Token (quyền gist) trước."))
                return@execute
            }
            val payload = StudyRepository.exportStateJson(appCtx)
            var conn: HttpURLConnection? = null
            try {
                val isCreate = cfg.gistId.isBlank()
                val endpoint = if (isCreate) {
                    "https://api.github.com/gists"
                } else {
                    "https://api.github.com/gists/${URLEncoder.encode(cfg.gistId, "UTF-8")}"
                }
                conn = (URL(endpoint).openConnection() as HttpURLConnection).apply {
                    requestMethod = if (isCreate) "POST" else "PATCH"
                    connectTimeout = 12000
                    readTimeout = 15000
                    doOutput = true
                    setRequestProperty("Accept", "application/vnd.github+json")
                    setRequestProperty("Authorization", "Bearer ${cfg.token}")
                    setRequestProperty("Content-Type", "application/json; charset=UTF-8")
                }

                val body = JSONObject().apply {
                    if (isCreate) {
                        put("description", "HUST Study Tracker State Sync")
                        put("public", false)
                    }
                    put("files", JSONObject().apply {
                        put(GIST_FILENAME, JSONObject().apply {
                            put("content", payload)
                        })
                    })
                }.toString()

                conn.outputStream.use { it.write(body.toByteArray(Charsets.UTF_8)) }
                val code = conn.responseCode
                if (code !in 200..299) {
                    postResult(callback, SyncResult(false, formatHttpError(code)))
                    return@execute
                }
                val respText = conn.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
                val respJson = JSONObject(respText)
                val newGistId = respJson.optString("id", cfg.gistId)
                val nowStr = nowFormatted()
                StudyRepository.saveGistConfig(
                    appCtx,
                    cfg.copy(gistId = newGistId, lastSyncedAt = nowStr)
                )
                postResult(
                    callback,
                    SyncResult(true, "Đã đẩy tiến độ lên Secret Gist ($newGistId) lúc $nowStr.", newGistId)
                )
            } catch (_: Exception) {
                if (!silent) {
                    postResult(callback, SyncResult(false, "Không thể kết nối tới GitHub API."))
                }
            } finally {
                conn?.disconnect()
            }
        }
    }

    fun pull(context: Context, silent: Boolean = false, callback: (SyncResult) -> Unit) {
        val appCtx = context.applicationContext
        executor.execute {
            val cfg = StudyRepository.getGistConfig(appCtx)
            if (cfg.token.isBlank() || cfg.gistId.isBlank()) {
                postResult(callback, SyncResult(false, "Cần cả GitHub Token và Gist ID để tải dữ liệu."))
                return@execute
            }
            var conn: HttpURLConnection? = null
            try {
                val endpoint = "https://api.github.com/gists/${URLEncoder.encode(cfg.gistId, "UTF-8")}"
                conn = (URL(endpoint).openConnection() as HttpURLConnection).apply {
                    requestMethod = "GET"
                    connectTimeout = 12000
                    readTimeout = 15000
                    setRequestProperty("Accept", "application/vnd.github+json")
                    setRequestProperty("Authorization", "Bearer ${cfg.token}")
                }
                val code = conn.responseCode
                if (code !in 200..299) {
                    postResult(callback, SyncResult(false, formatHttpError(code)))
                    return@execute
                }
                val respText = conn.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
                val respJson = JSONObject(respText)
                val fileObj = respJson.optJSONObject("files")?.optJSONObject(GIST_FILENAME)
                val content = fileObj?.optString("content", "") ?: ""
                if (content.isBlank()) {
                    postResult(callback, SyncResult(false, "Gist chưa có tệp $GIST_FILENAME."))
                    return@execute
                }
                val remoteJson = JSONObject(content)
                val remoteUpdated = remoteJson.optLong("updatedAt", 0L)
                val localState = StudyRepository.getState(appCtx)
                if (silent && StudyRepository.hasLocalProgress(localState) && remoteUpdated <= localState.updatedAt) {
                    postResult(callback, SyncResult(true, "Dữ liệu trên máy đã là mới nhất."))
                    return@execute
                }
                val ok = StudyRepository.importStateJson(appCtx, content, skipCloudSync = true)
                if (!ok) {
                    postResult(callback, SyncResult(false, "Dữ liệu trên Gist không hợp lệ."))
                    return@execute
                }
                val nowStr = nowFormatted()
                StudyRepository.saveGistConfig(appCtx, cfg.copy(lastSyncedAt = nowStr))
                postResult(callback, SyncResult(true, "Đã tải tiến độ từ Cloud lúc $nowStr.", cfg.gistId))
            } catch (_: Exception) {
                if (!silent) {
                    postResult(callback, SyncResult(false, "Không thể tải dữ liệu từ GitHub Gist."))
                }
            } finally {
                conn?.disconnect()
            }
        }
    }

    private fun formatHttpError(status: Int): String = when (status) {
        401, 403 -> "Token không hợp lệ hoặc thiếu quyền gist (HTTP $status)."
        404 -> "Không tìm thấy Gist ID (HTTP 404). Kiểm tra lại ID hoặc để trống để tạo mới."
        else -> "Lỗi kết nối GitHub Gist (HTTP $status)."
    }

    private fun nowFormatted(): String =
        SimpleDateFormat("HH:mm dd/MM/yyyy", Locale("vi", "VN")).format(Date())

    private fun postResult(callback: (SyncResult) -> Unit, result: SyncResult) {
        mainHandler.post { callback(result) }
    }
}
