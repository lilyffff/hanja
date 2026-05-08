package com.hanja.data.repository

import com.hanja.data.local.db.AppDatabase
import com.hanja.data.local.entity.TermEntity
import com.hanja.data.model.Term
import com.hanja.data.parser.JsonParser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class HanjaRepository(private val database: AppDatabase) {

    suspend fun getTerms(): List<Term> {
        return withContext(Dispatchers.IO) {
            val termEntities = database.termDao().getAllTerms()
            termEntities.map { it.toModel() }
        }
    }

    suspend fun getTermById(termId: Int): Term? {
        return withContext(Dispatchers.IO) {
            val termEntity = database.termDao().getTermById(termId)
            termEntity?.toModel()
        }
    }

    suspend fun parseJsonData(jsonString: String) {
        withContext(Dispatchers.IO) {
            val terms = JsonParser.parseTerms(jsonString)
            database.termDao().insertTerms(terms.map { it.toEntity() })
        }
    }

    private fun TermEntity.toModel(): Term {
        return Term(id, word, originalMeaning, subjectMeaning, tags)
    }

    private fun Term.toEntity(): TermEntity {
        return TermEntity(id, word, originalMeaning, subjectMeaning, tags)
    }
}