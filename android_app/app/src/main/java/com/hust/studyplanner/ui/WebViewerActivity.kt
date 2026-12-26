package com.hust.studyplanner.ui

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.hust.studyplanner.data.StudyRepository
import com.hust.studyplanner.databinding.ActivityWebViewerBinding

class WebViewerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWebViewerBinding
    private var currentUrl: String = ""

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        binding = ActivityWebViewerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        WindowInsetsControllerCompat(window, window.decorView).apply {
            isAppearanceLightStatusBars = true
            isAppearanceLightNavigationBars = true
        }

        val initialToolbarTop = binding.webToolbar.paddingTop
        val initialWebBottom = binding.webView.paddingBottom
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { _, windowInsets ->
            val insets = windowInsets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            binding.webToolbar.setPadding(
                insets.left,
                initialToolbarTop + insets.top,
                insets.right,
                binding.webToolbar.paddingBottom
            )
            binding.webView.setPadding(
                insets.left,
                binding.webView.paddingTop,
                insets.right,
                initialWebBottom + insets.bottom
            )
            windowInsets
        }

        val title = intent.getStringExtra(EXTRA_TITLE) ?: "Tài liệu HUST"
        currentUrl = intent.getStringExtra(EXTRA_URL) ?: StudyRepository.getPlan(this).baseUrl

        setSupportActionBar(binding.webToolbar)
        supportActionBar?.apply {
            setDisplayHomeAsUpEnabled(true)
            this.title = title
        }
        binding.webToolbar.setNavigationOnClickListener {
            if (binding.webView.canGoBack()) binding.webView.goBack() else finish()
        }

        binding.webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            databaseEnabled = true
            builtInZoomControls = true
            displayZoomControls = false
            useWideViewPort = true
            loadWithOverviewMode = true
            mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
        }

        binding.webView.webChromeClient = object : WebChromeClient() {
            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                binding.webProgress.progress = newProgress
                binding.webProgress.visibility = if (newProgress >= 100) View.GONE else View.VISIBLE
            }
        }

        binding.webView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                val url = request?.url?.toString() ?: return false
                if (url.startsWith("http://") || url.startsWith("https://")) {
                    currentUrl = url
                    return false
                }
                return try {
                    startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                    true
                } catch (_: Exception) {
                    true
                }
            }
        }

        binding.webView.loadUrl(currentUrl)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menu.add(0, 1, 0, "Tải lại").setShowAsAction(MenuItem.SHOW_AS_ACTION_NEVER)
        menu.add(0, 2, 1, "Mở trình duyệt").setShowAsAction(MenuItem.SHOW_AS_ACTION_IF_ROOM)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                if (binding.webView.canGoBack()) binding.webView.goBack() else finish()
                true
            }
            1 -> {
                binding.webView.reload()
                true
            }
            2 -> {
                try {
                    startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(currentUrl)))
                } catch (_: Exception) {
                }
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (binding.webView.canGoBack()) binding.webView.goBack() else super.onBackPressed()
    }

    companion object {
        private const val EXTRA_TITLE = "extra_title"
        private const val EXTRA_URL = "extra_url"

        fun open(context: Context, title: String, urlOrRelativePath: String) {
            val resolved = StudyRepository.resolveWebUrl(context, urlOrRelativePath)
            val intent = Intent(context, WebViewerActivity::class.java).apply {
                putExtra(EXTRA_TITLE, title)
                putExtra(EXTRA_URL, resolved)
            }
            context.startActivity(intent)
        }
    }
}
