package com.po.browser.di

import android.content.Context
import com.po.browser.adblock.Blocker
import com.po.browser.storage.Db

object ServiceLocator {
    lateinit var appContext: Context
        private set
    private var blockerRef: Blocker? = null

    fun init(ctx: Context) { appContext = ctx.applicationContext }

    fun blocker(): Blocker =
        blockerRef ?: Blocker(appContext).also { blockerRef = it }

    fun db() = Db.open(appContext) // null => fail closed
}