package com.example.templatekmp

import com.example.common.di.configDiModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class TemplateApp : android.app.Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@TemplateApp)
            modules(configDiModule())
        }
    }
}
