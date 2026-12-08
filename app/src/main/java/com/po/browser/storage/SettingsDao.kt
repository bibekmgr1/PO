package com.po.browser.storage

import net.zetetic.database.sqlcipher.SQLiteDatabase

class SettingsDao(private val db: SQLiteDatabase) {
    fun get(key: String): String? =
        db.rawQuery("SELECT value FROM settings WHERE key=?", arrayOf(key)).use {
            if (it.moveToFirst()) it.getString(0) else null
        }
    fun put(key: String, value: String) {
        db.execSQL("INSERT OR REPLACE INTO settings(key,value) VALUES(?,?)", arrayOf(key, value))
    }
}