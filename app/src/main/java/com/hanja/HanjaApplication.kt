package com.hanja

import android.app.Application
import com.hanja.di.AppModule
import org.koin.core.context.loadKoinModules
import org.koin.core.context.startKoin

class HanjaApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            // Load Koin modules for dependency injection
            loadKoinModules(AppModule.modules)
        }
    }
}