package com.hanja.ui.screen.quiz

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.hanja.data.model.Term
import com.hanja.data.repository.HanjaRepository

class QuizViewModel(private val repository: HanjaRepository) : ViewModel() {

    private val _currentTerm = MutableLiveData<Term?>()
    val currentTerm: LiveData<Term?> get() = _currentTerm

    private val _quizResults = MutableLiveData<List<Boolean>>()
    val quizResults: LiveData<List<Boolean>> get() = _quizResults

    private var currentQuizIndex = 0
    private val quizAnswers = mutableListOf<Boolean>()

    fun loadNextTerm() {
        val terms = repository.getTerms() // Assuming this method fetches terms from the repository
        if (currentQuizIndex < terms.size) {
            _currentTerm.value = terms[currentQuizIndex]
        } else {
            _currentTerm.value = null // No more terms
        }
    }

    fun submitAnswer(isCorrect: Boolean) {
        quizAnswers.add(isCorrect)
        currentQuizIndex++
        loadNextTerm()
    }

    fun getQuizResults() {
        _quizResults.value = quizAnswers
    }

    fun resetQuiz() {
        currentQuizIndex = 0
        quizAnswers.clear()
        loadNextTerm()
    }
}