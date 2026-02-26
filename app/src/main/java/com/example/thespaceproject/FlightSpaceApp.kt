package com.example.thespaceproject

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext

class FlightSpaceApp : Application() {
    override fun onCreate() {
        super.onCreate()
        GlobalContext.startKoin {
            androidContext(this@FlightSpaceApp)
            modules(appModule)
        }
    }
}