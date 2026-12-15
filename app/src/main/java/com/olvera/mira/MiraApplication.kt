package com.olvera.mira

import android.app.Application
import com.olvera.mira.di.AppContainer

class MiraApplication : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
