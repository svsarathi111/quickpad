package com.example.noteswidget

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.LocalContext
import androidx.glance.action.actionStartActivity
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.*
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider

class NoteWidget : GlanceAppWidget() {
    override async fun provideGlance(context: Context, id: GlanceId) {
        val noteContent = NoteStorage.getNote(context)

        provideContent {
            WidgetContent(noteContent)
        }
    }

    @Composable
    private fun WidgetContent(text: String) {
        val context = LocalContext.current
        val intent = Intent(context, MainActivity::class.java)

        Column(
            modifier = GlanceModifier
                .fillMaxSize()
                .padding(12.dp)
                .background(ColorProvider(0xFFFFF9C4))
                .clickable(actionStartActivity(intent))
        ) {
            Text(
                text = if (text.isBlank()) "Tap here to write a note..." else text,
                style = TextStyle(
                    fontSize = 14.sp,
                    color = ColorProvider(0xFF212121)
                ),
                modifier = GlanceModifier.fillMaxSize()
            )
        }
    }
}

class NoteWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = NoteWidget()
}
