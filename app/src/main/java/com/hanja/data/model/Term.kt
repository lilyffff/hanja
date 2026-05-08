package com.hanja.data.model

data class Term(
    val word: String,
    val hantja: String,
    val originalMeaning: String,
    val subjectMeaning: String,
    val example: String,
    val tags: List<String>
)