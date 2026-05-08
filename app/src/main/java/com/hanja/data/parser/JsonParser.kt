package com.hanja.data.parser

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.hanja.data.model.Subject
import com.hanja.data.model.Unit
import com.hanja.data.model.Term
import java.io.InputStreamReader

object JsonParser {

    private val gson = Gson()

    fun parseSubjects(inputStream: InputStreamReader): List<Subject> {
        val subjectType = object : TypeToken<List<Subject>>() {}.type
        return gson.fromJson(inputStream, subjectType)
    }

    fun parseUnits(inputStream: InputStreamReader): List<Unit> {
        val unitType = object : TypeToken<List<Unit>>() {}.type
        return gson.fromJson(inputStream, unitType)
    }

    fun parseTerms(inputStream: InputStreamReader): List<Term> {
        val termType = object : TypeToken<List<Term>>() {}.type
        return gson.fromJson(inputStream, termType)
    }
}