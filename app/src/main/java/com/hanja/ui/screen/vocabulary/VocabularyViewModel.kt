package com.hanja.ui.screen.vocabulary

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.hanja.data.model.Term
import com.hanja.data.repository.HanjaRepository

class VocabularyViewModel(private val repository: HanjaRepository) : ViewModel() {

    private val _terms = MutableLiveData<List<Term>>()
    val terms: LiveData<List<Term>> get() = _terms

    init {
        loadTerms()
    }

    private fun loadTerms() {
        // Load terms from the repository (this could be from a local database or a remote source)
        _terms.value = repository.getTerms() // Assuming getTerms() returns a list of Term objects
    }

    fun filterTermsBySubject(subject: String) {
        // Filter terms based on the selected subject
        _terms.value = repository.getTerms().filter { it.subject == subject }
    }
}