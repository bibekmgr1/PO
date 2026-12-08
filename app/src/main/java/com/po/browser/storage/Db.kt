package com.po.browser.storage

import android.content.Context
import com.po.browser.security.KeystoreKey
import net.zetetic.database.sqlcipher.SQLiteDatabase
import net.zetetic.database.sqlcipher.SQLiteOpenHelper

object Db {
    @Volatile private var db: SQLiteDatabase? = null

    /** null => fail closed. Never fall back to plaintext. */
    fun open(ctx: Context): SQLiteDatabase? {
        db?.let { return it }
        val key = KeystoreKey.getOrCreate() ?: return null
        System.loadLibrary("sqlcipher")
        val helper = object : SQLiteOpenHelper(ctx, DbSchema.NAME, null, DbSchema.VERSION, key.encoded, null, null) {
            override fun onCreate(d: SQLiteDatabase) = DbSchema.CREATE.forEach(d::execSQL)
            override fun onUpgrade(d: SQLiteDatabase, o: Int, n: Int) {}
        }
        val opened = try { helper.writableDatabase } catch (e: Exception) { null }
        db = opened
        return opened
    }

    fun close() { db?.close(); db = null }
}