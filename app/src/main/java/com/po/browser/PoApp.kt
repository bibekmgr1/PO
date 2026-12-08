package com.po.browser

import android.app.Application
import com.po.browser.di.ServiceLocator

class PoApp : Application() {
    override fun onCreate() {
        super.onCreate()
        ServiceLocator.init(this) // lazy, off main thread internally
    }
}