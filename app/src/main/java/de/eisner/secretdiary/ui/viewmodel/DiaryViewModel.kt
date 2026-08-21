package de.eisner.secretdiary.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import de.eisner.secretdiary.data.DiaryRepository
import de.eisner.secretdiary.model.DiaryEntry
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class DiaryViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = DiaryRepository(application)

    val entries: StateFlow<List<DiaryEntry>> = repository.entriesFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addEntry(content: String) {
        if (content.isBlank()) return
        viewModelScope.launch {
            val timestamp =
                SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())
            repository.addEntry(DiaryEntry(timestamp = timestamp, content = content))
        }
    }

    fun updateEntry(entry: DiaryEntry, newContent: String) {
        if (newContent.isBlank()) return
        viewModelScope.launch {
            repository.updateEntry(entry.copy(content = newContent))
        }
    }

    fun deleteEntry(entryId: String) {
        viewModelScope.launch {
            repository.deleteEntry(entryId)
        }
    }
}