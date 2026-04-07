package com.example.notes.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import com.example.notes.data.Note
import com.example.notes.viewmodel.NotesViewModel

@Composable
fun NoteRow(item: Note, viewModel: NotesViewModel) {

    var isEditing by remember { mutableStateOf(false) }
    var editText by remember { mutableStateOf(item.name) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(if (item.isDone) Color.LightGray else Color.White),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Checkbox(
            checked = item.isDone,
            onCheckedChange = { viewModel.toggleItem(item) }
        )

        if (isEditing) {
            TextField(
                value = editText,
                onValueChange = { editText = it },
                modifier = Modifier.weight(1f)
            )
        } else {
            Text(
                text = item.name,
                modifier = Modifier.weight(1f),
                style = if (item.isDone)
                    TextStyle(textDecoration = TextDecoration.LineThrough)
                else TextStyle()
            )
        }

        IconButton(onClick = {
            if (isEditing) {
                viewModel.updateItem(item, editText)
            }
            isEditing = !isEditing
        }) {
            Icon(Icons.Default.Edit, contentDescription = "Edit")
        }

        IconButton(onClick = {
            viewModel.removeItem(item)
        }) {
            Icon(Icons.Default.Delete, contentDescription = "Delete")
        }
    }
}