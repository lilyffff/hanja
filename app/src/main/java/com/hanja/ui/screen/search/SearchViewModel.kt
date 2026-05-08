package com.hanja.ui.screen.search

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.hanja.data.model.Term
import com.hanja.data.repository.HanjaRepository

class SearchViewModel(private val repository: HanjaRepository) : ViewModel() {

    private val _searchResults = MutableLiveData<List<Term>>()
    val searchResults: LiveData<List<Term>> get() = _searchResults

    fun searchTerms(query: String) {
        val results = repository.searchTermsByTag(query)
        _searchResults.value = results
    }
}