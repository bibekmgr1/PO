package com.po.browser.storage

object DbSchema {
    const val VERSION = 1
    const val NAME = "po.db"

    val CREATE = listOf(
        """CREATE TABLE IF NOT EXISTS history(
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            url TEXT NOT NULL, title TEXT, visited_at INTEGER NOT NULL)""",
        """CREATE INDEX IF NOT EXISTS idx_hist_url ON history(url)""",
        """CREATE TABLE IF NOT EXISTS bookmarks(
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            url TEXT UNIQUE NOT NULL, title TEXT, created_at INTEGER NOT NULL)""",
        """CREATE TABLE IF NOT EXISTS settings(
            key TEXT PRIMARY KEY, value TEXT)""",
        """CREATE TABLE IF NOT EXISTS outer_records(
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            url TEXT UNIQUE NOT NULL, title TEXT, snippet TEXT,
            thumb_url TEXT, thumb_path TEXT, fetched_at INTEGER, ttl INTEGER)""",
        """CREATE VIRTUAL TABLE IF NOT EXISTS outer_fts USING fts5(
            title, snippet, content='outer_records', content_rowid='id')"""
    )
}