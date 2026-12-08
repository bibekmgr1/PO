package com.po.browser.adblock

import android.content.Context
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import java.io.ByteArrayInputStream

class Blocker(ctx: Context) {
    private val hosts: Set<String> = runCatching {
        ctx.assets.open("blocklist.txt").bufferedReader().readLines()
            .map { it.trim() }.filter { it.isNotEmpty() && !it.startsWith("#") }.toSet()
    }.getOrDefault(emptySet())

    fun shouldBlock(req: WebResourceRequest): Boolean {
        val h = req.url.host ?: return false
        return hosts.any { h == it || h.endsWith(".$it") }
    }

    fun empty() = WebResourceResponse("text/plain", "utf-8", ByteArrayInputStream(ByteArray(0)))
}