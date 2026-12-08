package com.po.browser.enginehook

/** PO boundary: only outer fields. Never HTML. Phase 2 implements write. */
object OuterRecordEngineHook {
    fun onPageLoaded(url: String, title: String?, faviconUrl: String?) {
        // Phase 2: extractor -> outer_records write. No-op now.
    }
}