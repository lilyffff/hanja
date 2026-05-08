package com.hanja.ui.screen.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hanja.data.repository.HanjaRepository
import kotlinx.coroutines.launch

class SettingsViewModel(private val repository: HanjaRepository) : ViewModel() {

    // Function to manage subjects
    fun manageSubjects(subjectId: String, action: String) {
        viewModelScope.launch {
            when (action) {
                "add" -> repository.addSubject(subjectId)
                "remove" -> repository.removeSubject(subjectId)
                // Additional actions can be added here
            }
        }
    }

    // Function to get the list of subjects
    fun getSubjects() = repository.getAllSubjects()
}