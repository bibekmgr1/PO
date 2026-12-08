package com.po.browser.ui

import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.FragmentActivity
import com.po.browser.adblock.Blocker
import com.po.browser.browsercore.Navigation
import com.po.browser.browsercore.PoWebChromeClient
import com.po.browser.browsercore.PoWebViewClient
import com.po.browser.browsercore.PoWebViewFactory
import com.po.browser.di.ServiceLocator
import com.po.browser.security.KeystoreKey
import com.po.browser.security.LockGate
import com.po.browser.storage.HistoryDao

class MainActivity : AppCompatActivity() {
    private var web: android.webkit.WebView? = null
    private var history: HistoryDao? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE)

        // Fail closed
        if (KeystoreKey.getOrCreate() == null) { finish(); return }
        val db = ServiceLocator.db() ?: run { finish(); return }
        history = HistoryDao(db)

        if (LockGate.canAuthenticate(this as FragmentActivity)) {
            LockGate.prompt(this as FragmentActivity, onSuccess = { buildUi() }, onFail = { finish() })
        } else buildUi()
    }

    private fun buildUi() {
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        val bar = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        val input = EditText(this).apply {
            hint = "Search or type URL"
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
        }
        val go = Button(this).apply { text = "Go" }
        bar.addView(input); bar.addView(go)
        val progress = ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal)
        root.addView(bar); root.addView(progress)

        val wv = PoWebViewFactory.create(this).apply {
            webViewClient = PoWebViewClient(
                ServiceLocator.blocker(), history!!,
                onProgress = { p -> runOnUiThread { progress.progress = p } }
            )
            webChromeClient = PoWebChromeClient { p -> runOnUiThread { progress.progress = p } }
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f)
        }
        root.addView(wv)
        setContentView(root)
        web = wv

        go.setOnClickListener { wv.loadUrl(Navigation.toUrl(input.text.toString())) }
        wv.loadUrl("https://duckduckgo.com")
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            android.webkit.CookieManager.getInstance().removeAllCookies(null)
            android.webkit.CookieManager.getInstance().flush()
            web?.clearCache(true); web?.clearFormData(); web?.clearHistory()
            web?.destroy()
        } catch (_: Exception) {}
        com.po.browser.storage.Db.close()
    }
}