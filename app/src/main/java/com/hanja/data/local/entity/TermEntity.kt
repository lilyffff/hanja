package com.hanja.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "terms")
data class TermEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val word: String,
    val hantja: String,
    val original_meaning: String,
    val subject_meaning: String,
    val example: String,
    val tags: List<String>
)