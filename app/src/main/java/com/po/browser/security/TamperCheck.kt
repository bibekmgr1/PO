package com.po.browser.security

object TamperCheck {
    /** Very light heuristic — Phase 3 expands. */
    fun isProbablyRooted(): Boolean {
        val paths = listOf("/system/app/Superuser.apk", "/system/xbin/su", "/sbin/su")
        return paths.any { java.io.File(it).exists() }
    }
}