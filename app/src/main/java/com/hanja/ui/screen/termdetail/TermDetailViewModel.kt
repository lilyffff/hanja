package com.hanja.ui.screen.termdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hanja.data.model.Term
import com.hanja.data.repository.HanjaRepository
import kotlinx.coroutines.launch

class TermDetailViewModel(private val repository: HanjaRepository) : ViewModel() {

    private var _term: Term? = null
    val term: Term?
        get() = _term

    fun loadTerm(termId: String) {
        viewModelScope.launch {
            _term = repository.getTermById(termId)
        }
    }
}