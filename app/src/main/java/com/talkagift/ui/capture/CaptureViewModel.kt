package com.talkagift.ui.capture

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.talkagift.data.ParsedGiftDraft
import com.talkagift.domain.GiftRepository
import com.talkagift.domain.ParserService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class CaptureUiState(
    val transcript: String = "",
    val parsedDraft: ParsedGiftDraft? = null,
    val isSaved: Boolean = false
)

class CaptureViewModel(
    private val parserService: ParserService,
    private val repository: GiftRepository
) : ViewModel() {
    private val _state = MutableStateFlow(CaptureUiState())
    val state: StateFlow<CaptureUiState> = _state.asStateFlow()

    fun onTranscription(transcript: String, knownPeople: List<String>) {
        val parsed = parserService.parse(transcript, knownPeople)
        _state.value = _state.value.copy(transcript = transcript, parsedDraft = parsed, isSaved = false)
    }

    fun save() {
        val draft = _state.value.parsedDraft ?: return
        viewModelScope.launch {
            repository.saveParsedGift(draft)
            _state.value = _state.value.copy(isSaved = true)
        }
    }
}
