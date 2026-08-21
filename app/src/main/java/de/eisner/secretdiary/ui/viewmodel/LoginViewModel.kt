package de.eisner.secretdiary.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import de.eisner.secretdiary.data.DiaryRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LoginViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = DiaryRepository(application)

    val savedPin: StateFlow<String?> = repository.pinFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    fun savePin(pin: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.savePin(pin)
            onSuccess()
        }
    }
}