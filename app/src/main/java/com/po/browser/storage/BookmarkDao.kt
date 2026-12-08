package com.po.browser.storage

import android.content.ContentValues
import net.zetetic.database.sqlcipher.SQLiteDatabase

class BookmarkDao(private val db: SQLiteDatabase) {
    fun add(url: String, title: String) {
        db.insertWithOnConflict("bookmarks", null, ContentValues().apply {
            put("url", url); put("title", title)
            put("created_at", System.currentTimeMillis())
        }, SQLiteDatabase.CONFLICT_REPLACE)
    }
    fun all(): List<Pair<String, String>> {
        val out = mutableListOf<Pair<String, String>>()
        db.rawQuery("SELECT url,title FROM bookmarks ORDER BY created_at DESC", null).use { c ->
            while (c.moveToNext()) out.add(c.getString(0) to (c.getString(1) ?: ""))
        }
        return out
    }
    fun clear() = db.delete("bookmarks", null, null)
}