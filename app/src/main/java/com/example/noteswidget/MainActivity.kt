package com.example.noteswidget

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.glance.appwidget.updateAll
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NoteEditorScreen(
                        onSave = { updatedText ->
                            NoteStorage.saveNote(this, updatedText)
                            // Trigger Widget Refresh
                            CoroutineScope(Dispatchers.IO).launch {
                                NoteWidget().updateAll(applicationContext)
                            }
                            finish()
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun NoteEditorScreen(onSave: (String) -> Unit) {
    val context = androidx.compose.ui.platform.LocalContext.current
    var text by remember { mutableStateOf(NoteStorage.getNote(context)) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Edit Quick Note",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            placeholder = { Text("Type your note here...") },
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            maxLines = Int.MAX_VALUE
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { onSave(text) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save & Update Widget")
        }
    }
}
