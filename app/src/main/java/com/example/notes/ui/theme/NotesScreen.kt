package com.example.notes.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.graphics.Color
import com.example.notes.viewmodel.NotesViewModel
import androidx.compose.ui.text.font.FontWeight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesScreen(viewModel: NotesViewModel) {

    var text by remember { mutableStateOf(TextFieldValue("")) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Заметки",
                        color = Color.Black,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF5F5F5),
                    titleContentColor = Color.Black
                ),
                modifier = Modifier.height(56.dp)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            Row {
                TextField(
                    value = text,
                    onValueChange = { text = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Новая заметка") },
                    singleLine = false
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(onClick = {
                    if (text.text.isNotBlank()) {
                        viewModel.addItem(text.text)
                        text = TextFieldValue("")
                    }
                }) {
                    Text("Добавить")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {
                items(viewModel.items) { item ->
                    NoteRow(item, viewModel)
                }
            }
        }
    }
}