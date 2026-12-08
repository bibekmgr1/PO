package com.po.browser.browsercore

import android.webkit.PermissionRequest
import android.webkit.WebChromeClient
import android.webkit.WebView

class PoWebChromeClient(private val onProgress: (Int) -> Unit = {}) : WebChromeClient() {
    override fun onProgressChanged(view: WebView, newProgress: Int) = onProgress(newProgress)
    override fun onPermissionRequest(request: PermissionRequest) = request.deny() // default deny
}