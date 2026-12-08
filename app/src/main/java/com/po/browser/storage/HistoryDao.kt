package com.po.browser.storage

import android.content.ContentValues
import net.zetetic.database.sqlcipher.SQLiteDatabase

class HistoryDao(private val db: SQLiteDatabase) {
    fun add(url: String, title: String) {
        db.insert("history", null, ContentValues().apply {
            put("url", url); put("title", title)
            put("visited_at", System.currentTimeMillis())
        })
    }

    fun recent(limit: Int = 50): List<String> {
        val out = mutableListOf<String>()
        db.rawQuery("SELECT url FROM history ORDER BY visited_at DESC LIMIT ?",
            arrayOf(limit.toString())).use { c ->
            while (c.moveToNext()) out.add(c.getString(0))
        }
        return out
    }

    fun clear() = db.delete("history", null, null)
}