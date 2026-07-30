package com.example.noteswidget

import android.content.Context

object NoteStorage {
    private const val PREFS_NAME = "notes_widget_prefs"
    private const val KEY_NOTE_TEXT = "key_note_text"

    fun saveNote(context: Context, text: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_NOTE_TEXT, text).apply()
    }

    fun getNote(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_NOTE_TEXT, "") ?: ""
    }
}
