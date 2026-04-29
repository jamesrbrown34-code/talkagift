package com.talkagift

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import com.talkagift.audio.VoiceTranscriber
import com.talkagift.data.ParsedGiftDraft
import com.talkagift.domain.ParserService
import com.talkagift.ui.capture.CaptureScreen
import com.talkagift.ui.capture.CaptureUiState

class MainActivity : ComponentActivity() {
    private val parser = ParserService()
    private var uiState by mutableStateOf(CaptureUiState())
    private lateinit var voiceTranscriber: VoiceTranscriber

    private val micPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) {
                voiceTranscriber.startListening()
            } else {
                Toast.makeText(this, "Microphone permission is required", Toast.LENGTH_LONG).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        voiceTranscriber = VoiceTranscriber(
            context = this,
            listener = object : VoiceTranscriber.Listener {
                override fun onReady() = Unit

                override fun onPartialTranscript(text: String) {
                    uiState = uiState.copy(transcript = text)
                }

                override fun onFinalTranscript(text: String) {
                    val parsed: ParsedGiftDraft = parser.parse(text, knownPeople = emptyList())
                    uiState = uiState.copy(transcript = text, parsedDraft = parsed, isSaved = false)
                }

                override fun onError(errorCode: Int) {
                    Toast.makeText(this@MainActivity, "Speech recognition error: $errorCode", Toast.LENGTH_SHORT).show()
                }
            }
        )

        setContent {
            CaptureScreen(
                state = uiState,
                onSave = {
                    uiState = uiState.copy(isSaved = true)
                },
                onRecordAgain = {
                    voiceTranscriber.startListening()
                }
            )
        }

        startVoiceCaptureIfPermitted()
    }

    override fun onDestroy() {
        voiceTranscriber.release()
        super.onDestroy()
    }

    private fun startVoiceCaptureIfPermitted() {
        val granted = ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
        if (granted) {
            voiceTranscriber.startListening()
        } else {
            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }
}
