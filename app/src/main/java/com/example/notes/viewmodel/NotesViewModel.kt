package com.example.notes.viewmodel

import android.app.Application
import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import com.example.notes.data.Note
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class NotesViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = application.getSharedPreferences("note_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    var items = mutableStateListOf<Note>()
        private set

    init {
        loadItems()
    }

    fun addItem(name: String) {
        val newItem = Note(
            id = (items.maxOfOrNull { it.id } ?: 0) + 1,
            name = name
        )
        items.add(newItem)
        saveItems()
    }

    fun removeItem(item: Note) {
        items.remove(item)
        saveItems()
    }

    fun toggleItem(item: Note) {
        val index = items.indexOf(item)
        items[index] = item.copy(isDone = !item.isDone)
        saveItems()
    }

    fun updateItem(item: Note, newName: String) {
        val index = items.indexOf(item)
        items[index] = item.copy(name = newName)
        saveItems()
    }

    private fun saveItems() {
        val json = gson.toJson(items)
        prefs.edit().putString("items", json).apply()
    }

    private fun loadItems() {
        val json = prefs.getString("items", null)
        if (json != null) {
            val type = object : TypeToken<List<Note>>() {}.type
            val loadedItems: List<Note> = gson.fromJson(json, type)
            items.clear()
            items.addAll(loadedItems)
        }
    }
}