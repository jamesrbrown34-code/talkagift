package com.talkagift.ui.capture

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CaptureScreen(
    state: CaptureUiState,
    onSave: () -> Unit,
    onRecordAgain: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Speak your gift idea", style = MaterialTheme.typography.headlineSmall)
        Text("Transcript: ${state.transcript.ifBlank { "Listening..." }}")
        state.parsedDraft?.let { draft ->
            Text("Person: ${draft.personName}")
            Text("Event: ${draft.eventType}")
            Text("Gift: ${draft.title}")
            Text("Budget: ${draft.budget?.toString() ?: "N/A"}")
        }
        Button(onClick = onRecordAgain) {
            Text("Record")
        }
        Button(onClick = onSave, enabled = state.parsedDraft != null) {
            Text("Save")
        }
        if (state.isSaved) Text("Saved")
    }
}
