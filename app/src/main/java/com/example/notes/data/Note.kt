package com.example.notes.data

data class Note(
    val id: Int,
    val name: String,
    val isDone: Boolean = false
)