package com.hanja.di

import org.koin.dsl.module
import com.hanja.data.repository.HanjaRepository
import com.hanja.data.local.db.AppDatabase
import com.hanja.data.parser.JsonParser

val appModule = module {
    single { AppDatabase.getInstance(get()) }
    single { get<AppDatabase>().termDao() }
    single { HanjaRepository(get(), get()) }
    single { JsonParser() }
}