package com.hanja.ui.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hanja.data.model.Term
import com.hanja.data.repository.HanjaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: HanjaRepository) : ViewModel() {

    val terms: Flow<List<Term>> = repository.getAllTerms()

    fun filterTermsBySubject(subject: String): Flow<List<Term>> {
        return terms.map { termList ->
            termList.filter { it.subject == subject }
        }
    }

    fun refreshTerms() {
        viewModelScope.launch {
            repository.refreshTerms()
        }
    }
}