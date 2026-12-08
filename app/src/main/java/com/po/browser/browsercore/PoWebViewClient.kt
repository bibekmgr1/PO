package com.po.browser.browsercore

import android.graphics.Bitmap
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import android.webkit.WebViewClient
import com.po.browser.adblock.Blocker
import com.po.browser.enginehook.OuterRecordEngineHook
import com.po.browser.storage.HistoryDao

class PoWebViewClient(
    private val blocker: Blocker,
    private val history: HistoryDao,
    private val onProgress: (Int) -> Unit = {}
) : WebViewClient() {

    override fun shouldInterceptRequest(v: WebView, req: WebResourceRequest): WebResourceResponse? =
        if (blocker.shouldBlock(req)) blocker.empty() else null

    override fun onPageStarted(v: WebView, url: String, f: Bitmap?) = onProgress(10)

    override fun onPageFinished(v: WebView, url: String) {
        onProgress(100)
        if (url.startsWith("http")) {
            history.add(url, v.title ?: "")
            OuterRecordEngineHook.onPageLoaded(url, v.title, null)
        }
    }
}